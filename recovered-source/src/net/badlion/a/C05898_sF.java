/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02797_aCO;
import net.badlion.a.C05893_sA;
import net.badlion.clientcommon.util.C07040_co;

class C05898_sF
implements C07040_co<C02797_aCO> {
    final /* synthetic */ C05893_sA NK;

    C05898_sF(C05893_sA c05893_sA) {
        this.NK = c05893_sA;
    }

    public C02797_aCO rH() {
        return C05893_sA.a(this.NK).FG() == null ? (C05893_sA.b(this.NK) ? new C02797_aCO(-16711936) : new C02797_aCO(-15994324)) : new C02797_aCO(-65536);
    }

    @Override
    public /* synthetic */ Object get() {
        return this.rH();
    }
}

