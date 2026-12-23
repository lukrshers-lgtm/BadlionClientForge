/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02362_UE;
import net.badlion.a.C05491_kW;
import net.badlion.a.C05560_lm;

class C05563_lp
implements C01343_At.N02094_a {
    final /* synthetic */ C05491_kW DC;
    final /* synthetic */ C02362_UE DE;
    final /* synthetic */ C05560_lm DD;

    C05563_lp(C05560_lm c05560_lm, C05491_kW c05491_kW, C02362_UE c02362_UE) {
        this.DD = c05560_lm;
        this.DC = c05491_kW;
        this.DE = c02362_UE;
    }

    @Override
    public void onClick() {
        this.DC.a(this.DE);
        this.DD.close();
    }
}

