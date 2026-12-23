/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01723_IB;

class C01728_IG
implements C01343_At.N02094_a {
    final /* synthetic */ int LC;
    final /* synthetic */ C01723_IB alj;

    C01728_IG(C01723_IB c01723_IB, int n) {
        this.alj = c01723_IB;
        this.LC = n;
    }

    @Override
    public void onClick() {
        this.alj.bt(this.LC);
    }
}

