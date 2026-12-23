/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01723_IB;
import net.badlion.clientcommon.util.C07040_co;

class C01727_IF
implements C07040_co<Boolean> {
    final /* synthetic */ int LC;
    final /* synthetic */ C01723_IB alj;

    C01727_IF(C01723_IB c01723_IB, int n) {
        this.alj = c01723_IB;
        this.LC = n;
    }

    public Boolean oX() {
        return C01723_IB.a(this.alj) == this.LC;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

