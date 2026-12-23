/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05273_gQ;
import net.badlion.a.C05296_gn;
import net.badlion.a.C05344_hi;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;

class C05343_hh
implements C01343_At.N02094_a {
    final /* synthetic */ C05296_gn Ah;
    final /* synthetic */ C05273_gQ Af;

    C05343_hh(C05273_gQ c05273_gQ, C05296_gn c05296_gn) {
        this.Af = c05273_gQ;
        this.Ah = c05296_gn;
    }

    @Override
    public void onClick() {
        C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Resetting Keybinds", new Object[0]), C01883_LC.b("Are you sure you want to reset your keybind?", new Object[0]), C01883_LC.b("Yes", new Object[0]), C01883_LC.b("No", new Object[0]), new C05344_hi(this));
        C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
    }
}

