/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03372_aNG;
import net.badlion.a.C05125_db;
import net.badlion.a.C05348_hm;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;

class C05355_ht
implements C01343_At.N02094_a {
    final /* synthetic */ C05348_hm Ap;

    C05355_ht(C05348_hm c05348_hm) {
        this.Ap = c05348_hm;
    }

    @Override
    public void onClick() {
        if (!C05125_db.minecraft.Vu()) {
            C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("LAN Server Unavailable", new Object[0]), C01883_LC.b("You must be in single player to open to LAN.", new Object[0]), C01883_LC.b("OK", new Object[0]), null, C05823_qk.N07207_a.CONFIRM, null), true);
            return;
        }
        if (C05125_db.minecraft.Vv()) {
            C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("LAN Server", new Object[0]), C01883_LC.b("This world is already open to LAN.", new Object[0]), C01883_LC.b("OK", new Object[0]), null, C05823_qk.N07207_a.CONFIRM, null), true);
            return;
        }
        if (C03372_aNG.isAvailable() && !C03372_aNG.bHx().bHw()) {
            C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("LAN Server", new Object[0]), C01883_LC.b("Can't open to LAN while world hosting is active!", new Object[0]), C01883_LC.b("OK", new Object[0]), null, C05823_qk.N07207_a.CONFIRM, null), true);
            return;
        }
        this.Ap.close();
        C05125_db.jg.cP();
    }
}

