/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01555_Et;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C05125_db;
import net.badlion.a.C05544_lW;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05606_mf
extends C05544_lW {
    private final C01523_EN<?> BI;
    private final C01325_Ab<?> EH;

    public C05606_mf() {
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[1];
        this.EH = this.rd();
        c06310_zuArray2[0] = this.EH;
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("center-insider-menu-container")).d(c06310_zuArray2);
        C01555_Et c01555_Et = (C01555_Et)new C01555_Et(null).d(c06310_zuArray);
        c01555_Et.a(C03084_aHk.PREMIUM);
        this.BI = c01555_Et.sk();
        this.BI.B(string -> {});
        this.p(c01555_Et);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.aM(true);
        this.aL(true);
        this.a(new C06234_yX(C06292_zc.CENTER, 100L));
    }
}

