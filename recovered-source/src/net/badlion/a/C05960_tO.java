/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05950_tE;
import net.badlion.a.C05956_tK;
import net.badlion.a.C05959_tN;
import net.badlion.a.C05961_tP;
import net.badlion.a.C05962_tQ;
import net.badlion.a.C05963_tR;
import net.badlion.a.C05964_tS;
import net.badlion.a.C05965_tT;
import net.badlion.a.C05995_tx;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05960_tO
extends C05959_tN {
    public C05960_tO() {
        this.p(this.wH());
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    protected C06310_zu<?> wH() {
        return ((C06309_zt)new C06309_zt().bT("replay-effects-menu-container")).d(new C06310_zu[]{new C01324_Aa(C01883_LC.b("Effects Panel", new Object[0]), new C06310_zu[0]).d(new C05961_tP(this)), ((C01325_Ab)new C01325_Ab().bT("replay-effects-menu-center-container")).d(new C06310_zu[]{((C05956_tK)new C05956_tK(C01883_LC.b("Camera", new Object[0]), C05272_gP.vU).bT("replay-effects-menu-entry")).f(new C05962_tQ(this)), ((C05956_tK)new C05956_tK(C05995_tx.ENVIRONMENT.toString(), C05272_gP.xq).bT("replay-effects-menu-entry")).f(new C05963_tR(this)), ((C05956_tK)new C05956_tK(C05995_tx.VISUAL.toString(), C05272_gP.vH).bT("replay-effects-menu-entry")).f(new C05964_tS(this)), ((C05956_tK)new C05956_tK(C05995_tx.PLAYER.toString(), C05272_gP.yF).bT("replay-effects-menu-entry")).f(new C05965_tT(this))})});
    }

    private void a(C05995_tx c05995_tx) {
        C05950_tE c05950_tE = new C05950_tE(c05995_tx);
        C05125_db.getInstance().fI().c(c05950_tE, false);
        this.close();
    }

    static /* synthetic */ void a(C05960_tO c05960_tO, C05995_tx c05995_tx) {
        c05960_tO.a(c05995_tx);
    }
}

