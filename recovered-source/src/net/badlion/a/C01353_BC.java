/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01402_Bz;
import net.badlion.a.C02797_aCO;
import net.badlion.clientcommon.util.C07040_co;

class C01353_BC
implements C07040_co<C02797_aCO> {
    final /* synthetic */ C01402_Bz ZY;

    C01353_BC(C01402_Bz c01402_Bz) {
        this.ZY = c01402_Bz;
    }

    public C02797_aCO rH() {
        return this.ZY.Cf.isLocked() ? new C02797_aCO(-11513776) : C02797_aCO.afV;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.rH();
    }
}

