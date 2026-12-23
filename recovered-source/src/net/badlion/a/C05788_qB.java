/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05832_qt;
import net.badlion.clientcommon.util.C07040_co;

class C05788_qB
implements C07040_co<Boolean> {
    final /* synthetic */ int LC;
    final /* synthetic */ C05832_qt LB;

    C05788_qB(C05832_qt c05832_qt, int n) {
        this.LB = c05832_qt;
        this.LC = n;
    }

    public Boolean oX() {
        return this.LC == C05832_qt.b(this.LB).getIndex();
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

