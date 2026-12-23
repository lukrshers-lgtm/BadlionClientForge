/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05856_rQ;
import net.badlion.a.C05856_rQ$N07241_a;
import net.badlion.clientcommon.util.C07040_co;

class C05859_rT
implements C07040_co<Boolean> {
    final /* synthetic */ C05856_rQ$N07241_a MI;
    final /* synthetic */ C05856_rQ MH;

    C05859_rT(C05856_rQ c05856_rQ, C05856_rQ$N07241_a c05856_rQ$N07241_a) {
        this.MH = c05856_rQ;
        this.MI = c05856_rQ$N07241_a;
    }

    public Boolean oX() {
        return this.MI.equals(C05856_rQ.f(this.MH).get());
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

