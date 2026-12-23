/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05024_bg;
import net.badlion.a.C05028_bk;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.state.IBlockState;

class C04993_bB
implements C05024_bg {
    final /* synthetic */ C05028_bk fI;

    C04993_bB(C05028_bk c05028_bk) {
        this.fI = c05028_bk;
    }

    @Override
    public float e(IBlockState iBlockState) {
        if (!((BlockSlab)iBlockState.getBlock()).isDouble()) {
            BlockSlab.EnumBlockHalf enumBlockHalf = iBlockState.getValue(BlockSlab.HALF);
            return enumBlockHalf == BlockSlab.EnumBlockHalf.TOP ? 1.0f : 0.0f;
        }
        return 0.0f;
    }
}

