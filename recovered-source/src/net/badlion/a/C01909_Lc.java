/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01849_KV;
import net.badlion.a.C03029_aGi;
import net.badlion.a.C03040_aGt;
import net.badlion.a.C03184_aJe;
import net.badlion.a.C05125_db;

class C01909_Lc
implements Runnable {
    final /* synthetic */ String arb;
    final /* synthetic */ C01849_KV aqT;

    C01909_Lc(C01849_KV c01849_KV, String string) {
        this.aqT = c01849_KV;
        this.arb = string;
    }

    @Override
    public void run() {
        try {
            C03040_aGt c03040_aGt = new C03040_aGt(C03029_aGi.ADD, this.arb);
            C01849_KV.a(this.aqT, new C03184_aJe("CHANGE_STATE", C05125_db.iR.toJsonTree((Object)c03040_aGt).getAsJsonObject()));
        }
        catch (Exception exception) {
            C01849_KV.LC().catching((Throwable)exception);
        }
    }
}

