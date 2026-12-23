/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.C01554_Es;
import net.badlion.a.C01555_Et;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01797_JW;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C05125_db;
import net.badlion.a.C06105_wA;
import net.badlion.a.C06106_wB;
import net.badlion.a.C06107_wC;
import net.badlion.a.C06110_wF;
import net.badlion.a.C06154_wx;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C06156_wz
extends C06154_wx {
    protected final C01554_Es<?> FJ;
    protected C06310_zu<?> Ro;

    public C06156_wz() {
        super("center-blcs-menu");
        this.xy();
        this.FJ = this.sN();
        this.FJ.a(C03084_aHk.SETTINGS);
        this.BI = this.FJ.sk();
        this.BI.B(new C06105_wA(this));
        this.sP();
        this.p(this.FJ);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.aL(true);
        this.a(new C06234_yX(C06292_zc.CENTER, 100L));
        this.bQ("settings-menu");
        this.a(1, new C01797_JW(C01883_LC.b("New Emote Settings", new Object[0]), C01883_LC.b("We added new options for emotes for you to use", new Object[0]), this.Ro));
    }

    public C06310_zu<?> d(C06110_wF c06110_wF) {
        Object t = new C01729_IH("center-igm-filter-tab", c06110_wF.getTexture(), c06110_wF.getName()).s(new C06107_wC(this, c06110_wF)).f(new C06106_wB(this, c06110_wF));
        this.FJ.st().y((C06310_zu<?>)t);
        if (c06110_wF == C06110_wF.EMOTES) {
            this.Ro = t;
        }
        return t;
    }

    protected C01554_Es<?> sN() {
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.Ew = ((C06285_zV)new C06285_zV().bT("center-blcs-menu-container-search")).n((Collection<C06285_zV.N07683_a>)this.c(this.Rk));
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("center-blcs-menu-container")).y(this.Ew);
        return (C01554_Es)new C01555_Et(C01883_LC.b("Categories", new Object[0])).d(c06310_zuArray);
    }

    protected void sP() {
        for (C06110_wF c06110_wF : C06110_wF.settings()) {
            if (c06110_wF == C06110_wF.NONE) continue;
            this.d(c06110_wF);
        }
    }

    @Override
    protected C06110_wF sO() {
        return C06110_wF.GENERAL;
    }
}

