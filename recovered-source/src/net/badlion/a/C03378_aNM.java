/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03376_aNK;

@C03376_aNK
public class C03378_aNM {
    private float red;
    private float green;
    private float blue;
    private float alpha;

    public float bra() {
        return this.red;
    }

    public float brb() {
        return this.green;
    }

    public float brc() {
        return this.blue;
    }

    public float getAlpha() {
        return this.alpha;
    }

    public void ek(float f2) {
        this.red = f2;
    }

    public void el(float f2) {
        this.green = f2;
    }

    public void em(float f2) {
        this.blue = f2;
    }

    public void setAlpha(float f2) {
        this.alpha = f2;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C03378_aNM)) {
            return false;
        }
        C03378_aNM c03378_aNM = (C03378_aNM)object;
        if (!c03378_aNM.G(this)) {
            return false;
        }
        if (Float.compare(this.bra(), c03378_aNM.bra()) != 0) {
            return false;
        }
        if (Float.compare(this.brb(), c03378_aNM.brb()) != 0) {
            return false;
        }
        if (Float.compare(this.brc(), c03378_aNM.brc()) != 0) {
            return false;
        }
        return Float.compare(this.getAlpha(), c03378_aNM.getAlpha()) == 0;
    }

    protected boolean G(Object object) {
        return object instanceof C03378_aNM;
    }

    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + Float.floatToIntBits(this.bra());
        n2 = n2 * 59 + Float.floatToIntBits(this.brb());
        n2 = n2 * 59 + Float.floatToIntBits(this.brc());
        n2 = n2 * 59 + Float.floatToIntBits(this.getAlpha());
        return n2;
    }

    public String toString() {
        return "CosmeticColorData(red=" + this.bra() + ", green=" + this.brb() + ", blue=" + this.brc() + ", alpha=" + this.getAlpha() + ")";
    }
}

