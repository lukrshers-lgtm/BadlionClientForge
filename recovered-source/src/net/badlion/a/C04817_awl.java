/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 *  org.joml.Vector2fc
 *  org.joml.Vector2i
 *  org.joml.Vector2ic
 */
package net.badlion.a;

import net.badlion.a.C02374_UQ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02537_XU;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03370_aNE;
import net.badlion.a.C04744_avR;
import net.badlion.a.C04813_awh;
import net.badlion.a.C04816_awk;
import net.badlion.a.C04818_awm;
import net.badlion.a.C04820_awo;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C07028_cc;
import org.joml.Vector2f;
import org.joml.Vector2fc;
import org.joml.Vector2i;
import org.joml.Vector2ic;

public class C04817_awl {
    private static final float ckb = 2.0f;
    private final C04818_awm ckc;
    private final C04744_avR ckd;
    private final C04813_awh cke;
    private final Vector2f ckf = new Vector2f();
    private final C03370_aNE ckg = new C03370_aNE(2.0f, 10.0f);
    private C02537_XU cjY;

    public C04817_awl(C04744_avR c04744_avR) {
        this.ckc = new C04818_awm(this);
        this.ckd = c04744_avR;
        this.cke = new C04813_awh(c04744_avR.bjG());
    }

    public void render(int n, int n2, int n3, int n4) {
        this.ckg.update();
        Vector2f vector2f = this.bI(n3, n4);
        Vector2f vector2f2 = this.bJ(n3, n4);
        int n5 = (int)Math.floor(vector2f.x / 16.0f / 16.0f);
        int n6 = (int)Math.floor(vector2f.y / 16.0f / 16.0f);
        int n7 = (int)Math.ceil(vector2f2.x / 16.0f / 16.0f);
        int n8 = (int)Math.ceil(vector2f2.y / 16.0f / 16.0f);
        this.cke.a(n5, n6, n7, n8, this.cjY);
        C07028_cc.V(n, n2, n3, n4);
        C05125_db.iW.aea();
        C05125_db.iW.aet();
        C04816_awk c04816_awk = new C04816_awk();
        for (int i = n5; i < n7; ++i) {
            for (int j = n6; j < n8; ++j) {
                C04820_awo c04820_awo = this.cke.a(c04816_awk.bG(i, j));
                if (c04820_awo == null || c04820_awo.isEmpty()) continue;
                Vector2f vector2f3 = new Vector2f((float)c04816_awk.bjV(), (float)c04816_awk.bjW());
                this.a(c04820_awo, vector2f3, n, n2, n3, n4);
            }
        }
        this.K(n, n2, n3, n4);
        this.ckc.L(n, n2, n3, n4);
        C05125_db.iW.aeu();
        C07028_cc.bCZ();
    }

