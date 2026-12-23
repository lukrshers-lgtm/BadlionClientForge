/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05681_oA;
import net.badlion.a.C05725_os;

class C05728_ov
implements C01343_At.N02094_a {
    final /* synthetic */ C05725_os HT;

    C05728_ov(C05725_os c05725_os) {
        this.HT = c05725_os;
    }

    @Override
    public void onClick() {
        this.HT.close();
        C05125_db.getInstance().fI().f(new C05681_oA());
    }
}

