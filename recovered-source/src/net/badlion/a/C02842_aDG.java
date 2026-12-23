/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02524_XH;
import net.badlion.a.C03370_aNE;

public class C02842_aDG {
    private final C03370_aNE cvH;
    private final C03370_aNE cvI;
    private final int cvJ;
    private final int cvK;
    private int acd;
    private int ace;
    private int cvL;
    private int cvM;

    public C02842_aDG(float f2, int n, int n2) {
        this.cvJ = n;
        this.cvK = n2;
        this.cvH = new C03370_aNE(0.0f, f2);
        this.cvI = new C03370_aNE(0.0f, f2);
    }

    public C02842_aDG(float f2) {
        this(f2, 0, 25);
    }

    public void buW() {
        this.cvH.update();
        this.cvI.update();
    }

    public void bQ(int n, int n2) {
        this.cvL = n;
        this.cvM = n2;
    }

    public void i(int n, int n2, boolean bl) {
        int n3;
        if (!bl) {
            this.acd = n;
            this.ace = n2;
            return;
        }
        float f2 = 0.5f;
        if (Math.abs(n - this.cvL) >= this.cvJ) {
            n3 = this.acd - n;
            this.cvH.g(Float.valueOf(this.cvH.bHq().floatValue() + (float)n3 * f2));
            this.acd = n;
        } else {
            this.cvH.g(Float.valueOf((float)Math.round(this.cvH.bHp().floatValue() / 360.0f) * 360.0f));
        }
        if (Math.abs(n2 - this.cvM) >= this.cvK) {
            n3 = -(this.ace - n2);
            this.cvI.g(Float.valueOf(C02524_XH.v(this.cvI.bHq().floatValue() + (float)n3 * f2, -45.0f, 45.0f)));
            this.ace = n2;
        } else {
            this.cvI.g(Float.valueOf(0.0f));
        }
    }

    public float WK() {
        return C02842_aDG.dS(this.cvH.bHp().floatValue());
    }

    public float WL() {
        return C02842_aDG.dS(this.cvI.bHp().floatValue());
    }

    public float buX() {
        return this.cvH.bHp().floatValue();
    }

    public void dQ(float f2) {
        this.cvH.g(Float.valueOf(f2));
    }

    public void dR(float f2) {
        this.cvI.g(Float.valueOf(f2));
    }

    private static float dS(float f2) {
        if ((f2 %= 360.0f) < 0.0f) {
            f2 = 360.0f + f2;
        }
        return f2;
    }

    public C03370_aNE buY() {
        return this.cvI;
    }

    public C03370_aNE buZ() {
        return this.cvH;
    }
}

