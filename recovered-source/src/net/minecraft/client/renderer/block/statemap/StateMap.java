/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.renderer.block.statemap;

import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.resources.model.ModelResourceLocation;

public class StateMap
extends StateMapperBase {
    private final IProperty<?> name;
    private final String suffix;
    private final List<IProperty<?>> ignored;

    private StateMap(IProperty<?> iProperty, String string, List<IProperty<?>> list) {
        this.name = iProperty;
        this.suffix = string;
        this.ignored = list;
    }

    @Override
    protected ModelResourceLocation getModelResourceLocation(IBlockState iBlockState) {
        String string;
        Map<IProperty, Comparable> map = ((BlockState.StateImplementation)iBlockState).getRawProperties();
        IProperty<?> iProperty = null;
        if (this.name == null) {
            string = iBlockState.getBlock().getLocationAsString();
        } else {
            string = this.name.getName(map.get(this.name));
            iProperty = this.name;
        }
        if (this.suffix != null) {
            string = string + this.suffix;
        }
        return new ModelResourceLocation(string, this.getPropertyString(map, this.ignored, iProperty));
    }

    public static class Builder {
        private IProperty<?> name;
        private String suffix;
        private final List<IProperty<?>> ignored = Lists.newArrayList();

        public Builder withName(IProperty<?> iProperty) {
            this.name = iProperty;
            return this;
        }

        public Builder withSuffix(String string) {
            this.suffix = string;
            return this;
        }

        public Builder ignore(IProperty<?> ... iPropertyArray) {
            Collections.addAll(this.ignored, iPropertyArray);
            return this;
        }

        public StateMap build() {
            return new StateMap(this.name, this.suffix, this.ignored);
        }
    }
}

