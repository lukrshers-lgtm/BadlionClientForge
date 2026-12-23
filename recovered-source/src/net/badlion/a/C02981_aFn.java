/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01994_NH;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02899_aEK;
import net.badlion.a.C02975_aFh;
import net.badlion.a.C02978_aFk;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07002_bi;

public class C02981_aFn
extends C02975_aFh<N03927_a> {
    @Override
    protected void a(N03927_a n03927_a, C02899_aEK.N03840_a<?> n03840_a) {
        if (n03927_a.cyc.cB()) {
            return;
        }
        int n = 1;
        C03379_aNN c03379_aNN = C05125_db.getInstance().eY().a(n03927_a.Cf.brL());
        if (c03379_aNN != null) {
            n = c03379_aNN.bHU();
        }
        for (int i = 0; i < n; ++i) {
            C02862_aDa c02862_aDa = n03927_a.cyc;
            Object obj = n03840_a.b(n03927_a);
            ((C01994_NH)obj).a(C07002_bi.cGP);
            if (n03927_a.cG) {
                ((C01994_NH)obj).c(c02862_aDa.btt());
                ((C01994_NH)obj).a(c02862_aDa.btB());
            } else {
                ((C01994_NH)obj).c(c02862_aDa.bts());
                ((C01994_NH)obj).a(c02862_aDa.btA());
            }
            this.a((C01994_NH)obj);
        }
    }

    public static class N03927_a
    extends C02978_aFk {
        public final boolean cG;

        public N03927_a(C02804_aCV c02804_aCV, C02862_aDa c02862_aDa, boolean bl) {
            super(c02804_aCV, c02862_aDa);
            this.cG = bl;
        }
    }
}

