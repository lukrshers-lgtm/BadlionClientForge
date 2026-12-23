/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05491_kW;
import net.badlion.a.C05560_lm;

class C05562_lo
implements C01343_At.N02094_a {
    final /* synthetic */ C05491_kW DC;
    final /* synthetic */ C05560_lm DD;

    C05562_lo(C05560_lm c05560_lm, C05491_kW c05491_kW) {
        this.DD = c05560_lm;
        this.DC = c05491_kW;
    }

    @Override
    public void onClick() {
        if (this.DC.qJ() == null) {
            C05125_db.getInstance().fI().zV();
        } else {
            this.DD.close();
        }
    }
}

