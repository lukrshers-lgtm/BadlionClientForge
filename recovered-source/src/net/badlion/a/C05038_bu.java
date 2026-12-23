/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05023_bf;
import net.badlion.a.C05028_bk;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.state.IBlockState;

class C05038_bu
implements C05023_bf {
    final /* synthetic */ C05028_bk fI;

    C05038_bu(C05028_bk c05028_bk) {
        this.fI = c05028_bk;
    }

    @Override
    public int d(IBlockState iBlockState) {
        return ((BlockSlab)iBlockState.getBlock()).isDouble() ? 1 : 0;
    }
}

