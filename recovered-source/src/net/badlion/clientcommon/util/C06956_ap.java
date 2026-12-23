/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.util;

import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C07027_cb;
import org.lwjgl.opengl.GL11;

public class C06956_ap {
    public static int bBm() {
        return C05125_db.minecraft.UI() / (2 * C07027_cb.bCU());
    }

    public static void a(float f2, float f3, float f4, C06908_U c06908_U, float f5, boolean bl) {
        C06956_ap.e(f3, f2, f4, f2 + f5, c06908_U, bl);
    }

    public static void b(float f2, float f3, float f4, C06908_U c06908_U, float f5, boolean bl) {
        C06956_ap.e(f2, f3, f2 + f5, f4, c06908_U, bl);
    }

    public static void a(float f2, float f3, float f4, float f5, C06908_U c06908_U, float f6, boolean bl) {
        C06956_ap.a(f3, f2 + f6, f4 - f6 + 1.0f, c06908_U, f6, bl);
        C06956_ap.a(f5 - f6 + 1.0f, f2 + f6, f4 - f6 + 1.0f, c06908_U, f6, bl);
        C06956_ap.b(f2, f3, f5 + 1.0f, c06908_U, f6, bl);
        C06956_ap.b(f4 - f6 + 1.0f, f3, f5 + 1.0f, c06908_U, f6, bl);
    }

    public static void b(float f2, float f3, float f4, float f5, C06908_U c06908_U, float f6, boolean bl) {
        C06956_ap.a(f3 - f6 + 1.0f, f2 + 1.0f, f4, c06908_U, f6, bl);
        C06956_ap.a(f5, f2 + 1.0f, f4, c06908_U, f6, bl);
        C06956_ap.b(f2 - f6 + 1.0f, f3 - f6 + 1.0f, f5 + f6, c06908_U, f6, bl);
        C06956_ap.b(f4, f3 - f6 + 1.0f, f5 + f6, c06908_U, f6, bl);
    }

    public static void d(float f2, float f3, float f4, float f5, C02797_aCO c02797_aCO) {
        C06956_ap.bBo();
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
        C02797_aCO c02797_aCO2 = new C02797_aCO();
        c02797_aCO2.K(c02797_aCO);
        float[] fArray = new float[3];
        c02797_aCO2.Ay().toHSB(fArray);
        C05125_db.ja.A(f2, f5, 0.0).B(c02797_aCO2.bra(), c02797_aCO2.brb(), c02797_aCO2.brc(), c02797_aCO2.getAlpha()).endVertex();
        c02797_aCO2.Ay().fromHSB(fArray[0] + 0.1f, 1.0f, 1.0f);
        C05125_db.ja.A(f4, f5, 0.0).B(c02797_aCO2.bra(), c02797_aCO2.brb(), c02797_aCO2.brc(), c02797_aCO2.getAlpha()).endVertex();
        c02797_aCO2.Ay().fromHSB(fArray[0], 1.0f, 1.0f);
        C05125_db.ja.A(f4, f3, 0.0).B(c02797_aCO2.bra(), c02797_aCO2.brb(), c02797_aCO2.brc(), c02797_aCO2.getAlpha()).endVertex();
        c02797_aCO2.Ay().fromHSB(fArray[0] + 0.2f, 1.0f, 1.0f);
        C05125_db.ja.A(f2, f3, 0.0).B(c02797_aCO2.bra(), c02797_aCO2.brb(), c02797_aCO2.brc(), c02797_aCO2.getAlpha()).endVertex();
        C05125_db.ja.RI();
        C06956_ap.bBp();
    }

