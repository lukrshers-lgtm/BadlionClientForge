/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.base.Joiner
 *  com.google.common.base.Objects
 *  com.google.common.collect.HashBasedTable
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Table
 */
package net.minecraft.block.state;

import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.Objects;
import com.google.common.collect.HashBasedTable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Table;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C05051_cG;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.Cartesian;
import net.minecraft.util.MapPopulator;

public class BlockState {
    private static final Joiner COMMA_JOINER = Joiner.on((String)", ");
    private static final Function<IProperty, String> GET_NAME_FUNC = new Function<IProperty, String>(){

        public String apply(IProperty iProperty) {
            return iProperty == null ? "<NULL>" : iProperty.getName();
        }

        public /* synthetic */ Object apply(Object object) {
            return this.apply((IProperty)object);
        }
    };
    private final Block block;
    private final List<IProperty> properties;
    private final ImmutableList<IBlockState> validStates;

    public BlockState(Block block, IProperty ... iPropertyArray) {
        this.block = block;
        Arrays.sort(iPropertyArray, new Comparator<IProperty>(){

            @Override
            public int compare(IProperty iProperty, IProperty iProperty2) {
                return iProperty.getName().compareTo(iProperty2.getName());
            }

            @Override
            public /* synthetic */ int compare(Object object, Object object2) {
                return this.compare((IProperty)object, (IProperty)object2);
            }
        });
        this.properties = Arrays.asList(iPropertyArray);
        HashMap hashMap = Maps.newHashMap();
        ArrayList arrayList = Lists.newArrayList();
        for (List<Comparable> object : Cartesian.cartesianProduct(this.getAllowedValues())) {
            Map<IProperty, Comparable> map = MapPopulator.createMap(this.properties, object);
            StateImplementation stateImplementation = new StateImplementation(block, map);
            hashMap.put(map, stateImplementation);
            arrayList.add(stateImplementation);
        }
        for (StateImplementation stateImplementation : arrayList) {
            stateImplementation.buildPropertyValueTable(hashMap);
        }
        this.validStates = ImmutableList.copyOf((Collection)arrayList);
    }

    public ImmutableList<IBlockState> getValidStates() {
        return this.validStates;
    }

    private List<Iterable<Comparable>> getAllowedValues() {
        return C05051_cG.c(this.properties);
    }

    public IBlockState getBaseState() {
        return (IBlockState)this.validStates.get(0);
    }

    public Block getBlock() {
        return this.block;
    }

    public Collection<IProperty> getProperties() {
        return this.properties;
    }

    public String toString() {
        return Objects.toStringHelper((Object)this).add("block", Block.blockRegistry.getNameForObject(this.block)).add("properties", (Object)Iterables.transform(this.properties, GET_NAME_FUNC)).toString();
    }

    public static class StateImplementation
    extends BlockStateBase {
        private final Block block;
        private final Map<IProperty, Comparable> properties;
        private ImmutableMap<IProperty, Comparable> immutableProperties;
        private Table<IProperty, Comparable, IBlockState> propertyValueTable;
        private final Map<IProperty, Comparable> hashProperties;

        private StateImplementation(Block block, Map<IProperty, Comparable> map) {
            this.block = block;
            this.properties = map;
            this.hashProperties = new HashMap<IProperty, Comparable>(map);
        }

        @Override
        public Collection<IProperty> getPropertyNames() {
            return Collections.unmodifiableCollection(this.properties.keySet());
        }

        @Override
        public <T extends Comparable<T>> T getValue(IProperty<T> iProperty) {
            if (!this.hashProperties.containsKey(iProperty)) {
                return (T)((Comparable)iProperty.getAllowedValues().toArray()[0]);
            }
            return (T)((Comparable)iProperty.getValueClass().cast(this.hashProperties.get(iProperty)));
        }

        @Override
        public <T extends Comparable<T>, V extends T> IBlockState withProperty(IProperty<T> iProperty, V v) {
            if (!this.hashProperties.containsKey(iProperty)) {
                return this;
            }
            if (!iProperty.getAllowedValues().contains(v)) {
                return this;
            }
            return this.hashProperties.get(iProperty) == v ? this : (IBlockState)this.propertyValueTable.get(iProperty, v);
        }

        public Map<IProperty, Comparable> getRawProperties() {
            return this.properties;
        }

        public Map<IProperty, Comparable> getHashProperties() {
            return this.hashProperties;
        }

        @Override
        public ImmutableMap<IProperty, Comparable> getProperties() {
            ImmutableMap<IProperty, Comparable> immutableMap = this.immutableProperties;
            if (immutableMap == null) {
                this.immutableProperties = ImmutableMap.copyOf(this.properties);
                return this.immutableProperties;
            }
            return immutableMap;
        }

        @Override
        public Block getBlock() {
            return this.block;
        }

        public boolean equals(Object object) {
            return this == object;
        }

        public int hashCode() {
            return this.properties.hashCode();
        }

        public void buildPropertyValueTable(Map<Map<IProperty, Comparable>, StateImplementation> map) {
            if (this.propertyValueTable != null) {
                throw new IllegalStateException();
            }
            Map<IProperty, Comparable> map2 = this.properties;
            HashBasedTable hashBasedTable = HashBasedTable.create((int)map2.size(), (int)2);
            for (Map.Entry<IProperty, Comparable> entry : map2.entrySet()) {
                IProperty iProperty = entry.getKey();
                Comparable comparable = entry.getValue();
                for (Comparable comparable2 : iProperty.getAllowedValues()) {
                    if (comparable2 == comparable) continue;
                    Comparable comparable3 = map2.put(iProperty, comparable2);
                    hashBasedTable.put((Object)iProperty, (Object)comparable2, (Object)map.get(map2));
                    map2.put(iProperty, comparable3);
                }
            }
            this.propertyValueTable = hashBasedTable;
        }

        private Map<IProperty, Comparable> getPropertiesWithValue(IProperty iProperty, Comparable comparable) {
            HashMap hashMap = Maps.newHashMap(this.properties);
            hashMap.put(iProperty, comparable);
            return hashMap;
        }
    }
}

