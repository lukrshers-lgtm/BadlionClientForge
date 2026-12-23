/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03373_aNH;
import net.badlion.a.C05455_jn;
import net.badlion.clientcommon.util.C07040_co;

class C05462_ju
implements C07040_co<Boolean> {
    final /* synthetic */ C03373_aNH BU;
    final /* synthetic */ C05455_jn BR;

    C05462_ju(C05455_jn c05455_jn, C03373_aNH c03373_aNH) {
        this.BR = c05455_jn;
        this.BU = c03373_aNH;
    }

    public Boolean oX() {
        return this.BR.BL == this.BU;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

