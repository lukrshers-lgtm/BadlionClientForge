/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05882_rq;

class C05885_rt
implements C01343_At.N02094_a {
    final /* synthetic */ C05882_rq Mm;

    C05885_rt(C05882_rq c05882_rq) {
        this.Mm = c05882_rq;
    }

    @Override
    public void onClick() {
        C05882_rq.b(this.Mm);
        this.Mm.close(true);
    }
}

