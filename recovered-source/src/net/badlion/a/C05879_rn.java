/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05874_ri;
import net.badlion.clientcommon.util.C07040_co;

class C05879_rn
implements C07040_co<Boolean> {
    final /* synthetic */ int LC;
    final /* synthetic */ C05874_ri Mc;

    C05879_rn(C05874_ri c05874_ri, int n) {
        this.Mc = c05874_ri;
        this.LC = n;
    }

    public Boolean oX() {
        return C05874_ri.b(this.Mc).getIndex() == this.LC;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

