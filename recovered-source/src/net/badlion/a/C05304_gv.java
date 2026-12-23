/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02027_No;
import net.badlion.a.C02031_Ns;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05245_fp;
import net.badlion.a.C05257_gA;
import net.badlion.a.C05259_gC;
import net.badlion.a.C05260_gD;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05297_go;
import net.badlion.a.C05299_gq;
import net.badlion.a.C05301_gs;
import net.badlion.a.C05302_gt;
import net.badlion.a.C05306_gx;
import net.badlion.a.C05525_lD;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.clientcommon.util.C07027_cb;
import net.badlion.clientcommon.util.C07047_cv;
import net.badlion.clientcommon.util.C07056_h;
import net.badlion.clientcommon.util.Pair;
import org.lwjgl.opengl.GL11;

public class C05304_gv {
    private static final C05260_gD.N06620_a[] sy = C05260_gD.N06620_a.values();
    private boolean sz = false;
    private C05297_go sA = new C05297_go();
    private final C05257_gA sB = new C05257_gA(this);
    private final C05302_gt sC = new C05302_gt(this);
    private final C05306_gx sD = new C05306_gx(this);

    public void open() {
        this.sz = true;
        C05125_db.getInstance().fn().a(C02027_No.CLIENT_OPEN_MENU, new C02031_Ns("Edit Gui").Qr());
    }

    public void close() {
        C05125_db.getInstance().fD().mV().t(C05125_db.minecraft.kY(), C05125_db.minecraft.kZ());
        boolean bl = this.sz;
        this.sz = false;
        if (bl) {
            C05125_db.getInstance().getModProfileManager().aof();
            C05263_gG c05263_gG = C05125_db.getInstance().fE();
            if (c05263_gG != null) {
                c05263_gG.cL();
            }
        }
        this.sC.mM();
    }

    public void a(C05245_fp c05245_fp) {
        this.sD.a(c05245_fp);
    }

    public void render() {
        int n = C06227_yQ.aD(C05125_db.minecraft.kY());
        int n2 = C06227_yQ.aE(C05125_db.minecraft.UH() - C05125_db.minecraft.kZ());
        double d2 = 2.0 / (double)C07027_cb.bCU() * 0.5;
        C05125_db.iW.aet();
        C05125_db.iW.y(d2, d2, 1.0);
        C05125_db.iW.s(0.0f, 0.0f, -30.0f);
        this.mV().r(n, n2);
        C05125_db.iW.aea();
        C05525_lD c05525_lD = C05125_db.getInstance().fI().r(C05525_lD.class);
        if (c05525_lD == null) {
            C05125_db.iY.f(0, 0, C05125_db.minecraft.UI(), C05125_db.minecraft.UJ(), -1728053248);
        }
        this.sB.D(n, n2);
        if (C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getGuiDebug().booleanValue()) {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.badlionFontRenderer.a(0.0f, 0.0f, "mX: " + C06227_yQ.aD(C05125_db.minecraft.kY()), 12.0f, C07056_h.N08647_a.TITLE);
            C05125_db.badlionFontRenderer.a(0.0f, 12.0f, "mY: " + C06227_yQ.aE(C05125_db.minecraft.UH() - C05125_db.minecraft.kZ()), 12.0f, C07056_h.N08647_a.TITLE);
            C05125_db.badlionFontRenderer.a(0.0f, 24.0f, "width: " + C05125_db.minecraft.UI(), 12.0f, C07056_h.N08647_a.TITLE);
            C05125_db.badlionFontRenderer.a(0.0f, 36.0f, "height: " + C05125_db.minecraft.UJ(), 12.0f, C07056_h.N08647_a.TITLE);
            C05125_db.badlionFontRenderer.a(0.0f, 48.0f, "scale: " + C07027_cb.bCU(), 12.0f, C07056_h.N08647_a.TITLE);
            C05125_db.badlionFontRenderer.a(0.0f, 72.0f, "resize corner: " + (this.mV().sp != null ? this.mV().sp.name() : "null"), 12.0f, C07056_h.N08647_a.TITLE);
            C05125_db.badlionFontRenderer.a(0.0f, 84.0f, "Mouse Down: " + C05125_db.minecraft.cG(0), 12.0f, C07056_h.N08647_a.TITLE);
            int n3 = 0;
            for (C05299_gq c05299_gq : this.mV().mN()) {
                C05125_db.badlionFontRenderer.a(0.0f, 84 + 12 * ++n3, "--DraggedMod: " + c05299_gq.mz().getClass().getName(), 12.0f, C07056_h.N08647_a.TITLE);
            }
        }
        C05125_db.iW.aeu();
    }

