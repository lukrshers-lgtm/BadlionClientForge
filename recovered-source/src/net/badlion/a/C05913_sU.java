/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05893_sA;
import net.badlion.a.C05959_tN;
import net.badlion.a.C05960_tO;

class C05913_sU
implements C01343_At.N02094_a {
    final /* synthetic */ C05893_sA NK;

    C05913_sU(C05893_sA c05893_sA) {
        this.NK = c05893_sA;
    }

    @Override
    public void onClick() {
        if (!C05125_db.getInstance().fI().q(C05959_tN.class)) {
            C05125_db.getInstance().fI().f(new C05960_tO());
        }
    }
}

