/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C03054_aHG;
import net.badlion.a.C03683_abQ;

class C03684_abR
implements Function<C03054_aHG, Float> {
    final /* synthetic */ C03683_abQ aVg;

    C03684_abR(C03683_abQ c03683_abQ) {
        this.aVg = c03683_abQ;
    }

    public Float a(C03054_aHG c03054_aHG) {
        if (c03054_aHG == null) {
            return Float.valueOf(1.0f);
        }
        double d = C03683_abQ.a(this.aVg, (C03683_abQ.N04765_b)c03054_aHG);
        float f = 0.5f * C03683_abQ.a(this.aVg).floatValue();
        f = (float)((double)f + 0.05 * d);
        return Float.valueOf(f);
    }

    public /* synthetic */ Object apply(Object object) {
        return this.a((C03054_aHG)object);
    }
}

