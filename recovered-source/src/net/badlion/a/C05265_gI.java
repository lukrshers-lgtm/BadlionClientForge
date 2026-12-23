/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01779_JE;
import net.badlion.a.C01781_JG;
import net.badlion.a.C01782_JH;
import net.badlion.a.C01785_JK;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01811_Jk;
import net.badlion.a.C01854_Ka;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;

public class C05265_gI {
    public static boolean tb = false;
    public static float tc;
    public static C01854_Ka td;
    public static final C01779_JE te;
    public static boolean tf;

    public static void d(float f2, float f3, float f4, float f5) {
        float f6 = f2;
        float f7 = f3;
        float f8 = Math.round(f6 + f4);
        float f9 = Math.round(f7 + f5);
        f6 = Math.round(f6);
        f7 = Math.round(f7);
        C05125_db.iW.aea();
        C05125_db.iW.aeo();
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f6, f9, 0.0).endVertex();
        C05125_db.ja.A(f8, f9, 0.0).endVertex();
        C05125_db.ja.A(f8, f7, 0.0).endVertex();
        C05125_db.ja.A(f6, f7, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.iW.aeb();
        C05125_db.iW.aen();
    }

    public static void a(float f2, float f3, float f4, float f5, C02797_aCO c02797_aCO) {
        C01785_JK c01785_JK = te.JN();
        if (c01785_JK.JV()) {
            c01785_JK.a(new C01782_JH(f2, f3, tc, f4, f5, 0.0f, 0.0f, 0.0f, 0.0f, c02797_aCO, 0.0f));
            return;
        }
        if (c02797_aCO.bqV() == C02797_aCO.N03726_a.CHROMA || c02797_aCO.bqV() == C02797_aCO.N03726_a.GRADIENT) {
            float f6 = f2;
            float f7 = f3;
            float f8 = f6 + f4;
            float f9 = f7 + f5;
            int[] nArray = C01782_JH.a(c02797_aCO, c02797_aCO, c02797_aCO, c02797_aCO, f2, f3, f4, f5);
            int n = nArray[0];
            int n2 = nArray[1];
            int n3 = nArray[2];
            int n4 = nArray[3];
            C05125_db.iW.aea();
            C05125_db.iW.aeo();
            C05125_db.iW.aW(770, 771);
            C05125_db.iW.dg(7425);
            C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
            C05125_db.ja.A(f6, f9, 0.0).dj(n2).endVertex();
            C05125_db.ja.A(f8, f9, 0.0).dj(n3).endVertex();
            C05125_db.ja.A(f8, f7, 0.0).dj(n4).endVertex();
            C05125_db.ja.A(f6, f7, 0.0).dj(n).endVertex();
            C05125_db.ja.RI();
            C05125_db.iW.dg(7424);
            C05125_db.iW.aeb();
            C05125_db.iW.aen();
        } else {
            C05265_gI.a(f2, f3, f4, f5, c02797_aCO, c02797_aCO, c02797_aCO, c02797_aCO);
        }
    }

    public static void a(float f2, float f3, float f4, float f5, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3, C02797_aCO c02797_aCO4) {
        float f6 = f2;
        float f7 = f3;
        float f8 = f6 + f4;
        float f9 = f7 + f5;
        int n = c02797_aCO.brd();
        float f10 = (float)(n >> 24 & 0xFF) / 255.0f;
        float f11 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f12 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f13 = (float)(n & 0xFF) / 255.0f;
        int n2 = c02797_aCO2.brd();
        float f14 = (float)(n2 >> 24 & 0xFF) / 255.0f;
        float f15 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        float f16 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        float f17 = (float)(n2 & 0xFF) / 255.0f;
        int n3 = c02797_aCO3.brd();
        float f18 = (float)(n3 >> 24 & 0xFF) / 255.0f;
        float f19 = (float)(n3 >> 16 & 0xFF) / 255.0f;
        float f20 = (float)(n3 >> 8 & 0xFF) / 255.0f;
        float f21 = (float)(n3 & 0xFF) / 255.0f;
        int n4 = c02797_aCO4.brd();
        float f22 = (float)(n4 >> 24 & 0xFF) / 255.0f;
        float f23 = (float)(n4 >> 16 & 0xFF) / 255.0f;
        float f24 = (float)(n4 >> 8 & 0xFF) / 255.0f;
        float f25 = (float)(n4 & 0xFF) / 255.0f;
        C05125_db.iW.aea();
        C05125_db.iW.aeo();
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.dg(7425);
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
        C05125_db.ja.A(f6, f9, 0.0).B(f11, f12, f13, f10).endVertex();
        C05125_db.ja.A(f8, f9, 0.0).B(f23, f24, f25, f22).endVertex();
        C05125_db.ja.A(f8, f7, 0.0).B(f19, f20, f21, f18).endVertex();
        C05125_db.ja.A(f6, f7, 0.0).B(f15, f16, f17, f14).endVertex();
        C05125_db.ja.RI();
        C05125_db.iW.dg(7424);
        C05125_db.iW.aen();
        C05125_db.iW.aeb();
    }

