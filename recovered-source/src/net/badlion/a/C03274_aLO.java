/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02404_Uu;
import net.badlion.a.C02537_XU;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C03273_aLN;
import org.jetbrains.annotations.Nullable;

public class C03274_aLO {
    private final C03273_aLN cPi;
    private final C03273_aLN cPj;
    private final C03273_aLN cPk;
    private int[] cPl = new int[0];
    private int[] cPm = new int[0];
    private int[] cPn = new int[0];

    protected C03274_aLO(C03273_aLN c03273_aLN, @Nullable C03273_aLN c03273_aLN2, @Nullable C03273_aLN c03273_aLN3) {
        if (c03273_aLN2 != null || c03273_aLN3 != null) {
            if (c03273_aLN2 == null) {
                c03273_aLN2 = c03273_aLN;
            }
            if (c03273_aLN3 == null) {
                c03273_aLN3 = c03273_aLN2;
            }
        }
        this.cPi = c03273_aLN;
        this.cPj = c03273_aLN2;
        this.cPk = c03273_aLN3;
    }

    public boolean a(C02599_Yd c02599_Yd, float f2, C02404_Uu c02404_Uu, boolean bl, float f3, float f4) {
        int n = c02404_Uu.getWidth() * c02404_Uu.getHeight();
        if (this.cPn.length != n) {
            this.cPn = new int[n];
        }
        c02404_Uu.Wl().get(this.cPn);
        boolean bl2 = this.a(c02599_Yd, f2, this.cPn, bl, f3, f4);
        if (bl2) {
            c02404_Uu.Wl().put(this.cPn);
        }
        return bl2;
    }

    public boolean a(C02599_Yd c02599_Yd, float f2, int[] nArray, boolean bl, float f3, float f4) {
        if (this.cPj == null && this.cPk == null) {
            return this.cPi.a(c02599_Yd, f2, nArray, bl, f3);
        }
        if (c02599_Yd.anj() != C02537_XU.END && c02599_Yd.anj() != C02537_XU.NETHER) {
            boolean bl2;
            float f5 = c02599_Yd.cC(f4);
            float f6 = c02599_Yd.cD(f4);
            float f7 = 1.0E-4f;
            boolean bl3 = f5 > f7;
            boolean bl4 = bl2 = f6 > f7;
            if (!bl3 && !bl2) {
                return this.cPi.a(c02599_Yd, f2, nArray, bl, f3);
            }
            if (f5 > 0.0f) {
                f6 /= f5;
            }
            float f8 = 1.0f - f5;
            float f9 = f5 - f6;
            if (this.cPl.length != nArray.length) {
                this.cPl = new int[nArray.length];
                this.cPm = new int[nArray.length];
            }
            int n = 0;
            int[][] nArrayArray = new int[][]{nArray, this.cPl, this.cPm};
            float[] fArray = new float[3];
            if (f8 > f7 && this.cPi.a(c02599_Yd, f2, nArrayArray[n], bl, f3)) {
                fArray[n] = f8;
                ++n;
            }
            if (f9 > f7 && this.cPj != null && this.cPj.a(c02599_Yd, f2, nArrayArray[n], bl, f3)) {
                fArray[n] = f9;
                ++n;
            }
            if (f6 > f7 && this.cPk != null && this.cPk.a(c02599_Yd, f2, nArrayArray[n], bl, f3)) {
                fArray[n] = f6;
                ++n;
            }
            if (n == 2) {
                return this.a(nArrayArray[0], fArray[0], nArrayArray[1], fArray[1]);
            }
            if (n == 3) {
                return this.a(nArrayArray[0], fArray[0], nArrayArray[1], fArray[1], nArrayArray[2], fArray[2]);
            }
            return true;
        }
        return this.cPi.a(c02599_Yd, f2, nArray, bl, f3);
    }

    private boolean a(int[] nArray, float f2, int[] nArray2, float f3) {
        if (nArray2.length != nArray.length) {
            return false;
        }
        for (int i = 0; i < nArray.length; ++i) {
            int n = nArray[i];
            int n2 = n >> 16 & 0xFF;
            int n3 = n >> 8 & 0xFF;
            int n4 = n & 0xFF;
            int n5 = nArray2[i];
            int n6 = n5 >> 16 & 0xFF;
            int n7 = n5 >> 8 & 0xFF;
            int n8 = n5 & 0xFF;
            int n9 = (int)((float)n2 * f2 + (float)n6 * f3);
            int n10 = (int)((float)n3 * f2 + (float)n7 * f3);
            int n11 = (int)((float)n4 * f2 + (float)n8 * f3);
            nArray[i] = 0xFF00000 | n9 << 16 | n10 << 8 | n11;
        }
        return true;
    }

    private boolean a(int[] nArray, float f2, int[] nArray2, float f3, int[] nArray3, float f4) {
        if (nArray2.length == nArray.length && nArray3.length == nArray.length) {
            for (int i = 0; i < nArray.length; ++i) {
                int n = nArray[i];
                int n2 = n >> 16 & 0xFF;
                int n3 = n >> 8 & 0xFF;
                int n4 = n & 0xFF;
                int n5 = nArray2[i];
                int n6 = n5 >> 16 & 0xFF;
                int n7 = n5 >> 8 & 0xFF;
                int n8 = n5 & 0xFF;
                int n9 = nArray3[i];
                int n10 = n9 >> 16 & 0xFF;
                int n11 = n9 >> 8 & 0xFF;
                int n12 = n9 & 0xFF;
                int n13 = (int)((float)n2 * f2 + (float)n6 * f3 + (float)n10 * f4);
                int n14 = (int)((float)n3 * f2 + (float)n7 * f3 + (float)n11 * f4);
                int n15 = (int)((float)n4 * f2 + (float)n8 * f3 + (float)n12 * f4);
                nArray[i] = 0xFF00000 | n13 << 16 | n14 << 8 | n15;
            }
            return true;
        }
        return false;
    }
}

