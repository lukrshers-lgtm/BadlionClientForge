/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01994_NH;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02899_aEK;
import net.badlion.a.C02975_aFh;
import net.badlion.a.C02978_aFk;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class C02980_aFm
extends C02975_aFh<N03925_a> {
    @Override
    protected void a(N03925_a n03925_a, C02899_aEK.N03840_a<?> n03840_a) {
        switch (n03925_a.Cf.brv()) {
            case 1: {
                this.c(n03925_a, n03840_a);
                break;
            }
            case 2: {
                this.b(n03925_a, n03840_a);
                this.b(n03925_a, n03840_a);
            }
        }
    }

    private void b(N03925_a n03925_a, C02899_aEK.N03840_a<?> n03840_a) {
        C02862_aDa c02862_aDa = n03925_a.cyc;
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        Vector3f vector3f = c02862_aDa.btL();
        Object obj = n03840_a.b(n03925_a);
        ((C01994_NH)obj).a((Vector3fc)vector3f);
        float f2 = (threadLocalRandom.nextFloat() * 6.0f - 3.0f) * 0.25f;
        float f3 = (threadLocalRandom.nextFloat() * 6.0f - 3.0f) * 0.25f;
        ((C01994_NH)obj).c(new Vector3f(vector3f.x() + f2, vector3f.y() + 1.78f, vector3f.z() + f3));
        this.a((C01994_NH)obj);
    }

    private void c(N03925_a n03925_a, C02899_aEK.N03840_a<?> n03840_a) {
        C02862_aDa c02862_aDa = n03925_a.cyc;
        Vector3f vector3f = c02862_aDa.btL();
        double d2 = 0.4;
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        double d3 = 0.0;
        for (int i = 16; i >= 0; --i) {
            Object obj = n03840_a.b(n03925_a);
            ((C01994_NH)obj).a((Vector3fc)vector3f);
            float f2 = (float)(d2 * Math.cos(d3 += 0.39269908169872414)) + (float)(threadLocalRandom.nextInt(100) - 50) * 0.001f;
            float f3 = (float)(d2 * Math.sin(d3)) + (float)(threadLocalRandom.nextInt(100) - 50) * 0.001f;
            ((C01994_NH)obj).cn(threadLocalRandom.nextInt(5) + 22);
            ((C01994_NH)obj).c(new Vector3f(f2, 0.0f, f3));
            ((C01994_NH)obj).b(new Vector3f(f2 * 0.1f, 0.12f, f3 * 0.1f));
            this.a((C01994_NH)obj);
        }
    }

    public static class N03925_a
    extends C02978_aFk {
        public N03925_a(C02804_aCV c02804_aCV, C02862_aDa c02862_aDa) {
            super(c02804_aCV, c02862_aDa);
        }
    }
}

