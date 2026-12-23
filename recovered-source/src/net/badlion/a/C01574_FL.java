/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01570_FH;
import net.badlion.a.C02797_aCO;
import net.badlion.clientcommon.util.C07040_co;

class C01574_FL
implements C07040_co<C02797_aCO> {
    final /* synthetic */ C01570_FH agG;

    C01574_FL(C01570_FH c01570_FH) {
        this.agG = c01570_FH;
    }

    public C02797_aCO rH() {
        C02797_aCO c02797_aCO = C01570_FH.b(this.agG).nv().om().getTextColor();
        C02797_aCO c02797_aCO2 = C01570_FH.b(this.agG).nv().oh();
        return new C02797_aCO().K(c02797_aCO).c(c02797_aCO2, C01570_FH.c(this.agG).bHp().floatValue());
    }

    @Override
    public /* synthetic */ Object get() {
        return this.rH();
    }
}

