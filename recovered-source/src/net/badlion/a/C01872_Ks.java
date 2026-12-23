/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01798_JX;
import net.badlion.a.C01863_Kj;
import net.badlion.a.C01876_Kw;
import net.badlion.a.C05264_gH;
import net.badlion.a.C06310_zu;

public class C01872_Ks
implements C01876_Kw {
    private final N02669_a acu;
    private final boolean aou;

    public C01872_Ks(N02669_a n02669_a, boolean bl) {
        this.acu = n02669_a;
        this.aou = bl;
        if (bl && (n02669_a == N02669_a.TOP || n02669_a == N02669_a.BOTTOM) || !bl && (n02669_a == N02669_a.LEFT || n02669_a == N02669_a.RIGHT)) {
            throw new IllegalArgumentException("Align type can't be " + (Object)((Object)n02669_a) + " for " + (bl ? "X" : "Y") + " values");
        }
    }

    @Override
    public float a(C05264_gH<?> c05264_gH, float f2, C01863_Kj.N02659_a n02659_a) {
        C06310_zu<?> c06310_zu;
        C06310_zu<?> c06310_zu2 = c06310_zu = c05264_gH instanceof C06310_zu ? ((C06310_zu)c05264_gH).Bd() : null;
        float f3 = c06310_zu == null ? f2 : (this.aou ? c06310_zu.getWidth() : c06310_zu.getHeight());
        float f4 = this.aou ? c05264_gH.getWidth() : c05264_gH.getHeight();
        C01798_JX c01798_JX = c05264_gH.nm();
        switch (this.acu) {
            case TOP: {
                return c06310_zu != null || c01798_JX == null ? 0.0f : c01798_JX.Ke();
            }
            case LEFT: {
                return c06310_zu != null || c01798_JX == null ? 0.0f : c01798_JX.Kh();
            }
            case RIGHT: {
                if (c06310_zu != null || c01798_JX == null) {
                    return f3 - f4;
                }
                return f3 - f4 - c01798_JX.Kg();
            }
            case BOTTOM: {
                if (c06310_zu != null || c01798_JX == null) {
                    return f3 - f4;
                }
                return f3 - f4 - c01798_JX.Kf();
            }
            case CENTER: {
                return (f3 - f4) / 2.0f;
            }
        }
        return 0.0f;
    }

    @Override
    public String KA() {
        return this.acu.name();
    }

    public static enum N02669_a {
        CENTER,
        TOP,
        BOTTOM,
        LEFT,
        RIGHT;

    }
}

