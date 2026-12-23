/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01863_Kj;
import net.badlion.a.C01876_Kw;
import net.badlion.a.C05264_gH;
import net.badlion.a.C06310_zu;

public class C01875_Kv
implements C01876_Kw {
    private final float aox;
    private float aoy = 0.0f;

    public C01875_Kv(float f2) {
        this.aox = f2;
    }

    @Override
    public float a(C05264_gH<?> c05264_gH, float f2, C01863_Kj.N02659_a n02659_a) {
        C06310_zu<?> c06310_zu;
        C06310_zu<?> c06310_zu2 = c06310_zu = c05264_gH instanceof C06310_zu ? ((C06310_zu)c05264_gH).Bd() : null;
        if (c06310_zu == null) {
            this.aoy = this.aox * f2;
        } else {
            float f3 = n02659_a == C01863_Kj.N02659_a.WIDTH ? c06310_zu.getWidth() : c06310_zu.getHeight();
            this.aoy = this.aox * f3;
        }
        return this.aoy;
    }

    @Override
    public String KA() {
        return (int)(this.aox % 100.0f) + "% | " + this.aoy + "px";
    }
}

