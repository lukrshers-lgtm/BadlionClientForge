/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05265_gI;
import net.badlion.a.C06310_zu;

public class C01426_CW
extends C06310_zu<C01426_CW> {
    private final float abL;
    private N02180_a abM = N02180_a.HORIZONTAL;
    private float abN = 0.2f;
    private float abO = 0.2f;
    private float abP = 0.6f;

    public C01426_CW(float f2) {
        this.abL = f2;
        this.c(C01856_Kc.RENDER);
    }

    public C01426_CW(float f2, N02180_a n02180_a) {
        this(f2);
        this.abM = n02180_a;
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        float f2 = this.abL;
        if (this.abM == N02180_a.HORIZONTAL) {
            float f3 = Math.round(this.abN * this.width);
            float f4 = Math.round(this.abO * this.width);
            float f5 = Math.round(this.abP * this.width);
            C05265_gI.a(this.x, this.y + this.height / 2.0f - f2 / 2.0f, f3, f2, new C02797_aCO(-14826497));
            C05265_gI.a(this.x + f3, this.y + this.height / 2.0f - f2 / 2.0f, f4, f2, new C02797_aCO(-592138));
            C05265_gI.a(this.x + f3 + f4, this.y + this.height / 2.0f - f2 / 2.0f, f5, f2, new C02797_aCO(-741078));
        } else {
            float f6 = Math.round(this.abN * this.height);
            float f7 = Math.round(this.abO * this.height);
            float f8 = Math.round(this.abP * this.height);
            C05265_gI.a(this.x + this.width / 2.0f - f2 / 2.0f, this.y, f2, f6, new C02797_aCO(-14826497));
            C05265_gI.a(this.x + this.width / 2.0f - f2 / 2.0f, this.y + f6, f2, f7, new C02797_aCO(-592138));
            C05265_gI.a(this.x + this.width / 2.0f - f2 / 2.0f, this.y + f6 + f7, f2, f8, new C02797_aCO(-741078));
        }
        super.a(c01739_IR);
    }

    public C01426_CW g(float f2, float f3, float f4) {
        if (f2 + f3 + f4 > 1.0f) {
            f4 = 1.0f - f2 - f3;
        }
        this.abN = f2;
        this.abO = f3;
        this.abP = f4;
        return this;
    }

    public static enum N02180_a {
        HORIZONTAL,
        VERTICAL;

    }
}

