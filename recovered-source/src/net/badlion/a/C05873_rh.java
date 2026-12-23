/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01427_CX;
import net.badlion.a.C01558_Ew;
import net.badlion.a.C01860_Kg;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C05125_db;
import net.badlion.a.C05809_qW;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05873_rh
extends C05809_qW {
    private final C06285_zV BX;

    public C05873_rh() {
        super("profile-side-menu");
        C01558_Ew c01558_Ew = new C01558_Ew();
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.BX = ((C06285_zV)new C06285_zV().bT("profile-side-menu-scrollable")).n(this.bo("profile-side-menu-profile"));
        c06310_zuArray[0] = this.BX;
        c01558_Ew.d(c06310_zuArray);
        c01558_Ew.a(C03084_aHk.PROFILES);
        c01558_Ew.sk().B(this.BX::aK);
        c01558_Ew.sk().a(new C01860_Kg());
        c01558_Ew.d(new C06310_zu[]{new C01427_CX().bT("profile-menu-divider")});
        c01558_Ew.d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("profile-side-menu-main-container")).l(this.au(true))});
        this.p(c01558_Ew);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.aL(true);
        this.a(new C06234_yX(C06292_zc.RIGHT, 100L));
    }

    @Override
    public void sF() {
        super.sF();
        this.BX.BN();
        this.BX.n(this.bo("profile-side-menu-profile"));
        this.BX.Bl();
    }
}

