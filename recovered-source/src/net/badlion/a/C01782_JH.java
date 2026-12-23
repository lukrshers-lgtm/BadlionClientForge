/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02474_WK;
import net.badlion.a.C02797_aCO;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C07028_cc;

public class C01782_JH {
    private final float[] amn = new float[54];
    public float x1;
    public float y1;
    public float x2;
    public float y2;
    public float amz;
    public float amA;
    public float amB;
    public float amC;
    public float z;
    public float width;
    public float height;
    public float amo;
    public float amp;
    public float amq;
    public float amr;
    public C02797_aCO ams;
    public C02797_aCO amu;
    public C02797_aCO amv;
    public C02797_aCO amw;
    public float amD;
    public boolean amE;
    public String textureKey;
    public C02474_WK amF;
    public float amG;
    public float amH;
    public float amI;
    public float amJ;
    public C07028_cc.N08618_a amy;

    public C01782_JH(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, C02797_aCO c02797_aCO, float f11) {
        this(f2, f3, f4, f5, f6, f7, f8, f9, f10, c02797_aCO, c02797_aCO, c02797_aCO, c02797_aCO, f11, false, null, null, -1.0f, -1.0f, -1.0f, -1.0f);
    }

    public C01782_JH(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3, C02797_aCO c02797_aCO4, float f11, boolean bl, C02474_WK c02474_WK, String string, float f12, float f13, float f14, float f15) {
        this(f2, f3, f2, f3 + f6, f2 + f5, f3 + f6, f2 + f5, f3, f4, f5, f6, f7, f8, f9, f10, c02797_aCO, c02797_aCO2, c02797_aCO3, c02797_aCO4, f11, bl, c02474_WK, string, f12, f13, f14, f15);
    }

    public C01782_JH(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3, C02797_aCO c02797_aCO4, float f17, boolean bl, C02474_WK c02474_WK, String string, float f18, float f19, float f20, float f21) {
        this.x1 = Math.round(f2);
        this.y1 = Math.round(f3);
        this.x2 = Math.round(f4);
        this.y2 = Math.round(f5);
        this.amz = Math.round(f6);
        this.amA = Math.round(f7);
        this.amB = Math.round(f8);
        this.amC = Math.round(f9);
        this.z = f10;
        this.width = f11;
        this.height = f12;
        this.amo = f13;
        this.amp = f14;
        this.amq = f15;
        this.amr = f16;
        this.ams = c02797_aCO;
        this.amu = c02797_aCO;
        this.amv = c02797_aCO;
        this.amw = c02797_aCO;
        this.amD = f17;
        this.amE = bl;
        this.amF = c02474_WK;
        this.textureKey = string;
        this.amG = f18;
        this.amH = f19;
        this.amI = f20;
        this.amJ = f21;
        this.amy = C07028_cc.bDa();
        int[] nArray = C01782_JH.a(c02797_aCO, c02797_aCO2, c02797_aCO3, c02797_aCO4, 0.0f, 0.0f, f11, f12);
        int n = nArray[0];
        int n2 = 0;
        this.amn[n2++] = this.x1;
        this.amn[n2++] = this.y1;
        this.amn[n2++] = this.z;
        this.amn[n2++] = 0.0f;
        this.amn[n2++] = 0.0f;
        this.amn[n2++] = (float)(n >> 16 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 8 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 24 & 0xFF) / 255.0f;
        n = nArray[1];
        this.amn[n2++] = this.x2;
        this.amn[n2++] = this.y2;
        this.amn[n2++] = this.z;
        this.amn[n2++] = 0.0f;
        this.amn[n2++] = 1.0f;
        this.amn[n2++] = (float)(n >> 16 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 8 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 24 & 0xFF) / 255.0f;
        n = nArray[2];
        this.amn[n2++] = this.amz;
        this.amn[n2++] = this.amA;
        this.amn[n2++] = this.z;
        this.amn[n2++] = 1.0f;
        this.amn[n2++] = 1.0f;
        this.amn[n2++] = (float)(n >> 16 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 8 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 24 & 0xFF) / 255.0f;
        n = nArray[2];
        this.amn[n2++] = this.amz;
        this.amn[n2++] = this.amA;
        this.amn[n2++] = this.z;
        this.amn[n2++] = 1.0f;
        this.amn[n2++] = 1.0f;
        this.amn[n2++] = (float)(n >> 16 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 8 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 24 & 0xFF) / 255.0f;
        n = nArray[3];
        this.amn[n2++] = this.amB;
        this.amn[n2++] = this.amC;
        this.amn[n2++] = this.z;
        this.amn[n2++] = 1.0f;
        this.amn[n2++] = 0.0f;
        this.amn[n2++] = (float)(n >> 16 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 8 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 24 & 0xFF) / 255.0f;
        n = nArray[0];
        this.amn[n2++] = this.x1;
        this.amn[n2++] = this.y1;
        this.amn[n2++] = this.z;
        this.amn[n2++] = 0.0f;
        this.amn[n2++] = 0.0f;
        this.amn[n2++] = (float)(n >> 16 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n >> 8 & 0xFF) / 255.0f;
        this.amn[n2++] = (float)(n & 0xFF) / 255.0f;
        this.amn[n2] = (float)(n >> 24 & 0xFF) / 255.0f;
    }

