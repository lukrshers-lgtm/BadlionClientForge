/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01994_NH;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02869_aDh;
import net.badlion.a.C02899_aEK;
import net.badlion.a.C02975_aFh;
import net.badlion.a.C02978_aFk;
import net.badlion.a.C03446_aOb;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06936_aV;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class C02986_aFs
extends C02975_aFh<N03937_a> {
    @Override
    protected void a(N03937_a n03937_a, C02899_aEK.N03840_a<?> n03840_a) {
        C02862_aDa c02862_aDa = n03937_a.cyc;
        if (c02862_aDa.cB()) {
            return;
        }
        for (int i = 0; i < 3; ++i) {
            Vector3f vector3f = this.a(n03937_a.cyi, n03937_a.cyj, n03937_a.blocking);
            Vector3f vector3f2 = vector3f.mul(0.6f);
            Object obj = n03840_a.b(n03937_a);
            ((C01994_NH)obj).a((Vector3fc)vector3f2);
            if (n03937_a.cyi == C02869_aDh.ARM) {
                if (n03937_a.cyj == C06936_aV.THIRD_PERSON_RIGHT_HAND) {
                    ((C01994_NH)obj).c(c02862_aDa.btr());
                    ((C01994_NH)obj).a(c02862_aDa.btz());
                } else {
                    ((C01994_NH)obj).c(c02862_aDa.btq());
                    ((C01994_NH)obj).a(c02862_aDa.bty());
                }
            } else {
                ((C01994_NH)obj).c(c02862_aDa.btu());
                ((C01994_NH)obj).a(c02862_aDa.btC());
            }
            this.a((C01994_NH)obj);
        }
    }

    private Vector3f a(C02869_aDh c02869_aDh, C06936_aV c06936_aV, boolean bl) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        Vector3f vector3f = c02869_aDh.equals((Object)C02869_aDh.ARM) ? C07002_bi.N(0.0f, threadLocalRandom.nextFloat() - 0.5f, threadLocalRandom.nextFloat() - 0.5f) : C07002_bi.N(threadLocalRandom.nextFloat() - 0.5f, threadLocalRandom.nextFloat() - 0.5f, 0.0f);
        if (C05125_db.getInstance().fr().is1_12AndUp()) {
            if (bl) {
                float f2 = c06936_aV == C06936_aV.THIRD_PERSON_LEFT_HAND ? -85.0f : 85.0f;
                Quaternionf quaternionf = C07002_bi.a(C07002_bi.H((float)Math.toRadians(f2), 0.0f, 1.0f, 0.0f));
                vector3f.rotate((Quaternionfc)quaternionf);
            } else {
                float f3 = c06936_aV == C06936_aV.THIRD_PERSON_LEFT_HAND ? -8.0f : 8.0f;
                Quaternionf quaternionf = C07002_bi.a(C07002_bi.H((float)Math.toRadians(f3), 0.0f, 0.0f, 1.0f));
                vector3f.rotate((Quaternionfc)quaternionf);
            }
        }
        return vector3f;
    }

    public static class N03937_a
    extends C02978_aFk {
        public final C03446_aOb sizingData;
        public final C02869_aDh cyi;
        public final C06936_aV cyj;
        public final boolean blocking;

        public N03937_a(C02804_aCV c02804_aCV, C02862_aDa c02862_aDa, C03446_aOb c03446_aOb, C02869_aDh c02869_aDh, C06936_aV c06936_aV, boolean bl) {
            super(c02804_aCV, c02862_aDa);
            this.sizingData = c03446_aOb;
            this.cyi = c02869_aDh;
            this.cyj = c06936_aV;
            this.blocking = bl;
        }
    }
}

