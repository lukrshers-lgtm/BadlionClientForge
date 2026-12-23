/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01841_KN;
import net.badlion.a.C01945_ML;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07028_cc;

public class C01956_MW {
    public static C01956_MW azS = new C01956_MW(0.0f, 0.0f, 0.0f, 0.0f);
    private final float azT;
    private final float azU;
    private final float azV;
    private float azW;
    private int azX;
    private int red;
    private int green;
    private int blue;

    public C01956_MW(float f2, float f3, float f4, float f5) {
        this.azT = f2;
        this.azU = f3;
        this.azV = f4;
        this.azW = f5;
    }

    public C01956_MW u(float f2, float f3, float f4, float f5) {
        if (this != azS && this.azV <= f4 && this.azW + 1.0f >= f4 && this.azT == f2 && this.azU == f3) {
            this.azW = Math.max(this.azW, f5);
            return this;
        }
        return new C01956_MW(f2, f3, f4, f5);
    }

    public void bK(float f2) {
        if (this == azS) {
            return;
        }
        this.azW += f2;
    }

    public void render(int n, int n2) {
        if (this == azS) {
            return;
        }
        C05125_db.iW.aeo();
        if (n2 == -1) {
            C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
            C05125_db.ja.A(this.azV, this.azU, 0.0).endVertex();
            C05125_db.ja.A(this.azW, this.azU, 0.0).endVertex();
            C05125_db.ja.A(this.azW, this.azT, 0.0).endVertex();
            C05125_db.ja.A(this.azV, this.azT, 0.0).endVertex();
            C05125_db.ja.RI();
        } else {
            C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_COLOR_LIGHTMAP);
            int n3 = n >> 24 & 0xFF;
            int n4 = n >> 16 & 0xFF;
            int n5 = n >> 8 & 0xFF;
            int n6 = n & 0xFF;
            C05125_db.ja.A(this.azV, this.azU, 0.0).p(n4, n5, n6, n3).dk(n2).endVertex();
            C05125_db.ja.A(this.azW, this.azU, 0.0).p(n4, n5, n6, n3).dk(n2).endVertex();
            C05125_db.ja.A(this.azW, this.azT, 0.0).p(n4, n5, n6, n3).dk(n2).endVertex();
            C05125_db.ja.A(this.azV, this.azT, 0.0).p(n4, n5, n6, n3).dk(n2).endVertex();
            C05125_db.ja.RI();
        }
        C05125_db.iW.aen();
    }

    public void setColor(int n) {
        this.azX = 255;
        this.red = n >> 16 & 0xFF;
        this.green = n >> 8 & 0xFF;
        this.blue = n & 0xFF;
    }

    public void m(int n, int n2, int n3, int n4) {
        this.azX = n;
        this.red = n2;
        this.green = n3;
        this.blue = n4;
    }

    public boolean a(C01841_KN c01841_KN, C01945_ML c01945_ML, C07028_cc.N08618_a n08618_a, float[] fArray, int n, float f2, float f3, float f4, float f5, float f6, int n2) {
        C07028_cc.N08618_a n08618_a2;
        if (this == azS) {
            return false;
        }
        float f7 = f2 + this.azV * f5;
        float f8 = f2 + this.azW * f5;
        float f9 = f3 + this.azT * f6;
        float f10 = f3 + this.azU * f6;
        int n3 = C02524_XH.cx(f7);
        int n4 = C02524_XH.cy(f8);
        int n5 = C02524_XH.cx(f9);
        int n6 = C02524_XH.cy(f10);
        C07028_cc.N08618_a n08618_a3 = n08618_a2 = n08618_a == null ? null : n08618_a.W(n3, n5, n4 - n3, n6 - n5);
        if (n08618_a2 == C07028_cc.cJf) {
            return false;
        }
        if (n08618_a2 != null) {
            boolean bl;
            boolean bl2 = n08618_a2.getX() != n3;
            boolean bl3 = n08618_a2.getWidth() != n4 - n3;
            boolean bl4 = n08618_a2.getY() != n5;
            boolean bl5 = bl = n08618_a2.getHeight() != n6 - n5;
            if (bl2 || bl4 || bl3 || bl) {
                f7 = n08618_a2.getX();
                f9 = n08618_a2.getY();
                f8 = f7 + (float)n08618_a2.getWidth();
                f10 = f9 + (float)n08618_a2.getHeight();
            }
        }
        n *= c01841_KN.Lx() ? 54 : 36;
        float f11 = (float)this.azX / 255.0f;
        float f12 = (float)this.red / 255.0f;
        float f13 = (float)this.green / 255.0f;
        float f14 = (float)this.blue / 255.0f;
        float f15 = c01945_ML.Pt() + 0.5f;
        float f16 = c01945_ML.Pt() + (float)c01945_ML.Ps().PU() - 0.5f;
        float f17 = c01945_ML.Pu() + 0.5f;
        float f18 = c01945_ML.Pu() + (float)c01945_ML.Ps().PV() - 0.5f;
        f15 /= (float)n2;
        f16 /= (float)n2;
        f17 /= (float)n2;
        f18 /= (float)n2;
        fArray[n++] = f7;
        fArray[n++] = f10;
        fArray[n++] = f4;
        fArray[n++] = f15;
        fArray[n++] = f17;
        fArray[n++] = f12;
        fArray[n++] = f13;
        fArray[n++] = f14;
        fArray[n++] = f11;
        fArray[n++] = f8;
        fArray[n++] = f10;
        fArray[n++] = f4;
        fArray[n++] = f16;
        fArray[n++] = f17;
        fArray[n++] = f12;
        fArray[n++] = f13;
        fArray[n++] = f14;
        fArray[n++] = f11;
        fArray[n++] = f8;
        fArray[n++] = f9;
        fArray[n++] = f4;
        fArray[n++] = f16;
        fArray[n++] = f18;
        fArray[n++] = f12;
        fArray[n++] = f13;
        fArray[n++] = f14;
        fArray[n++] = f11;
        if (c01841_KN.Lx()) {
            fArray[n++] = f8;
            fArray[n++] = f9;
            fArray[n++] = f4;
            fArray[n++] = f16;
            fArray[n++] = f18;
            fArray[n++] = f12;
            fArray[n++] = f13;
            fArray[n++] = f14;
            fArray[n++] = f11;
        }
        fArray[n++] = f7;
        fArray[n++] = f9;
        fArray[n++] = f4;
        fArray[n++] = f15;
        fArray[n++] = f18;
        fArray[n++] = f12;
        fArray[n++] = f13;
        fArray[n++] = f14;
        fArray[n++] = f11;
        if (c01841_KN.Lx()) {
            fArray[n++] = f7;
            fArray[n++] = f10;
            fArray[n++] = f4;
            fArray[n++] = f15;
            fArray[n++] = f17;
            fArray[n++] = f12;
            fArray[n++] = f13;
            fArray[n++] = f14;
            fArray[n] = f11;
        }
        return true;
    }
}

