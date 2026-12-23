/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01849_KV;
import net.badlion.a.C03027_aGg;
import net.badlion.a.C03029_aGi;
import net.badlion.a.C03040_aGt;
import net.badlion.a.C03184_aJe;
import net.badlion.a.C05125_db;

class C01911_Le
implements Runnable {
    final /* synthetic */ C03027_aGg ado;
    final /* synthetic */ C01849_KV aqT;

    C01911_Le(C01849_KV c01849_KV, C03027_aGg c03027_aGg) {
        this.aqT = c01849_KV;
        this.ado = c03027_aGg;
    }

    @Override
    public void run() {
        try {
            C03040_aGt c03040_aGt = new C03040_aGt(this.ado.bxw() ? C03029_aGi.DENY_REQUEST : C03029_aGi.REMOVE, this.ado.getUuid());
            C01849_KV.a(this.aqT, new C03184_aJe("CHANGE_STATE", C05125_db.iR.toJsonTree((Object)c03040_aGt).getAsJsonObject()));
        }
        catch (Exception exception) {
            C01849_KV.LC().catching((Throwable)exception);
        }
    }
}

