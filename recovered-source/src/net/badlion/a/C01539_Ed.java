/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01538_Ec;
import net.badlion.a.C01540_Ee;
import net.badlion.a.C05125_db;

class C01539_Ed
implements Runnable {
    final /* synthetic */ C01538_Ec ads;

    C01539_Ed(C01538_Ec c01538_Ec) {
        this.ads = c01538_Ec;
    }

    @Override
    public void run() {
        C05125_db.jp.l(new C01540_Ee(this));
    }
}

