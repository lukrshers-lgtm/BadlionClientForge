/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01670_HB;
import net.badlion.a.C02474_WK;
import net.badlion.clientcommon.util.C07040_co;

class C01672_HD
implements C07040_co<C02474_WK> {
    final /* synthetic */ C01670_HB ajx;

    C01672_HD(C01670_HB c01670_HB) {
        this.ajx = c01670_HB;
    }

    public C02474_WK FU() {
        C02474_WK c02474_WK = C01670_HB.a(this.ajx).getResourceLocation();
        if (c02474_WK == null) {
            C01670_HB.a(this.ajx).aiw();
            return C01670_HB.a(this.ajx).getResourceLocation();
        }
        return c02474_WK;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.FU();
    }
}

