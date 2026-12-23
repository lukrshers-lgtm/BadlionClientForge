/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05491_kW;

class C05553_lf
implements C01343_At.N02094_a {
    final /* synthetic */ C05491_kW Dx;

    C05553_lf(C05491_kW c05491_kW) {
        this.Dx = c05491_kW;
    }

    @Override
    public void onClick() {
        if (C05491_kW.qO() == null || !C05491_kW.qO().Wr()) {
            return;
        }
        boolean bl = C05491_kW.a(this.Dx, C05491_kW.qO());
        if (bl) {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.SUCCESS).lM(C01883_LC.b("Data Packs", new Object[0])).lN(C01883_LC.b("File successfully saved!", new Object[0])).byT());
        }
    }
}

