/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01307_AJ;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01373_BW;
import net.badlion.a.C01751_Id;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02027_No;
import net.badlion.a.C02028_Np;
import net.badlion.a.C02717_aAo;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06184_xa;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01750_Ic
extends C01751_Id {
    private C06310_zu<?> ake;
    protected C06310_zu<?> ZW;

    public C01750_Ic(C01373_BW c01373_BW, C02717_aAo c02717_aAo, C06184_xa c06184_xa) {
        super(c01373_BW, c02717_aAo, c06184_xa);
        this.a(new C01856_Kc[]{C01856_Kc.MOUSE_HOVER});
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        boolean bl2 = this.H(n, n2);
        if (this.ZW != null) {
            this.ZW.bj(!this.akf.isFavorite() && !bl2);
            this.ZW.nL();
        }
        if (this.ake != null) {
            this.ake.bj(!bl2);
            this.ake.nL();
        }
        return super.d(n, n2, bl);
    }

    @Override
    protected void Gf() {
        ((C01751_Id)this.bT("lite-skin-element-skin-container")).M(236.0f);
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        this.ake = ((C01307_AJ)new C01307_AJ(C05272_gP.vG, C05272_gP.vG, true, this.akj).bj(true)).bT("lite-skin-element-cross-icon");
        c06310_zuArray2[0] = this.ake;
        c06310_zuArray2[1] = new C01331_Ah(this.akf.getName()).bT("lite-skin-element-title");
        this.ZW = ((C01307_AJ)((C01307_AJ)new C01307_AJ(C05272_gP.vy, C05272_gP.vx, this.akf.isFavorite(), this.aki).bj(true)).bT("lite-skin-element-favorite-icon")).bx(true);
        c06310_zuArray2[2] = this.ZW;
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("lite-skin-element-title-container")).d(c06310_zuArray2);
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("skin-element-skin-preview-container")).d(this.BO);
        this.akm = (C06309_zt)((C06309_zt)new C06309_zt().bT("skin-element-bottom-row")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Use", new Object[0])).f(() -> {
            C05125_db.getInstance().fn().a(C02027_No.CLIENT_SKIN_MENU_USE_CLICKED, new C02028_Np().Qr());
            this.akk.onClick();
        })).bT("lite-skin-element-skin-btn")});
        c06310_zuArray[2] = this.akm;
        this.d(c06310_zuArray);
    }
}

