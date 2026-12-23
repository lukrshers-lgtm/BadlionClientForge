/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C06110_wF;
import net.badlion.a.C06111_wG;

class C06117_wM
implements C01343_At.N02094_a {
    final /* synthetic */ C06111_wG Rx;

    C06117_wM(C06111_wG c06111_wG) {
        this.Rx = c06111_wG;
    }

    @Override
    public void onClick() {
        this.Rx.b(C06110_wF.NONE);
        if (this.Rx.Rm) {
            this.Rx.BI.Eg().cf("");
            this.Rx.Rm = false;
        }
    }
}

