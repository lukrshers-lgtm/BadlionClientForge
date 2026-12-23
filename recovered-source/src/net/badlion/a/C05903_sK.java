/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C03935_agD;
import net.badlion.a.C04026_ahp;
import net.badlion.a.C05125_db;
import net.badlion.a.C05893_sA;
import net.badlion.a.C06025_ua;

class C05903_sK
implements C01343_At.N02094_a {
    final /* synthetic */ C05893_sA NK;

    C05903_sK(C05893_sA c05893_sA) {
        this.NK = c05893_sA;
    }

    @Override
    public void onClick() {
        C03935_agD c03935_agD = C05125_db.getInstance().fC().ayk().azm();
        if (C05893_sA.a(this.NK).FI() == null) {
            long l = C05893_sA.a(this.NK).getLongValue();
            C04026_ahp c04026_ahp = new C04026_ahp(l, "");
            c03935_agD.a(c04026_ahp);
            C05125_db.getInstance().fI().d(new C06025_ua(C05893_sA.a(this.NK).FD(), c04026_ahp), true);
        } else {
            c03935_agD.aBk().remove(C05893_sA.a(this.NK).FI());
            C05893_sA.a(this.NK).FE();
        }
    }
}

