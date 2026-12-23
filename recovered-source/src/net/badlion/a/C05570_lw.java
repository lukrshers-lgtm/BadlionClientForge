/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05566_ls;

class C05570_lw
implements C01343_At.N02094_a {
    final /* synthetic */ C05566_ls DN;

    C05570_lw(C05566_ls c05566_ls) {
        this.DN = c05566_ls;
    }

    @Override
    public void onClick() {
        C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getEditAlignment().setValue(C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getEditAlignment().isFalse());
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getEditAlignment().isFalse() && C05566_ls.d(this.DN) != null) {
            this.DN.af(true);
        }
        C05566_ls.g(this.DN).cA(C05566_ls.e(this.DN).getEditAlignment().isTrue() ? C01883_LC.b("Hide alignment editor", new Object[0]) : C01883_LC.b("Show alignment editor", new Object[0]));
    }
}

