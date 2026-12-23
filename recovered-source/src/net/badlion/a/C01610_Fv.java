/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01609_Fu;
import net.badlion.a.C01611_Fw;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;

class C01610_Fv
implements C01343_At.N02094_a {
    final /* synthetic */ C01609_Fu agg;

    C01610_Fv(C01609_Fu c01609_Fu) {
        this.agg = c01609_Fu;
    }

    @Override
    public void onClick() {
        C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Warning", new Object[0]), C01883_LC.b("Are you sure you want to remove this mod?", new Object[0]), C01883_LC.b("Confirm", new Object[0]), C01883_LC.b("Cancel", new Object[0]), new C01611_Fw(this));
        C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
    }
}

