/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01849_KV;
import net.badlion.a.C05125_db;

class C01853_KZ
implements Runnable {
    final /* synthetic */ String aqX;
    final /* synthetic */ C01849_KV aqT;

    C01853_KZ(C01849_KV c01849_KV, String string) {
        this.aqT = c01849_KV;
        this.aqX = string;
    }

    @Override
    public void run() {
        C05125_db.getInstance().getWrapper().sendStreamsMessage(this.aqX);
    }
}

