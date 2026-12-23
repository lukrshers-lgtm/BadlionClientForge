/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01421_CR;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C02797_aCO;
import net.badlion.clientcommon.util.C07040_co;

class C01423_CT
implements C07040_co<C02797_aCO> {
    final /* synthetic */ C01813_Jm abE;
    final /* synthetic */ C01421_CR abJ;

    C01423_CT(C01421_CR c01421_CR, C01813_Jm c01813_Jm) {
        this.abJ = c01421_CR;
        this.abE = c01813_Jm;
    }

    public C02797_aCO rH() {
        return C01421_CR.a(this.abJ, this.abE);
    }

    @Override
    public /* synthetic */ Object get() {
        return this.rH();
    }
}

