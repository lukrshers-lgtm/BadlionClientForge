/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01863_Kj;
import net.badlion.a.C01865_Kl;
import net.badlion.a.C06310_zu;

public class C01860_Kg
extends C01863_Kj {
    private final float aiO;
    private float aok;
    private float aol = -1.0f;

    public C01860_Kg() {
        this(0.0f);
    }

    public C01860_Kg(float f2) {
        this.aiO = f2;
    }

    @Override
    public float Ky() {
        if (this.initialized && this.aok >= 0.0f) {
            return this.aol;
        }
        return this.aok;
    }

    public void bo(float f2) {
        if (f2 > 0.0f) {
            this.aol = f2;
            this.initialized = true;
        }
    }

    @Override
    public void a(C06310_zu<?> c06310_zu, C01863_Kj c01863_Kj, C06310_zu<?> c06310_zu2, C01863_Kj.N02659_a n02659_a) {
        this.aok = this.aiO * this.getScaleFactor();
    }

    @Override
    public C01865_Kl Kz() {
        return C01865_Kl.FLEX;
    }

    @Override
    public String KA() {
        if (this.initialized) {
            return "Auto (computed: " + this.Ky() + ")";
        }
        return "Auto: Not Initialized";
    }

    public C01860_Kg KB() {
        C01860_Kg c01860_Kg = new C01860_Kg(this.aiO);
        if (this.initialized) {
            c01860_Kg.initialized = true;
            c01860_Kg.aok = this.aok;
        }
        return c01860_Kg;
    }

    public boolean equals(Object object) {
        if (!(object instanceof C01860_Kg)) {
            return false;
        }
        C01860_Kg c01860_Kg = (C01860_Kg)object;
        return c01860_Kg.aiO == this.aiO;
    }

    @Override
    public /* synthetic */ C01863_Kj KC() {
        return this.KB();
    }

    @Override
    public /* synthetic */ Object clone() {
        return this.KB();
    }
}

