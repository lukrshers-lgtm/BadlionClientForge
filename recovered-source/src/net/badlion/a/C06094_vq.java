/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05828_qp;
import net.badlion.a.C06018_uT;
import net.badlion.a.C06095_vr;
import net.badlion.a.C06223_yM;

class C06094_vq
implements C01343_At.N02094_a {
    final /* synthetic */ C06018_uT PZ;

    C06094_vq(C06018_uT c06018_uT) {
        this.PZ = c06018_uT;
    }

    @Override
    public void onClick() {
        C05125_db.getInstance().fI().a((C06223_yM)new C05828_qp(C01883_LC.b("Create New Profile", new Object[0]), C01883_LC.b("Profile Name:", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C01883_LC.b("Create", new Object[0]), new C06095_vr(this)), true);
    }
}

