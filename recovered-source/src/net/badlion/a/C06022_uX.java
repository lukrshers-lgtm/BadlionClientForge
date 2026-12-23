/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05828_qp;
import net.badlion.a.C06018_uT;
import net.badlion.a.C06023_uY;
import net.badlion.a.C06223_yM;

class C06022_uX
implements C01343_At.N02094_a {
    final /* synthetic */ C06018_uT PZ;

    C06022_uX(C06018_uT c06018_uT) {
        this.PZ = c06018_uT;
    }

    @Override
    public void onClick() {
        C05125_db.getInstance().fI().a((C06223_yM)new C05828_qp(C01883_LC.b("Create New Folder", new Object[0]), C01883_LC.b("Folder Name:", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C01883_LC.b("Create", new Object[0]), null, new C06023_uY(this)), true);
    }
}

