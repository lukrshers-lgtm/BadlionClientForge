/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01740_IS;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C06164_xG;

class C06169_xL
implements C01343_At.N02094_a {
    final /* synthetic */ C02797_aCO Sm;
    final /* synthetic */ C02797_aCO Sk;
    final /* synthetic */ C01740_IS Sg;
    final /* synthetic */ C01739_IR Si;
    final /* synthetic */ C06164_xG Sj;

    C06169_xL(C06164_xG c06164_xG, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C01740_IS c01740_IS, C01739_IR c01739_IR) {
        this.Sj = c06164_xG;
        this.Sm = c02797_aCO;
        this.Sk = c02797_aCO2;
        this.Sg = c01740_IS;
        this.Si = c01739_IR;
    }

    @Override
    public void onClick() {
        if (this.Sm != null) {
            this.Sk.K(this.Sm);
        } else {
            this.Sk.setEnabled(false);
        }
        this.Sg.l(this.Si);
        this.Sj.yl();
    }
}

