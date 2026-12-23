/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C05016_bY;
import net.badlion.a.C05025_bh;
import net.badlion.a.C05028_bk;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;

class C05033_bp
implements C05025_bh {
    final /* synthetic */ C05028_bk fI;

    C05033_bp(C05028_bk c05028_bk) {
        this.fI = c05028_bk;
    }

    @Override
    public List<EnumFacing> a(List<EnumFacing> list, IBlockState iBlockState) {
        ArrayList<EnumFacing> arrayList = new ArrayList<EnumFacing>();
        IProperty iProperty = C05016_bY.a(iBlockState, "facing");
        if (iProperty != null && iProperty.getValueClass().equals(EnumFacing.class)) {
            EnumFacing enumFacing = (EnumFacing)iBlockState.getValue(iProperty);
            for (EnumFacing enumFacing2 : list) {
                if (enumFacing.getOpposite() != enumFacing2) continue;
                arrayList.add(enumFacing2);
            }
        }
        return arrayList;
    }
}

