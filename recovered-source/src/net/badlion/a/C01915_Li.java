/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01849_KV;
import net.badlion.a.C03041_aGu;
import net.badlion.a.C03184_aJe;
import net.badlion.a.C05125_db;

class C01915_Li
implements Runnable {
    final /* synthetic */ String arc;
    final /* synthetic */ C01849_KV aqT;

    C01915_Li(C01849_KV c01849_KV, String string) {
        this.aqT = c01849_KV;
        this.arc = string;
    }

    @Override
    public void run() {
        try {
            C03041_aGu c03041_aGu = new C03041_aGu(this.arc);
            C01849_KV.a(this.aqT, new C03184_aJe("CHANGE_SERVER", C05125_db.iR.toJsonTree((Object)c03041_aGu).getAsJsonObject()));
        }
        catch (Exception exception) {
            C01849_KV.LC().catching((Throwable)exception);
        }
    }
}

