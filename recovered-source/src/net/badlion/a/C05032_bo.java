/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C05025_bh;
import net.badlion.a.C05028_bk;
import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;

class C05032_bo
implements C05025_bh {
    final /* synthetic */ C05028_bk fI;

    C05032_bo(C05028_bk c05028_bk) {
        this.fI = c05028_bk;
    }

    @Override
    public List<EnumFacing> a(List<EnumFacing> list, IBlockState iBlockState) {
        ArrayList<EnumFacing> arrayList = new ArrayList<EnumFacing>();
        EnumFacing.Axis axis = iBlockState.getValue(BlockRotatedPillar.AXIS);
        for (EnumFacing enumFacing : list) {
            if (axis != enumFacing.getAxis()) continue;
            arrayList.add(enumFacing);
        }
        return arrayList;
    }
}

