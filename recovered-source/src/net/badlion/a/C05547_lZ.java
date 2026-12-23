/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.C01510_EA;
import net.badlion.a.C01554_Es;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05308_gz;
import net.badlion.a.C05543_lV;
import net.badlion.a.C05698_oR;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05547_lZ
extends C05543_lV {
    private final C05308_gz DP = new C05308_gz();

    public C05547_lZ() {
        super("center-insider-menu");
        C01554_Es<?> c01554_Es = this.rf();
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[1];
        this.Ew = ((C06285_zV)new C06285_zV().bT("center-insider-menu-container-search")).n((Collection<C06285_zV.N07683_a>)this.qW());
        c06310_zuArray2[0] = this.Ew;
        C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT("lite-center-insider-menu-container")).d(c06310_zuArray2);
        c06310_zuArray[0] = c06309_zt;
        c01554_Es.d(c06310_zuArray);
        if (c01554_Es instanceof C05698_oR || C05125_db.eX()) {
            c06309_zt.bT("skyblock-lite-center-insider-menu-container");
        }
        c01554_Es.a(C03084_aHk.PREMIUM);
        if (c01554_Es instanceof C01510_EA) {
            C01510_EA c01510_EA = (C01510_EA)c01554_Es;
            c01510_EA.DJ();
            c01510_EA.ss();
        }
        this.BI = c01554_Es.sk();
        this.BI.B(string -> this.Ew.aK((String)string));
        this.p(c01554_Es);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.zy().bg(false);
        this.zy().bf(true);
        this.aT(this.ri());
        this.aL(true);
        this.a(new C06234_yX(C06292_zc.CENTER, 100L));
    }

    @Override
    protected void qr() {
        super.qr();
        this.DP.render();
    }

    @Override
    public boolean e(int n, int n2, boolean bl) {
        boolean bl2 = super.e(n, n2, bl);
        this.DP.c(n, n2, bl2 || this.H(n, n2));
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

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        C05263_gG.N06624_a n06624_a = super.B(n, n2);
        if (n06624_a == null) {
            n06624_a = this.DP.B(n, n2);
        }
        return n06624_a;
    }

    protected C01554_Es<?> rf() {
        return new C01510_EA();
    }

    protected boolean ri() {
        return true;
    }
}

