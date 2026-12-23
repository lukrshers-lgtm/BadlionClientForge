/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3fc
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
import org.joml.Vector3fc;

public class C02985_aFr
extends C02975_aFh<N03935_a> {
    @Override
    protected void a(N03935_a n03935_a, C02899_aEK.N03840_a<?> n03840_a) {
        int n = 1;
        C03379_aNN c03379_aNN = C05125_db.getInstance().eY().a(n03935_a.Cf.brL());
        if (c03379_aNN != null) {
            n = c03379_aNN.bHU();
        }
        for (int i = 0; i < n; ++i) {
            Object obj = n03840_a.b(n03935_a);
            ((C01994_NH)obj).a((Vector3fc)C07002_bi.N(n03935_a.x, n03935_a.y, n03935_a.z));
            this.a((C01994_NH)obj);
        }
    }

    public static class N03935_a
    extends C02978_aFk {
        public final float x;
        public final float y;
        public final float z;

        public N03935_a(C02804_aCV c02804_aCV, C02862_aDa c02862_aDa, float f2, float f3, float f4) {
            super(c02804_aCV, c02862_aDa);
            this.x = f2;
            this.y = f3;
            this.z = f4;
        }
    }
}

