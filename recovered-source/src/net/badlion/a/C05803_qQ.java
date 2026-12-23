/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02797_aCO;
import net.badlion.a.C05799_qM;
import net.badlion.clientcommon.util.C07040_co;

class C05803_qQ
implements C07040_co<C02797_aCO> {
    private final C02797_aCO LK = new C02797_aCO(0x60FFFFFF);
    final /* synthetic */ C05799_qM LJ;

    C05803_qQ(C05799_qM c05799_qM) {
        this.LJ = c05799_qM;
    }

    public C02797_aCO rH() {
        return C05799_qM.a(this.LJ).isEmpty() ? this.LK : C02797_aCO.afV;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.rH();
    }
}

