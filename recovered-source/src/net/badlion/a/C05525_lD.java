/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01300_AC;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05299_gq;
import net.badlion.a.C05308_gz;
import net.badlion.a.C05524_lC;
import net.badlion.a.C05526_lE;
import net.badlion.a.C05527_lF;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06280_zQ;
import net.badlion.a.C06306_zq;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05525_lD
extends C06223_yM
implements C05524_lC {
    private final C05308_gz DP = new C05308_gz();
    private final C06306_zq DI;
    private final C06309_zt DJ;
    private boolean DQ = true;
    private boolean DR = false;
    private int DS;

    public C05525_lD() {
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C01300_AC)new C01300_AC(C05272_gP.vA).bT("editing-anchor-button-btn")).f(() -> C05125_db.getInstance().fI().a(C05527_lF.class, true));
        c06310_zuArray[1] = ((C01300_AC)new C01300_AC(C05272_gP.wN).c("editing-anchor-button-btn", "editing-anchor-button-below")).f(() -> {
            this.DQ = false;
            this.close();
            C05125_db.getInstance().fI().k(C05656_nc.rb()).aY(true);
        });
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        c06310_zuArray2[0] = new C01331_Ah(C01883_LC.b("Alignment", new Object[0])).bT("editing-align-text");
        this.DI = new C06280_zQ(null, null).a(new C05526_lE(this));
        c06310_zuArray2[1] = this.DI;
        this.DJ = (C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().bT("editing-align-anchor")).d(c06310_zuArray2)).bj(C05125_db.getInstance().fD().mV().mN().size() <= 0);
        c06310_zuArray[2] = this.DJ;
        Object t = ((C06309_zt)new C06309_zt().bT("lite-editing-full-screen-anchor")).y((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("lite-editing-anchor")).d(c06310_zuArray));
        this.zy().be(true).bf(true);
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        C05263_gG.N06624_a n06624_a = super.B(n, n2);
        if (n06624_a == null && (n06624_a = this.DP.B(n, n2)) == null) {
            n06624_a = C05125_db.getInstance().fD().mW().na();
        }
        return n06624_a;
    }

    @Override
    public void tick() {
        super.tick();
        this.DS = this.DR ? ++this.DS : 0;
        int n = 0;
        int n2 = 0;
        if (C05125_db.jG.k(C02565_Xw.N03455_a.KEY_LEFT)) {
            n = -1;
        } else if (C05125_db.jG.k(C02565_Xw.N03455_a.KEY_RIGHT)) {
            n = 1;
        } else if (C05125_db.jG.k(C02565_Xw.N03455_a.KEY_UP)) {
            n2 = -1;
        } else if (C05125_db.jG.k(C02565_Xw.N03455_a.KEY_DOWN)) {
            n2 = 1;
        }
        if (n != 0 || n2 != 0) {
            if (this.DS > 10 || !this.DR) {
                for (C05299_gq c05299_gq : C05125_db.getInstance().fD().mV().mN()) {
                    C05125_db.getInstance().fD().mV().a(c05299_gq.mz(), c05299_gq.mz().getX() + (float)n, c05299_gq.mz().getY() + (float)n2);
                }
            }
            this.DR = true;
        } else {
            this.DR = false;
        }
    }

    @Override
    public C06306_zq qR() {
        return this.DI;
    }

    @Override
    public void af(boolean bl) {
        if (this.DJ != null) {
            this.DJ.bj(bl);
        }
    }

    @Override
    protected void open() {
        super.open();
        C05125_db.getInstance().fD().open();
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        if (this.DQ) {
            C05125_db.minecraft.k((C02508_Ws)null);
        }
        if (C05125_db.getInstance().fD().isOpen()) {
            C05125_db.getInstance().fD().close();
        }
    }

    @Override
    protected void qr() {
        super.qr();
        this.DP.render();
    }

    @Override
    public boolean e(int n, int n2, boolean bl) {
        boolean bl2 = super.e(n, n2, bl);
        this.DP.c(n, n2, bl2);
        return bl2;
    }

    @Override
    public boolean p(int n, int n2, int n3) {
        boolean bl = super.p(n, n2, n3);
        if (!bl && !this.H(n, n2)) {
            this.DP.z(n, n2);
        }
        return bl;
    }

    static /* synthetic */ C06306_zq a(C05525_lD c05525_lD) {
        return c05525_lD.DI;
    }
}

