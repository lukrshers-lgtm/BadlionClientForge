/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01300_AC;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01334_Ak;
import net.badlion.a.C01663_Gv;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01797_JW;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06236_yZ;
import net.badlion.a.C06239_yc;
import net.badlion.a.C06243_yg;
import net.badlion.a.C06244_yh;
import net.badlion.a.C06245_yi;
import net.badlion.a.C06246_yj;
import net.badlion.a.C06290_za;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C06242_yf
extends C06239_yc {
    public static volatile boolean SO = false;
    public static volatile int SP = 0;
    private static boolean SQ = false;
    private C01300_AC<?> SR;
    private C01730_II ST;

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    public void open() {
        super.open();
    }

    @Override
    protected C06310_zu<?> yq() {
        this.SM = ((C01331_Ah)new C01331_Ah(C01883_LC.b("Badlion Client {0}", C05125_db.minecraft.getVersionName())).bT("amm-client-version")).c(new C06236_yZ(300L, 100L));
        return this.SM;
    }

    @Override
    protected C06310_zu<?> yp() {
        this.SM = super.yp();
        return this.SM;
    }

    @Override
    protected C06309_zt ys() {
        C01300_AC c01300_AC;
        C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT("full-screen-topleft-anchor");
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        this.SL = (C01730_II)new C01730_II(C01883_LC.b("Advanced Settings", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.LEFT);
        this.SK = (C01300_AC)((C06310_zu)((C01300_AC)((C01300_AC)((C01300_AC)new C01300_AC("lite-top-left-icon", C05272_gP.vA).c(new C06236_yZ(300L, 100L))).c(new C06290_za(-100.0f, 0.0f, 500L))).f(new C06243_yg(this))).b(C01328_Ae.N02077_a.BOTH)).y(this.SL);
        c06310_zuArray[0] = this.SK;
        if (this.yW()) {
            this.ST = (C01730_II)new C01730_II(C01883_LC.b("Share your BLC Lite access codes", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.LEFT);
            c01300_AC = (C01300_AC)((C06310_zu)((C01300_AC)((C01300_AC)((C01300_AC)new C01300_AC("lite-top-left-icon", C05272_gP.vz).c(new C06236_yZ(300L, 100L))).c(new C06290_za(-100.0f, 0.0f, 500L))).f(new C06244_yh(this))).b(C01328_Ae.N02077_a.BOTH)).y(this.ST);
        } else {
            c01300_AC = null;
        }
        this.SR = c01300_AC;
        c06310_zuArray[1] = c01300_AC;
        return (C06309_zt)c06309_zt.d(c06310_zuArray);
    }

    @Override
    protected C06309_zt yr() {
        return (C06309_zt)((C06309_zt)new C06309_zt().bT("full-screen-right-anchor")).d(new C06310_zu[]{((C01334_Ak)((C01334_Ak)new C01334_Ak("lite", C05125_db.minecraft.lT()).bT("lite-amm-alt")).c(new C06236_yZ(300L, 100L))).c(new C06290_za(100.0f, 0.0f, 500L))});
    }

    @Override
    protected C06309_zt yt() {
        return this.bB("lite-");
    }

    @Override
    protected C01663_Gv<?> yu() {
        return (C01663_Gv)((C01663_Gv)new C01663_Gv(40.0f).bT("lite-amm-image-ad")).aH(2);
    }

    @Override
    protected C06310_zu<?> yv() {
        return ((C06309_zt)new C06309_zt().bT("lite-amm-logo-text-container")).d(new C06310_zu[]{((C01331_Ah)((C01331_Ah)new C01331_Ah("BADLION CLIENT").bT("lite-amm-logo-text")).c(new C06236_yZ(300L, 100L))).c(new C06290_za(0.0f, -100.0f, 500L)), ((C01331_Ah)((C01331_Ah)new C01331_Ah(C01883_LC.b("The most complete all-in-one mod library for Minecraft", new Object[0])).bT("lite-amm-logo-text-sub")).c(new C06236_yZ(300L, 100L))).c(new C06290_za(0.0f, -100.0f, 500L))});
    }

    @Override
    protected void yw() {
        this.close();
        C05125_db.getInstance().fI().k(C06227_yQ.Al());
    }

    @Override
    protected void yx() {
        this.bQ("lite-title-menu");
        if (this.yV()) {
            this.a(1, new C01797_JW(C01883_LC.b("Switch back to original BLC", new Object[0]), C01883_LC.b("You can switch back to the original Badlion Client using the button at the bottom of this menu", new Object[0]), this.SK));
        }
        if (this.yW()) {
            this.a(2, new C01797_JW(C01883_LC.b("Share your BLC Lite access codes!", new Object[0]), C01883_LC.b("As an insider you can share access to BLC Lite with {0} other player(s)!", this.yY() ? 2 : 1), this.SR));
        }
    }

    @Override
    public void X(boolean bl) {
        if (this.yW()) {
            this.SR.f(bl, true);
        }
        if (!bl && this.yW()) {
            this.ST.cD(true);
        }
        super.X(bl);
    }

    private void yT() {
        if (!C05125_db.getInstance().fI().p(C06227_yQ.Al())) {
            C05102_dE c05102_dE = C05125_db.getInstance().fu();
            if (!SQ && c05102_dE.ha() == 4) {
                this.yU();
                SQ = true;
            }
        }
    }

    private void yU() {
        C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("Feedback Survey", new Object[0]), C01883_LC.b("Thank you so much for using BLC Lite!\n\nWe are gathering feedback to improve BLC Lite and would love to hear from you! Let us know what you think and what you believe should be changed!", new Object[0]), C01883_LC.b("Enter", new Object[0]), C01883_LC.b("No Thanks", new Object[0]), new C06245_yi(this)).ar(false), true);
    }

    private boolean yV() {
        return false;
    }

    private boolean yW() {
        return false;
    }

    private void yX() {
        if (SO) {
            C05125_db.getInstance().fI().f(new C05823_qk(C01883_LC.b("BLC Lite Access Codes", new Object[0]), C01883_LC.b("You still have {0} unclaimed access codes available to share! Enter the website to view them.", SP), C01883_LC.b("Enter", new Object[0]), C01883_LC.b("Cancel", new Object[0]), new C06246_yj(this)));
            SO = false;
        }
    }

    private boolean yY() {
        return C05125_db.getInstance().getWrapper().getPermissions().contains("insider");
    }
}

