/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04704_aue;
import net.badlion.a.C05125_db;
import net.badlion.a.C05580_mF;
import net.badlion.a.C05589_mO;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;

class C05588_mN
implements C01343_At.N02094_a {
    final /* synthetic */ C04704_aue FY;
    final /* synthetic */ C05580_mF FX;

    C05588_mN(C05580_mF c05580_mF, C04704_aue c04704_aue) {
        this.FX = c05580_mF;
        this.FY = c04704_aue;
    }

    @Override
    public void onClick() {
        C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Delete text row", new Object[0]), C01883_LC.b("Are you sure you want to delete this row?", new Object[0]), C01883_LC.b("Delete", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C05823_qk.N07207_a.DELETE, new C05589_mO(this));
        C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
    }
}