    public static void e(float f2, float f3, float f4, float f5, C06908_U c06908_U, boolean bl) {
        float f6;
        C05125_db.iW.aet();
        if (f2 < f4) {
            f6 = f2;
            f2 = f4;
            f4 = f6;
        }
        if (f3 < f5) {
            f6 = f3;
            f3 = f5;
            f5 = f6;
        }
        C05125_db.iW.aeo();
        if (!bl) {
            C05125_db.iW.aea();
            C05125_db.iW.o(770, 771, 1, 0);
        } else {
            C05125_db.iW.aea();
            C05125_db.iW.o(775, 769, 1, 0);
        }
        C05125_db.iW.color((float)c06908_U.getRed() / 255.0f, (float)c06908_U.getGreen() / 255.0f, (float)c06908_U.getBlue() / 255.0f, (float)c06908_U.getAlpha() / 255.0f);
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f2, f5, 0.0).endVertex();
        C05125_db.ja.A(f4, f5, 0.0).endVertex();
        C05125_db.ja.A(f4, f3, 0.0).endVertex();
        C05125_db.ja.A(f2, f3, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.iW.aen();
        C05125_db.iW.aeb();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aeu();
        C05125_db.iW.o(770, 771, 1, 0);
    }

    public static void a(float[] fArray, float f2, C06908_U c06908_U, boolean bl, boolean bl2) {
        C06956_ap.a(fArray, f2, c06908_U, bl, bl2, true);
    }

