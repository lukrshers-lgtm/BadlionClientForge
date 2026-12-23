/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01306_AI;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01590_Fb;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01589_Fa
extends C06310_zu<C01589_Fa> {
    private final C06310_zu<?> afu;
    private final C06310_zu<?> AG;
    private boolean afv;

    public C01589_Fa(boolean bl) {
        this.c(C01856_Kc.RENDER);
        this.afv = bl;
        this.afu = ((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("theme-manager-insider-overlay")).aH(1)).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("theme-manager-insider-overlay-box")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Upgrade to Premium and create your own custom themes!", new Object[0])).bT("theme-manager-insider-overlay-text"), new C01306_AI("theme-manager-insider-overlay-button", C05272_gP.zJ, C01883_LC.b("Purchase Premium", new Object[0])).f(new C01590_Fb(this))})});
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = this.afv ? this.afu : null;
        this.AG = new C06309_zt().bT(C05125_db.eX() ? "theme-manager-lite-left-container-scrollable" : "theme-manager-left-container-scrollable");
        c06310_zuArray[1] = this.AG;
        this.d(c06310_zuArray);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        if (this.afv && !this.afu.isRegistered()) {
            this.y(this.afu);
            this.afu.k(this.Hv);
            this.AG.b(C01856_Kc.RENDER);
            this.AG.AU();
            this.Bl();
        } else if (!this.afv && this.afu.isRegistered()) {
            this.x(this.afu);
            this.afu.rE();
            this.AG.AV();
            this.AG.AU();
            this.Bl();
        }
        super.a(c01739_IR);
    }

    public void cj(boolean bl) {
        this.afv = bl;
    }

    public C06310_zu<?> Et() {
        return this.AG;
    }

    public C01589_Fa e(C06310_zu<?> ... c06310_zuArray) {
        this.AG.d(c06310_zuArray);
        return this;
    }
}

