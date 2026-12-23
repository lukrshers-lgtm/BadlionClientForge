/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02457_Vu;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04528_arN;
import net.badlion.a.C05125_db;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class C04527_arM {
    private transient ArrayList<C02367_UJ> bUg = new ArrayList();
    private transient boolean bUh = true;
    private transient boolean bUi = false;
    private transient int bUj = -1;
    private transient int bUk = -1;
    private transient int bUl = -1;
    private transient int bUm = -1;
    private transient boolean bUn = false;

    public void tick() {
        C02367_UJ c02367_UJ;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null || c02374_UQ == null) {
            return;
        }
        int n = this.gD((int)c02374_UQ.lO());
        int n2 = this.gD((int)c02374_UQ.lQ());
        if (!this.bUg.isEmpty() && this.aZv() && this.bUi && (c02367_UJ = this.bUg.get(0)).isDead()) {
            this.aZt();
        }
        if (n != this.bUl || n2 != this.bUm || this.bUn) {
            this.aZu();
            this.bUn = false;
        }
        this.bUl = n;
        this.bUm = n2;
    }

    public void aZt() {
        this.bUn = true;
    }

    public void aZu() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null || c02374_UQ == null) {
            return;
        }
        int n = this.gD((int)c02374_UQ.lO());
        int n2 = this.gD((int)c02374_UQ.lQ());
        this.c(c02599_Yd, c02374_UQ);
        if (!this.bUi) {
            this.bUl = n;
            this.bUm = n2;
            return;
        }
        boolean bl = !this.bUg.isEmpty();
        this.bUg.clear();
        for (C02367_UJ c02367_UJ : c02599_Yd.getEntities()) {
            if (!c02367_UJ.WU() || !this.W(c02367_UJ) || c02367_UJ.isDead()) continue;
            this.bUg.add(c02367_UJ);
        }
        Collections.sort(this.bUg, new C04528_arN(this));
        if (this.bUg.isEmpty() && bl && n == this.bUj && n2 == this.bUk) {
            C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
            c04083_ait.aDj().aXq();
        }
    }

    public void cM(float f2) {
        if (this.bUg.size() > 0 && this.aZv() && this.bUi) {
            C02367_UJ c02367_UJ = this.bUg.get(0);
            this.a(c02367_UJ, f2, this.aZw(), this.bUh ? "Biggest" : "Smallest", this.aZw());
            if (this.aZy() || this.bUg.size() == 1) {
                return;
            }
            this.a(this.bUg.get(1), f2, this.aZx(), "", this.aZx());
            C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
            if (c04083_ait.blazeSolverRenderLine.isTrue()) {
                this.a(this.bUg.get(0), this.bUg.get(1), this.aZw());
            }
            if (this.bUg.size() == 2) {
                return;
            }
            if (c04083_ait.blazeSolverRenderLine.isTrue()) {
                this.a(this.bUg.get(1), this.bUg.get(2), this.aZx());
            }
        }
    }

    private void c(C02599_Yd c02599_Yd, C02374_UQ c02374_UQ) {
        C02554_Xl c02554_Xl;
        int n = this.gD((int)c02374_UQ.lO()) + 17 - 43 + 8;
        int n2 = this.gD((int)c02374_UQ.lQ()) + 16 - 43 + 8;
        int n3 = 18;
        int n4 = 68;
        C02554_Xl c02554_Xl2 = C05125_db.minecraft.Vs().T(n, n3, n2);
        if (c02599_Yd.k(c02554_Xl2).alX().aks()) {
            this.bUh = true;
            this.bUi = true;
            this.bUj = this.gD((int)c02374_UQ.lO());
            this.bUk = this.gD((int)c02374_UQ.lQ());
        }
        if (c02599_Yd.k(c02554_Xl = C05125_db.minecraft.Vs().T(n, n4, n2)).alX().aks()) {
            this.bUh = false;
            this.bUi = true;
            this.bUj = this.gD((int)c02374_UQ.lO());
            this.bUk = this.gD((int)c02374_UQ.lQ());
        }
    }

    private void a(C02367_UJ c02367_UJ, float f2, C02797_aCO c02797_aCO, String string, C02797_aCO c02797_aCO2) {
        boolean bl;
        C02496_Wg c02496_Wg = C05125_db.ja;
        double d2 = c02367_UJ.Xy() + (c02367_UJ.lO() - c02367_UJ.Xy()) * (double)f2;
        double d3 = c02367_UJ.Xz() + (c02367_UJ.lP() - c02367_UJ.Xz()) * (double)f2;
        double d4 = c02367_UJ.XA() + (c02367_UJ.lQ() - c02367_UJ.XA()) * (double)f2;
        Vector3dc vector3dc = C05125_db.ja.aff();
        double d5 = vector3dc.x();
        double d6 = vector3dc.y();
        double d7 = vector3dc.z();
        float f3 = 2.0f;
        float f4 = (float)(d2 - 0.5 - d5);
        float f5 = (float)(d2 + 0.5 - d5);
        float f6 = (float)(d3 - d6);
        float f7 = (float)(d3 + (double)f3 - d6);
        float f8 = (float)(d4 - 0.5 - d7);
        float f9 = (float)(d4 + 0.5 - d7);
        int n = (int)(c02797_aCO.bra() * 255.0f);
        int n2 = (int)(c02797_aCO.brb() * 255.0f);
        int n3 = (int)(c02797_aCO.brc() * 255.0f);
        int n4 = (int)(c02797_aCO.getAlpha() * 255.0f);
        C05125_db.iW.aeo();
        C05125_db.iW.adT();
        C05125_db.iW.aek();
        boolean bl2 = bl = this.aZz() == N05735_a.OUTLINE;
        if (bl) {
            C05125_db.iW.ci(5.0f);
            GL11.glPolygonMode((int)1032, (int)6913);
        }
        C05125_db.iW.adY();
        C05125_db.iW.dM(false);
        C05125_db.iW.aeb();
        this.a(c02496_Wg, f4, f5, f6, f7, f8, f9, n, n2, n3, n4);
        if (bl) {
            C05125_db.iW.ci(1.0f);
            GL11.glPolygonMode((int)1032, (int)6914);
        }
        if (!this.aZy() && !string.equals("")) {
            this.a(c02367_UJ.lO(), c02367_UJ.lP() + (double)f3, c02367_UJ.lQ(), string, c02797_aCO2);
        }
        C05125_db.iW.adZ();
        C05125_db.iW.dM(true);
        C05125_db.iW.adU();
        C05125_db.iW.aej();
        C05125_db.iW.aen();
    }

    private void a(C02367_UJ c02367_UJ, C02367_UJ c02367_UJ2, C02797_aCO c02797_aCO) {
        Vector3dc vector3dc = C05125_db.ja.aff();
        double d2 = vector3dc.x();
        double d3 = vector3dc.y();
        double d4 = vector3dc.z();
        int n = (int)(c02797_aCO.bra() * 255.0f);
        int n2 = (int)(c02797_aCO.brb() * 255.0f);
        int n3 = (int)(c02797_aCO.brc() * 255.0f);
        int n4 = (int)(c02797_aCO.getAlpha() * 255.0f);
        double d5 = c02367_UJ.lO() - d2;
        double d6 = c02367_UJ.lP() - d3 + 0.5;
        double d7 = c02367_UJ.lQ() - d4;
        double d8 = c02367_UJ2.lO() - d2;
        double d9 = c02367_UJ2.lP() - d3 + 0.5;
        double d10 = c02367_UJ2.lQ() - d4;
        C02496_Wg c02496_Wg = C05125_db.ja;
        C05125_db.iW.aeo();
        C05125_db.iW.adT();
        C05125_db.iW.aek();
        C05125_db.iW.ci(5.0f);
        GL11.glPolygonMode((int)1032, (int)6913);
        C05125_db.iW.adY();
        C05125_db.iW.dM(false);
        C05125_db.iW.aeb();
        c02496_Wg.a(1, C02496_Wg.N03373_a.POSITION_COLOR);
        c02496_Wg.A(d5, d6, d7).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(d8, d9, d10).p(n, n2, n3, n4).endVertex();
        c02496_Wg.RI();
        C05125_db.iW.ci(1.0f);
        GL11.glPolygonMode((int)1032, (int)6914);
        C05125_db.iW.adZ();
        C05125_db.iW.dM(true);
        C05125_db.iW.adU();
        C05125_db.iW.aej();
        C05125_db.iW.aen();
    }

    private void a(double d2, double d3, double d4, String string, C02797_aCO c02797_aCO) {
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        C02457_Vu c02457_Vu = C05125_db.minecraft.UP();
        int n = c02457_Vu.cq(string) / 2;
        double d5 = d2 - c02460_Vx.act();
        double d6 = d3 - c02460_Vx.acu();
        double d7 = d4 - c02460_Vx.acv();
        float f2 = -c02460_Vx.getPlayerViewY();
        float f3 = c02460_Vx.getPlayerViewX();
        float f4 = 180.0f;
        C05125_db.iW.aet();
        C05125_db.iW.aen();
        C05125_db.iW.z(d5, d6 + 1.0, d7);
        C05125_db.iW.A(f2, 0.0f, 1.0f, 0.0f);
        C05125_db.iW.A(f3, 1.0f, 0.0f, 0.0f);
        C05125_db.iW.A(f4, 0.0f, 0.0f, 1.0f);
        C05125_db.iW.r(0.05f, 0.05f, 0.05f);
        C05125_db.iW.adZ();
        c02457_Vu.a(string, -n, 0, c02797_aCO, true, false);
        C05125_db.iW.dM(true);
        C05125_db.iW.aeb();
        C05125_db.iW.aeu();
    }

    private void a(C02496_Wg c02496_Wg, float f2, float f3, float f4, float f5, float f6, float f7, int n, int n2, int n3, int n4) {
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
        c02496_Wg.A(f2, f4, f7).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f2, f5, f7).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f3, f5, f7).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f3, f4, f7).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f2, f5, f6).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f2, f4, f6).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f3, f4, f6).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f3, f5, f6).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f3, f5, f6).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f3, f4, f6).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f3, f4, f7).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f3, f5, f7).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f2, f4, f7).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f2, f4, f6).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f2, f5, f6).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f2, f5, f7).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f3, f5, f6).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f3, f5, f7).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f2, f5, f7).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f2, f5, f6).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f3, f4, f6).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f3, f4, f7).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f2, f4, f7).p(n, n2, n3, n4).endVertex();
        c02496_Wg.A(f2, f4, f6).p(n, n2, n3, n4).endVertex();
        c02496_Wg.RI();
    }

    private int gD(int n) {
        return (int)Math.floor((n + 8) / 32) * 32 - 8;
    }

    private boolean aZv() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return false;
        }
        return this.W(c02374_UQ);
    }

    private boolean W(C02367_UJ c02367_UJ) {
        int n = this.gD((int)c02367_UJ.lO());
        int n2 = this.gD((int)c02367_UJ.lQ());
        return n == this.bUj && n2 == this.bUk;
    }

    private C02797_aCO aZw() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.blazeLargeTextColor;
    }

    private C02797_aCO aZx() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.blazeSmallTextColor;
    }

    private boolean aZy() {
        return C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().blazeSolverSimpleMode.booleanValue();
    }

    private N05735_a aZz() {
        return C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().blazeSolverMode;
    }

    public void reset() {
        this.bUg = new ArrayList();
        this.bUh = true;
        this.bUi = false;
        this.bUj = -1;
        this.bUk = -1;
        this.bUl = -1;
        this.bUm = -1;
    }

    static /* synthetic */ boolean a(C04527_arM c04527_arM) {
        return c04527_arM.bUh;
    }

    public static enum N05735_a {
        OUTLINE,
        CUBE;

    }
}

