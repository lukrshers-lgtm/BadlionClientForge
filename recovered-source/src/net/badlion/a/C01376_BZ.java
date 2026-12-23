/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01375_BY;
import net.badlion.a.C02797_aCO;
import net.badlion.clientcommon.util.C07040_co;

class C01376_BZ
implements C07040_co<C02797_aCO> {
    final /* synthetic */ C01375_BY aal;

    C01376_BZ(C01375_BY c01375_BY) {
        this.aal = c01375_BY;
    }

    public C02797_aCO rH() {
        return this.aal.Cf.isLocked() ? new C02797_aCO(-11513776) : C02797_aCO.afV;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.rH();
    }
}

