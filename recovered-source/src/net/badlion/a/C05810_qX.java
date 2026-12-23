/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01554_Es;
import net.badlion.a.C01555_Et;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C05125_db;
import net.badlion.a.C05809_qW;
import net.badlion.a.C05811_qY;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05810_qX
extends C05809_qW {
    protected final C01554_Es<?> FJ = this.rJ();
    protected C06285_zV BX = this.sE();

    public C05810_qX() {
        super("profile-center-menu");
        this.pO();
        this.p(this.FJ);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.a(new C06234_yX(C06292_zc.CENTER, 100L));
    }

    protected C01554_Es<?> rJ() {
        return (C01554_Es)new C01555_Et(C01883_LC.b("Profiles", new Object[0])).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("center-blcs-menu-container")).y((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("profile-center-menu-main-container")).l(this.au(false)))});
    }

    protected C06285_zV sE() {
        return ((C06285_zV)new C06285_zV().bT("profile-center-menu-left-scrollable")).n(this.vJ());
    }

    protected void pO() {
        ((C01325_Ab)((C01325_Ab)((C01325_Ab)this.FJ.st().Bi()).bU("center-igm-filter-box")).bT("profile-center-menu-left-container")).y(this.BX);
        this.FJ.a(C03084_aHk.PROFILES);
        this.FJ.sk().B(new C05811_qY(this));
    }
}

