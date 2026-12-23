/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01387_Bk;
import net.badlion.a.C02797_aCO;
import net.badlion.clientcommon.util.C07040_co;

class C01392_Bp
implements C07040_co<C02797_aCO> {
    final /* synthetic */ C01387_Bk ZI;

    C01392_Bp(C01387_Bk c01387_Bk) {
        this.ZI = c01387_Bk;
    }

    public C02797_aCO rH() {
        return this.ZI.Cf.isLocked() ? new C02797_aCO(-11513776) : C02797_aCO.afV;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.rH();
    }
}

