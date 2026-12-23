/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C03964_agg;
import net.badlion.a.C05125_db;
import net.badlion.a.C05348_hm;

class C05350_ho
implements C01343_At.N02094_a {
    final /* synthetic */ C03964_agg Aq;
    final /* synthetic */ C05348_hm Ap;

    C05350_ho(C05348_hm c05348_hm, C03964_agg c03964_agg) {
        this.Ap = c05348_hm;
        this.Aq = c03964_agg;
    }

    @Override
    public void onClick() {
        this.Aq.azZ();
        C05125_db.getInstance().fI().m(C05348_hm.class);
    }
}

