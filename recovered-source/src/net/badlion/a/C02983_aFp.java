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

public class C02983_aFp
extends C02975_aFh<N03931_a> {
    @Override
    protected void a(N03931_a n03931_a, C02899_aEK.N03840_a<?> n03840_a) {
        if (n03931_a.cyc.cB()) {
            return;
        }
        C02862_aDa c02862_aDa = n03931_a.cyc;
        int n = 1;
        C03379_aNN c03379_aNN = C05125_db.getInstance().eY().a(n03931_a.Cf.brL());
        if (c03379_aNN != null) {
            n = c03379_aNN.bHU();
        }
        for (int i = 0; i < n; ++i) {
            Object obj = n03840_a.b(n03931_a);
            ((C01994_NH)obj).a(C07002_bi.cGP);
            ((C01994_NH)obj).c(c02862_aDa.btx());
            ((C01994_NH)obj).a(c02862_aDa.btF());
            this.a((C01994_NH)obj);
        }
    }

    public static class N03931_a
    extends C02978_aFk {
        public final float xOffset;
        public final float yOffset;
        public final float zOffset;

        public N03931_a(C02804_aCV c02804_aCV, C02862_aDa c02862_aDa, float f2, float f3, float f4) {
            super(c02804_aCV, c02862_aDa);
            this.xOffset = f2;
            this.yOffset = f3;
            this.zOffset = f4;
        }
    }
}

