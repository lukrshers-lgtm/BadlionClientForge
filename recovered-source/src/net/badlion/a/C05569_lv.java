/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05566_ls;

class C05569_lv
implements C01343_At.N02094_a {
    final /* synthetic */ C05566_ls DN;

    C05569_lv(C05566_ls c05566_ls) {
        this.DN = c05566_ls;
    }

    @Override
    public void onClick() {
        C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getSnapFitting().setValue(C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getSnapFitting().isFalse());
        C05566_ls.f(this.DN).cA(C05566_ls.e(this.DN).getSnapFitting().isTrue() ? C01883_LC.b("Disable mod snapping", new Object[0]) : C01883_LC.b("Enable mod snapping", new Object[0]));
    }
}

