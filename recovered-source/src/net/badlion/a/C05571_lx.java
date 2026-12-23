/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05566_ls;
import net.badlion.a.C05572_ly;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;

class C05571_lx
implements C01343_At.N02094_a {
    final /* synthetic */ C05566_ls DN;

    C05571_lx(C05566_ls c05566_ls) {
        this.DN = c05566_ls;
    }

    @Override
    public void onClick() {
        C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Reset Mods", new Object[0]), C01883_LC.b("Are you sure you want to reset all your mods on screen?", new Object[0]), C01883_LC.b("Reset", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C05823_qk.N07207_a.DELETE, new C05572_ly(this));
        C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
    }
}

