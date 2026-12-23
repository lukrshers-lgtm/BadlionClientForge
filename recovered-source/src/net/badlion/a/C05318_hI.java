/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05348_hm;
import net.badlion.a.C05743_pJ;

class C05318_hI
implements C01343_At.N02094_a {
    final /* synthetic */ C05348_hm Ap;

    C05318_hI(C05348_hm c05348_hm) {
        this.Ap = c05348_hm;
    }

    @Override
    public void onClick() {
        this.Ap.close();
        C05125_db.getInstance().fI().j(C05743_pJ.class);
    }
}

