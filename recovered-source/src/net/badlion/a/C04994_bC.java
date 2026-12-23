/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05024_bg;
import net.badlion.a.C05028_bk;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.state.IBlockState;

class C04994_bC
implements C05024_bg {
    final /* synthetic */ C05028_bk fI;

    C04994_bC(C05028_bk c05028_bk) {
        this.fI = c05028_bk;
    }

    @Override
    public float e(IBlockState iBlockState) {
        BlockStairs.EnumHalf enumHalf = iBlockState.getValue(BlockStairs.HALF);
        return enumHalf == BlockStairs.EnumHalf.TOP ? 1.0f : 0.0f;
    }
}

