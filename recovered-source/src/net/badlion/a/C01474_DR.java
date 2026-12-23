/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01307_AJ;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01475_DS;
import net.badlion.a.C01849_KV;
import net.badlion.a.C03022_aGb;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05401_im;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01474_DR
extends C06309_zt
implements C06285_zV.N07684_b {
    private final C05401_im adf;
    private final String title;
    private final C01849_KV ko;
    private final boolean favorite;
    private final C06285_zV BX;
    private String adg;
    private String CU;
    private boolean sz = true;

    public C01474_DR(C05401_im c05401_im, String string, C01849_KV c01849_KV, boolean bl) {
        this.adf = c05401_im;
        this.title = string;
        this.ko = c01849_KV;
        this.favorite = bl;
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("friends-menu-friends-container-header")).d(new C06310_zu[]{new C01331_Ah(string).bT("friends-menu-friends-container-header-title"), ((C01307_AJ)new C01307_AJ(C05272_gP.vu, C05272_gP.vt, (C01343_At.N02094_a)new C01475_DS(this)).bT("friends-menu-friends-container-header-icon")).bx(true)});
        this.BX = (C06285_zV)new C06285_zV().bT("friends-menu-friends-search-container");
        c06310_zuArray[1] = this.BX;
        ((C06309_zt)((C06309_zt)this.Bc()).bT("friends-menu-friends-container")).d(c06310_zuArray);
        this.DF();
    }

    private void DF() {
        this.adg = this.title;
        StringBuilder stringBuilder = new StringBuilder();
        for (C03022_aGb c03022_aGb : this.ko.LE()) {
            if ((!this.favorite || !c03022_aGb.isFavorite()) && (this.favorite || c03022_aGb.isFavorite())) continue;
            this.BX.a(new C06285_zV.N07683_a(c03022_aGb.getUsername(), this.adf.a(c03022_aGb)));
            stringBuilder.append(c03022_aGb.getUsername());
        }
        this.adg = this.adg + stringBuilder.toString();
    }

    private void toggle() {
        boolean bl = this.sz = !this.sz;
        if (!this.sz) {
            this.BX.rE();
            this.x(this.BX);
        } else {
            this.y(this.BX);
            this.BX.k(this.adf);
            if (this.CU != null) {
                this.BX.aK(this.CU);
            } else {
                this.BX.reset();
            }
        }
        this.Bd().Bl();
    }

    public void refresh() {
        this.BX.BN();
        this.DF();
        if (this.sz && this.BX.isRegistered()) {
            for (C06310_zu<?> c06310_zu : this.BX.getChildren()) {
                c06310_zu.k(this.adf);
            }
            if (this.CU != null) {
                this.BX.aK(this.CU);
            }
        }
    }

    @Override
    public void aK(String string) {
        if (this.sz) {
            this.BX.aK(string);
        }
        this.CU = string;
    }

    @Override
    public void an(boolean bl) {
        super.an(bl);
    }

    @Override
    public String BS() {
        return this.adg;
    }

    @Override
    public void reset() {
        if (this.BX.isRegistered()) {
            this.BX.reset();
        }
        this.CU = null;
    }

    static /* synthetic */ void a(C01474_DR c01474_DR) {
        c01474_DR.toggle();
    }
}

