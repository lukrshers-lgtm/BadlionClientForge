/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01620_GE;
import net.badlion.clientcommon.util.C07040_co;

class C01623_GH
implements C07040_co<Boolean> {
    final /* synthetic */ C01620_GE aiv;

    C01623_GH(C01620_GE c01620_GE) {
        this.aiv = c01620_GE;
    }

    public Boolean oX() {
        return C01620_GE.a(this.aiv) > 1;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

