/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.C05023_bf;
import net.badlion.a.C05024_bg;
import net.badlion.a.C05025_bh;
import net.badlion.a.C05026_bi;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class C05027_bj {
    private final C05026_bi fy;
    private final C05025_bh fz;
    private C05024_bg fA;
    private C05024_bg fB;
    private C05024_bg fC;
    private C05023_bf fD;

    public C05027_bj() {
        this(null, null);
    }

    public C05027_bj(C05026_bi c05026_bi) {
        this(c05026_bi, null);
    }

    public C05027_bj(C05025_bh c05025_bh) {
        this(null, c05025_bh);
    }

    public C05027_bj(C05026_bi c05026_bi, C05025_bh c05025_bh) {
        this.fy = c05026_bi;
        this.fz = c05025_bh;
        this.fA = null;
        this.fB = null;
        this.fC = null;
    }

    public C05027_bj a(C05024_bg c05024_bg) {
        this.fA = c05024_bg;
        return this;
    }

    public C05027_bj b(C05024_bg c05024_bg) {
        this.fB = c05024_bg;
        return this;
    }

    public C05027_bj c(C05024_bg c05024_bg) {
        this.fC = c05024_bg;
        return this;
    }

    public C05027_bj a(C05023_bf c05023_bf) {
        this.fD = c05023_bf;
        return this;
    }

    public float k(IBlockState iBlockState) {
        if (this.fA != null) {
            return this.fA.e(iBlockState);
        }
        return 0.5f;
    }

    public float l(IBlockState iBlockState) {
        if (this.fB != null) {
            return this.fB.e(iBlockState);
        }
        return 0.5f;
    }

    public float m(IBlockState iBlockState) {
        if (this.fC != null) {
            return this.fC.e(iBlockState);
        }
        return 0.5f;
    }

    public int d(IBlockState iBlockState) {
        if (this.fD != null) {
            return this.fD.d(iBlockState);
        }
        return 0;
    }

    public boolean b(IBlockState iBlockState, EntityPlayer entityPlayer, BlockPos blockPos, World world) {
        return this.fy == null || this.fy.a(iBlockState, entityPlayer, blockPos, world);
    }

    public List<EnumFacing> a(List<EnumFacing> list, IBlockState iBlockState) {
        List<EnumFacing> list2 = this.fz != null ? this.fz.a(list, iBlockState) : new ArrayList<EnumFacing>(list);
        Iterator<EnumFacing> iterator = list2.iterator();
        while (iterator.hasNext()) {
            EnumFacing enumFacing = iterator.next();
            if (this.fB == null) continue;
            float f2 = this.fB.e(iBlockState);
            if ((double)f2 < 0.5 && enumFacing == EnumFacing.UP) {
                iterator.remove();
                continue;
            }
            if (!((double)f2 > 0.5) || enumFacing != EnumFacing.DOWN) continue;
            iterator.remove();
        }
        return list2;
    }
}

