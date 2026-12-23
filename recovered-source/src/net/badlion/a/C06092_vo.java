/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C06018_uT;
import net.badlion.a.C06047_uw;
import net.badlion.a.C06223_yM;

class C06092_vo
implements C01343_At.N02094_a {
    final /* synthetic */ String Qd;
    final /* synthetic */ C06018_uT PZ;

    C06092_vo(C06018_uT c06018_uT, String string) {
        this.PZ = c06018_uT;
        this.Qd = string;
    }

    @Override
    public void onClick() {
        C06223_yM c06223_yM = C05125_db.getInstance().fI().e(new C06047_uw(this.PZ, this.Qd));
        if (c06223_yM != null) {
            c06223_yM.focus();
        }
        C06018_uT.f(this.PZ).o(0, 0, 0);
    }
}

