/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.badlion.a.C03710_abr;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.World;

public class BlockBarrier
extends Block {
    protected BlockBarrier() {
        super(Material.barrier);
        this.setBlockUnbreakable();
        this.setResistance(6000001.0f);
        this.disableStats();
        this.translucent = true;
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.TRANSLUCENT;
    }

    @Override
    public int getRenderType() {
        return !C03710_abr.arB().arz() ? -1 : 3;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public float getAmbientOcclusionLightValue() {
        return 1.0f;
    }

    @Override
    public void dropBlockAsItemWithChance(World world, BlockPos blockPos, IBlockState iBlockState, float f2, int n) {
    }
}

