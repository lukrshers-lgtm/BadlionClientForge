/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01673_HE;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06018_uT;
import net.badlion.a.C06078_va;
import net.badlion.a.C06223_yM;

class C06024_uZ
implements C01343_At.N02094_a {
    final /* synthetic */ C01673_HE Qa;
    final /* synthetic */ C06018_uT PZ;

    C06024_uZ(C06018_uT c06018_uT, C01673_HE c01673_HE) {
        this.PZ = c06018_uT;
        this.Qa = c01673_HE;
    }

    @Override
    public void onClick() {
        C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("Delete Folder", new Object[0]), C01883_LC.b("Are you sure you would like to delete folder {0} and all of its contents?", this.Qa.FX().getName()), C01883_LC.b("Confirm", new Object[0]), C01883_LC.b("Cancel", new Object[0]), new C06078_va(this)), true);
    }
}

