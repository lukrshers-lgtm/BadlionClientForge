/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import net.badlion.a.C01312_AO;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01373_BW;
import net.badlion.a.C01387_Bk;
import net.badlion.a.C01402_Bz;
import net.badlion.a.C01437_Ch;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02865_aDd;
import net.badlion.a.C03373_aNH;
import net.badlion.a.C05435_jT;
import net.badlion.a.C05436_jU;
import net.badlion.a.C05437_jV;
import net.badlion.a.C05438_jW;
import net.badlion.a.C05455_jn;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06277_zN;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.jetbrains.annotations.NotNull;

public class C05434_jS
extends C05455_jn {
    public C05434_jS(Class<? extends C06223_yM> clazz, C05455_jn.N06824_a n06824_a) {
        super(clazz, n06824_a);
    }

    @Override
    protected <T extends C06310_zu<?>> C06310_zu<?> a(T ... TArray) {
        return ((C06309_zt)new C06309_zt().bT("lite-cosmetics-menu-root")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("lite-full-screen-menu-container")).d((C06310_zu<?>[])TArray)});
    }

    @Override
    protected C01373_BW qc() {
        return (C01373_BW)new C01373_BW(-0.15f, true).bT("cosmetics-menu-player-preview");
    }

    @Override
    @NotNull
    protected C01387_Bk a(C02804_aCV c02804_aCV, boolean bl, C01437_Ch c01437_Ch) {
        return new C01402_Bz(this, c02804_aCV, bl, c01437_Ch);
    }

    @Override
    protected C06310_zu<?> qd() {
        return ((C01324_Aa)new C01324_Aa(C01883_LC.b("Cosmetics", new Object[0]), new C06310_zu[0]).bT("cosmetics-menu-header-container")).BU();
    }

    @Override
    protected C06277_zN<C02804_aCV> qb() {
        return (C06277_zN)((C06277_zN)super.qb().bU("cosmetics-menu-cosmetics-container")).bT("lite-cosmetics-menu-cosmetics-container");
    }

    @Override
    protected C06310_zu<?> qe() {
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("cosmetics-menu-outfits-container")).d(new C06310_zu[]{new C01312_AO("cosmetics-menu-outfits-button", C01883_LC.b("Outfits", new Object[0])).f(new C05435_jT(this))});
        this.BK = (C06309_zt)((C06309_zt)new C06309_zt().bT("cosmetics-menu-category-container")).l(this.pW());
        c06310_zuArray[1] = this.BK;
        return ((C01325_Ab)new C01325_Ab().bT("lite-cosmetics-menu-left-container")).d(c06310_zuArray);
    }

    @Override
    protected C06310_zu<?> a(C03373_aNH c03373_aNH) {
        return ((C01729_IH)new C01729_IH("lite-cosmetics-menu-category-tab", this.c(c03373_aNH), C02865_aDd.i(c03373_aNH)).f(new C05437_jV(this, c03373_aNH))).s(new C05436_jU(this, c03373_aNH));
    }

    @Override
    protected C01523_EN<?> qf() {
        return (C01523_EN)new C01523_EN(new C05438_jW(this)).bT("lite-cosmetics-menu-cosmetics-search");
    }

    @Override
    protected C06310_zu<?> a(C06310_zu<?> c06310_zu) {
        return ((C01325_Ab)new C01325_Ab().bT("cosmetics-menu-right-container")).d(c06310_zu);
    }
}

