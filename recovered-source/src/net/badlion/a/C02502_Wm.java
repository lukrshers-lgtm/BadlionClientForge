/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02506_Wq;
import net.badlion.a.C02765_aBj;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C07009_bp;
import org.apache.commons.lang3.mutable.MutableBoolean;

public abstract class C02502_Wm {
    private final C02765_aBj aMy = new C02765_aBj();
    private C07009_bp aMz;

    public final C02765_aBj afp() {
        return this.aMy;
    }

    public abstract C02474_WK afq();

    public C02506_Wq dm(int n) {
        return null;
    }

    public C02506_Wq afr() {
        return null;
    }

    public C02506_Wq afs() {
        return null;
    }

    public abstract void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, MutableBoolean var8);

    public abstract void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, MutableBoolean var8, List<String> var9);

    public abstract void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9);

    public abstract void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, List<String> var10);

    public abstract void b(int var1, int var2, float var3, float var4, int var5, int var6, float var7, float var8);

    public abstract void f(int var1, int var2, int var3, int var4, int var5);

    public abstract void a(int var1, int var2, int var3, int var4, C02797_aCO var5);

    public abstract void b(int var1, int var2, float var3, float var4, int var5, int var6, int var7, int var8, float var9, float var10);

    public abstract void drawScaledCustomSizeModalRect(double var1, double var3, float var5, float var6, double var7, double var9, double var11, double var13, float var15, float var16);

    public void b(int n, int n2, int n3, int n4, C02797_aCO c02797_aCO) {
        if (c02797_aCO.isEnabled()) {
            this.a(n, n2, n3, n2 + 1, c02797_aCO);
            this.a(n, n2, n + 1, n4, c02797_aCO);
            this.a(n, n4 - 1, n3, n4, c02797_aCO);
            this.a(n3 - 1, n2, n3, n4, c02797_aCO);
        }
    }

    public void e(float f2, float f3, float f4, float f5, float f6, C02797_aCO c02797_aCO) {
        if (c02797_aCO.isEnabled()) {
            this.a((double)(f2 + 1.0f), (double)(f3 - f6), (double)(f4 - 1.0f), (double)(f3 + 1.0f), c02797_aCO);
            this.a((double)(f2 - f6), (double)(f3 - f6), (double)(f2 + 1.0f), (double)(f5 + f6), c02797_aCO);
            this.a((double)(f2 + 1.0f), (double)(f5 - 1.0f), (double)(f4 - 1.0f), (double)(f5 + f6), c02797_aCO);
            this.a((double)(f4 - 1.0f), (double)(f3 - f6), (double)(f4 + f6), (double)(f5 + f6), c02797_aCO);
        }
    }

    public void h(int n, int n2, int n3, int n4, int n5, int n6) {
        float f2 = (float)(n5 >> 24 & 0xFF) / 255.0f;
        float f3 = (float)(n5 >> 16 & 0xFF) / 255.0f;
        float f4 = (float)(n5 >> 8 & 0xFF) / 255.0f;
        float f5 = (float)(n5 & 0xFF) / 255.0f;
        float f6 = (float)(n6 >> 24 & 0xFF) / 255.0f;
        float f7 = (float)(n6 >> 16 & 0xFF) / 255.0f;
        float f8 = (float)(n6 >> 8 & 0xFF) / 255.0f;
        float f9 = (float)(n6 & 0xFF) / 255.0f;
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        C05125_db.iW.adT();
        C05125_db.iW.n(770, 771, 1, 0);
        C05125_db.iW.dg(7425);
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
        c02496_Wg.A(n3, n2, 0.0).B(f7, f8, f9, f6).endVertex();
        c02496_Wg.A(n, n2, 0.0).B(f3, f4, f5, f2).endVertex();
        c02496_Wg.A(n, n4, 0.0).B(f3, f4, f5, f2).endVertex();
        c02496_Wg.A(n3, n4, 0.0).B(f7, f8, f9, f6).endVertex();
        c02496_Wg.RI();
        C05125_db.iW.dg(7424);
        C05125_db.iW.aeb();
        C05125_db.iW.adU();
        C05125_db.iW.aen();
    }

    public void i(int n, int n2, int n3, int n4, int n5, int n6) {
        float f2 = (float)(n5 >> 24 & 0xFF) / 255.0f;
        float f3 = (float)(n5 >> 16 & 0xFF) / 255.0f;
        float f4 = (float)(n5 >> 8 & 0xFF) / 255.0f;
        float f5 = (float)(n5 & 0xFF) / 255.0f;
        float f6 = (float)(n6 >> 24 & 0xFF) / 255.0f;
        float f7 = (float)(n6 >> 16 & 0xFF) / 255.0f;
        float f8 = (float)(n6 >> 8 & 0xFF) / 255.0f;
        float f9 = (float)(n6 & 0xFF) / 255.0f;
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        C05125_db.iW.adT();
        C05125_db.iW.n(770, 771, 1, 0);
        C05125_db.iW.dg(7425);
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
        c02496_Wg.A(n3, n2, 0.0).B(f3, f4, f5, f2).endVertex();
        c02496_Wg.A(n, n2, 0.0).B(f3, f4, f5, f2).endVertex();
        c02496_Wg.A(n, n4, 0.0).B(f7, f8, f9, f6).endVertex();
        c02496_Wg.A(n3, n4, 0.0).B(f7, f8, f9, f6).endVertex();
        c02496_Wg.RI();
        C05125_db.iW.dg(7424);
        C05125_db.iW.aeb();
        C05125_db.iW.adU();
        C05125_db.iW.aen();
    }

    public void j(int n, int n2, int n3, int n4, int n5, int n6) {
        this.a(n, n2, n3, n4, n5, n6, n5, n6);
    }

    public void a(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        C05125_db.iW.adT();
        C05125_db.iW.n(770, 771, 1, 0);
        C05125_db.iW.dg(7425);
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
        c02496_Wg.A(n3, n2, 0.0).B((float)(n6 >> 16 & 0xFF) / 255.0f, (float)(n6 >> 8 & 0xFF) / 255.0f, (float)(n6 & 0xFF) / 255.0f, (float)(n6 >> 24 & 0xFF) / 255.0f).endVertex();
        c02496_Wg.A(n, n2, 0.0).B((float)(n5 >> 16 & 0xFF) / 255.0f, (float)(n5 >> 8 & 0xFF) / 255.0f, (float)(n5 & 0xFF) / 255.0f, (float)(n5 >> 24 & 0xFF) / 255.0f).endVertex();
        c02496_Wg.A(n, n4, 0.0).B((float)(n7 >> 16 & 0xFF) / 255.0f, (float)(n7 >> 8 & 0xFF) / 255.0f, (float)(n7 & 0xFF) / 255.0f, (float)(n7 >> 24 & 0xFF) / 255.0f).endVertex();
        c02496_Wg.A(n3, n4, 0.0).B((float)(n8 >> 16 & 0xFF) / 255.0f, (float)(n8 >> 8 & 0xFF) / 255.0f, (float)(n8 & 0xFF) / 255.0f, (float)(n8 >> 24 & 0xFF) / 255.0f).endVertex();
        c02496_Wg.RI();
        C05125_db.iW.dg(7424);
        C05125_db.iW.aeb();
        C05125_db.iW.adU();
        C05125_db.iW.aen();
    }

    public void a(double d2, double d3, float f2, float f3, float f4, float f5, float f6, float f7) {
        float f8 = 1.0f / f6;
        float f9 = 1.0f / f7;
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX);
        c02496_Wg.A(d2, d3 + (double)f5, 0.0).b(f2 * f8, (f3 + f5) * f9).endVertex();
        c02496_Wg.A(d2 + (double)f4, d3 + (double)f5, 0.0).b((f2 + f4) * f8, (f3 + f5) * f9).endVertex();
        c02496_Wg.A(d2 + (double)f4, d3, 0.0).b((f2 + f4) * f8, f3 * f9).endVertex();
        c02496_Wg.A(d2, d3, 0.0).b(f2 * f8, f3 * f9).endVertex();
        c02496_Wg.RI();
    }

    public void a(double d2, double d3, float f2, float f3, float f4, float f5, float f6, float f7, C02797_aCO c02797_aCO, int n) {
        float f8 = 1.0f / f6;
        float f9 = 1.0f / f7;
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR_LIGHTMAP);
        C02502_Wm.a(d2, d3 + (double)f5, 0.0, f2 * f8, (f3 + f5) * f9, c02797_aCO, n);
        C02502_Wm.a(d2 + (double)f4, d3 + (double)f5, 0.0, (f2 + f4) * f8, (f3 + f5) * f9, c02797_aCO, n);
        C02502_Wm.a(d2 + (double)f4, d3, 0.0, (f2 + f4) * f8, f3 * f9, c02797_aCO, n);
        C02502_Wm.a(d2, d3, 0.0, f2 * f8, f3 * f9, c02797_aCO, n);
        c02496_Wg.RI();
    }

    private static void a(double d2, double d3, double d4, double d5, double d6, C02797_aCO c02797_aCO, int n) {
        int n2 = c02797_aCO.Ay().getAlpha();
        int n3 = C06910_W.getChromaColor(c02797_aCO.bre(), d2, d3, d4, C06910_W.O(c02797_aCO));
        C05125_db.ja.A(d2, d3, d4).b(d5, d6).p(C06910_W.getRed(n3), C06910_W.getGreen(n3), C06910_W.getBlue(n3), n2).dk(n).endVertex();
    }

    public void a(double d2, double d3, float f2, float f3, float f4, float f5, float f6, float f7, int n, int n2) {
        int n3 = C06910_W.getRed(n2);
        int n4 = C06910_W.getGreen(n2);
        int n5 = C06910_W.getBlue(n2);
        int n6 = C06910_W.getAlpha(n2);
        float f8 = 1.0f / f6;
        float f9 = 1.0f / f7;
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR_LIGHTMAP);
        c02496_Wg.A(d2, d3 + (double)f5, 0.0).b(f2 * f8, (f3 + f5) * f9).p(n3, n4, n5, n6).dk(n).endVertex();
        c02496_Wg.A(d2 + (double)f4, d3 + (double)f5, 0.0).b((f2 + f4) * f8, (f3 + f5) * f9).p(n3, n4, n5, n6).dk(n).endVertex();
        c02496_Wg.A(d2 + (double)f4, d3, 0.0).b((f2 + f4) * f8, f3 * f9).p(n3, n4, n5, n6).dk(n).endVertex();
        c02496_Wg.A(d2, d3, 0.0).b(f2 * f8, f3 * f9).p(n3, n4, n5, n6).dk(n).endVertex();
        c02496_Wg.RI();
    }

    public void c(int n, int n2, float f2, float f3, int n3, int n4, float f4, float f5) {
        float f6 = 1.0f / f4;
        float f7 = 1.0f / f5;
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX);
        c02496_Wg.A(n, n2 + n4, 0.0).b(f2 * f6, (f3 + (float)n4) * f7).endVertex();
        c02496_Wg.A(n + n3, n2 + n4, 0.0).b((f2 + (float)n3) * f6, (f3 + (float)n4) * f7).endVertex();
        c02496_Wg.A(n + n3, n2, 0.0).b((f2 + (float)n3) * f6, f3 * f7).endVertex();
        c02496_Wg.A(n, n2, 0.0).b(f2 * f6, f3 * f7).endVertex();
        c02496_Wg.RI();
    }

    public void c(int n, int n2, float f2, float f3, int n3, int n4, int n5, int n6, float f4, float f5) {
        float f6 = 1.0f / f4;
        float f7 = 1.0f / f5;
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX);
        c02496_Wg.A(n, n2 + n6, 0.0).b(f2 * f6, (double)n4 * (double)f7).endVertex();
        c02496_Wg.A(n + n5, n2 + n6, 0.0).b((float)n3 * f6, (float)n4 * f7).endVertex();
        c02496_Wg.A(n + n5, n2, 0.0).b((float)n3 * f6, f3 * f7).endVertex();
        c02496_Wg.A(n, n2, 0.0).b(f2 * f6, f3 * f7).endVertex();
        c02496_Wg.RI();
    }

    public void a(double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        double d10 = 1.0 / d8;
        double d11 = 1.0 / d9;
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX);
        c02496_Wg.A(d2, d3 + d7, 0.0).b(d4 * d10, (d5 + d7) * d11).endVertex();
        c02496_Wg.A(d2 + d6, d3 + d7, 0.0).b((d4 + d6) * d10, (d5 + d7) * d11).endVertex();
        c02496_Wg.A(d2 + d6, d3, 0.0).b((d4 + d6) * d10, d5 * d11).endVertex();
        c02496_Wg.A(d2, d3, 0.0).b(d4 * d10, d5 * d11).endVertex();
        c02496_Wg.RI();
    }

    public void a(double d2, double d3, double d4, double d5, int n) {
        double d6;
        if (d2 < d4) {
            d6 = d2;
            d2 = d4;
            d4 = d6;
        }
        if (d3 < d5) {
            d6 = d3;
            d3 = d5;
            d5 = d6;
        }
        float f2 = (float)(n >> 24 & 0xFF) / 255.0f;
        float f3 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f4 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f5 = (float)(n & 0xFF) / 255.0f;
        C02496_Wg c02496_Wg = C05125_db.ja;
        C05125_db.iW.aea();
        C05125_db.iW.aeo();
        C05125_db.iW.n(770, 771, 1, 0);
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
        c02496_Wg.A(d2, d5, 0.0).B(f3, f4, f5, f2).endVertex();
        c02496_Wg.A(d4, d5, 0.0).B(f3, f4, f5, f2).endVertex();
        c02496_Wg.A(d4, d3, 0.0).B(f3, f4, f5, f2).endVertex();
        c02496_Wg.A(d2, d3, 0.0).B(f3, f4, f5, f2).endVertex();
        c02496_Wg.RI();
        C05125_db.iW.aen();
        C05125_db.iW.aeb();
    }

    public void a(double d2, double d3, double d4, double d5, C02797_aCO c02797_aCO) {
        int n;
        int n2;
        int n3;
        int n4;
        double d6;
        if (c02797_aCO.bqV() != C02797_aCO.N03726_a.CHROMA && c02797_aCO.bqV() != C02797_aCO.N03726_a.GRADIENT) {
            this.a(d2, d3, d4, d5, c02797_aCO.brd());
            return;
        }
        if (d2 < d4) {
            d6 = d2;
            d2 = d4;
            d4 = d6;
        }
        if (d3 < d5) {
            d6 = d3;
            d3 = d5;
            d5 = d6;
        }
        if (c02797_aCO.bqV() == C02797_aCO.N03726_a.GRADIENT) {
            n4 = c02797_aCO.a(C02797_aCO.N03727_b.TOP_LEFT, (float)d2, (float)d3, (float)d4 - (float)d2, (float)d5 - (float)d3);
            n3 = c02797_aCO.a(C02797_aCO.N03727_b.TOP_RIGHT, (float)d2, (float)d3, (float)d4 - (float)d2, (float)d5 - (float)d3);
            n2 = c02797_aCO.a(C02797_aCO.N03727_b.BOTTOM_RIGHT, (float)d2, (float)d3, (float)d4 - (float)d2, (float)d5 - (float)d3);
            n = c02797_aCO.a(C02797_aCO.N03727_b.BOTTOM_LEFT, (float)d2, (float)d3, (float)d4 - (float)d2, (float)d5 - (float)d3);
        } else {
            n4 = C06910_W.a(c02797_aCO.bre(), d2, d3);
            n3 = C06910_W.a(c02797_aCO.bre(), d4, d3);
            n2 = C06910_W.a(c02797_aCO.bre(), d4, d5);
            n = C06910_W.a(c02797_aCO.bre(), d2, d5);
        }
        float f2 = (float)(n4 >> 24 & 0xFF) / 255.0f;
        float f3 = (float)(n4 >> 16 & 0xFF) / 255.0f;
        float f4 = (float)(n4 >> 8 & 0xFF) / 255.0f;
        float f5 = (float)(n4 & 0xFF) / 255.0f;
        float f6 = (float)(n3 >> 24 & 0xFF) / 255.0f;
        float f7 = (float)(n3 >> 16 & 0xFF) / 255.0f;
        float f8 = (float)(n3 >> 8 & 0xFF) / 255.0f;
        float f9 = (float)(n3 & 0xFF) / 255.0f;
        float f10 = (float)(n2 >> 24 & 0xFF) / 255.0f;
        float f11 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        float f12 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        float f13 = (float)(n2 & 0xFF) / 255.0f;
        float f14 = (float)(n >> 24 & 0xFF) / 255.0f;
        float f15 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f16 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f17 = (float)(n & 0xFF) / 255.0f;
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        C05125_db.iW.n(770, 771, 1, 0);
        C05125_db.iW.dg(7425);
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
        c02496_Wg.A(d4, d3, 0.0).B(f7, f8, f9, f6).endVertex();
        c02496_Wg.A(d2, d3, 0.0).B(f3, f4, f5, f2).endVertex();
        c02496_Wg.A(d2, d5, 0.0).B(f15, f16, f17, f14).endVertex();
        c02496_Wg.A(d4, d5, 0.0).B(f11, f12, f13, f10).endVertex();
        c02496_Wg.RI();
        C05125_db.iW.dg(7424);
        C05125_db.iW.aeb();
        C05125_db.iW.aen();
    }

    public C07009_bp aft() {
        if (this.aMz == null) {
            this.aMz = new C07009_bp();
        }
        return this.aMz;
    }
}

