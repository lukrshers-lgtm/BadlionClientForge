/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01576_FN;
import net.badlion.a.C02797_aCO;
import net.badlion.clientcommon.util.C07040_co;

class C01578_FP
implements C07040_co<C02797_aCO> {
    final /* synthetic */ C01576_FN agT;

    C01578_FP(C01576_FN c01576_FN) {
        this.agT = c01576_FN;
    }

    public C02797_aCO rH() {
        C02797_aCO c02797_aCO = C01576_FN.a(this.agT).nv().om().getTextColor();
        C02797_aCO c02797_aCO2 = C01576_FN.a(this.agT).nv().oh();
        return new C02797_aCO().K(c02797_aCO).c(c02797_aCO2, C01576_FN.b(this.agT).bHp().floatValue());
    }

    @Override
    public /* synthetic */ Object get() {
        return this.rH();
    }
}

