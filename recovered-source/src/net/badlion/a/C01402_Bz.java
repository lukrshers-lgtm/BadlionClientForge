/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01300_AC;
import net.badlion.a.C01307_AJ;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01351_BA;
import net.badlion.a.C01352_BB;
import net.badlion.a.C01353_BC;
import net.badlion.a.C01354_BD;
import net.badlion.a.C01355_BE;
import net.badlion.a.C01356_BF;
import net.badlion.a.C01357_BG;
import net.badlion.a.C01387_Bk;
import net.badlion.a.C01400_Bx;
import net.badlion.a.C01437_Ch;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05455_jn;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01402_Bz
extends C01387_Bk {
    private C06310_zu<?> ZW;
    private C06310_zu<?> ZX;

    public C01402_Bz(C05455_jn c05455_jn, C02804_aCV c02804_aCV, boolean bl, C01437_Ch c01437_Ch) {
        super(c05455_jn, c02804_aCV, bl, c01437_Ch);
        this.a(new C01856_Kc[]{C01856_Kc.MOUSE_HOVER});
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        super.d(n, n2, bl);
        boolean bl2 = this.H(n, n2);
        if (this.ZW != null) {
            this.ZW.bj(!this.ZH && !bl2);
            this.ZW.nL();
        }
        if (this.ZX != null) {
            this.ZX.bj(!bl2);
            this.ZX.nL();
        }
        return bl2 && !bl;
    }

    @Override
    protected void a(C01437_Ch c01437_Ch) {
        Object v5;
        C01387_Bk c01387_Bk = (C01387_Bk)((C01387_Bk)((C01387_Bk)this.bT("lite-cosmetics-menu-cosmetic-container")).j(new C01352_BB(this))).f(new C01351_BA(this));
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT("lite-cosmetics-menu-cosmetic-title-container");
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        c06310_zuArray2[0] = !this.ZG ? new C06309_zt().bT("lite-cosmetics-menu-cosmetic-favorite-icon") : null;
        c06310_zuArray2[1] = ((C01331_Ah)new C01331_Ah(this.Cf.getName() != null ? this.Cf.getName() : C01883_LC.b("Unknown", new Object[0])).bT("lite-cosmetics-menu-cosmetic-title")).e(new C01353_BC(this));
        if (!this.ZG) {
            Object t = ((C01307_AJ)((C01307_AJ)new C01307_AJ(C05272_gP.vy, C05272_gP.vx, this.ZH, (C01343_At.N02094_a)new C01354_BD(this)).bj(true)).bT("lite-cosmetics-menu-cosmetic-favorite-icon")).bx(true);
            v5 = t;
            this.ZW = t;
        } else {
            v5 = null;
        }
        c06310_zuArray2[2] = v5;
        c06310_zuArray[0] = c06309_zt.d(c06310_zuArray2);
        c06310_zuArray[1] = this.CC();
        c06310_zuArray[2] = this.b(c01437_Ch);
        c01387_Bk.d(c06310_zuArray);
    }

    @Override
    protected C06310_zu<?> b(C01437_Ch c01437_Ch) {
        Object v5;
        C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT("cosmetics-menu-cosmetic-bottom-row");
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("cosmetics-menu-cosmetic-bottom-left")).d(this.Cf.brr() ? ((C01322_AY)new C01322_AY(this.Cf.getModColor()).g(new C01356_BF(this)).bT("cosmetics-menu-cosmetic-color-picker")).bJ(true).i(new C01355_BE(this)) : null, this.CD());
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("cosmetics-menu-cosmetic-bottom-middle")).d(this.CA());
        C06309_zt c06309_zt2 = (C06309_zt)new C06309_zt().bT("cosmetics-menu-cosmetic-bottom-right");
        C06310_zu[] c06310_zuArray2 = new C06310_zu[1];
        if (c01437_Ch != null) {
            Object t = ((C01300_AC)new C01300_AC("cosmetics-menu-cosmetic-settings", c01437_Ch.getTexture()).f(new C01357_BG(this, c01437_Ch))).b(C01328_Ae.N02077_a.BOTH);
            v5 = t;
            this.ZX = t;
        } else {
            v5 = null;
        }
        c06310_zuArray2[0] = v5;
        c06310_zuArray[2] = c06309_zt2.d(c06310_zuArray2);
        return c06309_zt.d(c06310_zuArray);
    }

    @Override
    protected C06310_zu<?> CC() {
        return ((C06309_zt)new C06309_zt().bT("cosmetics-menu-cosmetic-image-container")).d(new C06310_zu[]{new C01400_Bx(this.Cf).bT("cosmetics-menu-cosmetic-image")});
    }
}

