/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;

public class C07066_r {
    public static C06920_aF.N08489_a a(C02367_UJ c02367_UJ, boolean bl, boolean bl2, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        float f11;
        C06920_aF.N08489_a n08489_a = C07066_r.a(c02367_UJ, f2, f3, f4);
        if (bl) {
            n08489_a.M(0.0f, 0.2f, 0.0f);
        }
        if (bl2) {
            f11 = 2.0f;
            float f12 = 1.4f;
            n08489_a.L(f12 / f11, f12 / f11, f12 / f11);
            n08489_a.M(0.0f, 1.0f, 0.0f);
        }
        C07066_r.a(n08489_a, f5, f6, f7, f8, f9, f10);
        n08489_a.M(0.0f, -0.25f, 0.0f);
        n08489_a.F(180.0f, 0.0f, 1.0f, 0.0f);
        f11 = 0.625f;
        n08489_a.L(f11, -f11, -f11);
        n08489_a.M(-0.5f, -0.5f, -0.5f);
        return n08489_a;
    }

    private static float I(float f2, float f3, float f4) {
        float f5;
        for (f5 = f3 - f2; f5 < -180.0f; f5 += 360.0f) {
        }
        while (f5 >= 180.0f) {
            f5 -= 360.0f;
        }
        return f2 + f4 * f5;
    }

    public static C06920_aF.N08489_a a(C02367_UJ c02367_UJ, boolean bl, boolean bl2, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, boolean bl3) {
        float f11;
        C06920_aF.N08489_a n08489_a = C07066_r.a(c02367_UJ, f2, f3, f4);
        if (bl2) {
            f11 = 0.5f;
            n08489_a.M(0.0f, 0.625f, 0.0f);
            n08489_a.F(-20.0f, -1.0f, 0.0f, 0.0f);
            n08489_a.L(f11, f11, f11);
        }
        C07066_r.a(n08489_a, f5, f6, f7, f8, f9, f10);
        n08489_a.M(-0.0625f, 0.4375f, 0.0625f);
        if (bl3) {
            n08489_a.M(0.0f, 0.1875f, -0.3125f);
            n08489_a.F(20.0f, 1.0f, 0.0f, 0.0f);
            n08489_a.F(45.0f, 0.0f, 1.0f, 0.0f);
            f11 = 0.375f;
            n08489_a.L(-f11, -f11, f11);
        }
        if (bl) {
            n08489_a.M(0.0f, 0.203125f, 0.0f);
        }
        return n08489_a;
    }

    private static C06920_aF.N08489_a a(C02367_UJ c02367_UJ, float f2, float f3, float f4) {
        C06920_aF.N08489_a n08489_a = new C06920_aF.N08489_a();
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        double d2 = c02367_UJ.Xy() + (c02367_UJ.lO() - c02367_UJ.Xy()) * (double)f4 - c02460_Vx.act();
        double d3 = c02367_UJ.Xz() + (c02367_UJ.lP() - c02367_UJ.Xz()) * (double)f4 - c02460_Vx.acu();
        double d4 = c02367_UJ.XA() + (c02367_UJ.lQ() - c02367_UJ.XA()) * (double)f4 - c02460_Vx.acv();
        n08489_a.M((float)d2, (float)d3, (float)d4);
        float f5 = C07066_r.I(f2, f3, f4);
        n08489_a.F(180.0f - f5, 0.0f, 1.0f, 0.0f);
        n08489_a.L(-1.0f, -1.0f, 1.0f);
        if (c02367_UJ.WD()) {
            float f6 = 0.9375f;
            n08489_a.L(f6, f6, f6);
        }
        n08489_a.M(0.0f, -1.5078125f, 0.0f);
        return n08489_a;
    }

    private static void a(C06920_aF.N08489_a n08489_a, float f2, float f3, float f4, float f5, float f6, float f7) {
        if (f5 == 0.0f && f6 == 0.0f && f7 == 0.0f) {
            if (f2 != 0.0f || f3 != 0.0f || f4 != 0.0f) {
                n08489_a.M(f2 * 0.0625f, f3 * 0.0625f, f4 * 0.0625f);
            }
        } else {
            n08489_a.M(f2 * 0.0625f, f3 * 0.0625f, f4 * 0.0625f);
            if (f7 != 0.0f) {
                n08489_a.F(f7 * 57.295776f, 0.0f, 0.0f, 1.0f);
            }
            if (f6 != 0.0f) {
                n08489_a.F(f6 * 57.295776f, 0.0f, 1.0f, 0.0f);
            }
            if (f5 != 0.0f) {
                n08489_a.F(f5 * 57.295776f, 1.0f, 0.0f, 0.0f);
            }
        }
    }

    public static void a(C06920_aF.N08489_a n08489_a, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        n08489_a.M(f2, f3, f4);
        n08489_a.F(f6, 0.0f, 1.0f, 0.0f);
        n08489_a.F(f5, 1.0f, 0.0f, 0.0f);
        n08489_a.F(f7, 0.0f, 0.0f, 1.0f);
        n08489_a.L(f8, f9, f10);
    }
}

