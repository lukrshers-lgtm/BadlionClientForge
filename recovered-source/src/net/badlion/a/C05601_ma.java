/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01510_EA;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01554_Es;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C05125_db;
import net.badlion.a.C05544_lW;
import net.badlion.a.C05698_oR;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05601_ma
extends C05544_lW {
    private final C01523_EN<?> BI;
    private final C01325_Ab<?> EH;

    public C05601_ma() {
        C01554_Es<?> c01554_Es = this.rf();
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[1];
        this.EH = this.rd();
        c06310_zuArray2[0] = this.EH;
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
        this.BI.B(string -> {});
        this.p(c01554_Es);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.zy().bg(false);
        this.zy().bf(true);
        this.aT(this.ri());
        this.aM(true);
        this.aL(true);
        this.a(new C06234_yX(C06292_zc.CENTER, 100L));
    }

    protected boolean ri() {
        return true;
    }
}

