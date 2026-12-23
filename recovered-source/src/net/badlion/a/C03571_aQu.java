/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02554_Xl;
import net.badlion.a.C05125_db;
import net.badlion.a.RenderDirection;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public class C03571_aQu
implements C02554_Xl {
    private final BlockPos cXl;

    public C03571_aQu(BlockPos blockPos) {
        this.cXl = blockPos;
    }

    public BlockPos bJH() {
        return this.cXl;
    }

    @Override
    public int getX() {
        return this.cXl.getX();
    }

    @Override
    public int getY() {
        return this.cXl.getY();
    }

    @Override
    public int getZ() {
        return this.cXl.getZ();
    }

    @Override
    public C02554_Xl M(int n, int n2, int n3) {
        return new C03571_aQu(this.cXl.add(n, n2, n3));
    }

    @Override
    public Object ajm() {
        return this.cXl;
    }

    @Override
    public int ajn() {
        return this.cXl.hashCode();
    }

    @Override
    public C02554_Xl a(RenderDirection renderDirection, int n) {
        EnumFacing enumFacing = EnumFacing.VALUES[renderDirection.ordinal()];
        return n == 0 ? this : C05125_db.minecraft.Vs().T(this.getX() + enumFacing.getFrontOffsetX() * n, this.getY() + enumFacing.getFrontOffsetY() * n, this.getZ() + enumFacing.getFrontOffsetZ() * n);
    }

    public boolean equals(Object object) {
        if (object instanceof C03571_aQu) {
            C03571_aQu c03571_aQu = (C03571_aQu)object;
            return this.getX() == c03571_aQu.getX() && this.getY() == c03571_aQu.getY() && this.getZ() == c03571_aQu.getZ();
        }
        return false;
    }

    public int hashCode() {
        return this.cXl.hashCode();
    }
}

