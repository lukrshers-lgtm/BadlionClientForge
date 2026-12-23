/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01620_GE;
import net.badlion.clientcommon.util.C07040_co;

class C01621_GF
implements C07040_co<Boolean> {
    final /* synthetic */ C01620_GE aiv;

    C01621_GF(C01620_GE c01620_GE) {
        this.aiv = c01620_GE;
    }

    public Boolean oX() {
        return C01620_GE.a(this.aiv) + 1 <= C01620_GE.b(this.aiv);
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

