/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C06110_wF;
import net.badlion.a.C06156_wz;

class C06106_wB
implements C01343_At.N02094_a {
    final /* synthetic */ C06110_wF Rq;
    final /* synthetic */ C06156_wz Rp;

    C06106_wB(C06156_wz c06156_wz, C06110_wF c06110_wF) {
        this.Rp = c06156_wz;
        this.Rq = c06110_wF;
    }

    @Override
    public void onClick() {
        if (this.Rp.BI.Eg().DU().isEmpty()) {
            this.Rp.Rm = false;
            this.Rp.b(this.Rq, null);
        }
    }
}

