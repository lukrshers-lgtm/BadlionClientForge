/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.block.statemap;

import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.DefaultStateMapper;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.resources.model.ModelResourceLocation;

public class BlockStateMapper {
    private Map<IBlockState, ModelResourceLocation> locationMap;

    public void registerBlockStateMapper(Block block, IStateMapper iStateMapper) {
        block.stateMapper = iStateMapper;
    }

    public void registerBuiltInBlocks(Block ... blockArray) {
        for (Block block : blockArray) {
            block.isBuiltin = true;
        }
    }

    public synchronized Map<IBlockState, ModelResourceLocation> putAllStateModelLocations() {
        Map<IBlockState, ModelResourceLocation> map = this.locationMap;
        if (map == null) {
            map = new IdentityHashMap<IBlockState, ModelResourceLocation>();
            DefaultStateMapper defaultStateMapper = new DefaultStateMapper();
            for (Block block : Block.blockRegistry) {
                if (block.isBuiltin) continue;
                IStateMapper iStateMapper = block.stateMapper;
                if (iStateMapper == null) {
                    iStateMapper = defaultStateMapper;
                }
                if (iStateMapper instanceof StateMapperBase) {
                    ((StateMapperBase)iStateMapper).putStateModelLocations(map, block);
                    continue;
                }
                map.putAll(iStateMapper.putStateModelLocations(block));
            }
            this.locationMap = map;
        }
        return map;
    }
}

