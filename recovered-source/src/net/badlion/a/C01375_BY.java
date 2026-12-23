/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01307_AJ;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01374_BX;
import net.badlion.a.C01376_BZ;
import net.badlion.a.C01387_Bk;
import net.badlion.a.C01430_Ca;
import net.badlion.a.C01431_Cb;
import net.badlion.a.C01432_Cc;
import net.badlion.a.C01433_Cd;
import net.badlion.a.C01434_Ce;
import net.badlion.a.C01435_Cf;
import net.badlion.a.C01436_Cg;
import net.badlion.a.C01437_Ch;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05455_jn;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06966_az;

public class C01375_BY
extends C01387_Bk {
    private C06310_zu<?> ZW;
    private final C02804_aCV aah;
    private final List<C02804_aCV> aai;
    private int aaj = 0;
    private C01374_BX aak;
    private C01331_Ah<?> CG;

    public C01375_BY(C05455_jn c05455_jn, List<C02804_aCV> list) {
        super(c05455_jn, list.get(0), false, null);
        this.aai = list;
        this.aah = list.get(0);
        for (int i = 0; i < list.size(); ++i) {
            C02804_aCV c02804_aCV = list.get(i);
            if (!c02804_aCV.isActive()) continue;
            this.C(c02804_aCV);
            this.aaj = i;
            break;
        }
        this.a(new C01856_Kc[]{C01856_Kc.MOUSE_HOVER});
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        super.d(n, n2, bl);
        boolean bl2 = this.H(n, n2);
        if (this.ZW != null && C05125_db.eX()) {
            this.ZW.bj(!this.ZH && !bl2);
        }
        return bl2 && !bl;
    }

    @Override
    protected void a(C01437_Ch c01437_Ch) {
        boolean bl = C05125_db.eX();
        String string = bl ? "lite-" : "";
        this.CG = ((C01331_Ah)new C01331_Ah(this.Cf.getName() != null ? this.Cf.getName() : C01883_LC.b("Unknown", new Object[0])).bT(string + "cosmetics-menu-cosmetic-title")).e(new C01376_BZ(this));
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        c06310_zuArray2[0] = bl ? new C06309_zt().bT(string + "cosmetics-menu-cosmetic-favorite-icon") : null;
        c06310_zuArray2[1] = this.CG;
        this.ZW = ((C01307_AJ)((C01307_AJ)new C01307_AJ(C05272_gP.vy, C05272_gP.vx, this.ZH, (C01343_At.N02094_a)new C01432_Cc(this)).bj(bl)).bT(string + "cosmetics-menu-cosmetic-favorite-icon")).bx(true);
        c06310_zuArray2[2] = this.ZW;
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT(string + "cosmetics-menu-cosmetic-title-container")).d(c06310_zuArray2);
        c06310_zuArray[1] = this.CC();
        c06310_zuArray[2] = this.CL();
        ((C01387_Bk)((C01387_Bk)((C01387_Bk)this.bT(string + "cosmetics-menu-cosmetic-container")).j(new C01431_Cb(this))).f(new C01430_Ca(this))).d(c06310_zuArray);
    }

    @Override
    protected C06310_zu<?> CC() {
        List<C06310_zu<?>> list = this.getChildren();
        C01433_Cd c01433_Cd = new C01433_Cd(this, list);
        C01434_Ce c01434_Ce = new C01434_Ce(this, list);
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        c06310_zuArray2[0] = ((C01300_AC)new C01300_AC(C05272_gP.uX).f(c01433_Cd)).bT("cosmetics-menu-cosmetic-image-side-buttons-left");
        this.aak = (C01374_BX)new C01374_BX(this.Cf).bT("cosmetics-menu-cosmetic-image-preview");
        c06310_zuArray2[1] = this.aak;
        c06310_zuArray2[2] = ((C01300_AC)new C01300_AC(C05272_gP.uY).f(c01434_Ce)).bT("cosmetics-menu-cosmetic-image-side-buttons-right");
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("cosmetics-menu-cosmetic-image-side-buttons-container")).d(c06310_zuArray2);
        return ((C06309_zt)new C06309_zt().bT("cosmetics-menu-cosmetic-image-container")).d(c06310_zuArray);
    }

    private void F(C02804_aCV c02804_aCV) {
        this.C(c02804_aCV);
        this.aak.E(c02804_aCV);
        this.CG.ca(c02804_aCV.getName());
        if (c02804_aCV.isLocked()) {
            C06966_az c06966_az = new C06966_az(this.Cf.isActive());
            c06966_az.a(false, C01883_LC.b("Re-subscribe to Premium to regain access to these cosmetics", new Object[0]));
            this.enabled = c06966_az;
        } else {
            this.enabled = new C06966_az(this.Cf.isActive());
        }
    }

    private C06309_zt CL() {
        return (C06309_zt)((C06309_zt)new C06309_zt().bT("cosmetics-menu-cosmetic-bottom-row")).d(new C06310_zu[]{this.Cf.brr() ? ((C01322_AY)new C01322_AY(this.Cf.getModColor()).g(new C01436_Cg(this)).bT("cosmetics-menu-cosmetic-color-picker")).bJ(true).i(new C01435_Cf(this)) : new C06309_zt().bT("cosmetics-menu-cosmetic-color-picker-fake"), this.CA(), new C06309_zt().bT("cosmetics-menu-cosmetic-color-picker-fake")});
    }

    static /* synthetic */ C02804_aCV a(C01375_BY c01375_BY) {
        return c01375_BY.aah;
    }

    static /* synthetic */ int b(C01375_BY c01375_BY) {
        return c01375_BY.aaj--;
    }

    static /* synthetic */ int c(C01375_BY c01375_BY) {
        return c01375_BY.aaj;
    }

    static /* synthetic */ int a(C01375_BY c01375_BY, int n) {
        c01375_BY.aaj = n;
        return c01375_BY.aaj;
    }

    static /* synthetic */ List d(C01375_BY c01375_BY) {
        return c01375_BY.aai;
    }

    static /* synthetic */ void a(C01375_BY c01375_BY, C02804_aCV c02804_aCV) {
        c01375_BY.F(c02804_aCV);
    }

    static /* synthetic */ C06309_zt e(C01375_BY c01375_BY) {
        return c01375_BY.CL();
    }

    static /* synthetic */ int f(C01375_BY c01375_BY) {
        return c01375_BY.aaj++;
    }
}

