/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C05025_bh;
import net.badlion.a.C05028_bk;
import net.minecraft.block.BlockQuartz;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;

class C05037_bt
implements C05025_bh {
    final /* synthetic */ C05028_bk fI;

    C05037_bt(C05028_bk c05028_bk) {
        this.fI = c05028_bk;
    }

    @Override
    public List<EnumFacing> a(List<EnumFacing> list, IBlockState iBlockState) {
        ArrayList<EnumFacing> arrayList = new ArrayList<EnumFacing>();
        BlockQuartz.EnumType enumType = iBlockState.getValue(BlockQuartz.VARIANT);
        for (EnumFacing enumFacing : list) {
            if (enumType == BlockQuartz.EnumType.LINES_X && enumFacing.getAxis() != EnumFacing.Axis.X || enumType == BlockQuartz.EnumType.LINES_Y && enumFacing.getAxis() != EnumFacing.Axis.Y || enumType == BlockQuartz.EnumType.LINES_Z && enumFacing.getAxis() != EnumFacing.Axis.Z) continue;
            arrayList.add(enumFacing);
        }
        return arrayList;
    }
}

