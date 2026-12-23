/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05348_hm;

class C05314_hE
implements C01343_At.N02094_a {
    final /* synthetic */ C05348_hm Ap;

    C05314_hE(C05348_hm c05348_hm) {
        this.Ap = c05348_hm;
    }

    @Override
    public void onClick() {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getSmartDisconnect().booleanValue() && !C05348_hm.b(this.Ap)) {
            C05348_hm.c(this.Ap).setLabel(C01883_LC.b((Object)((Object)C02489_WZ.RED) + "Confirm Disconnect", new Object[0]));
            C05348_hm.a(this.Ap, true);
            return;
        }
        C05125_db.getInstance().fI().zV();
        C05125_db.jg.cS();
    }
}

