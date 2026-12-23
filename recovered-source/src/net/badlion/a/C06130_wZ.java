/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01373_BW;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01749_Ib;
import net.badlion.a.C01750_Ic;
import net.badlion.a.C01751_Id;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02717_aAo;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C06184_xa;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C06130_wZ
extends C06184_xa {
    @C02752_aBW
    public static final String RK = C01883_LC.b("Skin Changer", new Object[0]);

    @Override
    protected C06310_zu<?> b(C06310_zu<?> ... c06310_zuArray) {
        return ((C06309_zt)new C06309_zt().bT("lite-skin-changer-menu-root")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("lite-full-screen-menu-container")).d(c06310_zuArray)});
    }

    @Override
    protected C06310_zu<?> qd() {
        return ((C01324_Aa)new C01324_Aa(RK, new C06310_zu[0]).bT("skin-changer-menu-header-container")).BU();
    }

    @Override
    protected C01518_EI<?> xX() {
        return (C01518_EI)((C01518_EI)super.xX().bU("skin-changer-menu-skin-search")).bT("lite-skin-changer-menu-skin-search");
    }

    @Override
    protected C01751_Id a(C01373_BW c01373_BW, C02717_aAo c02717_aAo, boolean bl) {
        return bl ? new C01749_Ib(c01373_BW, c02717_aAo, this) : new C01750_Ic(c01373_BW, c02717_aAo, this);
    }

    @Override
    protected C06310_zu<?> a(C06310_zu<?> c06310_zu) {
        return ((C01325_Ab)new C01325_Ab().bT("skin-changer-menu-right-container")).d(c06310_zu);
    }

    @Override
    protected C01373_BW qc() {
        return (C01373_BW)new C01373_BW(0.0f, true).bQ(false).bP(true).ay(15.0f).bT("skin-changer-menu-player-preview");
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
    }
}