    private void mU() {
        int n;
        GL11.glLineWidth((float)1.0f);
        C05125_db.iW.color(1.0f, 0.0f, 0.0f, 1.0f);
        int n2 = 4;
        double d2 = (double)C05125_db.minecraft.UI() / (double)n2;
        double d3 = (double)C05125_db.minecraft.UJ() / (double)n2;
        C05125_db.ja.a(1, C02496_Wg.N03373_a.POSITION);
        for (n = 1; n <= n2; ++n) {
            C05125_db.ja.A((double)n * d2, 0.0, 0.0).endVertex();
            C05125_db.ja.A((double)n * d2, C05125_db.minecraft.UJ(), 0.0).endVertex();
        }
        for (n = 1; n <= n2; ++n) {
            C05125_db.ja.A(0.0, (double)n * d3, 0.0).endVertex();
            C05125_db.ja.A(C05125_db.minecraft.UI(), (double)n * d3, 0.0).endVertex();
        }
        C05125_db.ja.RI();
    }

    public void y(int n, int n2) {
        for (C05299_gq c05299_gq : this.mV().mN()) {
            Object object;
            double d2 = n;
            double d3 = n2;
            d2 += c05299_gq.mA();
            d3 += c05299_gq.mB();
            d2 = Math.min(Math.max(d2, 0.0), (double)C05125_db.minecraft.UI());
            d3 = Math.min(Math.max(d3, 0.0), (double)C05125_db.minecraft.UJ());
            if (this.mV().mN().size() == 1 && C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getSnapFitting().isTrue()) {
                object = this.a(c05299_gq, d2, d3);
                d2 = (Double)((Pair)object).getA();
                d3 = (Double)((Pair)object).getB();
            }
            if ((object = c05299_gq.mz()) != null) {
                this.mV().a((C05203_f)object, d2, d3);
            }
            for (C05203_f c05203_f : c05299_gq.mD()) {
                this.sC.d(c05203_f);
            }
        }
    }

    public Pair<Double, Double> a(C05299_gq c05299_gq, double d2, double d3) {
        return this.a(c05299_gq, d2, d3, sy);
    }

