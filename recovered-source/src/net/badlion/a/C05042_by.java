/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05026_bi;
import net.badlion.a.C05028_bk;
import net.minecraft.block.BlockLever;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

class C05042_by
implements C05026_bi {
    final /* synthetic */ C05028_bk fI;

    C05042_by(C05028_bk c05028_bk) {
        this.fI = c05028_bk;
    }

    @Override
    public boolean a(IBlockState iBlockState, EntityPlayer entityPlayer, BlockPos blockPos, World world) {
        BlockLever.EnumOrientation enumOrientation = iBlockState.getValue(BlockLever.FACING);
        return !enumOrientation.getFacing().getAxis().isVertical() || BlockLever.EnumOrientation.forFacings(enumOrientation.getFacing(), entityPlayer.getHorizontalFacing()) == enumOrientation;
    }
}

