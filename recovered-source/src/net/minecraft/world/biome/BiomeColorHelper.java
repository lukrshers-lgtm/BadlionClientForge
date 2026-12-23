/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

import net.badlion.a.C03532_aQH;
import net.minecraft.util.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.biome.BiomeGenBase;

public class BiomeColorHelper {
    private static final ColorResolver GRASS_COLOR = new ColorResolver(){

        @Override
        public int getColorAtPos(BiomeGenBase biomeGenBase, BlockPos blockPos) {
            return biomeGenBase.getGrassColorAtPos(blockPos);
        }
    };
    private static final ColorResolver FOLIAGE_COLOR = new ColorResolver(){

        @Override
        public int getColorAtPos(BiomeGenBase biomeGenBase, BlockPos blockPos) {
            return biomeGenBase.getFoliageColorAtPos(blockPos);
        }
    };
    private static final ColorResolver WATER_COLOR_MULTIPLIER = new ColorResolver(){

        @Override
        public int getColorAtPos(BiomeGenBase biomeGenBase, BlockPos blockPos) {
            return biomeGenBase.waterColorMultiplier;
        }
    };

    private static int getColorAtPos(IBlockAccess iBlockAccess, BlockPos blockPos, ColorResolver colorResolver) {
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        BlockPos.MutableBlockPos mutableBlockPos = C03532_aQH.av(0, 0, 0);
        int n4 = blockPos.getX();
        int n5 = blockPos.getY();
        int n6 = blockPos.getZ();
        int n7 = n4 + 1;
        for (int i = n4 - 1; i <= n7; ++i) {
            int n8 = n6 + 1;
            for (int j = n6 - 1; j <= n8; ++j) {
                mutableBlockPos.set(i, n5, j);
                int n9 = colorResolver.getColorAtPos(iBlockAccess.getBiomeGenForCoords(mutableBlockPos), mutableBlockPos);
                n += (n9 & 0xFF0000) >> 16;
                n2 += (n9 & 0xFF00) >> 8;
                n3 += n9 & 0xFF;
            }
        }
        return (n / 9 & 0xFF) << 16 | (n2 / 9 & 0xFF) << 8 | n3 / 9 & 0xFF;
    }

    public static int getGrassColorAtPos(IBlockAccess iBlockAccess, BlockPos blockPos) {
        return BiomeColorHelper.getColorAtPos(iBlockAccess, blockPos, GRASS_COLOR);
    }

    public static int getFoliageColorAtPos(IBlockAccess iBlockAccess, BlockPos blockPos) {
        return BiomeColorHelper.getColorAtPos(iBlockAccess, blockPos, FOLIAGE_COLOR);
    }

    public static int getWaterColorAtPos(IBlockAccess iBlockAccess, BlockPos blockPos) {
        return BiomeColorHelper.getColorAtPos(iBlockAccess, blockPos, WATER_COLOR_MULTIPLIER);
    }

    static interface ColorResolver {
        public int getColorAtPos(BiomeGenBase var1, BlockPos var2);
    }
}

