/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02797_aCO;
import net.badlion.a.C03370_aNE;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05299_gq;
import net.badlion.a.C05304_gv;
import net.badlion.a.C05523_lB;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06227_yQ;
import net.badlion.clientcommon.util.C06956_ap;

public class C05308_gz {
    private final C03370_aNE sE = new C03370_aNE(0.0f, 5.0f);
    private final C02797_aCO sF = new C02797_aCO(-1);
    private boolean enabled = true;
    private C05203_f sG;

    public void z(int n, int n2) {
        if (!this.enabled) {
            return;
        }
        if (this.sG != null) {
            C05656_nc c05656_nc;
            double d2 = this.sG.getX();
            double d3 = this.sG.getY();
            C05102_dE c05102_dE = C05125_db.getInstance().fu();
            c05102_dE.ia().setValue(true);
            C05125_db.getInstance().fI().l(C05523_lB.qS());
            C05125_db.getInstance().fD().mV().a(new C05299_gq(this.sG, -((double)n - d2), -((double)n2 - d3)));
            C05304_gv c05304_gv = C05125_db.getInstance().fD();
            if (c05304_gv.mV().v(n, n2) && (c05656_nc = C05125_db.getInstance().fI().r(C05656_nc.rb())) != null) {
                if (c05656_nc.sm() == null) {
                    c05656_nc.sa();
                } else {
                    c05656_nc.sl();
                }
            }
        }
    }

    public void c(int n, int n2, boolean bl) {
        if (!this.enabled) {
            return;
        }
        this.sG = !bl ? this.A(n, n2) : null;
    }

    public void render() {
        C05102_dE c05102_dE;
        int n;
        int n2;
        int n3;
        int n4;
        if (!this.enabled) {
            return;
        }
        if (this.sG != null) {
            int n5 = (int)this.sG.getX();
            int n6 = (int)this.sG.getY();
            int n7 = (int)this.sG.getWidth();
            n4 = (int)this.sG.getHeight();
            n3 = -1988048;
            C05125_db.iW.aet();
            C05125_db.iW.s(n5, n6, 0.0f);
            C05125_db.iY.a(-1.0, -1.0, (double)(n7 + 1), (double)(n4 + 1), 0x33FFFFFF);
            C05125_db.iY.a(0.0, -1.0, (double)n7, 0.0, n3);
            C05125_db.iY.a(-1.0, 0.0, 0.0, (double)n4, n3);
            C05125_db.iY.a((double)n7, 0.0, (double)(n7 + 1), (double)n4, n3);
            C05125_db.iY.a(0.0, (double)n4, (double)n7, (double)(n4 + 1), n3);
            C05125_db.iW.aeu();
            n2 = C06227_yQ.aD(C05125_db.minecraft.kY());
            n = C06227_yQ.aE(C05125_db.minecraft.UH() - C05125_db.minecraft.kZ());
            C05304_gv c05304_gv = C05125_db.getInstance().fD();
            c05304_gv.mW().a(this.sG, n2, n);
        }
        if ((c05102_dE = C05125_db.getInstance().fu()).ia().isFalse()) {
            this.sF.dL(this.sE.bHp().floatValue());
            for (C05203_f c05203_f : C05125_db.getInstance().getWrapper().getModProfileManager().aoo().cr()) {
                n4 = (int)c05203_f.getX();
                n3 = (int)c05203_f.getY();
                n2 = (int)c05203_f.getWidth();
                n = (int)c05203_f.getHeight();
                int n8 = this.sF.brd();
                int n9 = 2;
                C05125_db.iW.aet();
                C05125_db.iW.s(n4, n3, 0.0f);
                C05125_db.iY.a((double)(-n9), (double)(-n9), (double)(n2 + n9), 0.0, n8);
                C05125_db.iY.a((double)(-n9), 0.0, 0.0, (double)n, n8);
                C05125_db.iY.a((double)n2, 0.0, (double)(n2 + n9), (double)n, n8);
                C05125_db.iY.a((double)(-n9), (double)n, (double)(n2 + n9), (double)(n + n9), n8);
                C05125_db.iW.aeu();
            }
            this.sE.update();
            if (this.sE.isFinished()) {
                this.sE.g(Float.valueOf(this.sE.bHq().floatValue() > 0.0f ? 0.0f : 1.0f));
            }
        }
    }

    private C05203_f A(int n, int n2) {
        for (C05203_f c05203_f : C05125_db.getInstance().getWrapper().getModProfileManager().aoo().cr()) {
            if (!C06956_ap.b(n, n2, (double)c05203_f.getX(), c05203_f.getY(), (double)c05203_f.getWidth(), c05203_f.getHeight())) continue;
            return c05203_f;
        }
        return null;
    }

    public C05263_gG.N06624_a B(int n, int n2) {
        if (!this.enabled) {
            return null;
        }
        if (this.sG != null) {
            if (this.C(n, n2)) {
                return C05263_gG.N06624_a.HAND;
            }
            return C05263_gG.N06624_a.MOVE;
        }
        return null;
    }

    private boolean C(int n, int n2) {
        C05304_gv c05304_gv = C05125_db.getInstance().fD();
        float f2 = c05304_gv.j(this.sG.getY(), this.sG.getHeight());
        int n3 = c05304_gv.mY();
        int n4 = (int)this.sG.getX() + c05304_gv.mZ();
        int n5 = (int)(this.sG.getX() + this.sG.getWidth()) - c05304_gv.mZ() - n3;
        return C06956_ap.b(n, n2, (double)n4, f2, (double)n3, n3) || C06956_ap.b(n, n2, (double)n5, f2, (double)n3, n3);
    }

    public void setEnabled(boolean bl) {
        this.enabled = bl;
    }
}

