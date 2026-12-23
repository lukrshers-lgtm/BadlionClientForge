/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C05624_mx;

class C05576_mB
implements C01343_At.N02094_a {
    final /* synthetic */ C02618_Yw FM;
    final /* synthetic */ C05624_mx FK;

    C05576_mB(C05624_mx c05624_mx, C02618_Yw c02618_Yw) {
        this.FK = c05624_mx;
        this.FM = c02618_Yw;
    }

    @Override
    public void onClick() {
        this.FK.Gu = this.FM;
        if (this.FK.GB == null) {
            this.FK.Gy.Bj().Bz().nF();
        }
    }
}

