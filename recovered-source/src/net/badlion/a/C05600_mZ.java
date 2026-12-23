/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C04905_ayT;
import net.badlion.a.C05597_mW;

class C05600_mZ
implements C01343_At.N02094_a {
    final /* synthetic */ C02615_Yt FL;
    final /* synthetic */ C05597_mW Gj;

    C05600_mZ(C05597_mW c05597_mW, C02615_Yt c02615_Yt) {
        this.Gj = c05597_mW;
        this.FL = c02615_Yt;
    }

    @Override
    public void onClick() {
        if (this.FL.isShouldUseSettingsCategorySquares() && !this.FL.getCurrentCategoryShown().isEmpty()) {
            this.FL.setCurrentCategoryShown("");
            this.Gj.d(this.FL);
            return;
        }
        C04905_ayT c04905_ayT = this.FL.getSection();
        if (this.FL.getSection() != null) {
            this.Gj.a(c04905_ayT);
            return;
        }
        this.Gj.ah(true);
    }
}

