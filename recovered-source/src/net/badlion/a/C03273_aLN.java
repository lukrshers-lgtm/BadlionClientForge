/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02599_Yd;
import net.badlion.a.C03264_aLE;
import net.badlion.a.C05125_db;

public class C03273_aLN {
    private final C03264_aLE cPf;
    private final float[][] cPg = new float[16][3];
    private final float[][] cPh = new float[16][3];

    public C03273_aLN(C03264_aLE c03264_aLE) {
        this.cPf = c03264_aLE;
    }

    public boolean a(C02599_Yd c02599_Yd, float f2, int[] nArray, boolean bl, float f3) {
        if (this.cPf == null) {
            return false;
        }
        int n = this.cPf.width();
        int n2 = this.cPf.height();
        if (bl && n2 < 64 || n < 16) {
            return false;
        }
        int n3 = 0;
        if (bl) {
            n3 = n * 16 * 2;
        }
        float f4 = 1.1666666f * (c02599_Yd.cB(1.0f) - 0.2f);
        if (c02599_Yd.anm() > 0) {
            f4 = 1.0f;
        }
        f4 = C03273_aLN.clamp(f4);
        float f5 = f4 * (float)(n - 1);
        float f6 = C03273_aLN.clamp(f2 + 0.5f) * ((float)n - 1.0f);
        float f7 = C03273_aLN.clamp(C05125_db.minecraft.getGameSettings().aho());
        boolean bl2 = f7 > 1.0E-4f;
        float[][] fArray = this.cPf.bFI();
        this.a(fArray, f5, n3, n, this.cPg);
        this.a(fArray, f6, n3 + 16 * n, n, this.cPh);
        float[] fArray2 = new float[3];
        for (int i = 0; i < 16; ++i) {
            for (int j = 0; j < 16; ++j) {
                int n4;
                for (n4 = 0; n4 < 3; ++n4) {
                    float f8 = C03273_aLN.clamp(this.cPg[i][n4] + this.cPh[j][n4] - f3);
                    if (bl2) {
                        float f9 = 1.0f - f8;
                        f9 = 1.0f - f9 * f9 * f9 * f9;
                        f8 = f7 * f9 + (1.0f - f7) * f8;
                    }
                    fArray2[n4] = f8;
                }
                n4 = (int)(fArray2[0] * 255.0f);
                int n5 = (int)(fArray2[1] * 255.0f);
                int n6 = (int)(fArray2[2] * 255.0f);
                nArray[i * 16 + j] = 0xFF000000 | n6 << 16 | n5 << 8 | n4;
            }
        }
        return true;
    }

    private void a(float[][] fArray, float f2, int n, int n2, float[][] fArray2) {
        int n3;
        int n4 = (int)Math.floor(f2);
        if (n4 == (n3 = (int)Math.ceil(f2))) {
            for (int i = 0; i < 16; ++i) {
                float[] fArray3 = fArray[n + i * n2 + n4];
                float[] fArray4 = fArray2[i];
                System.arraycopy(fArray3, 0, fArray4, 0, 3);
            }
        } else {
            float f3 = 1.0f - (f2 - (float)n4);
            float f4 = 1.0f - ((float)n3 - f2);
            for (int i = 0; i < 16; ++i) {
                float[] fArray5 = fArray[n + i * n2 + n4];
                float[] fArray6 = fArray[n + i * n2 + n3];
                float[] fArray7 = fArray2[i];
                for (int j = 0; j < 3; ++j) {
                    fArray7[j] = fArray5[j] * f3 + fArray6[j] * f4;
                }
            }
        }
    }

    public static float clamp(float f2) {
        return Math.min(1.0f, Math.max(f2, 0.0f));
    }
}

