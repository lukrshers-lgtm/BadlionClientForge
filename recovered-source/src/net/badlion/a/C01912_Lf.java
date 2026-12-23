/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01849_KV;
import net.badlion.a.C03022_aGb;
import net.badlion.a.C03029_aGi;
import net.badlion.a.C03040_aGt;
import net.badlion.a.C03184_aJe;
import net.badlion.a.C05125_db;

class C01912_Lf
implements Runnable {
    final /* synthetic */ C03022_aGb adm;
    final /* synthetic */ C01849_KV aqT;

    C01912_Lf(C01849_KV c01849_KV, C03022_aGb c03022_aGb) {
        this.aqT = c01849_KV;
        this.adm = c03022_aGb;
    }

    @Override
    public void run() {
        try {
            C03040_aGt c03040_aGt = new C03040_aGt(C03029_aGi.REMOVE, this.adm.getUuid());
            C01849_KV.a(this.aqT, new C03184_aJe("CHANGE_STATE", C05125_db.iR.toJsonTree((Object)c03040_aGt).getAsJsonObject()));
        }
        catch (Exception exception) {
            C01849_KV.LC().catching((Throwable)exception);
        }
    }
}

