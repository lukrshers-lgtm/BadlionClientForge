/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05758_pY;
import net.badlion.a.C05816_qd;
import net.badlion.a.C06305_zp;

class C05815_qc
implements C01343_At.N02094_a {
    final /* synthetic */ C05758_pY Lc;

    C05815_qc(C05758_pY c05758_pY) {
        this.Lc = c05758_pY;
    }

    @Override
    public void onClick() {
        if (C05758_pY.b(this.Lc) || C05758_pY.a(this.Lc)) {
            return;
        }
        C05758_pY.b(this.Lc, true);
        C05758_pY.c(this.Lc);
        this.Lc.a(C06305_zp.N07706_a.INFO, C01883_LC.b("Processing login request... This may take a few moments.", new Object[0]), null);
        C05125_db.getInstance().fo().S(new C05816_qd(this));
    }
}

