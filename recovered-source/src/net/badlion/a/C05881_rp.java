/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02572_YC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05874_ri;

class C05881_rp
implements Runnable {
    final /* synthetic */ C02572_YC Me;
    final /* synthetic */ C05874_ri Mc;

    C05881_rp(C05874_ri c05874_ri, C02572_YC c02572_YC) {
        this.Mc = c05874_ri;
        this.Me = c02572_YC;
    }

    @Override
    public void run() {
        C05125_db.getInstance().getWrapper().getModProfileManager().j(this.Me);
    }
}

