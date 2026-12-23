/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01418_CO;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C02797_aCO;
import net.badlion.clientcommon.util.C07040_co;

class C01419_CP
implements C07040_co<C02797_aCO> {
    final /* synthetic */ C01813_Jm abE;
    final /* synthetic */ C01418_CO abF;

    C01419_CP(C01418_CO c01418_CO, C01813_Jm c01813_Jm) {
        this.abF = c01418_CO;
        this.abE = c01813_Jm;
    }

    public C02797_aCO rH() {
        return C01418_CO.a(this.abF, this.abE);
    }

    @Override
    public /* synthetic */ Object get() {
        return this.rH();
    }
}

