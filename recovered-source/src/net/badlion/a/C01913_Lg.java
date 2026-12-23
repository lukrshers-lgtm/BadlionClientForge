/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01849_KV;
import net.badlion.a.C03022_aGb;
import net.badlion.a.C03037_aGq;
import net.badlion.a.C03184_aJe;
import net.badlion.a.C05125_db;

class C01913_Lg
implements Runnable {
    final /* synthetic */ C03022_aGb adm;
    final /* synthetic */ C01849_KV aqT;

    C01913_Lg(C01849_KV c01849_KV, C03022_aGb c03022_aGb) {
        this.aqT = c01849_KV;
        this.adm = c03022_aGb;
    }

    @Override
    public void run() {
        try {
            C03037_aGq c03037_aGq = new C03037_aGq(this.adm.getUuid(), !this.adm.isFavorite());
            C01849_KV.a(this.aqT, new C03184_aJe("FAVORITE", C05125_db.iR.toJsonTree((Object)c03037_aGq).getAsJsonObject()));
        }
        catch (Exception exception) {
            C01849_KV.LC().catching((Throwable)exception);
        }
    }
}

