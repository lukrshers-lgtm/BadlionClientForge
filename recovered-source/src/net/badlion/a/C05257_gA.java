/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05259_gC;
import net.badlion.a.C05260_gD;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05299_gq;
import net.badlion.a.C05304_gv;
import net.badlion.a.C05309_h;
import net.badlion.a.C05362_i;
import net.badlion.a.C05521_l;
import net.badlion.a.C05523_lB;
import net.badlion.a.C06223_yM;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06930_aP;
import net.badlion.clientcommon.util.C06956_ap;
import net.badlion.clientcommon.util.C07047_cv;
import net.badlion.clientcommon.util.C07056_h;

public class C05257_gA {
    public static final int sH = 20;
    public static final int sI = 26;
    private static final C02474_WK sJ = C05125_db.jd.dY("blc/textures/gui/mod_editor/unlocked.png");
    private static final C02474_WK sK = C05125_db.jd.dY("blc/textures/gui/mod_editor/locked.png");
    private static final C02474_WK sL = C05125_db.jd.dY("blc/textures/gui/mod_editor/none_lockable.png");
    private final C05304_gv kE;
    private C05263_gG.N06624_a sM;

    public C05257_gA(C05304_gv c05304_gv) {
        this.kE = c05304_gv;
    }

    /*
     * WARNING - void declaration
     */
    public void D(int n, int n2) {
        void var9_22;
        C05263_gG c05263_gG;
        C06223_yM c06223_yM;
        void var9_20;
        int n3;
        int n4;
        boolean bl;
        int n5;
        BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getActiveModProfile().getBetterframesConfig();
        boolean bl2 = betterFramesConfig.getGuiDebug().isTrue();
        C05125_db.iW.aet();
        if (this.kE.mV().mP()) {
            C06930_aP.c(this.kE.mV().mQ(), this.kE.mV().mR(), n, n2, 870427184);
        }
        HashSet<C05309_h> hashSet = new HashSet<C05309_h>();
        Set<C05299_gq> set = this.kE.mV().mO();
        HashSet<C05203_f> hashSet2 = new HashSet<C05203_f>();
        for (C05299_gq object2 : set) {
            hashSet2.add(object2.mz());
        }
        int n7 = 200;
        C05263_gG.N06624_a n06624_a = C05263_gG.N06624_a.NORMAL;
        for (C05203_f c05203_f : C05125_db.getInstance().getModProfileManager().aoo().cr()) {
            void var9_12;
            C05299_gq c05299_gq;
            double d2 = c05203_f.getX();
            double d3 = c05203_f.getY();
            double d4 = c05203_f.getWidth();
            double d5 = c05203_f.getHeight();
            if (bl2 && (Double.isNaN(d2) || Double.isNaN(d3) || Double.isNaN(d4) || Double.isNaN(d5))) {
                C05125_db.badlionFontRenderer.a(0.0f, n7, (Object)((Object)C02489_WZ.RED) + "A value is NaN!", 14.0f, C07056_h.N08647_a.TITLE);
                n7 += 14;
                continue;
            }
            if (c05203_f instanceof C05309_h) {
                hashSet.add((C05309_h)c05203_f);
            }
            n5 = this.kE.mV().e(c05203_f);
            boolean bl3 = bl = this.kE.mV().mT() && this.kE.mV().e(c05203_f) && this.kE.mV().mN().size() == 1;
            if (bl && (c05299_gq = this.kE.mV().mN().iterator().next()).mC().size() > 0) {
                C05125_db.iW.aeo();
                C05125_db.iW.s(0.0f, 0.0f, 0.0f);
                for (Map.Entry entry : c05299_gq.mC().entrySet()) {
                    double d6;
                    double d7;
                    double d8;
                    double d9;
                    double d10;
                    double d11;
                    C05260_gD.N06620_a n06620_a = (C05260_gD.N06620_a)((Object)entry.getKey());
                    C05260_gD.N06620_a n06620_a2 = (C05260_gD.N06620_a)((Object)((C07047_cv)entry.getValue()).getMiddle());
                    C05259_gC c05259_gC = (C05259_gC)((C07047_cv)entry.getValue()).getLeft();
                    double d12 = (double)(n06620_a.x ? c05203_f.getX() : c05203_f.getY()) + (d11 = n06620_a.x ? (double)c05203_f.getWidth() : (double)c05203_f.getHeight()) * n06620_a.sizeMult;
                    if (Math.abs(d12 - (d10 = (n06620_a2.x ? c05259_gC.getX() : c05259_gC.getY()) + (d9 = n06620_a2.x ? c05259_gC.getWidth() : c05259_gC.getHeight()) * n06620_a2.sizeMult)) > 1.0) continue;
                    if (n06620_a.x) {
                        d8 = c05259_gC.getY() - (double)c05203_f.getY();
                        if (c05259_gC.nb()) {
                            d7 = 0.0;
                            d6 = C05125_db.minecraft.UJ();
                        } else if (d8 < 0.0) {
                            d7 = c05203_f.getY();
                            d6 = c05259_gC.getY() + c05259_gC.getHeight();
                        } else {
                            d7 = c05203_f.getY() + c05203_f.getHeight();
                            d6 = c05259_gC.getY();
                        }
                    } else {
                        d8 = c05259_gC.getX() - (double)c05203_f.getX();
                        if (c05259_gC.nb()) {
                            d7 = 0.0;
                            d6 = C05125_db.minecraft.UI();
                        } else if (d8 < 0.0) {
                            d7 = c05203_f.getX();
                            d6 = c05259_gC.getX() + c05259_gC.getWidth();
                        } else {
                            d7 = c05203_f.getX() + c05203_f.getWidth();
                            d6 = c05259_gC.getX();
                        }
                    }
                    if (d7 == d6) continue;
                    if (n06620_a.x) {
                        C05125_db.iY.a((int)d12, (int)d7, (int)d12 + 1, (int)d6, new C02797_aCO(new C06908_U(255, 0, 0, 255)));
                        continue;
                    }
                    C05125_db.iY.a((int)d7, (int)d12, (int)d6, (int)d12 + 1, new C02797_aCO(new C06908_U(255, 0, 0, 255)));
                }
                C05125_db.iW.aen();
            }
            int n6 = -1;
            if (n5 != 0) {
                C05521_l c05521_l = C05521_l.fromDisplay(d2 + d4 / 2.0, d3 + d5 / 2.0);
                float f2 = c05521_l.getWidth();
                float f3 = c05521_l.getHeight();
                float f4 = c05521_l.getQuadrantX();
                float f5 = c05521_l.getQuadrantY();
                C05125_db.iY.f((int)f4, (int)f5, (int)(f4 + f2), (int)(f5 + f3), 0x30606060);
            }
            C05125_db.iW.z(d2, d3, 0.0);
            C05125_db.iW.aet();
            C05125_db.iY.f(-1, -1, (int)d4 + 1, (int)d5 + 1, 0x33FFFFFF);
            if (n5 != 0) {
                if (set.size() == 0 || hashSet2.contains(c05203_f)) {
                    n6 = -1988048;
                } else {
                    n6 = -65536;
                    int n8 = (int)Math.round(d4 / 2.0 - 13.0);
                    int n9 = (int)Math.round(d5 / 2.0 - 13.0);
                    int n10 = 26;
                    int n11 = 26;
                    C05125_db.iW.color(1.0f, 0.0f, 0.0f, 1.0f);
                    C05125_db.iW.aea();
                    C05125_db.iW.adU();
                    C05125_db.iW.aen();
                    C05125_db.minecraft.UN().q(sL);
                    C05125_db.iY.c(n8, n9, 0.0f, 0.0f, n10, n11, n10, n11);
                }
            }
            C05125_db.iY.a(0.0, -1.0, d4, 0.0, n6);
            C05125_db.iY.a(-1.0, 0.0, 0.0, d5, n6);
            C05125_db.iY.a(d4, 0.0, d4 + 1.0, d5, n6);
            C05125_db.iY.a(0.0, d5, d4, d5 + 1.0, n6);
            C05125_db.iW.aeu();
            if (this.a(n, n2, d2, d3, d2 + d4, d3 + d5)) {
                C05263_gG.N06624_a n06624_a2 = C05263_gG.N06624_a.MOVE;
            }
            int n12 = 8;
            int n13 = 2;
            if (this.a(n, n2, d2 - (double)n12, d3 - (double)n12, d2 + (double)n12, d3 + (double)n12)) {
                n6 = -1988048;
                C05263_gG.N06624_a n06624_a3 = C05263_gG.N06624_a.NWSE_RESIZE;
            } else {
                n6 = -1;
            }
            C05125_db.iY.f(-n13, -n13, n13, n13, n6);
            if (this.a(n, n2, d2 + d4 - (double)n12, d3 - (double)n12, d2 + d4 + (double)n12, d3 + (double)n12)) {
                n6 = -1988048;
                C05263_gG.N06624_a n06624_a4 = C05263_gG.N06624_a.NESW_RESIZE;
            } else {
                n6 = -1;
            }
            C05125_db.iY.f((int)d4 - n13 + 1, -n13, (int)d4 + n13 + 1, n13, n6);
            if (this.a(n, n2, d2 - (double)n12, d3 + d5 - (double)n12, d2 + (double)n12, d3 + d5 + (double)n12)) {
                n6 = -1988048;
                C05263_gG.N06624_a n06624_a5 = C05263_gG.N06624_a.NESW_RESIZE;
            } else {
                n6 = -1;
            }
            C05125_db.iY.f(-n13, (int)d5 - n13, n13, (int)d5 + n13, n6);
            if (this.a(n, n2, d2 + d4 - (double)n12, d3 + d5 - (double)n12, d2 + d4 + (double)n12, d3 + d5 + (double)n12)) {
                n6 = -1988048;
                C05263_gG.N06624_a n06624_a6 = C05263_gG.N06624_a.NWSE_RESIZE;
            } else {
                n6 = -1;
            }
            C05125_db.iY.f((int)d4 - n13 + 1, (int)d5 - n13, (int)d4 + n13 + 1, (int)d5 + n13, n6);
            C05125_db.iW.z(-d2, -d3, 0.0);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            if (!bl2) continue;
            int n14 = (int)d2 - 200;
            int n15 = (int)d3;
            if (!c05203_f.getQuadrant().name().contains("RIGHT")) {
                n14 = (int)d2 + (int)d4 + 10;
            }
            if (c05203_f.getQuadrant().name().contains("BOTTOM")) {
                n15 -= 150;
            }
            C05125_db.badlionFontRenderer.a((float)n14, n15, "identifier: " + c05203_f.getIdentifier(), 20.0f, C07056_h.N08647_a.TITLE);
            C05125_db.badlionFontRenderer.a((float)n14, n15 += 20, "quadrant: " + c05203_f.getQuadrant().name(), 20.0f, C07056_h.N08647_a.TITLE);
            C05125_db.badlionFontRenderer.a((float)n14, n15 += 20, "x-box: " + c05203_f.getX(), 20.0f, C07056_h.N08647_a.TITLE);
            C05125_db.badlionFontRenderer.a((float)n14, n15 += 20, "y-box: " + c05203_f.getY(), 20.0f, C07056_h.N08647_a.TITLE);
            C05125_db.badlionFontRenderer.a((float)n14, n15 += 20, "x-perc: " + c05203_f.getXPercentage(), 20.0f, C07056_h.N08647_a.TITLE);
            C05125_db.badlionFontRenderer.a((float)n14, n15 += 20, "y-perc: " + c05203_f.getYPercentage(), 20.0f, C07056_h.N08647_a.TITLE);
            C05125_db.badlionFontRenderer.a((float)n14, n15 += 20, "box width " + c05203_f.getWidth(), 20.0f, C07056_h.N08647_a.TITLE);
            C05125_db.badlionFontRenderer.a((float)n14, n15 += 20, "box height: " + c05203_f.getHeight(), 20.0f, C07056_h.N08647_a.TITLE);
            C05125_db.badlionFontRenderer.a((float)n14, n15 += 20, "cursor: " + var9_12.name(), 20.0f, C07056_h.N08647_a.TITLE);
        }
        C05125_db.iW.s(0.0f, 0.0f, 100.0f);
        for (C05309_h c05309_h : hashSet) {
            if (!c05309_h.isEditable()) continue;
            int n16 = (int)c05309_h.getX();
            n4 = (int)c05309_h.getY();
            int n17 = (int)c05309_h.getWidth();
            int n18 = (int)c05309_h.getHeight();
            int n19 = n16 + n17 - 13;
            n3 = n4 - 13;
            int n20 = 26;
            int n21 = 26;
            n5 = C05125_db.minecraft.UI();
            if (n19 + n20 > n5) {
                n19 = n5 - n20;
            }
            if (n3 < 0) {
                n3 = 0;
            }
            boolean bl4 = bl = c05309_h.getBoxes().size() > 2;
            if (C06956_ap.l(n, n2, n19, n3, n20, n21)) {
                C05125_db.iY.b(n16 - 1, n4 - 1, n16 + n17 + 1, n4 + n18 + 1, new C02797_aCO(-1988048));
            }
            for (C05362_i c05362_i : c05309_h.getBoxes()) {
                int n22 = (int)c05362_i.getX();
                int n23 = (int)c05362_i.getY();
                int n24 = (int)c05362_i.getWidth();
                int n25 = (int)c05362_i.getHeight();
                int n26 = n22 + n24 / 2 - 10;
                int n27 = n23 + n25 / 2 - 10;
                int n28 = 20;
                int n29 = 20;
                int n30 = bl && C06956_ap.l(n, n2, n26, n27, n28, n29) ? -1988048 : -1;
                C05125_db.iY.b(n22, n23, n22 + n24, n23 + n25, new C02797_aCO(n30));
                if (!bl) continue;
                C05125_db.iW.color(1.0f, 1.0f, 0.5f, 1.0f);
                C05125_db.iW.aea();
                C05125_db.iW.adU();
                C05125_db.iW.aen();
                C05125_db.minecraft.UN().q(sJ);
                C05125_db.iY.c(n26, n27, 0.0f, 0.0f, n28, n29, n28, n29);
            }
            C05125_db.iW.color(1.0f, 1.0f, 0.5f, 1.0f);
            C05125_db.iW.aea();
            C05125_db.iW.adU();
            C05125_db.iW.aen();
            C05125_db.minecraft.UN().q(sJ);
            C05125_db.iY.c(n19, n3, 0.0f, 0.0f, n20, n21, n20, n21);
        }
        if (set.size() >= 2) {
            int n31;
            int n32 = Integer.MAX_VALUE;
            int n33 = Integer.MIN_VALUE;
            int n34 = Integer.MAX_VALUE;
            n4 = Integer.MIN_VALUE;
            for (C05299_gq c05299_gq : set) {
                C05203_f c05203_f = c05299_gq.mz();
                n32 = (int)Math.min((float)n32, c05203_f.getX());
                n31 = (int)Math.max((float)n31, c05203_f.getX() + c05203_f.getWidth());
                n34 = (int)Math.min((float)n34, c05203_f.getY());
                n4 = (int)Math.max((float)n4, c05203_f.getY() + c05203_f.getHeight());
            }
            int n35 = n32 + (n31 - n32) / 2 - 10;
            n3 = n34 + (n4 - n34) / 2 - 10;
            int n36 = 26;
            int n37 = 26;
            if (C06956_ap.l(n, n2, n35, n3, n36, n37)) {
                int n38 = -5383962;
                C05125_db.iY.b(n32 - 1, n34 - 1, n31 + 1, n4 + 1, new C02797_aCO(n38));
            }
            C05125_db.iW.color(0.6f, 0.9f, 1.0f, 1.0f);
            C05125_db.iW.aea();
            C05125_db.iW.adU();
            C05125_db.iW.aen();
            C05125_db.minecraft.UN().q(sK);
            C05125_db.iY.c(n35, n3, 0.0f, 0.0f, n36, n37, n36, n37);
        }
        C05125_db.iW.s(0.0f, 0.0f, -100.0f);
        if (this.kE.mV().mK().size() > 0) {
            switch (this.kE.mV().sp) {
                case TOP_LEFT: 
                case BOTTOM_RIGHT: {
                    C05263_gG.N06624_a n06624_a7 = C05263_gG.N06624_a.NWSE_RESIZE;
                    break;
                }
                case TOP_RIGHT: 
                case BOTTOM_LEFT: {
                    C05263_gG.N06624_a n06624_a8 = C05263_gG.N06624_a.NESW_RESIZE;
                }
            }
        }
        if (var9_20 == C05263_gG.N06624_a.NORMAL && (c06223_yM = C05125_db.getInstance().fI().r(C05523_lB.qS())) != null) {
            this.sM = null;
            C05263_gG.N06624_a n06624_a9 = c06223_yM.B(n, n2);
            if (n06624_a9 != null) {
                C05263_gG.N06624_a n06624_a10 = n06624_a9;
            }
        }
        if ((c05263_gG = C05125_db.getInstance().fE()) != null) {
            c05263_gG.b((C05263_gG.N06624_a)var9_22);
        }
        this.sM = var9_22;
        C05125_db.iW.aeu();
    }

