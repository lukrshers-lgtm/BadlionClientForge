/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03935_agD;
import net.badlion.a.C05125_db;
import net.badlion.a.C05823_qk;
import net.badlion.a.C05893_sA;
import net.badlion.a.C05896_sD;
import net.badlion.a.C05918_sZ;
import net.badlion.a.C06223_yM;

class C05895_sC
implements C01343_At.N02094_a {
    final /* synthetic */ C05893_sA NK;

    C05895_sC(C05893_sA c05893_sA) {
        this.NK = c05893_sA;
    }

    @Override
    public void onClick() {
        C03935_agD c03935_agD = C05125_db.getInstance().fC().ayk().azm();
        C03935_agD.N05044_a n05044_a = c03935_agD.aAr();
        if (n05044_a != C03935_agD.N05044_a.OK) {
            C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Can not render video", new Object[0]), C05893_sA.a(this.NK, n05044_a), null, C01883_LC.b("Ok", new Object[0]), new C05896_sD(this));
            C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
        } else {
            C05125_db.getInstance().fI().a((C06223_yM)new C05918_sZ(), true);
        }
    }
}

