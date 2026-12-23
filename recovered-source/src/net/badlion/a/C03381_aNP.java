/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03376_aNK;
import net.badlion.a.C03378_aNM;

@C03376_aNK
public class C03381_aNP {
    public static final C03381_aNP DEFAULT = new C03381_aNP();
    private boolean smooth = false;
    private boolean animated = false;
    private float arrowFireOffset = 0.0f;
    private float arrowOffset = 0.0f;
    private float arrowScale = 1.0f;
    private boolean beam = false;
    private C03378_aNM beamColor = new C03378_aNM();

    public boolean bHV() {
        return this.smooth;
    }

    public boolean bqU() {
        return this.animated;
    }

    public float bHW() {
        return this.arrowFireOffset;
    }

    public float bHX() {
        return this.arrowOffset;
    }

    public float bHY() {
        return this.arrowScale;
    }

    public boolean bHZ() {
        return this.beam;
    }

    public C03378_aNM bIa() {
        return this.beamColor;
    }

    public void hQ(boolean bl) {
        this.smooth = bl;
    }

    public void setAnimated(boolean bl) {
        this.animated = bl;
    }

    public void en(float f2) {
        this.arrowFireOffset = f2;
    }

    public void eo(float f2) {
        this.arrowOffset = f2;
    }

    public void ep(float f2) {
        this.arrowScale = f2;
    }

    public void hR(boolean bl) {
        this.beam = bl;
    }

    public void b(C03378_aNM c03378_aNM) {
        this.beamColor = c03378_aNM;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C03381_aNP)) {
            return false;
        }
        C03381_aNP c03381_aNP = (C03381_aNP)object;
        if (!c03381_aNP.G(this)) {
            return false;
        }
        if (this.bHV() != c03381_aNP.bHV()) {
            return false;
        }
        if (this.bqU() != c03381_aNP.bqU()) {
            return false;
        }
        if (Float.compare(this.bHW(), c03381_aNP.bHW()) != 0) {
            return false;
        }
        if (Float.compare(this.bHX(), c03381_aNP.bHX()) != 0) {
            return false;
        }
        if (Float.compare(this.bHY(), c03381_aNP.bHY()) != 0) {
            return false;
        }
        if (this.bHZ() != c03381_aNP.bHZ()) {
            return false;
        }
        C03378_aNM c03378_aNM = this.bIa();
        C03378_aNM c03378_aNM2 = c03381_aNP.bIa();
        return !(c03378_aNM == null ? c03378_aNM2 != null : !((Object)c03378_aNM).equals(c03378_aNM2));
    }

    protected boolean G(Object object) {
        return object instanceof C03381_aNP;
    }

    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + (this.bHV() ? 79 : 97);
        n2 = n2 * 59 + (this.bqU() ? 79 : 97);
        n2 = n2 * 59 + Float.floatToIntBits(this.bHW());
        n2 = n2 * 59 + Float.floatToIntBits(this.bHX());
        n2 = n2 * 59 + Float.floatToIntBits(this.bHY());
        n2 = n2 * 59 + (this.bHZ() ? 79 : 97);
        C03378_aNM c03378_aNM = this.bIa();
        n2 = n2 * 59 + (c03378_aNM == null ? 43 : ((Object)c03378_aNM).hashCode());
        return n2;
    }

    public String toString() {
        return "CosmeticItemData(smooth=" + this.bHV() + ", animated=" + this.bqU() + ", arrowFireOffset=" + this.bHW() + ", arrowOffset=" + this.bHX() + ", arrowScale=" + this.bHY() + ", beam=" + this.bHZ() + ", beamColor=" + this.bIa() + ")";
    }
}