    private void a(C04820_awo c04820_awo, Vector2f vector2f, int n, int n2, int n3, int n4) {
        Vector2f vector2f2 = new Vector2f(16.0f, 16.0f).mul(16.0f).mul(this.bjX());
        Vector2f vector2f3 = this.a((Vector2fc)vector2f, n3, n4);
        float f2 = vector2f3.x + (float)n;
        float f3 = vector2f3.y + (float)n2;
        C05125_db.iW.aen();
        C05125_db.iW.cw(c04820_awo.Da());
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX);
        c02496_Wg.A(f2, f3 + vector2f2.y, 0.0).b(0.0, 1.0).endVertex();
        c02496_Wg.A(f2 + vector2f2.x, f3 + vector2f2.y, 0.0).b(1.0, 1.0).endVertex();
        c02496_Wg.A(f2 + vector2f2.x, f3, 0.0).b(1.0, 0.0).endVertex();
        c02496_Wg.A(f2, f3, 0.0).b(0.0, 0.0).endVertex();
        c02496_Wg.RI();
    }

    private void K(int n, int n2, int n3, int n4) {
        C02797_aCO c02797_aCO = this.ckd.bjF().bjL();
        float f2 = this.ckd.bjF().bjM().floatValue();
        if (c02797_aCO.isEnabled() && c02797_aCO.getAlpha() > 0.0f) {
            float f3;
            float f4;
            float f5;
            float f6;
            float f7;
            int n5;
            Vector2f vector2f = this.bI(n3, n4);
            Vector2f vector2f2 = this.bJ(n3, n4);
            Vector2i vector2i = new Vector2i((int)Math.floor(vector2f.x / 16.0f), (int)Math.floor(vector2f.y / 16.0f));
            Vector2i vector2i2 = new Vector2i((int)Math.ceil(vector2f2.x / 16.0f), (int)Math.ceil(vector2f2.y / 16.0f));
            C06908_U c06908_U = c02797_aCO.Ay();
            int n6 = (int)Math.floor(f2 / 2.0f);
            int n7 = (int)Math.ceil(f2 / 2.0f);
            C05125_db.iW.aeo();
            C02496_Wg c02496_Wg = C05125_db.ja;
            c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
            for (n5 = vector2i.x; n5 <= vector2i2.x; ++n5) {
                f7 = ((float)(n5 * 16) - vector2f.x) * this.bjX();
                f6 = (float)n + f7 - (float)n6;
                f5 = (float)n + f7 + (float)n7;
                f4 = n2;
                f3 = n2 + n4;
                c02496_Wg.A(f6, f4, 0.0).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
                c02496_Wg.A(f6, f3, 0.0).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
                c02496_Wg.A(f5, f3, 0.0).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
                c02496_Wg.A(f5, f4, 0.0).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
            }
            for (n5 = vector2i.y; n5 <= vector2i2.y; ++n5) {
                f7 = ((float)(n5 * 16) - vector2f.y) * this.bjX();
                f6 = n;
                f5 = n + n3;
                f4 = (float)n2 + f7 - (float)n6;
                f3 = (float)n2 + f7 + (float)n7;
                c02496_Wg.A(f6, f4, 0.0).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
                c02496_Wg.A(f6, f3, 0.0).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
                c02496_Wg.A(f5, f3, 0.0).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
                c02496_Wg.A(f5, f4, 0.0).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
            }
            c02496_Wg.RI();
        }
    }

    private Vector2f bI(int n, int n2) {
        Vector2f vector2f = new Vector2f((float)n / this.bjX(), (float)n2 / this.bjX());
        return this.ckf.sub((Vector2fc)vector2f.div(2.0f, new Vector2f()), new Vector2f());
    }

    private Vector2f bJ(int n, int n2) {
        Vector2f vector2f = new Vector2f((float)n / this.bjX(), (float)n2 / this.bjX());
        return this.ckf.add((Vector2fc)vector2f.div(2.0f, new Vector2f()), new Vector2f());
    }

    public Vector2f a(Vector2fc vector2fc, int n, int n2) {
        Vector2f vector2f = this.bI(n, n2);
        Vector2f vector2f2 = new Vector2f(vector2fc.x(), vector2fc.y()).sub((Vector2fc)vector2f);
        return vector2f2.mul(this.bjX());
    }

    public Vector2f b(Vector2fc vector2fc, int n, int n2) {
        Vector2f vector2f = this.bI(n, n2);
        vector2f.add(vector2fc.x() / this.bjX(), vector2fc.y() / this.bjX());
        return vector2f;
    }

    public void a(Vector2i vector2i) {
        this.ckf.set((Vector2ic)vector2i);
    }

    public void move(int n, int n2) {
        this.ckf.add((float)(-n) / this.bjX(), (float)n2 / this.bjX());
    }

    public void dz(float f2) {
        float f3 = this.ckg.bHq().floatValue();
        float f4 = C02524_XH.v(f2, 0.3f, 10.0f);
        if (f4 != f3) {
            this.ckg.g(Float.valueOf(f4));
        }
    }

    public void d(C02537_XU c02537_XU) {
        if (this.cjY != c02537_XU) {
            this.cjY = c02537_XU;
            this.cke.clear();
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (c02537_XU == c02374_UQ.kA().anj()) {
                this.ckf.set((float)((int)c02374_UQ.lO()), (float)((int)c02374_UQ.lQ()));
            } else {
                this.ckf.set(0.0f, 0.0f);
            }
        }
    }

    public void reset() {
        this.cke.clear();
        this.ckg.h(Float.valueOf(2.0f));
        this.ckg.g(Float.valueOf(2.0f));
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        this.ckf.set(c02374_UQ.lO(), c02374_UQ.lQ());
    }

    public float bjX() {
        return this.ckg.bHp().floatValue();
    }

    public float bjY() {
        return this.ckg.bHq().floatValue();
    }

    public C04813_awh bjZ() {
        return this.cke;
    }

    public C04744_avR bka() {
        return this.ckd;
    }

    public C02537_XU bkb() {
        return this.cjY;
    }
}

