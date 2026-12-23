/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import net.badlion.a.C01994_NH;
import net.badlion.a.C02002_NP;
import net.badlion.a.C02088_Ow;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02899_aEK;
import net.badlion.a.C02975_aFh;
import net.badlion.a.C02978_aFk;
import net.badlion.a.C03089_aHp;
import net.badlion.a.C03093_aHt;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class C02984_aFq
extends C02975_aFh<N03933_a> {
    @Override
    protected void a(N03933_a n03933_a, C02899_aEK.N03840_a<?> n03840_a) {
        if (n03933_a.cyc.cB()) {
            return;
        }
        float f2 = n03933_a.xOffset;
        float f3 = n03933_a.yOffset;
        float f4 = n03933_a.zOffset;
        C03093_aHt<?> c03093_aHt = n03933_a.cyh;
        Vector3f vector3f = C07002_bi.N(f2, -f3, f4);
        if (n03840_a.cxZ == C02002_NP.class) {
            float f5 = c03093_aHt.byF().bye();
            if ((double)f5 > 5.7 && (double)f5 < 6.7) {
                vector3f.x *= 0.95f;
                vector3f.add(0.0f, 0.25f, 0.3f);
                C03089_aHp c03089_aHp = c03093_aHt.byF().byd().get(0);
                vector3f.add(c03089_aHp.cAn.x * 0.1f, c03089_aHp.cAn.z * 0.1f, c03089_aHp.cAn.y * 0.1f);
                for (int i = 0; i < 3; ++i) {
                    C02002_NP c02002_NP = (C02002_NP)n03840_a.b(n03933_a);
                    c02002_NP.c(n03933_a.cyc.btw());
                    c02002_NP.a(n03933_a.cyc.btE());
                    c02002_NP.a((Vector3fc)vector3f);
                    this.a(c02002_NP);
                }
            }
        } else if (n03840_a.cxZ == C02088_Ow.class) {
            float f6 = c03093_aHt.byF().bye();
            if ((double)f6 > 6.3 && (double)f6 < 6.4) {
                Vector3f vector3f2 = C07002_bi.i((Vector3fc)vector3f).add(0.025f, 0.45f, 0.0f);
                for (int i = 0; i < 8; ++i) {
                    Object obj = n03840_a.b(n03933_a);
                    ((C01994_NH)obj).c(n03933_a.cyc.btw());
                    ((C01994_NH)obj).a(n03933_a.cyc.btE());
                    ((C01994_NH)obj).a((Vector3fc)vector3f2.add(0.0f, 0.0f, 0.1f));
                    this.a((C01994_NH)obj);
                }
            }
        } else {
            Object obj = n03840_a.b(n03933_a);
            ((C01994_NH)obj).c(n03933_a.cyc.btw());
            ((C01994_NH)obj).a(n03933_a.cyc.btE());
            ((C01994_NH)obj).a((Vector3fc)vector3f);
            this.a((C01994_NH)obj);
        }
    }

    public static class N03933_a
    extends C02978_aFk {
        public final C03093_aHt<?> cyh;
        public final float xOffset;
        public final float yOffset;
        public final float zOffset;

        public N03933_a(C02804_aCV c02804_aCV, C02862_aDa c02862_aDa, C03093_aHt c03093_aHt, float f2, float f3, float f4) {
            super(c02804_aCV, c02862_aDa);
            this.cyh = c03093_aHt;
            this.xOffset = f2;
            this.yOffset = f3;
            this.zOffset = f4;
        }
    }
}

