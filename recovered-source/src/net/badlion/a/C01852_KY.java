/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01849_KV;

class C01852_KY
implements Runnable {
    final /* synthetic */ boolean aqV;
    final /* synthetic */ boolean aqW;
    final /* synthetic */ C01849_KV aqT;

    C01852_KY(C01849_KV c01849_KV, boolean bl, boolean bl2) {
        this.aqT = c01849_KV;
        this.aqV = bl;
        this.aqW = bl2;
    }

    @Override
    public void run() {
        C01849_KV.a(this.aqT, this.aqV, this.aqW);
    }
}

