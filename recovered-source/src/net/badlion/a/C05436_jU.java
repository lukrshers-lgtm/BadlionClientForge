/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03373_aNH;
import net.badlion.a.C05434_jS;
import net.badlion.clientcommon.util.C07040_co;

class C05436_jU
implements C07040_co<Boolean> {
    final /* synthetic */ C03373_aNH BU;
    final /* synthetic */ C05434_jS Ce;

    C05436_jU(C05434_jS c05434_jS, C03373_aNH c03373_aNH) {
        this.Ce = c05434_jS;
        this.BU = c03373_aNH;
    }

    public Boolean oX() {
        return this.Ce.BL == this.BU;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

