/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02581_YL;
import net.badlion.a.C05882_rq;

class C05886_ru
implements C01343_At.N02094_a {
    final /* synthetic */ C02581_YL Mn;
    final /* synthetic */ C05882_rq Mm;

    C05886_ru(C05882_rq c05882_rq, C02581_YL c02581_YL) {
        this.Mm = c05882_rq;
        this.Mn = c02581_YL;
    }

    @Override
    public void onClick() {
        if (!C05882_rq.c(this.Mm).contains(this.Mn.getInternalName())) {
            C05882_rq.c(this.Mm).add(this.Mn.getInternalName());
        } else {
            C05882_rq.c(this.Mm).remove(this.Mn.getInternalName());
        }
    }
}

