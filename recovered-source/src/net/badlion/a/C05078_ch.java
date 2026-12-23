/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;

public class C05078_ch
extends Chunk {
    private final World fj;

    C05078_ch(World world, int n, int n2) {
        super(world, n, n2);
        this.fj = world;
    }

    @Override
    protected void generateHeightMap() {
    }

    @Override
    public void generateSkylightMap() {
    }

    @Override
    public IBlockState getBlockState(BlockPos blockPos) {
        return this.fj.getBlockState(blockPos);
    }

    @Override
    public boolean getAreLevelsEmpty(int n, int n2) {
        return false;
    }

    @Override
    public TileEntity getTileEntity(BlockPos blockPos, Chunk.EnumCreateEntityType enumCreateEntityType) {
        return this.fj.getTileEntity(blockPos);
    }
}