    public void a(C05203_f c05203_f, int n, int n2) {
        if (!C05125_db.eX()) {
            return;
        }
        C05125_db.iW.aea();
        C05125_db.iW.adU();
        C05125_db.iW.aen();
        int n3 = this.kE.mY();
        int n4 = this.kE.mZ();
        float f2 = c05203_f.getX() + (float)n4;
        float f3 = this.kE.j(c05203_f.getY(), c05203_f.getHeight());
        if (this.a(n, n2, f2, f3, f2 + (float)n3, f3 + (float)n3)) {
            C05125_db.iW.color(0.7f, 0.7f, 0.7f, 0.5f);
        } else {
            C05125_db.iW.color(0.7f, 0.7f, 0.7f, 1.0f);
        }
        C05125_db.jl.c(C05272_gP.zf);
        C05125_db.iY.a((double)f2, (double)f3, 0.0f, 0.0f, (float)n3, (float)n3, (float)n3, (float)n3);
        f2 = c05203_f.getX() + c05203_f.getWidth() - (float)n3 - (float)n4;
        if (this.a(n, n2, f2, f3, f2 + (float)n3, f3 + (float)n3)) {
            C05125_db.iW.color(1.0f, 0.0f, 0.0f, 0.5f);
        } else {
            C05125_db.iW.color(1.0f, 0.0f, 0.0f, 1.0f);
        }
        C05125_db.jl.c(C05272_gP.zg);
        C05125_db.iY.a((double)f2, (double)f3, 0.0f, 0.0f, (float)n3, (float)n3, (float)n3, (float)n3);
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private boolean a(int n, int n2, double d2, double d3, double d4, double d5) {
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
        return (double)n > d4 && (double)n < d2 && (double)n2 > d5 && (double)n2 < d3;
    }

    public C05263_gG.N06624_a na() {
        return this.sM;
    }
}

