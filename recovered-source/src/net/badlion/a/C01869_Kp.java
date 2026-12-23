/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01863_Kj;
import net.badlion.a.C01865_Kl;
import net.badlion.a.C06310_zu;

public class C01869_Kp
extends C01863_Kj {
    private final float aor;
    private float aok;

    public C01869_Kp(float f2) {
        this.aor = f2;
    }

    @Override
    public float Ky() {
        return this.aok;
    }

    @Override
    public void a(C06310_zu<?> c06310_zu, C01863_Kj c01863_Kj, C06310_zu<?> c06310_zu2, C01863_Kj.N02659_a n02659_a) {
        this.aok = this.aor * this.getScaleFactor();
        super.a(c06310_zu, c01863_Kj, c06310_zu2, n02659_a);
    }

    @Override
    public C01865_Kl Kz() {
        return C01865_Kl.STANDALONE;
    }

    @Override
    public String KA() {
        return (int)this.aor + "px";
    }

    public C01869_Kp KK() {
        C01869_Kp c01869_Kp = new C01869_Kp(this.aor);
        if (this.initialized) {
            c01869_Kp.initialized = true;
            c01869_Kp.aok = this.aok;
        }
        return c01869_Kp;
    }

    public boolean equals(Object object) {
        if (!(object instanceof C01869_Kp)) {
            return false;
        }
        C01869_Kp c01869_Kp = (C01869_Kp)object;
        return c01869_Kp.aor == this.aor;
    }

    @Override
    public /* synthetic */ C01863_Kj KC() {
        return this.KK();
    }

    @Override
    public /* synthetic */ Object clone() {
        return this.KK();
    }
}

