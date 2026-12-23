/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05024_bg;
import net.badlion.a.C05028_bk;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.state.IBlockState;

class C05030_bm
implements C05024_bg {
    final /* synthetic */ C05028_bk fI;

    C05030_bm(C05028_bk c05028_bk) {
        this.fI = c05028_bk;
    }

    @Override
    public float e(IBlockState iBlockState) {
        BlockTrapDoor.DoorHalf doorHalf = iBlockState.getValue(BlockTrapDoor.HALF);
        return doorHalf == BlockTrapDoor.DoorHalf.TOP ? 1.0f : 0.0f;
    }
}

