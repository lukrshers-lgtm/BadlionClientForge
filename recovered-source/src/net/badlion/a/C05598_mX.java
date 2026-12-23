/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C05597_mW;

class C05598_mX
implements C01343_At.N02094_a {
    final /* synthetic */ String FN;
    final /* synthetic */ C05597_mW Gj;

    C05598_mX(C05597_mW c05597_mW, String string) {
        this.Gj = c05597_mW;
        this.FN = string;
    }

    @Override
    public void onClick() {
        C02615_Yt c02615_Yt;
        boolean bl;
        C02613_Yr c02613_Yr = this.Gj.GA;
        boolean bl2 = bl = c02613_Yr != null;
        if (bl && (c02615_Yt = (C02615_Yt)c02613_Yr).isShouldUseSettingsCategorySquares()) {
            c02615_Yt.setCurrentCategoryShown(this.FN);
            this.Gj.d(c02613_Yr);
            return;
        }
        this.Gj.aT(this.FN);
    }
}

