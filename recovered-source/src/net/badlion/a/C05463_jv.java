/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C03373_aNH;
import net.badlion.a.C05455_jn;

class C05463_jv
implements C01343_At.N02094_a {
    final /* synthetic */ C03373_aNH BU;
    final /* synthetic */ C05455_jn BR;

    C05463_jv(C05455_jn c05455_jn, C03373_aNH c03373_aNH) {
        this.BR = c05455_jn;
        this.BU = c03373_aNH;
    }

    @Override
    public void onClick() {
        if (this.BR.BL != this.BU) {
            this.BR.BL = this.BU;
            this.BR.pS();
            this.BR.pY();
            this.BR.pZ();
        }
    }
}

