/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01397_Bu;
import net.badlion.a.C01399_Bw;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.clientcommon.util.C07049_cx;

class C01398_Bv
implements C01343_At.N02094_a {
    final /* synthetic */ C07049_cx ZN;
    final /* synthetic */ C01397_Bu ZO;

    C01398_Bv(C01397_Bu c01397_Bu, C07049_cx c07049_cx) {
        this.ZO = c01397_Bu;
        this.ZN = c07049_cx;
    }

    @Override
    public void onClick() {
        if (this.ZN != null) {
            C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Delete Outfit", new Object[0]), C01883_LC.b("Are you sure you want to delete this outfit?", new Object[0]), C01883_LC.b("Delete", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C05823_qk.N07207_a.DELETE, new C01399_Bw(this));
            C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
        }
    }
}

