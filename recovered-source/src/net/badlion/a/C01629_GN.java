/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01628_GM;
import net.badlion.a.C05125_db;

class C01629_GN
implements Runnable {
    final /* synthetic */ C01628_GM aiy;

    C01629_GN(C01628_GM c01628_GM) {
        this.aiy = c01628_GM;
    }

    @Override
    public void run() {
        C05125_db.getInstance().fl().Ry().a(this.aiy.aiw, true);
    }
}

