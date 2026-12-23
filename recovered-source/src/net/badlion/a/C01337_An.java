/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01334_Ak;
import net.badlion.a.C02423_VM;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;

class C01337_An
implements C07049_cx<C02423_VM> {
    final /* synthetic */ C02423_VM Yc;
    final /* synthetic */ C01334_Ak Yb;

    C01337_An(C01334_Ak c01334_Ak, C02423_VM c02423_VM) {
        this.Yb = c01334_Ak;
        this.Yc = c02423_VM;
    }

    public void d(C02423_VM c02423_VM) {
        if (C05125_db.getInstance().fo().lW(c02423_VM.getUsername())) {
            C01334_Ak.a(this.Yb).c(this.Yc.getPlayerUUID());
            this.Yb.i(this.Yc);
            this.Yb.bX(false);
            this.Yb.Bl();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.d((C02423_VM)object);
    }
}

