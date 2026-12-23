/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C05125_db;
import net.badlion.a.C05624_mx;
import net.badlion.a.C05805_qS;
import net.badlion.a.C06223_yM;

class C05575_mA
implements C01343_At.N02094_a {
    final /* synthetic */ C02615_Yt FL;
    final /* synthetic */ C05624_mx FK;

    C05575_mA(C05624_mx c05624_mx, C02615_Yt c02615_Yt) {
        this.FK = c05624_mx;
        this.FL = c02615_Yt;
    }

    @Override
    public void onClick() {
        if (!this.FL.isShouldUseSettingsCategorySquares() || !this.FL.getCurrentCategoryShown().isEmpty()) {
            // empty if block
        }
        C05805_qS c05805_qS = new C05805_qS(this.FL);
        C05125_db.getInstance().fI().a((C06223_yM)c05805_qS, true);
    }
}

