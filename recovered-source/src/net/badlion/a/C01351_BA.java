/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01402_Bz;
import net.badlion.a.C02804_aCV;

class C01351_BA
implements C01343_At.N02094_a {
    final /* synthetic */ C01402_Bz ZY;

    C01351_BA(C01402_Bz c01402_Bz) {
        this.ZY = c01402_Bz;
    }

    @Override
    public void onClick() {
        if (!this.ZY.Cf.equals(this.ZY.ZF.pX())) {
            this.ZY.ZF.b(this.ZY.Cf);
        } else {
            this.ZY.ZF.b((C02804_aCV)null);
        }
    }
}

