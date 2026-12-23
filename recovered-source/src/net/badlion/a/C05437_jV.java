/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C03373_aNH;
import net.badlion.a.C05434_jS;

class C05437_jV
implements C01343_At.N02094_a {
    final /* synthetic */ C03373_aNH BU;
    final /* synthetic */ C05434_jS Ce;

    C05437_jV(C05434_jS c05434_jS, C03373_aNH c03373_aNH) {
        this.Ce = c05434_jS;
        this.BU = c03373_aNH;
    }

    @Override
    public void onClick() {
        if (this.Ce.BL != this.BU) {
            this.Ce.BL = this.BU;
            this.Ce.pS();
            this.Ce.pY();
            this.Ce.pZ();
        }
    }
}

