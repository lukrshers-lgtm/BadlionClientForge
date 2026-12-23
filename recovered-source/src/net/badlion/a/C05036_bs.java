/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C05025_bh;
import net.badlion.a.C05028_bk;
import net.minecraft.block.BlockLever;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;

class C05036_bs
implements C05025_bh {
    final /* synthetic */ C05028_bk fI;

    C05036_bs(C05028_bk c05028_bk) {
        this.fI = c05028_bk;
    }

    @Override
    public List<EnumFacing> a(List<EnumFacing> list, IBlockState iBlockState) {
        ArrayList<EnumFacing> arrayList = new ArrayList<EnumFacing>();
        BlockLever.EnumOrientation enumOrientation = iBlockState.getValue(BlockLever.FACING);
        for (EnumFacing enumFacing : list) {
            if (enumOrientation.getFacing().getOpposite() != enumFacing) continue;
            arrayList.add(enumFacing);
        }
        return arrayList;
    }
}

