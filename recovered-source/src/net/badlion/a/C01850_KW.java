/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01849_KV;
import net.badlion.a.C03038_aGr;
import net.badlion.a.C03184_aJe;
import net.badlion.a.C05125_db;

class C01850_KW
implements Runnable {
    final /* synthetic */ C01849_KV aqT;

    C01850_KW(C01849_KV c01849_KV) {
        this.aqT = c01849_KV;
    }

    @Override
    public void run() {
        while (!C01849_KV.a(this.aqT)) {
            C03038_aGr c03038_aGr = new C03038_aGr(C03038_aGr.N03995_a.FRIENDS_AND_PENDING);
            C01849_KV.a(this.aqT, new C03184_aJe("FETCH_LIST", C05125_db.iR.toJsonTree((Object)c03038_aGr).getAsJsonObject()));
            try {
                Thread.sleep(5000L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
        }
    }
}

