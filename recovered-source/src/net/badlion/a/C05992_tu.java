/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05990_ts;
import net.badlion.a.C06036_ul;

class C05992_tu
implements C01343_At.N02094_a {
    final /* synthetic */ C05990_ts Od;

    C05992_tu(C05990_ts c05990_ts) {
        this.Od = c05990_ts;
    }

    @Override
    public void onClick() {
        this.Od.close();
        C05125_db.getInstance().fI().f(new C06036_ul(C05990_ts.a(this.Od)));
    }
}

