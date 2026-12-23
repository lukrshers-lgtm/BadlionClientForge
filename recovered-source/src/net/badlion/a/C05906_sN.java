/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C04071_aih;
import net.badlion.a.C05125_db;
import net.badlion.a.C05893_sA;

class C05906_sN
implements C01343_At.N02094_a {
    final /* synthetic */ C05893_sA NK;

    C05906_sN(C05893_sA c05893_sA) {
        this.NK = c05893_sA;
    }

    @Override
    public void onClick() {
        C04071_aih c04071_aih;
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azo().running) {
            C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azo().stop();
        }
        if ((c04071_aih = C05125_db.getInstance().fC().ayu().ayW()) == C04071_aih.PLAY) {
            C05125_db.getInstance().fC().ayo();
        } else {
            C05125_db.getInstance().fC().ayp();
        }
    }
}

