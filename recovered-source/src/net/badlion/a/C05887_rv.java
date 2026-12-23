/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02581_YL;
import net.badlion.a.C05882_rq;
import net.badlion.clientcommon.util.C07040_co;

class C05887_rv
implements C07040_co<Boolean> {
    final /* synthetic */ C02581_YL Mn;
    final /* synthetic */ C05882_rq Mm;

    C05887_rv(C05882_rq c05882_rq, C02581_YL c02581_YL) {
        this.Mm = c05882_rq;
        this.Mn = c02581_YL;
    }

    public Boolean oX() {
        return C05882_rq.c(this.Mm).contains(this.Mn.getInternalName());
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

