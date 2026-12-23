/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01387_Bk;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;

class C01394_Br
implements C07049_cx<C02797_aCO> {
    final /* synthetic */ C01387_Bk ZI;

    C01394_Br(C01387_Bk c01387_Bk) {
        this.ZI = c01387_Bk;
    }

    public void f(C02797_aCO c02797_aCO) {
        this.ZI.Cf.awr();
        C05125_db.getInstance().eY().P(this.ZI.Cf);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((C02797_aCO)object);
    }
}

