/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05427_jL;
import net.badlion.a.C05434_jS;
import net.badlion.a.C06223_yM;

class C05435_jT
implements C01343_At.N02094_a {
    final /* synthetic */ C05434_jS Ce;

    C05435_jT(C05434_jS c05434_jS) {
        this.Ce = c05434_jS;
    }

    @Override
    public void onClick() {
        C05125_db.getInstance().fI().o(C05434_jS.class);
        C05125_db.getInstance().fI().a((C06223_yM)new C05427_jL(this.Ce), true);
    }
}

