/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01849_KV;
import net.badlion.a.C03039_aGs;
import net.badlion.a.C03184_aJe;
import net.badlion.a.C05110_dM;
import net.badlion.a.C05125_db;

class C01914_Lh
implements Runnable {
    final /* synthetic */ C01849_KV aqT;

    C01914_Lh(C01849_KV c01849_KV) {
        this.aqT = c01849_KV;
    }

    @Override
    public void run() {
        try {
            C05110_dM c05110_dM = C05125_db.getInstance().getWrapper().getActiveModProfile().getFriendSettings();
            C03039_aGs c03039_aGs = new C03039_aGs(C01849_KV.b(this.aqT).bxp(), C01849_KV.c(this.aqT), c05110_dM.jc().booleanValue(), c05110_dM.jf().booleanValue());
            C01849_KV.a(this.aqT, new C03184_aJe("UPDATE_SETTINGS", C05125_db.iR.toJsonTree((Object)c03039_aGs).getAsJsonObject()));
        }
        catch (Exception exception) {
            C01849_KV.LC().catching((Throwable)exception);
        }
    }
}

