/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01402_Bz;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;

class C01355_BE
implements C07049_cx<C02797_aCO> {
    final /* synthetic */ C01402_Bz ZY;

    C01355_BE(C01402_Bz c01402_Bz) {
        this.ZY = c01402_Bz;
    }

    public void f(C02797_aCO c02797_aCO) {
        this.ZY.Cf.awr();
        C05125_db.getInstance().eY().P(this.ZY.Cf);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((C02797_aCO)object);
    }
}