    public static int[] a(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3, C02797_aCO c02797_aCO4, float f2, float f3, float f4, float f5) {
        if (c02797_aCO.bqV() == C02797_aCO.N03726_a.CHROMA) {
            int n = C06910_W.a(c02797_aCO.bre(), (double)f2, (double)f3);
            int n2 = C06910_W.a(c02797_aCO.bre(), (double)f2, (double)(f3 + f5));
            int n3 = C06910_W.a(c02797_aCO.bre(), (double)(f2 + f4), (double)(f3 + f5));
            int n4 = C06910_W.a(c02797_aCO.bre(), (double)(f2 + f4), (double)f3);
            n = C06910_W.o(n, c02797_aCO.getAlpha());
            n2 = C06910_W.o(n2, c02797_aCO2.getAlpha());
            n3 = C06910_W.o(n3, c02797_aCO3.getAlpha());
            n4 = C06910_W.o(n4, c02797_aCO4.getAlpha());
            return new int[]{n, n2, n3, n4};
        }
        if (c02797_aCO.bqV() == C02797_aCO.N03726_a.GRADIENT) {
            int n = c02797_aCO.a(C02797_aCO.N03727_b.TOP_LEFT, f2, f3, f4, f5);
            int n5 = c02797_aCO.a(C02797_aCO.N03727_b.BOTTOM_LEFT, f2, f3, f4, f5);
            int n6 = c02797_aCO.a(C02797_aCO.N03727_b.BOTTOM_RIGHT, f2, f3, f4, f5);
            int n7 = c02797_aCO.a(C02797_aCO.N03727_b.TOP_RIGHT, f2, f3, f4, f5);
            return new int[]{n, n5, n6, n7};
        }
        return new int[]{c02797_aCO.brd(), c02797_aCO2.brd(), c02797_aCO3.brd(), c02797_aCO4.brd()};
    }

    public float[] getData() {
        return this.amn;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof C01782_JH) {
            C01782_JH c01782_JH = (C01782_JH)object;
            return this.x1 == c01782_JH.x1 && this.y1 == c01782_JH.y1 && this.x2 == c01782_JH.x2 && this.y2 == c01782_JH.y2 && this.amz == c01782_JH.amz && this.amA == c01782_JH.amA && this.amB == c01782_JH.amB && this.amC == c01782_JH.amC && this.z == c01782_JH.z && this.width == c01782_JH.width && this.height == c01782_JH.height && this.amo == c01782_JH.amo && this.amp == c01782_JH.amp && this.amq == c01782_JH.amq && this.amr == c01782_JH.amr && this.ams.equals(c01782_JH.ams) && this.amu.equals(c01782_JH.amu) && this.amv.equals(c01782_JH.amv) && this.amw.equals(c01782_JH.amw);
        }
        return false;
    }
}

