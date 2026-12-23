/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03376_aNK;

@C03376_aNK
public class C03446_aOb {
    public static final C03446_aOb DEFAULT = new C03446_aOb();
    private float scale = 1.0f;
    private float offsetX = 0.0f;
    private float offsetY = 0.0f;
    private float offsetZ = 0.0f;

    public float getScale() {
        return this.scale;
    }

    public float bpp() {
        return this.offsetX;
    }

    public float bpq() {
        return this.offsetY;
    }

    public float bpr() {
        return this.offsetZ;
    }

    public void setScale(float f2) {
        this.scale = f2;
    }

    public void dN(float f2) {
        this.offsetX = f2;
    }

    public void dO(float f2) {
        this.offsetY = f2;
    }

    public void dP(float f2) {
        this.offsetZ = f2;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C03446_aOb)) {
            return false;
        }
        C03446_aOb c03446_aOb = (C03446_aOb)object;
        if (!c03446_aOb.G(this)) {
            return false;
        }
        if (Float.compare(this.getScale(), c03446_aOb.getScale()) != 0) {
            return false;
        }
        if (Float.compare(this.bpp(), c03446_aOb.bpp()) != 0) {
            return false;
        }
        if (Float.compare(this.bpq(), c03446_aOb.bpq()) != 0) {
            return false;
        }
        return Float.compare(this.bpr(), c03446_aOb.bpr()) == 0;
    }

    protected boolean G(Object object) {
        return object instanceof C03446_aOb;
    }

    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + Float.floatToIntBits(this.getScale());
        n2 = n2 * 59 + Float.floatToIntBits(this.bpp());
        n2 = n2 * 59 + Float.floatToIntBits(this.bpq());
        n2 = n2 * 59 + Float.floatToIntBits(this.bpr());
        return n2;
    }

    public String toString() {
        return "CosmeticSizingData(scale=" + this.getScale() + ", offsetX=" + this.bpp() + ", offsetY=" + this.bpq() + ", offsetZ=" + this.bpr() + ")";
    }
}

