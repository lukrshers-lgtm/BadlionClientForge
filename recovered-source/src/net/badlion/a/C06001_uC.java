/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C06000_uB;
import net.badlion.a.C06011_uM;

class C06001_uC
implements C01343_At.N02094_a {
    final /* synthetic */ C06000_uB Pq;

    C06001_uC(C06000_uB c06000_uB) {
        this.Pq = c06000_uB;
    }

    @Override
    public void onClick() {
        this.Pq.close();
        C05125_db.getInstance().fI().f(new C06011_uM());
    }
}

