/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C05624_mx;

class C05578_mD
implements C01343_At.N02094_a {
    final /* synthetic */ String FN;
    final /* synthetic */ C05624_mx FK;

    C05578_mD(C05624_mx c05624_mx, String string) {
        this.FK = c05624_mx;
        this.FN = string;
    }

    @Override
    public void onClick() {
        C02615_Yt c02615_Yt;
        boolean bl;
        C02613_Yr c02613_Yr = this.FK.GA;
        boolean bl2 = bl = c02613_Yr != null;
        if (bl && (c02615_Yt = (C02615_Yt)c02613_Yr).isShouldUseSettingsCategorySquares()) {
            c02615_Yt.setCurrentCategoryShown(this.FN);
            this.FK.d(c02613_Yr);
            return;
        }
        this.FK.aT(this.FN);
    }
}

