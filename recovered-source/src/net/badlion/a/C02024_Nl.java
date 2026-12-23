/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02105_PM;
import net.badlion.a.C02474_WK;
import net.badlion.clientcommon.util.C06920_aF;

public class C02024_Nl {
    private float x;
    private float y;
    private float z;
    private float width;
    private float height;
    private boolean hJ = false;
    private boolean aAD;
    private C02105_PM aAE;
    private float aAF;
    private float aAG;
    private float aAH;
    private float aAI;
    private boolean aAJ;
    private final String key;
    private final C02474_WK aAK;
    private final float[] aAL = new float[36];
    private float azG;
    private float azH;
    private float azI;
    private float azJ;
    private float azK;

    public C02024_Nl(C02474_WK c02474_WK, String string, boolean bl) {
        this.aAK = c02474_WK;
        this.key = string;
        this.aAD = bl;
    }

    public float ch(int n) {
        float f2 = (float)this.aAE.getWidth() / this.aAH;
        return this.aAE.e(n, this.aAF * f2);
    }

    public float ci(int n) {
        float f2 = (float)this.aAE.getHeight() / this.aAI;
        return this.aAE.f(n, this.aAG * f2);
    }

    public float cj(int n) {
        float f2 = (float)this.aAE.getWidth() / this.aAH;
        return this.aAE.g(n, (this.aAH - this.width - this.aAF) * f2);
    }

    public float ck(int n) {
        float f2 = (float)this.aAE.getHeight() / this.aAI;
        return this.aAE.h(n, (this.aAI - this.height - this.aAG) * f2);
    }

    public String getKey() {
        return this.key;
    }

    public C02474_WK Qo() {
        return this.aAK;
    }

    public boolean a(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, boolean bl) {
        boolean bl2 = this.PD();
        if ((float)n != this.x) {
            this.x = n;
            bl2 = true;
        }
        if ((float)n2 != this.y) {
            this.y = n2;
            bl2 = true;
        }
        if ((float)n3 != this.z) {
            this.z = n3;
            bl2 = true;
        }
        if ((float)n4 != this.width) {
            this.width = n4;
            bl2 = true;
        }
        if ((float)n5 != this.height) {
            this.height = n5;
            bl2 = true;
        }
        if ((float)n6 != this.aAF) {
            this.aAF = n6;
            bl2 = true;
        }
        if ((float)n7 != this.aAG) {
            this.aAG = n7;
            bl2 = true;
        }
        if ((float)n8 != this.aAH) {
            this.aAH = n8;
            bl2 = true;
        }
        if ((float)n9 != this.aAI) {
            this.aAI = n9;
            bl2 = true;
        }
        if (bl != this.aAJ) {
            this.aAJ = bl;
            bl2 = true;
        }
        return bl2;
    }

    private boolean PD() {
        C06920_aF.N08489_a n08489_a = C06920_aF.cFX.bzz();
        if (n08489_a == null) {
            return false;
        }
        float f2 = n08489_a.bBz().m00();
        float f3 = n08489_a.bBz().m11();
        float f4 = n08489_a.bBz().m30();
        float f5 = n08489_a.bBz().m31();
        float f6 = n08489_a.bBz().m32();
        boolean bl = false;
        if (this.azG != f2) {
            this.azG = f2;
            bl = true;
        }
        if (this.azH != f3) {
            this.azH = f3;
            bl = true;
        }
        if (this.azI != f4) {
            this.azI = f4;
            bl = true;
        }
        if (this.azJ != f5) {
            this.azJ = f5;
            bl = true;
        }
        if (this.azK != f6) {
            this.azK = f6;
            bl = true;
        }
        return bl;
    }

    public void aB(int n, int n2) {
        this.a(0, this.x, this.y + this.height, this.z, this.ch(n), this.ck(n2), 1.0f, 1.0f, 1.0f, 1.0f);
        this.a(1, this.x + this.width, this.y + this.height, this.z, this.cj(n), this.ck(n2), 1.0f, 1.0f, 1.0f, 1.0f);
        this.a(2, this.x + this.width, this.y, this.z, this.cj(n), this.ci(n2), 1.0f, 1.0f, 1.0f, 1.0f);
        this.a(3, this.x, this.y, this.z, this.ch(n), this.ci(n2), 1.0f, 1.0f, 1.0f, 1.0f);
    }

    private void a(int n, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        n *= 9;
        this.aAL[n++] = this.azI + f2 * this.azG;
        this.aAL[n++] = this.azJ + f3 * this.azH;
        this.aAL[n++] = this.azK + f4;
        this.aAL[n++] = f5;
        this.aAL[n++] = f6;
        this.aAL[n++] = f7;
        this.aAL[n++] = f8;
        this.aAL[n++] = f9;
        this.aAL[n] = f10;
    }

    public void a(C02105_PM c02105_PM) {
        this.aAE = c02105_PM;
    }

    public boolean eG() {
        return this.hJ;
    }

    public void dm(boolean bl) {
        this.hJ = bl;
    }

    public float[] Qp() {
        return this.aAL;
    }

    public C02105_PM Qq() {
        return this.aAE;
    }
}

