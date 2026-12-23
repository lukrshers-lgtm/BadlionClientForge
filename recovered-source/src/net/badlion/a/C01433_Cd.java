/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C01343_At;
import net.badlion.a.C01375_BY;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

class C01433_Cd
implements C01343_At.N02094_a {
    final /* synthetic */ List aam;
    final /* synthetic */ C01375_BY aal;

    C01433_Cd(C01375_BY c01375_BY, List list) {
        this.aal = c01375_BY;
        this.aam = list;
    }

    @Override
    public void onClick() {
        C01375_BY.b(this.aal);
        if (C01375_BY.c(this.aal) < 0) {
            C01375_BY.a(this.aal, C01375_BY.d(this.aal).size() - 1);
        }
        C02804_aCV c02804_aCV = (C02804_aCV)C01375_BY.d(this.aal).get(C01375_BY.c(this.aal));
        C01375_BY.a(this.aal, c02804_aCV);
        C06309_zt c06309_zt = C01375_BY.e(this.aal);
        C06310_zu c06310_zu = (C06310_zu)this.aam.get(this.aam.size() - 1);
        c06310_zu.rE();
        this.aal.x(c06310_zu);
        this.aal.y(c06309_zt);
        c06309_zt.k(this.aal.ZF);
        this.aal.bm(true);
    }
}