    public Pair<Double, Double> a(C05299_gq c05299_gq, double d2, double d3, C05260_gD.N06620_a[] n06620_aArray) {
        double d4;
        double d5 = c05299_gq.mz().getWidth();
        double d6 = c05299_gq.mz().getHeight();
        HashMap<C05260_gD.N06620_a, C07047_cv<C05259_gC, C05260_gD.N06620_a, Double>> hashMap = new HashMap<C05260_gD.N06620_a, C07047_cv<C05259_gC, C05260_gD.N06620_a, Double>>();
        int n = 4;
        C05301_gs c05301_gs = new C05301_gs(d2, d3, d5, d6);
        int n2 = C05125_db.minecraft.UI();
        int n3 = C05125_db.minecraft.UJ();
        int n4 = (int)((float)n3 / 2.0f);
        int n5 = (int)((float)n2 / 2.0f);
        for (C05260_gD.N06620_a object : C05260_gD.N06620_a.values()) {
            C07047_cv c07047_cv;
            double d7;
            double d8;
            double d9;
            if (object == C05260_gD.N06620_a.NONE || !((d9 = Math.abs((d8 = (object.x ? c05301_gs.mG() : c05301_gs.mH()) + (d7 = object.x ? d5 : d6) * object.sizeMult) - (double)(object.x ? n5 : n4))) <= (double)n) || (c07047_cv = (C07047_cv)hashMap.get((Object)object)) != null && !(d9 < (Double)c07047_cv.getRight())) continue;
            hashMap.put(object, C07047_cv.b(new C05259_gC(n5, n4, n2, n3, true), object.x ? C05260_gD.N06620_a.LEFT : C05260_gD.N06620_a.TOP, d9));
        }
        for (C05203_f c05203_f : C05125_db.getInstance().getModProfileManager().aoo().cr()) {
            C05301_gs c05301_gs2 = new C05301_gs(c05203_f);
            if (c05301_gs2.a(c05301_gs) || c05203_f.equals(c05299_gq.mz())) continue;
            for (C05260_gD.N06620_a n06620_a : n06620_aArray) {
                C07047_cv c07047_cv;
                double d10;
                if (n06620_a == C05260_gD.N06620_a.NONE) continue;
                d4 = n06620_a.x ? d5 : d6;
                double d11 = (n06620_a.x ? c05301_gs.mG() : c05301_gs.mH()) + d4 * n06620_a.sizeMult;
                if (n06620_a != C05260_gD.N06620_a.CENTER_HORIZONTAL && n06620_a != C05260_gD.N06620_a.CENTER_VERTICAL && (d10 = Math.abs(d11 - (n06620_a.x ? c05301_gs2.mG() : c05301_gs2.mH()))) <= (double)n) {
                    c07047_cv = (C07047_cv)hashMap.get((Object)n06620_a);
                    if (this.c(n06620_a.x ? c05301_gs.mH() : c05301_gs.mG(), n06620_a.x ? c05301_gs.mF() : c05301_gs.mI(), n06620_a.x ? c05301_gs2.mH() : c05301_gs2.mG(), n06620_a.x ? c05301_gs2.mF() : c05301_gs2.mI())) {
                        d10 = -1.0;
                    }
                    if (c07047_cv == null || d10 < (Double)c07047_cv.getRight()) {
                        hashMap.put(n06620_a, C07047_cv.b(new C05259_gC(c05203_f), n06620_a.x ? C05260_gD.N06620_a.LEFT : C05260_gD.N06620_a.TOP, d10));
                    }
                }
                if (n06620_a != C05260_gD.N06620_a.TOP && n06620_a != C05260_gD.N06620_a.BOTTOM && n06620_a != C05260_gD.N06620_a.LEFT && n06620_a != C05260_gD.N06620_a.RIGHT && (d10 = Math.abs(d11 - (n06620_a.x ? c05301_gs2.getCenterX() : c05301_gs2.getCenterY()))) <= (double)n && ((c07047_cv = (C07047_cv)hashMap.get((Object)n06620_a)) == null || d10 < (Double)c07047_cv.getRight())) {
                    hashMap.put(n06620_a, C07047_cv.b(new C05259_gC(c05203_f), n06620_a.x ? C05260_gD.N06620_a.CENTER_VERTICAL : C05260_gD.N06620_a.CENTER_HORIZONTAL, d10));
                }
                if (n06620_a == C05260_gD.N06620_a.CENTER_HORIZONTAL || n06620_a == C05260_gD.N06620_a.CENTER_VERTICAL || !((d10 = Math.abs(d11 - (n06620_a.x ? c05301_gs2.mI() : c05301_gs2.mF()))) <= (double)n)) continue;
                c07047_cv = (C07047_cv)hashMap.get((Object)n06620_a);
                if (this.c(n06620_a.x ? c05301_gs.mH() : c05301_gs.mG(), n06620_a.x ? c05301_gs.mF() : c05301_gs.mI(), n06620_a.x ? c05301_gs2.mH() : c05301_gs2.mG(), n06620_a.x ? c05301_gs2.mF() : c05301_gs2.mI())) {
                    d10 = -1.0;
                }
                if (c07047_cv != null && !(d10 < (Double)c07047_cv.getRight())) continue;
                hashMap.put(n06620_a, C07047_cv.b(new C05259_gC(c05203_f), n06620_a.x ? C05260_gD.N06620_a.RIGHT : C05260_gD.N06620_a.BOTTOM, d10));
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            C05260_gD.N06620_a n06620_a = (C05260_gD.N06620_a)((Object)entry.getKey());
            C05260_gD.N06620_a n06620_a2 = (C05260_gD.N06620_a)((Object)((C07047_cv)entry.getValue()).getMiddle());
            C05259_gC c05259_gC = (C05259_gC)((C07047_cv)entry.getValue()).getLeft();
            double d12 = n06620_a2.x ? c05259_gC.getWidth() : c05259_gC.getHeight();
            d4 = (n06620_a2.x ? c05259_gC.getX() : c05259_gC.getY()) + d12 * n06620_a2.sizeMult;
            if (n06620_a.sizeMult == 0.0) {
                if (n06620_a.x) {
                    d2 = d4;
                    continue;
                }
                d3 = d4;
                continue;
            }
            if (n06620_a.sizeMult == 0.5) {
                if (n06620_a.x) {
                    d2 = d4 - d5 * 0.5;
                    continue;
                }
                d3 = d4 - d6 * 0.5;
                continue;
            }
            if (n06620_a.sizeMult != 1.0) continue;
            if (n06620_a.x) {
                d2 = d4 - d5;
                continue;
            }
            d3 = d4 - d6;
        }
        c05299_gq.e(hashMap);
        return new Pair<Double, Double>(d2, d3);
    }

    public C05302_gt mV() {
        return this.sC;
    }

    public C05257_gA mW() {
        return this.sB;
    }

    public boolean shouldRender() {
        return this.sz;
    }

    public boolean isOpen() {
        C06223_yM c06223_yM = C05125_db.getInstance().fI().Ac();
        boolean bl = C05125_db.eX() && c06223_yM != null && c06223_yM.zN();
        return this.sz || bl;
    }

    public C05297_go mX() {
        return this.sA;
    }

    public void a(C05297_go c05297_go) {
        this.sA = c05297_go;
    }

    private boolean c(double d2, double d3, double d4, double d5) {
        double d6 = d3 - d2;
        double d7 = 1.0;
        if (Math.abs(d2 - d4) <= d7) {
            return true;
        }
        if (Math.abs(d3 - d5) <= d7) {
            return true;
        }
        if (d4 - d2 > d7 && d4 - d2 < d6 + d7) {
            return true;
        }
        if (d5 - d3 < d7 && Math.abs(d5 - d3) < d6 + d7) {
            return true;
        }
        return d4 - d2 < d7 && d5 - d3 > d7;
    }

    public float j(float f2, float f3) {
        int n = this.mZ();
        int n2 = this.mY();
        return f2 + f3 - (float)n2 - (float)n;
    }

    public int mY() {
        return 16;
    }

    public int mZ() {
        return 4;
    }
}

