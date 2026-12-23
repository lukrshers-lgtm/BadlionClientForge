/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05957_tL;
import net.badlion.a.C05960_tO;

class C05962_tQ
implements C01343_At.N02094_a {
    final /* synthetic */ C05960_tO Op;

    C05962_tQ(C05960_tO c05960_tO) {
        this.Op = c05960_tO;
    }

    @Override
    public void onClick() {
        C05125_db.getInstance().fI().a(C05957_tL.class, false);
        this.Op.close();
    }
}

