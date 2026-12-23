/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02572_YC;
import net.badlion.a.C05874_ri;

class C05878_rm
implements C01343_At.N02094_a {
    final /* synthetic */ C02572_YC Md;
    final /* synthetic */ int LC;
    final /* synthetic */ C05874_ri Mc;

    C05878_rm(C05874_ri c05874_ri, C02572_YC c02572_YC, int n) {
        this.Mc = c05874_ri;
        this.Md = c02572_YC;
        this.LC = n;
    }

    @Override
    public void onClick() {
        C05874_ri.b(this.Mc, this.Md);
        C05874_ri.b(this.Mc).setIndex(this.LC);
        C05874_ri.b(this.Mc).Bl();
    }
}