    public static void a(float[] fArray, float f2, C06908_U c06908_U, boolean bl, boolean bl2, boolean bl3) {
        C05125_db.iW.aet();
        C05125_db.iW.aeo();
        if (!bl2) {
            C05125_db.iW.aW(770, 771);
        }
        if (bl) {
            GL11.glEnable((int)2848);
        } else {
            GL11.glDisable((int)2848);
        }
        C05125_db.iW.ci(f2);
        C05125_db.iW.color((float)c06908_U.getRed() / 255.0f, (float)c06908_U.getGreen() / 255.0f, (float)c06908_U.getBlue() / 255.0f, (float)c06908_U.getAlpha() / 255.0f);
        C05125_db.ja.a(bl3 ? 3 : 1, C02496_Wg.N03373_a.POSITION);
        for (int i = 0; i < fArray.length; i += 2) {
            C05125_db.ja.A(fArray[i], fArray[i + 1], 0.0).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.iW.ci(1.0f);
        C05125_db.iW.aen();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aeu();
    }

    public static void a(float[] fArray, float f2, C02797_aCO c02797_aCO) {
        C06956_ap.bBo();
        GL11.glEnable((int)2848);
        C05125_db.iW.ci(f2);
        C02797_aCO c02797_aCO2 = new C02797_aCO();
        c02797_aCO2.K(c02797_aCO);
        float[] fArray2 = new float[3];
        c02797_aCO2.Ay().toHSB(fArray2);
        C05125_db.ja.a(1, C02496_Wg.N03373_a.POSITION_COLOR);
        for (int i = 0; i < fArray.length; i += 2) {
            C05125_db.ja.A(fArray[i], fArray[i + 1], 0.0).B(c02797_aCO2.bra(), c02797_aCO2.brb(), c02797_aCO2.brc(), c02797_aCO2.getAlpha()).endVertex();
            c02797_aCO2.Ay().fromHSB(fArray2[0] + (float)i / 50.0f, 1.0f, 1.0f);
        }
        C05125_db.ja.RI();
        C05125_db.iW.ci(1.0f);
        GL11.glDisable((int)2848);
        C06956_ap.bBp();
    }

    public static void b(float[] fArray, float f2, C02797_aCO c02797_aCO) {
        int n;
        C06956_ap.bBo();
        GL11.glEnable((int)2848);
        C05125_db.iW.ci(f2);
        C02797_aCO c02797_aCO2 = new C02797_aCO();
        c02797_aCO2.K(c02797_aCO);
        float[] fArray2 = new float[3];
        c02797_aCO2.Ay().toHSB(fArray2);
        C05125_db.ja.a(3, C02496_Wg.N03373_a.POSITION_COLOR);
        for (n = 0; n < fArray.length; n += 2) {
            C05125_db.ja.A(fArray[n], fArray[n + 1], 0.0).B(c02797_aCO2.bra(), c02797_aCO2.brb(), c02797_aCO2.brc(), c02797_aCO2.getAlpha()).endVertex();
            c02797_aCO2.Ay().fromHSB(fArray2[0] + (float)n / 50.0f, 1.0f, 1.0f);
        }
        C05125_db.ja.RI();
        if (f2 - 1.0f > 0.0f) {
            if (!C05125_db.getInstance().fr().is1_17AndUp()) {
                GL11.glPointSize((float)f2);
                GL11.glEnable((int)2832);
                GL11.glHint((int)3153, (int)4354);
            }
            C05125_db.ja.a(0, C02496_Wg.N03373_a.POSITION_COLOR);
            for (n = 0; n < fArray.length; n += 2) {
                C05125_db.ja.A(fArray[n], fArray[n + 1], 0.0).B(c02797_aCO2.bra(), c02797_aCO2.brb(), c02797_aCO2.brc(), c02797_aCO2.getAlpha()).endVertex();
                c02797_aCO2.Ay().fromHSB(fArray2[0] + (float)n / 50.0f, 1.0f, 1.0f);
            }
            C05125_db.ja.RI();
            if (!C05125_db.getInstance().fr().is1_17AndUp()) {
                GL11.glDisable((int)2832);
            }
        }
        C05125_db.iW.ci(1.0f);
        GL11.glDisable((int)2848);
        C06956_ap.bBp();
    }

    public static void b(float[] fArray, float f2, C06908_U c06908_U, boolean bl, boolean bl2) {
        C05125_db.iW.aet();
        C05125_db.iW.aeo();
        if (!bl2) {
            C05125_db.iW.aW(770, 771);
        }
        if (bl) {
            GL11.glEnable((int)2848);
        } else {
            GL11.glDisable((int)2848);
        }
        if (!C05125_db.getInstance().fr().is1_17AndUp()) {
            GL11.glPointSize((float)f2);
            GL11.glEnable((int)2832);
            GL11.glHint((int)3153, (int)4354);
        }
        C05125_db.iW.color((float)c06908_U.getRed() / 255.0f, (float)c06908_U.getGreen() / 255.0f, (float)c06908_U.getBlue() / 255.0f, (float)c06908_U.getAlpha() / 255.0f);
        for (int i = 0; i < fArray.length; i += 2) {
            C05125_db.ja.a(0, C02496_Wg.N03373_a.POSITION);
            C05125_db.ja.A(fArray[i], fArray[i + 1], 0.0).endVertex();
            C05125_db.ja.RI();
        }
        C05125_db.iW.aen();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aeu();
        if (!C05125_db.getInstance().fr().is1_17AndUp()) {
            GL11.glDisable((int)2832);
        }
    }

    public static double[] bBn() {
        double[] dArray = new double[]{C07027_cb.bCW(), C07027_cb.bCY()};
        return dArray;
    }

    public static void f(float f2, float f3, float f4, float f5, C06908_U c06908_U, boolean bl) {
        C05125_db.iW.aeo();
        if (!bl) {
            C05125_db.iW.aea();
            C05125_db.iW.o(770, 771, 1, 0);
        } else {
            C05125_db.iW.aea();
            C05125_db.iW.o(774, 775, 1, 0);
        }
        C05125_db.iW.color((float)c06908_U.getRed() / 255.0f, (float)c06908_U.getGreen() / 255.0f, (float)c06908_U.getBlue() / 255.0f, (float)c06908_U.getAlpha() / 255.0f);
        C05125_db.ja.a(2, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f2, f3, 0.0).endVertex();
        C05125_db.ja.A(f4, f5, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.iW.aen();
        C05125_db.iW.aeb();
        C05125_db.iW.o(770, 771, 1, 0);
    }

    public static void a(float f2, float f3, float f4, float f5, C06908_U c06908_U, boolean bl, float f6) {
        C05125_db.iW.aeo();
        if (!bl) {
            C05125_db.iW.aea();
            C05125_db.iW.o(770, 771, 1, 0);
        } else {
            C05125_db.iW.aea();
            C05125_db.iW.o(774, 775, 1, 0);
        }
        C05125_db.iW.color((float)c06908_U.getRed() / 255.0f, (float)c06908_U.getGreen() / 255.0f, (float)c06908_U.getBlue() / 255.0f, (float)c06908_U.getAlpha() / 255.0f);
        C05125_db.ja.a(C05125_db.getInstance().fr().is1_17AndUp() ? 7 : 6, C02496_Wg.N03373_a.POSITION);
        float f7 = f6 / 2.0f;
        C05125_db.ja.A(f2, f3 + f7, 0.0).endVertex();
        C05125_db.ja.A(f4, f5 + f7, 0.0).endVertex();
        C05125_db.ja.A(f4, f5 - f7, 0.0).endVertex();
        C05125_db.ja.A(f2, f3 - f7, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.iW.aen();
        C05125_db.iW.aeb();
        C05125_db.iW.o(770, 771, 1, 0);
    }

    public static void e(float f2, float f3, float f4, float f5, C02797_aCO c02797_aCO) {
        C06956_ap.bBo();
        GL11.glEnable((int)2881);
        C02797_aCO c02797_aCO2 = new C02797_aCO();
        c02797_aCO2.K(c02797_aCO);
        float[] fArray = new float[3];
        c02797_aCO2.Ay().toHSB(fArray);
        C05125_db.ja.a(8, C02496_Wg.N03373_a.POSITION_COLOR);
        for (int i = 0; i < 361; ++i) {
            c02797_aCO2.Ay().fromHSB(fArray[0] + (float)i / 360.0f, 1.0f, 1.0f);
            C05125_db.ja.A(f2 + (float)C02524_XH.dV(i) * f4, f3 + (float)C02524_XH.dU(i) * f4, 0.0).B(c02797_aCO2.bra(), c02797_aCO2.brb(), c02797_aCO2.brc(), c02797_aCO2.getAlpha()).endVertex();
            C05125_db.ja.A(f2 + (float)C02524_XH.dV(i) * (f4 - f5), f3 + (float)C02524_XH.dU(i) * (f4 - f5), 0.0).B(c02797_aCO2.bra(), c02797_aCO2.brb(), c02797_aCO2.brc(), c02797_aCO2.getAlpha()).endVertex();
        }
        C05125_db.ja.RI();
        GL11.glDisable((int)2881);
        C06956_ap.bBp();
    }

    public static void b(float f2, float f3, float f4, float f5, C06908_U c06908_U, boolean bl, boolean bl2) {
        C05125_db.iW.aeo();
        if (!bl2) {
            C05125_db.iW.aea();
            C05125_db.iW.aW(770, 771);
        } else {
            C05125_db.iW.o(774, 775, 1, 0);
        }
        if (!bl2 && bl) {
            GL11.glEnable((int)2848);
        } else {
            GL11.glDisable((int)2848);
        }
        GL11.glEnable((int)2848);
        C05125_db.iW.ci(f5);
        C05125_db.iW.color((float)c06908_U.getRed() / 255.0f, (float)c06908_U.getGreen() / 255.0f, (float)c06908_U.getBlue() / 255.0f, (float)c06908_U.getAlpha() / 255.0f);
        C05125_db.ja.a(2, C02496_Wg.N03373_a.POSITION);
        for (int i = 0; i < 360; ++i) {
            C05125_db.ja.A(f2 + (float)C02524_XH.dV(i) * f4, f3 + (float)C02524_XH.dU(i) * f4, 0.0).endVertex();
        }
        C05125_db.ja.RI();
        if (!bl2) {
            C05125_db.iW.aeb();
        }
        C05125_db.iW.aen();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.ci(2.0f);
        C05125_db.iW.o(770, 771, 1, 0);
    }

    public static boolean l(int n, int n2, int n3, int n4, int n5, int n6) {
        return n >= n3 && n < n3 + n5 && n2 >= n4 && n2 <= n4 + n6;
    }

    public static boolean b(int n, int n2, double d2, double d3, double d4, double d5) {
        return (double)n > d2 && (double)n < d2 + d4 && (double)n2 > d3 && (double)n2 < d3 + d5;
    }

    public static void bBo() {
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        C05125_db.iW.dg(7425);
        C05125_db.iW.aW(770, 771);
    }

    public static void bBp() {
        C05125_db.iW.aen();
        C05125_db.iW.aeb();
        C05125_db.iW.dg(7424);
    }
}

