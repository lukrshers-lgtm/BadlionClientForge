/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.client.renderer.block.statemap;

import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.client.resources.model.ModelResourceLocation;

public abstract class StateMapperBase
implements IStateMapper {
    protected Map<IBlockState, ModelResourceLocation> mapStateModelLocations = Maps.newIdentityHashMap();

    public String getPropertyString(Map<IProperty, Comparable> map, Collection<IProperty<?>> collection, IProperty<?> iProperty) {
        IProperty iProperty2;
        Map.Entry<IProperty, Comparable> entry;
        StringBuilder stringBuilder = new StringBuilder();
        Iterator<Map.Entry<IProperty, Comparable>> iterator = map.entrySet().iterator();
        while (iterator.hasNext()) {
            entry = iterator.next();
            iProperty2 = entry.getKey();
            if (collection.contains(iProperty2) || iProperty2.equals(iProperty)) continue;
            StateMapperBase.appendEntry(iProperty2, entry.getValue(), stringBuilder);
            break;
        }
        if (stringBuilder.length() == 0) {
            return "normal";
        }
        while (iterator.hasNext()) {
            entry = iterator.next();
            iProperty2 = entry.getKey();
            if (collection.contains(iProperty2) || iProperty2.equals(iProperty)) continue;
            stringBuilder.append(',');
            StateMapperBase.appendEntry(iProperty2, entry.getValue(), stringBuilder);
        }
        return stringBuilder.toString();
    }

    public String getPropertyString(Map<IProperty, Comparable> map) {
        return this.getPropertyString(map, Collections.emptyList(), null);
    }

    @Override
    public Map<IBlockState, ModelResourceLocation> putStateModelLocations(Block block) {
        this.putStateModelLocations(this.mapStateModelLocations, block);
        return this.mapStateModelLocations;
    }

    protected abstract ModelResourceLocation getModelResourceLocation(IBlockState var1);

    private static void appendEntry(IProperty iProperty, Comparable comparable, StringBuilder stringBuilder) {
        String string = iProperty.getName(comparable);
        stringBuilder.append(iProperty.getName()).append('=').append(string);
    }

    public void putStateModelLocations(Map<IBlockState, ModelResourceLocation> map, Block block) {
        for (IBlockState iBlockState : block.getBlockState().getValidStates()) {
            ModelResourceLocation modelResourceLocation = this.getModelResourceLocation(iBlockState);
            if (iBlockState.getBlock().isOpaqueCube()) {
                modelResourceLocation.xrayVulnerable = true;
            }
            map.put(iBlockState, modelResourceLocation);
        }
    }
}

