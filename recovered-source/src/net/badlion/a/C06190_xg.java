/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C06184_xa;
import net.badlion.clientcommon.util.C07040_co;

class C06190_xg
implements C07040_co<Boolean> {
    final /* synthetic */ C06184_xa RV;

    C06190_xg(C06184_xa c06184_xa) {
        this.RV = c06184_xa;
    }

    public Boolean oX() {
        return C06184_xa.a(this.RV) == C06184_xa.N07576_a.FAVORITES;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