    public static void b(float f2, float f3, float f4, float f5, float f6, float f7) {
        C05265_gI.a(f2, f3, f4, f5, f6, f7, f6, f7);
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        float f10 = 1.0f / f8;
        float f11 = 1.0f / f9;
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX);
        C05125_db.ja.A(f2, f3 + f7, 0.0).b(f4 * f10, (f5 + f7) * f11).endVertex();
        C05125_db.ja.A(f2 + f6, f3 + f7, 0.0).b((f4 + f6) * f10, (f5 + f7) * f11).endVertex();
        C05125_db.ja.A(f2 + f6, f3, 0.0).b((f4 + f6) * f10, f5 * f11).endVertex();
        C05125_db.ja.A(f2, f3, 0.0).b(f4 * f10, f5 * f11).endVertex();
        C05125_db.ja.RI();
    }

    public static void b(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX);
        C05125_db.ja.A(f2, f3 + f5, 0.0).b(f6, f9).endVertex();
        C05125_db.ja.A(f2 + f4, f3 + f5, 0.0).b(f8, f9).endVertex();
        C05125_db.ja.A(f2 + f4, f3, 0.0).b(f8, f7).endVertex();
        C05125_db.ja.A(f2, f3, 0.0).b(f6, f7).endVertex();
        C05125_db.ja.RI();
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        float f14 = 1.0f / f8;
        float f15 = 1.0f / f9;
        C05265_gI.e(f10, f11, f12, f13);
        double d2 = tf ? 0.01 : 0.0;
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX);
        C05125_db.ja.A(f2, f3 + f7, d2).b(f4 * f14, (f5 + f7) * f15).endVertex();
        C05125_db.ja.A(f2 + f6, f3 + f7, d2).b((f4 + f6) * f14, (f5 + f7) * f15).endVertex();
        C05125_db.ja.A(f2 + f6, f3, d2).b((f4 + f6) * f14, f5 * f15).endVertex();
        C05125_db.ja.A(f2, f3, d2).b(f4 * f14, f5 * f15).endVertex();
        C05125_db.ja.RI();
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, C02797_aCO c02797_aCO) {
        if (c02797_aCO.brk()) {
            C05265_gI.b(f2, f3, f4, f5, f6, f7, c02797_aCO);
            return;
        }
        float f8 = c02797_aCO.bra();
        float f9 = c02797_aCO.brb();
        float f10 = c02797_aCO.brc();
        float f11 = c02797_aCO.getAlpha();
        float f12 = 1.0f / f6;
        float f13 = 1.0f / f7;
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
        C05125_db.ja.A(f2, f3 + f7, 0.0).b(f4 * f12, (f5 + f7) * f13).B(f8, f9, f10, f11).endVertex();
        C05125_db.ja.A(f2 + f6, f3 + f7, 0.0).b((f4 + f6) * f12, (f5 + f7) * f13).B(f8, f9, f10, f11).endVertex();
        C05125_db.ja.A(f2 + f6, f3, 0.0).b((f4 + f6) * f12, f5 * f13).B(f8, f9, f10, f11).endVertex();
        C05125_db.ja.A(f2, f3, 0.0).b(f4 * f12, f5 * f13).B(f8, f9, f10, f11).endVertex();
        C05125_db.ja.RI();
    }

    public static void b(float f2, float f3, float f4, float f5, float f6, float f7, C02797_aCO c02797_aCO) {
        C05265_gI.a(f2, f3, f4, f5, f6, f7, f6, f7, c02797_aCO);
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, C02797_aCO c02797_aCO) {
        float f10 = 1.0f / f8;
        float f11 = 1.0f / f9;
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
        C05265_gI.a(f2, f3 + f7, 0.0f, f4 * f10, (f5 + f7) * f11, c02797_aCO);
        C05265_gI.a(f2 + f6, f3 + f7, 0.0f, (f4 + f6) * f10, (f5 + f7) * f11, c02797_aCO);
        C05265_gI.a(f2 + f6, f3, 0.0f, (f4 + f6) * f10, f5 * f11, c02797_aCO);
        C05265_gI.a(f2, f3, 0.0f, f4 * f10, f5 * f11, c02797_aCO);
        C05125_db.ja.RI();
    }

    private static void a(float f2, float f3, float f4, float f5, float f6, C02797_aCO c02797_aCO) {
        int n = C06910_W.getChromaColor(c02797_aCO.bre(), f2, f3, f4, C06910_W.O(c02797_aCO));
        C05125_db.ja.A(f2, f3, f4).b(f5, f6).p(C06910_W.getRed(n), C06910_W.getGreen(n), C06910_W.getBlue(n), C06910_W.getAlpha(n)).endVertex();
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, int n) {
        double d2;
        float f14 = 1.0f / f8;
        float f15 = 1.0f / f9;
        double d3 = d2 = tf ? 0.01 : 0.0;
        if (n != -1) {
            C05125_db.ja.A(f2, f3 + f7, d2).b(f4 * f14, (f5 + f7) * f15).B(f10, f11, f12, f13).dk(n).endVertex();
            C05125_db.ja.A(f2 + f6, f3 + f7, d2).b((f4 + f6) * f14, (f5 + f7) * f15).B(f10, f11, f12, f13).dk(n).endVertex();
            C05125_db.ja.A(f2 + f6, f3, d2).b((f4 + f6) * f14, f5 * f15).B(f10, f11, f12, f13).dk(n).endVertex();
            C05125_db.ja.A(f2, f3, d2).b(f4 * f14, f5 * f15).B(f10, f11, f12, f13).dk(n).endVertex();
        } else {
            C05125_db.ja.A(f2, f3 + f7, d2).b(f4 * f14, (f5 + f7) * f15).B(f10, f11, f12, f13).endVertex();
            C05125_db.ja.A(f2 + f6, f3 + f7, d2).b((f4 + f6) * f14, (f5 + f7) * f15).B(f10, f11, f12, f13).endVertex();
            C05125_db.ja.A(f2 + f6, f3, d2).b((f4 + f6) * f14, f5 * f15).B(f10, f11, f12, f13).endVertex();
            C05125_db.ja.A(f2, f3, d2).b(f4 * f14, f5 * f15).B(f10, f11, f12, f13).endVertex();
        }
    }

    public static void a(float f2, float f3, float f4, float f5, C02474_WK c02474_WK) {
        C05265_gI.a(f2, f3, f4, f5, C02797_aCO.afV, c02474_WK);
    }

    public static void a(float f2, float f3, float f4, float f5, String string) {
        C05265_gI.a(f2, f3, f4, f5, C02797_aCO.afV, string);
    }

    public static void a(float f2, float f3, float f4, float f5, C05270_gN c05270_gN) {
        C05265_gI.a(f2, f3, f4, f5, c05270_gN.nz());
    }

    public static void a(float f2, float f3, float f4, float f5, C02797_aCO c02797_aCO, C02474_WK c02474_WK) {
        C05265_gI.a(f2, f3, f4, f5, 0.0f, 0.0f, 0.0f, 0.0f, c02797_aCO, true, c02474_WK);
    }

    public static void a(float f2, float f3, float f4, float f5, C02797_aCO c02797_aCO, String string) {
        C05265_gI.a(f2, f3, f4, f5, 0.0f, 0.0f, 0.0f, 0.0f, c02797_aCO, true, string);
    }

    public static void a(float f2, float f3, float f4, float f5, C02797_aCO c02797_aCO, C05270_gN c05270_gN) {
        C05265_gI.a(f2, f3, f4, f5, c02797_aCO, c05270_gN.nz());
    }

    public static void a(float f2, float f3, float f4, float f5, float f6) {
        C05265_gI.b(f2, f3, f4, f5, f6, C02797_aCO.afV);
    }

    public static void b(float f2, float f3, float f4, float f5, float f6, C02797_aCO c02797_aCO) {
        C05265_gI.c(f2, f3, f4, f5, f6, f6, f6, f6, c02797_aCO);
    }

    public static void a(float f2, float f3, float f4, float f5, C01809_Ji c01809_Ji, C02797_aCO c02797_aCO) {
        C05265_gI.c(f2, f3, f4, f5, c01809_Ji.IG(), c01809_Ji.II(), c01809_Ji.IH(), c01809_Ji.IJ(), c02797_aCO);
    }

    public static void b(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, C02797_aCO c02797_aCO) {
        C05265_gI.a(f2, f3, f4 - f2, f5 - f3, f6, f7, f8, f9, c02797_aCO, false, (String)null);
    }

    public static void c(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, C02797_aCO c02797_aCO) {
        C05265_gI.a(f2, f3, f4, f5, f6, f7, f8, f9, c02797_aCO, false, (String)null);
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, C02797_aCO c02797_aCO, boolean bl, String string) {
        C05265_gI.a(f2, f3, f4, f5, f6, f7, f8, f9, c02797_aCO, bl, null, string, 0.0f, 0.0f, 1.0f, 1.0f);
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, C02797_aCO c02797_aCO, boolean bl, C02474_WK c02474_WK) {
        C05265_gI.a(f2, f3, f4, f5, f6, f7, f8, f9, c02797_aCO, bl, c02474_WK, null, 0.0f, 0.0f, 1.0f, 1.0f);
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, C02797_aCO c02797_aCO, boolean bl, C02474_WK c02474_WK, String string, float f10, float f11, float f12, float f13) {
        C05265_gI.a(f2, f3, f4, f5, f6, f7, f8, f9, c02797_aCO, bl, false, c02474_WK, string, f10, f11, f12, f13);
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, C02797_aCO c02797_aCO, boolean bl, boolean bl2, C02474_WK c02474_WK, String string, float f10, float f11, float f12, float f13) {
        C05265_gI.a(f2, f3, f4, f5, f6, f7, f8, f9, c02797_aCO, c02797_aCO, c02797_aCO, c02797_aCO, bl, bl2, c02474_WK, string, f10, f11, f12, f13);
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3, C02797_aCO c02797_aCO4, boolean bl, boolean bl2, C02474_WK c02474_WK, String string, float f10, float f11, float f12, float f13) {
        int n;
        C01785_JK c01785_JK = te.JN();
        if (c01785_JK.JV()) {
            c01785_JK.a(new C01782_JH(f2, f3, tc, f4, f5, f6, f7, f9, f8, c02797_aCO, c02797_aCO2, c02797_aCO3, c02797_aCO4, 0.0f, bl, c02474_WK, string, f10, f11, f12, f13));
            return;
        }
        if (c02797_aCO.bqV() == C02797_aCO.N03726_a.CHROMA) {
            n = C06910_W.a(c02797_aCO.bre(), (double)(f2 + f4 / 2.0f), (double)(f3 + f5 / 2.0f));
            n = C06910_W.o(n, c02797_aCO.getAlpha());
        } else {
            n = c02797_aCO.brd();
        }
        float f14 = (float)(n >> 24 & 0xFF) / 255.0f;
        float f15 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f16 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f17 = (float)(n & 0xFF) / 255.0f;
        C05265_gI.e(f15, f16, f17, f14);
        if (bl) {
            C05125_db.iW.aen();
            if (string != null) {
                C05125_db.jl.lZ(string);
            } else if (c02474_WK != null) {
                if (bl2) {
                    C05125_db.minecraft.UN().q(c02474_WK);
                } else {
                    C05125_db.jl.a(c02474_WK);
                }
            }
            C05265_gI.b(f2, f3, f4, f5, f10, f11, f12, f13);
            return;
        }
        float f18 = f2;
        float f19 = f3;
        int n2 = (int)f6;
        int n3 = (int)f7;
        int n4 = (int)f8;
        int n5 = (int)f9;
        float f20 = f18 + f4;
        float f21 = f19 + f5;
        C05125_db.iW.aek();
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f18 + (float)n2, f19, 0.0).endVertex();
        C05125_db.ja.A(f20 - (float)n4, f19, 0.0).endVertex();
        C05125_db.ja.A(f20 - (float)n4, f19 + (float)n4, 0.0).endVertex();
        C05125_db.ja.A(f18 + (float)n2, f19 + (float)n2, 0.0).endVertex();
        C05125_db.ja.A(f20 - (float)n4, f19 + (float)n4, 0.0).endVertex();
        C05125_db.ja.A(f20, f19 + (float)n4, 0.0).endVertex();
        C05125_db.ja.A(f20, f21 - (float)n5, 0.0).endVertex();
        C05125_db.ja.A(f20 - (float)n5, f21 - (float)n5, 0.0).endVertex();
        C05125_db.ja.A(f18 + (float)n3, f21 - (float)n3, 0.0).endVertex();
        C05125_db.ja.A(f20 - (float)n5, f21 - (float)n5, 0.0).endVertex();
        C05125_db.ja.A(f20 - (float)n5, f21, 0.0).endVertex();
        C05125_db.ja.A(f18 + (float)n3, f21, 0.0).endVertex();
        C05125_db.ja.A(f18, f19 + (float)n2, 0.0).endVertex();
        C05125_db.ja.A(f18 + (float)n2, f19 + (float)n2, 0.0).endVertex();
        C05125_db.ja.A(f18 + (float)n3, f21 - (float)n3, 0.0).endVertex();
        C05125_db.ja.A(f18, f21 - (float)n3, 0.0).endVertex();
        C05125_db.ja.A(f18 + (float)n2, f19 + (float)n2, 0.0).endVertex();
        C05125_db.ja.A(f20 - (float)n4, f19 + (float)n4, 0.0).endVertex();
        C05125_db.ja.A(f20 - (float)n5, f21 - (float)n5, 0.0).endVertex();
        C05125_db.ja.A(f18 + (float)n3, f21 - (float)n3, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.iW.aet();
        C05125_db.iW.aen();
        if (n2 > 0) {
            C05125_db.jl.c(C05272_gP.uw);
            C05265_gI.b(f18, f19, 0.0f, 0.0f, (float)n2, (float)n2);
        }
        if (n3 > 0) {
            C05125_db.jl.c(C05272_gP.ux);
            C05265_gI.b(f18, f21 - (float)n3, 0.0f, 0.0f, (float)n3, (float)n3);
        }
        if (n5 > 0) {
            C05125_db.jl.c(C05272_gP.uy);
            C05265_gI.b(f20 - (float)n5, f21 - (float)n5, 0.0f, 0.0f, (float)n5, (float)n5);
        }
        if (n4 > 0) {
            C05125_db.jl.c(C05272_gP.uz);
            C05265_gI.b(f20 - (float)n4, f19, 0.0f, 0.0f, (float)n4, (float)n4);
        }
        C05125_db.iW.aeu();
    }

    public static void c(float f2, float f3, float f4, float f5, float f6, C02797_aCO c02797_aCO) {
        C05125_db.iW.aeo();
        int n = c02797_aCO.brd();
        float f7 = (float)(n >> 24 & 0xFF) / 255.0f;
        float f8 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f9 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f10 = (float)(n & 0xFF) / 255.0f;
        C05265_gI.e(f8, f9, f10, f7);
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f2, f3 - f6, 0.0).endVertex();
        C05125_db.ja.A(f2 - f6, f3 - f6, 0.0).endVertex();
        C05125_db.ja.A(f2 - f6, f3 + f5 + f6, 0.0).endVertex();
        C05125_db.ja.A(f2, f3 + f5 + f6, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f2 + f4, f3 - f6, 0.0).endVertex();
        C05125_db.ja.A(f2 + f4, f3 + f5 + f6, 0.0).endVertex();
        C05125_db.ja.A(f2 + f4 + f6, f3 + f5 + f6, 0.0).endVertex();
        C05125_db.ja.A(f2 + f4 + f6, f3 - f6, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f2, f3, 0.0).endVertex();
        C05125_db.ja.A(f2 + f4, f3, 0.0).endVertex();
        C05125_db.ja.A(f2 + f4, f3 - f6, 0.0).endVertex();
        C05125_db.ja.A(f2, f3 - f6, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f2, f3 + f5, 0.0).endVertex();
        C05125_db.ja.A(f2, f3 + f5 + f6, 0.0).endVertex();
        C05125_db.ja.A(f2 + f4, f3 + f5 + f6, 0.0).endVertex();
        C05125_db.ja.A(f2 + f4, f3 + f5, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.iW.aen();
    }

    public static void c(float f2, float f3, float f4, float f5, float f6, float f7, C02797_aCO c02797_aCO) {
        C05265_gI.a(f2, f3, f4, f5, f6, f6, f6, f6, f7, c02797_aCO);
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, C02797_aCO c02797_aCO) {
        C05265_gI.a(f2, f3, f4, f5, f6, f7, f8, f9, f10, c02797_aCO, c02797_aCO, c02797_aCO, c02797_aCO);
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3, C02797_aCO c02797_aCO4) {
        double d2;
        double d3;
        float f11;
        int n;
        float f12 = f2 + f4;
        float f13 = f3 + f5;
        C05125_db.iW.aek();
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        int n2 = 18;
        float f14 = 90.0f / (float)n2;
        C06908_U c06908_U = new C06908_U(c02797_aCO2.Ay());
        c06908_U.setAlpha(Math.min(c06908_U.getAlpha() + 25, 255));
        C06908_U c06908_U2 = new C06908_U(c02797_aCO.Ay());
        c06908_U2.setAlpha(Math.min(c06908_U2.getAlpha() + 25, 255));
        C06908_U c06908_U3 = new C06908_U(c02797_aCO3.Ay());
        c06908_U3.setAlpha(Math.min(c06908_U3.getAlpha() + 25, 255));
        C06908_U c06908_U4 = new C06908_U(c02797_aCO4.Ay());
        c06908_U4.setAlpha(Math.min(c06908_U4.getAlpha() + 25, 255));
        C05125_db.ja.a(8, C02496_Wg.N03373_a.POSITION);
        C05265_gI.a(c06908_U2);
        C05125_db.ja.A(f2 + f6, f3 + f10, 0.0).endVertex();
        C05125_db.ja.A(f2 + f6, f3 - f10, 0.0).endVertex();
        C05125_db.ja.A(f12 - f8, f3 + f10, 0.0).endVertex();
        C05125_db.ja.A(f12 - f8, f3 - f10, 0.0).endVertex();
        C05265_gI.a(c06908_U2);
        float f15 = f12 - f8;
        float f16 = f3 + f8;
        for (n = 0; n < n2; ++n) {
            f11 = 90.0f - (float)n * f14;
            d3 = Math.cos(Math.toRadians(f11));
            d2 = Math.sin(Math.toRadians(f11));
            C05125_db.ja.A((float)((double)f15 + (double)(f8 + f10) * d3), (float)((double)f16 - (double)(f8 + f10) * d2), 0.0).endVertex();
            C05125_db.ja.A((float)((double)f15 + (double)(f8 - f10) * d3), (float)((double)f16 - (double)(f8 - f10) * d2), 0.0).endVertex();
        }
        C05265_gI.a(c06908_U4);
        C05125_db.ja.A(f12 + f10, f13 - f9, 0.0).endVertex();
        C05125_db.ja.A(f12 - f10, f13 - f9, 0.0).endVertex();
        C05265_gI.a(c06908_U4);
        f15 = f12 - f9;
        f16 = f13 - f9;
        for (n = n2; n >= 0; --n) {
            f11 = (float)n * f14 + 270.0f;
            d3 = Math.cos(Math.toRadians(f11));
            d2 = Math.sin(Math.toRadians(f11));
            C05125_db.ja.A((float)((double)f15 + (double)(f9 + f10) * d3), (float)((double)f16 - (double)(f9 + f10) * d2), 0.0).endVertex();
            C05125_db.ja.A((float)((double)f15 + (double)(f9 - f10) * d3), (float)((double)f16 - (double)(f9 - f10) * d2), 0.0).endVertex();
        }
        C05265_gI.a(c06908_U);
        C05125_db.ja.A(f2 + f7, f13 + f10, 0.0).endVertex();
        C05125_db.ja.A(f2 + f7, f13 - f10, 0.0).endVertex();
        C05265_gI.a(c06908_U);
        f15 = f2 + f7;
        f16 = f13 - f7;
        for (n = n2; n >= 0; --n) {
            f11 = (float)n * f14 + 180.0f;
            d3 = Math.cos(Math.toRadians(f11));
            d2 = Math.sin(Math.toRadians(f11));
            C05125_db.ja.A((float)((double)f15 + (double)(f7 + f10) * d3), (float)((double)f16 - (double)(f7 + f10) * d2), 0.0).endVertex();
            C05125_db.ja.A((float)((double)f15 + (double)(f7 - f10) * d3), (float)((double)f16 - (double)(f7 - f10) * d2), 0.0).endVertex();
        }
        C05265_gI.a(c06908_U3);
        C05125_db.ja.A(f2 - f10, f3 + f6, 0.0).endVertex();
        C05125_db.ja.A(f2 + f10, f3 + f6, 0.0).endVertex();
        C05265_gI.a(c06908_U3);
        f15 = f2 + f6;
        f16 = f3 + f6;
        for (n = n2; n >= 0; --n) {
            f11 = (float)n * f14 + 90.0f;
            d3 = Math.cos(Math.toRadians(f11));
            d2 = Math.sin(Math.toRadians(f11));
            C05125_db.ja.A((float)((double)f15 + (double)(f6 + f10) * d3), (float)((double)f16 - (double)(f6 + f10) * d2), 0.0).endVertex();
            C05125_db.ja.A((float)((double)f15 + (double)(f6 - f10) * d3), (float)((double)f16 - (double)(f6 - f10) * d2), 0.0).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.iW.aen();
        C05125_db.iW.aej();
        C05125_db.iW.aeb();
    }

    public static void a(float f2, float f3, float f4, float f5, C01807_Jg c01807_Jg) {
        if (!c01807_Jg.Iu()) {
            return;
        }
        f2 -= c01807_Jg.Ik();
        f3 -= c01807_Jg.Ik();
        f4 += c01807_Jg.Ik() * 2.0f;
        f5 += c01807_Jg.Ik() * 2.0f;
        if (tb) {
            float f6;
            float f7 = f6 = c01807_Jg.Ij();
            float f8 = f6;
            float f9 = f6 * 2.0f;
            float f10 = f6 * 2.0f;
            if (c01807_Jg.Io().zM() && !c01807_Jg.Il().zM()) {
                f7 = 0.0f;
                f9 -= f6;
            }
            if (c01807_Jg.Im().zM() && !c01807_Jg.Il().zM()) {
                f9 -= f6;
            }
            boolean bl = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue();
            te.JO().a(new C01781_JG(f2, f3, tc + (float)(!bl ? 1 : 0), f4, f5, c01807_Jg.Ip(), c01807_Jg.Is(), c01807_Jg.Ir(), c01807_Jg.Iq(), c01807_Jg.Il(), c01807_Jg.In(), c01807_Jg.Io(), c01807_Jg.Im(), f6));
            return;
        }
        C05265_gI.a(f2, f3, f4, f5, c01807_Jg.Ip(), c01807_Jg.Is(), c01807_Jg.Iq(), c01807_Jg.Ir(), c01807_Jg.Ij(), c01807_Jg.Il(), c01807_Jg.In(), c01807_Jg.Io(), c01807_Jg.Im());
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        float f9 = f8 / f6;
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX);
        C05125_db.ja.A(f2, f3, 0.0).b(0.0, 0.0).endVertex();
        C05125_db.ja.A(f2 + f8, f3, 0.0).b(f9, 0.0).endVertex();
        C05125_db.ja.A(f2, f3 + f5, 0.0).b(0.0, 1.0).endVertex();
        C05125_db.ja.A(f2 + f8, f3 + f5, 0.0).b(f9, 1.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX);
        C05125_db.ja.A(f2 + f8, f3, 0.0).b(f9, 0.0).endVertex();
        C05125_db.ja.A(f2 + f4 - f8, f3, 0.0).b(1.0f - f9, 0.0).endVertex();
        C05125_db.ja.A(f2 + f8, f3 + f5, 0.0).b(f9, 1.0).endVertex();
        C05125_db.ja.A(f2 + f4 - f8, f3 + f5, 0.0).b(1.0f - f9, 1.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX);
        C05125_db.ja.A(f2 + f4 - f8, f3, 0.0).b(1.0f - f8, 0.0).endVertex();
        C05125_db.ja.A(f2 + f4, f3, 0.0).b(1.0, 0.0).endVertex();
        C05125_db.ja.A(f2 + f4 - f8, f3 + f5, 0.0).b(1.0f - f8, 1.0).endVertex();
        C05125_db.ja.A(f2 + f4, f3 + f5, 0.0).b(1.0, 1.0).endVertex();
        C05125_db.ja.RI();
    }

    public static void b(float f2, float f3, float f4, float f5, float f6) {
        C05265_gI.a(f2, f3, f4, f5, C02797_aCO.afV, new C02797_aCO(-16777216), f6);
    }

    public static void a(float f2, float f3, float f4, float f5, C02797_aCO c02797_aCO, float f6) {
        C05265_gI.a(f2, f3, f4, f5, c02797_aCO, new C02797_aCO(-16777216), f6);
    }

    public static void a(float f2, float f3, float f4, float f5, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, float f6) {
        int n = c02797_aCO2.brd();
        C05265_gI.a(f2, f3, f4, f5, c02797_aCO);
        C05265_gI.e((float)C06910_W.getRed(n) / 255.0f, (float)C06910_W.getGreen(n) / 255.0f, (float)C06910_W.getBlue(n) / 255.0f, (float)C06910_W.getAlpha(n) / 255.0f);
        C05265_gI.c(f2, f3, f4, f5, f6, new C02797_aCO(-16777216));
    }

    public static void b(float f2, float f3, float f4, float f5, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3, C02797_aCO c02797_aCO4) {
        C05125_db.iW.dg(7425);
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
        C05125_db.ja.A(f2, f3, 0.0).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        C05125_db.ja.A(f2, f3 + f5, 0.0).B(c02797_aCO2.bra(), c02797_aCO2.brb(), c02797_aCO2.brc(), c02797_aCO2.getAlpha()).endVertex();
        C05125_db.ja.A(f2 + f4, f3 + f5, 0.0).B(c02797_aCO3.bra(), c02797_aCO3.brb(), c02797_aCO3.brc(), c02797_aCO3.getAlpha()).endVertex();
        C05125_db.ja.A(f2 + f4, f3, 0.0).B(c02797_aCO4.bra(), c02797_aCO4.brb(), c02797_aCO4.brc(), c02797_aCO4.getAlpha()).endVertex();
        C05125_db.ja.RI();
        C05125_db.iW.dg(7424);
    }

    public static void a(float f2, float f3, float f4, float f5, C01811_Jk c01811_Jk) {
        float f6 = c01811_Jk.IU();
        float f7 = c01811_Jk.IV();
        float f8 = c01811_Jk.IX();
        C02797_aCO c02797_aCO = c01811_Jk.IW();
        float f9 = c01811_Jk.IY();
        float f10 = c01811_Jk.IZ();
        C05265_gI.b(f2 + f6 - f8 - f9 / 2.0f, f3 + f7 - f8 - f10 / 2.0f, f4 + f8 * 2.0f + f9, f5 + f8 * 2.0f + f10, c02797_aCO, f8 * 2.0f);
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, C02797_aCO c02797_aCO) {
        C05265_gI.b(f2 + f6, f3 + f7, f4, f5, c02797_aCO, f8);
    }

    public static void b(float f2, float f3, float f4, float f5, C02797_aCO c02797_aCO, float f6) {
        float f7;
        int n;
        C01785_JK c01785_JK = te.JN();
        if (c01785_JK.JV()) {
            c01785_JK.a(new C01782_JH(f2, f3, tc, f4, f5, 0.0f, 0.0f, 0.0f, 0.0f, c02797_aCO, f6));
            return;
        }
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.i(516, 0.0f);
        C05125_db.iW.aeo();
        C05125_db.iW.aek();
        int n2 = c02797_aCO.brd();
        float f8 = (float)C06910_W.getRed(n2) / 255.0f;
        float f9 = (float)C06910_W.getGreen(n2) / 255.0f;
        float f10 = (float)C06910_W.getBlue(n2) / 255.0f;
        float f11 = (float)C06910_W.getAlpha(n2) / 255.0f;
        C05125_db.iW.dg(7425);
        C05265_gI.e(f8, f9, f10, f11);
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f2, f3, 0.0).endVertex();
        C05125_db.ja.A(f2, f3 + f5, 0.0).endVertex();
        C05125_db.ja.A(f2 + f4, f3 + f5, 0.0).endVertex();
        C05125_db.ja.A(f2 + f4, f3, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
        C05125_db.ja.A(f2 - f6, f3, 0.0).B(f8, f9, f10, 0.0f).endVertex();
        C05125_db.ja.A(f2 - f6, f3 + f5, 0.0).B(f8, f9, f10, 0.0f).endVertex();
        C05125_db.ja.A(f2, f3 + f5, 0.0).B(f8, f9, f10, f11).endVertex();
        C05125_db.ja.A(f2, f3, 0.0).B(f8, f9, f10, f11).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
        C05125_db.ja.A(f2 + f4, f3, 0.0).B(f8, f9, f10, f11).endVertex();
        C05125_db.ja.A(f2 + f4, f3 + f5, 0.0).B(f8, f9, f10, f11).endVertex();
        C05125_db.ja.A(f2 + f4 + f6, f3 + f5, 0.0).B(f8, f9, f10, 0.0f).endVertex();
        C05125_db.ja.A(f2 + f4 + f6, f3, 0.0).B(f8, f9, f10, 0.0f).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
        C05125_db.ja.A(f2, f3 + f5, 0.0).B(f8, f9, f10, f11).endVertex();
        C05125_db.ja.A(f2, f3 + f5 + f6, 0.0).B(f8, f9, f10, 0.0f).endVertex();
        C05125_db.ja.A(f2 + f4, f3 + f5 + f6, 0.0).B(f8, f9, f10, 0.0f).endVertex();
        C05125_db.ja.A(f2 + f4, f3 + f5, 0.0).B(f8, f9, f10, f11).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
        C05125_db.ja.A(f2, f3 - f6, 0.0).B(f8, f9, f10, 0.0f).endVertex();
        C05125_db.ja.A(f2, f3, 0.0).B(f8, f9, f10, f11).endVertex();
        C05125_db.ja.A(f2 + f4, f3, 0.0).B(f8, f9, f10, f11).endVertex();
        C05125_db.ja.A(f2 + f4, f3 - f6, 0.0).B(f8, f9, f10, 0.0f).endVertex();
        C05125_db.ja.RI();
        float f12 = f2 + f4;
        float f13 = f3 + f5;
        int n3 = 18;
        float f14 = 90.0f / (float)n3;
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION_COLOR);
        float f15 = f12;
        float f16 = f3;
        C05125_db.ja.A(f15, f16, 0.0).B(f8, f9, f10, f11).endVertex();
        for (n = 0; n <= n3; ++n) {
            f7 = (float)n * f14;
            C05125_db.ja.A((float)((double)f15 + (double)f6 * Math.cos(Math.toRadians(f7))), (float)((double)f16 - (double)f6 * Math.sin(Math.toRadians(f7))), 0.0).B(f8, f9, f10, 0.0f).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION_COLOR);
        f15 = f2;
        f16 = f3;
        C05125_db.ja.A(f15, f16, 0.0).B(f8, f9, f10, f11).endVertex();
        for (n = 0; n <= n3; ++n) {
            f7 = (float)n * f14;
            C05125_db.ja.A((float)((double)f15 - (double)f6 * Math.cos(Math.toRadians(f7))), (float)((double)f16 - (double)f6 * Math.sin(Math.toRadians(f7))), 0.0).B(f8, f9, f10, 0.0f).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION_COLOR);
        f15 = f2;
        f16 = f13;
        C05125_db.ja.A(f15, f16, 0.0).B(f8, f9, f10, f11).endVertex();
        for (n = 0; n <= n3; ++n) {
            f7 = (float)n * f14;
            C05125_db.ja.A((float)((double)f15 - (double)f6 * Math.cos(Math.toRadians(f7))), (float)((double)f16 + (double)f6 * Math.sin(Math.toRadians(f7))), 0.0).B(f8, f9, f10, 0.0f).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION_COLOR);
        f15 = f12;
        f16 = f13;
        C05125_db.ja.A(f15, f16, 0.0).B(f8, f9, f10, f11).endVertex();
        for (n = 0; n <= n3; ++n) {
            f7 = (float)n * f14;
            C05125_db.ja.A((float)((double)f15 + (double)f6 * Math.cos(Math.toRadians(f7))), (float)((double)f16 + (double)f6 * Math.sin(Math.toRadians(f7))), 0.0).B(f8, f9, f10, 0.0f).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.iW.aen();
        C05125_db.iW.aeb();
    }

    public static void a(float f2, float f3, float f4, float f5, boolean bl, C02797_aCO c02797_aCO) {
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.aeo();
        C05265_gI.a(c02797_aCO.Ay());
        C05125_db.ja.a(4, C02496_Wg.N03373_a.POSITION);
        if (bl) {
            C05125_db.ja.A(f2, f3, 0.0).endVertex();
            C05125_db.ja.A(f2, f3 + f5, 0.0).endVertex();
            C05125_db.ja.A(f2 + f4, f3 + f5 / 2.0f, 0.0).endVertex();
        } else {
            C05125_db.ja.A(f2 + f4, f3 + f5, 0.0).endVertex();
            C05125_db.ja.A(f2 + f4, f3, 0.0).endVertex();
            C05125_db.ja.A(f2, f3 + f5 / 2.0f, 0.0).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.iW.aej();
        C05125_db.iW.aen();
        C05125_db.iW.aeb();
        C05125_db.iW.dg(7424);
    }

    public static void c(float f2, float f3, float f4, float f5, float f6) {
        float f7;
        int n;
        float f8 = f2 + f4;
        float f9 = f3 + f5;
        int n2 = 18;
        float f10 = 90.0f / (float)n2;
        C05125_db.iW.aek();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05265_gI.e(1.0f, 1.0f, 1.0f, 1.0f);
        float f11 = f6 / f4;
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX);
        C05125_db.ja.A(f2 + f6, f3, 0.0).b(f11, 0.0).endVertex();
        C05125_db.ja.A(f8 - f6, f3, 0.0).b(1.0f - f11, 0.0).endVertex();
        C05125_db.ja.A(f8 - f6, f9, 0.0).b(1.0f - f11, 1.0).endVertex();
        C05125_db.ja.A(f2 + f6, f9, 0.0).b(f11, 1.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX);
        C05125_db.ja.A(f2, f3 + f6, 0.0).b(0.0, f11).endVertex();
        C05125_db.ja.A(f2 + f6, f3 + f6, 0.0).b(f11, f11).endVertex();
        C05125_db.ja.A(f2 + f6, f9 - f6, 0.0).b(f11, 1.0f - f11).endVertex();
        C05125_db.ja.A(f2, f9 - f6, 0.0).b(0.0, 1.0f - f11).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX);
        C05125_db.ja.A(f8, f3 + f6, 0.0).b(1.0, f11).endVertex();
        C05125_db.ja.A(f8 - f6, f3 + f6, 0.0).b(1.0f - f11, f11).endVertex();
        C05125_db.ja.A(f8 - f6, f9 - f6, 0.0).b(1.0f - f11, 1.0f - f11).endVertex();
        C05125_db.ja.A(f8, f9 - f6, 0.0).b(1.0, 1.0f - f11).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION_TEX);
        float f12 = f8 - f6;
        float f13 = f3 + f6;
        C05125_db.ja.A(f12, f13, 0.0).b(1.0f - f11, f11).endVertex();
        for (n = 0; n <= n2; ++n) {
            f7 = (float)n * f10;
            C05125_db.ja.A((float)((double)f12 + (double)f6 * Math.cos(Math.toRadians(f7))), (float)((double)f13 - (double)f6 * Math.sin(Math.toRadians(f7))), 0.0).b(1.0f - f11, f11).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION_TEX);
        f12 = f2 + f6;
        f13 = f3 + f6;
        C05125_db.ja.A(f12, f13, 0.0).b(f11, f11).endVertex();
        for (n = 0; n <= n2; ++n) {
            f7 = (float)n * f10;
            C05125_db.ja.A((float)((double)f12 - (double)f6 * Math.cos(Math.toRadians(f7))), (float)((double)f13 - (double)f6 * Math.sin(Math.toRadians(f7))), 0.0).b(f11, f11).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION_TEX);
        f12 = f2 + f6;
        f13 = f9 - f6;
        C05125_db.ja.A(f12, f13, 0.0).b(f11, 1.0f - f11).endVertex();
        for (n = 0; n <= n2; ++n) {
            f7 = (float)n * f10;
            C05125_db.ja.A((float)((double)f12 - (double)f6 * Math.cos(Math.toRadians(f7))), (float)((double)f13 + (double)f6 * Math.sin(Math.toRadians(f7))), 0.0).b(f11, 1.0f - f11).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION_TEX);
        f12 = f8 - f6;
        f13 = f9 - f6;
        C05125_db.ja.A(f12, f13, 0.0).b(1.0f - f11, 1.0f - f11).endVertex();
        for (n = 0; n <= n2; ++n) {
            f7 = (float)n * f10;
            C05125_db.ja.A((float)((double)f12 + (double)f6 * Math.cos(Math.toRadians(f7))), (float)((double)f13 + (double)f6 * Math.sin(Math.toRadians(f7))), 0.0).b(1.0f - f11, 1.0f - f11).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.iW.aej();
        C05125_db.iW.aeb();
    }

    public static void ny() {
        te.JM();
    }

    public static void d(float f2, float f3, float f4, float f5, float f6, C02797_aCO c02797_aCO) {
        C05265_gI.d(f2, f3, f4, f5, f6, f6, c02797_aCO);
    }

    public static void d(float f2, float f3, float f4, float f5, float f6, float f7, C02797_aCO c02797_aCO) {
        C05265_gI.a(c02797_aCO.Ay());
        C05125_db.iW.aea();
        C05125_db.iW.aeo();
        C05125_db.iW.aW(770, 771);
        int n = (int)f2;
        int n2 = (int)f3;
        int n3 = (int)Math.floor(f4);
        int n4 = (int)Math.floor(f5);
        int n5 = (int)f6;
        int n6 = (int)f7;
        int n7 = n + (n3 >= 0 ? n5 : -n5);
        int n8 = n2 + (n4 >= 0 ? n6 : -n6);
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(n, n8, 0.0).endVertex();
        C05125_db.ja.A(n + n3, n8, 0.0).endVertex();
        C05125_db.ja.A(n + n3, n2, 0.0).endVertex();
        C05125_db.ja.A(n, n2, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(n7, n8, 0.0).endVertex();
        C05125_db.ja.A(n, n8, 0.0).endVertex();
        C05125_db.ja.A(n, n2 + n4, 0.0).endVertex();
        C05125_db.ja.A(n7, n2 + n4, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.iW.aeb();
        C05125_db.iW.aen();
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2) {
        C05125_db.iW.aeo();
        C06910_W.a(c02797_aCO.Ay());
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f2, f3 - f6, 0.0).endVertex();
        C05125_db.ja.A(f2 - f6, f3 - f6, 0.0).endVertex();
        C05125_db.ja.A(f2 - f6, f3 + f5 + f6, 0.0).endVertex();
        C05125_db.ja.A(f2, f3 + f5 + f6, 0.0).endVertex();
        C05125_db.ja.RI();
        C06910_W.a(c02797_aCO2.Ay());
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f2 + f4, f3 - f6, 0.0).endVertex();
        C05125_db.ja.A(f2 + f4, f3 + f5 + f6, 0.0).endVertex();
        C05125_db.ja.A(f2 + f4 + f6, f3 + f5 + f6, 0.0).endVertex();
        C05125_db.ja.A(f2 + f4 + f6, f3 - f6, 0.0).endVertex();
        C05125_db.ja.RI();
        C06910_W.a(c02797_aCO.Ay());
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f2, f3, 0.0).endVertex();
        C05125_db.ja.A(f2 + f4, f3, 0.0).endVertex();
        C05125_db.ja.A(f2 + f4, f3 - f6, 0.0).endVertex();
        C05125_db.ja.A(f2, f3 - f6, 0.0).endVertex();
        C05125_db.ja.RI();
        C06910_W.a(c02797_aCO2.Ay());
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f2, f3 + f5, 0.0).endVertex();
        C05125_db.ja.A(f2, f3 + f5 + f6, 0.0).endVertex();
        C05125_db.ja.A(f2 + f4, f3 + f5 + f6, 0.0).endVertex();
        C05125_db.ja.A(f2 + f4, f3 + f5, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.iW.aen();
    }

    public static void e(float f2, float f3, float f4, float f5) {
        C05125_db.iW.aer();
        C05125_db.iW.color(f2, f3, f4, f5);
    }

    public static void a(C06908_U c06908_U) {
        C05125_db.iW.aer();
        C05125_db.iW.color((float)c06908_U.getRed() * 0.003921569f, (float)c06908_U.getGreen() * 0.003921569f, (float)c06908_U.getBlue() * 0.003921569f, (float)c06908_U.getAlpha() * 0.003921569f);
    }

    public static void bindHexColorRGBA(int n) {
        float f2 = (float)(n >> 16 & 0xFF) * 0.003921569f;
        float f3 = (float)(n >> 8 & 0xFF) * 0.003921569f;
        float f4 = (float)(n & 0xFF) * 0.003921569f;
        float f5 = (float)(n >> 24 & 0xFF) * 0.003921569f;
        C05125_db.iW.aer();
        C05125_db.iW.color(f2, f3, f4, f5);
    }

    public static void e(float f2, float f3, float f4, float f5, float f6, float f7, C02797_aCO c02797_aCO) {
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        float f8 = c02797_aCO.bra();
        float f9 = c02797_aCO.brb();
        float f10 = c02797_aCO.brc();
        float f11 = c02797_aCO.getAlpha();
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(4, C02496_Wg.N03373_a.POSITION_COLOR);
        c02496_Wg.A(f2, f3, 0.0).B(f8, f9, f10, f11).endVertex();
        c02496_Wg.A(f4, f5, 0.0).B(f8, f9, f10, f11).endVertex();
        c02496_Wg.A(f6, f7, 0.0).B(f8, f9, f10, f11).endVertex();
        c02496_Wg.RI();
        C05125_db.iW.aen();
    }

    static {
        td = null;
        te = new C01779_JE();
        tf = false;
    }
}

