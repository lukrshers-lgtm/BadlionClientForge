/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05026_bi;
import net.badlion.a.C05028_bk;
import net.minecraft.block.BlockStandingSign;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

class C05043_bz
implements C05026_bi {
    final /* synthetic */ C05028_bk fI;

    C05043_bz(C05028_bk c05028_bk) {
        this.fI = c05028_bk;
    }

    @Override
    public boolean a(IBlockState iBlockState, EntityPlayer entityPlayer, BlockPos blockPos, World world) {
        int n;
        int n2 = iBlockState.getValue(BlockStandingSign.ROTATION);
        return n2 == (n = MathHelper.floor_double(((double)entityPlayer.rotationYaw + 180.0) * 16.0 / 360.0 + 0.5) & 0xF);
    }
}

