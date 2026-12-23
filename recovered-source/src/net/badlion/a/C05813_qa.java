/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05758_pY;
import net.badlion.a.C05814_qb;

class C05813_qa
implements C01343_At.N02094_a {
    final /* synthetic */ C05758_pY Lc;

    C05813_qa(C05758_pY c05758_pY) {
        this.Lc = c05758_pY;
    }

    @Override
    public void onClick() {
        if (C05758_pY.a(this.Lc) || C05758_pY.b(this.Lc)) {
            return;
        }
        C05758_pY.a(this.Lc, true);
        C05758_pY.c(this.Lc);
        C05125_db.getInstance().fo().a(C05758_pY.d(this.Lc), C05758_pY.e(this.Lc), new C05814_qb(this));
    }
}

