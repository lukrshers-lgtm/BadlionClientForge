/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Objects;
import net.badlion.a.C02552_Xj;
import net.minecraft.util.AxisAlignedBB;

public class C03570_aQt
implements C02552_Xj {
    private final AxisAlignedBB cXk;

    public C03570_aQt(AxisAlignedBB axisAlignedBB) {
        this.cXk = axisAlignedBB;
    }

    @Override
    public double ajf() {
        return this.cXk.minX;
    }

    @Override
    public double ajg() {
        return this.cXk.minY;
    }

    @Override
    public double ajh() {
        return this.cXk.minZ;
    }

    @Override
    public double aji() {
        return this.cXk.maxX;
    }

    @Override
    public double ajj() {
        return this.cXk.maxY;
    }

    @Override
    public double ajk() {
        return this.cXk.maxZ;
    }

    @Override
    public C02552_Xj B(double d2, double d3, double d4) {
        return new C03570_aQt(this.cXk.addCoord(d2, d3, d4));
    }

    @Override
    public C02552_Xj C(double d2, double d3, double d4) {
        return new C03570_aQt(this.cXk.expand(d2, d3, d4));
    }

    @Override
    public C02552_Xj D(double d2, double d3, double d4) {
        return new C03570_aQt(this.cXk.offset(d2, d3, d4));
    }

    @Override
    public boolean b(C02552_Xj c02552_Xj) {
        return this.cXk.intersectsWith((AxisAlignedBB)c02552_Xj.ajl());
    }

    @Override
    public Object ajl() {
        return this.cXk;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C03570_aQt c03570_aQt = (C03570_aQt)object;
        return Double.compare(c03570_aQt.ajf(), this.ajf()) == 0 && Double.compare(c03570_aQt.ajg(), this.ajg()) == 0 && Double.compare(c03570_aQt.ajh(), this.ajh()) == 0 && Double.compare(c03570_aQt.aji(), this.aji()) == 0 && Double.compare(c03570_aQt.ajj(), this.ajj()) == 0 && Double.compare(c03570_aQt.ajk(), this.ajk()) == 0;
    }

    public int hashCode() {
        return Objects.hash(this.ajf(), this.ajg(), this.ajh(), this.aji(), this.ajj(), this.ajk());
    }
}

