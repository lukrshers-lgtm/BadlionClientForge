/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.client.mods.misc;

import net.badlion.a.C05125_db;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCarrot;
import net.minecraft.block.BlockCrops;
import net.minecraft.block.BlockNetherWart;
import net.minecraft.block.BlockPotato;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class C06325_b {
    private static final double[] eZ = new double[]{0.125, 0.1875, 0.25, 0.3125, 0.375, 0.4375, 0.5, 0.5725};
    private static final double[] fa = new double[]{0.125, 0.25, 0.375, 0.5, 0.625, 0.75, 0.875, 1.0};
    private static final double[] fb = new double[]{0.3125, 0.5, 0.6875, 0.875};

    public static void a(World world, BlockPos blockPos, Block block) {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().updatedCropHitboxesInOtherGames.getValue().booleanValue() || C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().updatedCropHitboxes.getValue().booleanValue() && C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atB()) {
            IBlockState iBlockState = world.getBlockState(blockPos);
            Integer n = iBlockState.getValue(BlockCrops.AGE);
            block.maxY = iBlockState.getBlock() instanceof BlockCarrot || iBlockState.getBlock() instanceof BlockPotato ? eZ[n] : fa[n];
        } else {
            block.maxY = 0.25;
        }
    }

    public static void b(World world, BlockPos blockPos, Block block) {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().updatedCropHitboxesInOtherGames.getValue().booleanValue() || C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().updatedCropHitboxes.getValue().booleanValue() && C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atB()) {
            IBlockState iBlockState = world.getBlockState(blockPos);
            Integer n = iBlockState.getValue(BlockNetherWart.AGE);
            block.maxY = fb[n];
        } else {
            block.maxY = 0.25;
        }
    }
}

