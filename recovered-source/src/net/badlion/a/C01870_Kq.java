/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01863_Kj;
import net.badlion.a.C01865_Kl;
import net.badlion.a.C06310_zu;

public class C01870_Kq
extends C01863_Kj {
    private final boolean aos;
    private final float aot;
    private float aok;

    public C01870_Kq(boolean bl, float f2) {
        this.aos = bl;
        this.aot = f2;
    }

    @Override
    public void a(C06310_zu<?> c06310_zu, C01863_Kj c01863_Kj, C06310_zu<?> c06310_zu2, C01863_Kj.N02659_a n02659_a) {
        c01863_Kj = this.aos ? c06310_zu2.Bg() : c06310_zu2.Bh();
        if (c01863_Kj == null || !c01863_Kj.isInitialized()) {
            return;
        }
        float f2 = c01863_Kj.Ky();
        this.aok = f2 * this.aot;
        if (this.aok > 0.0f) {
            super.a(c06310_zu, c01863_Kj, c06310_zu2, n02659_a);
        }
    }

    @Override
    public float Ky() {
        return this.aok;
    }

    @Override
    public C01865_Kl Kz() {
        return C01865_Kl.PARENT;
    }

    public boolean isHorizontal() {
        return this.aos;
    }

    @Override
    public String KA() {
        return (int)(this.aot * 100.0f) + "% Ratio | Horizontal " + this.aos + " | " + (int)this.aok + "px";
    }

    public C01870_Kq KL() {
        C01870_Kq c01870_Kq = new C01870_Kq(this.aos, this.aot);
        if (this.initialized) {
            c01870_Kq.initialized = true;
            c01870_Kq.aok = this.aok;
        }
        return c01870_Kq;
    }

    public boolean equals(Object object) {
        if (!(object instanceof C01870_Kq)) {
            return false;
        }
        C01870_Kq c01870_Kq = (C01870_Kq)object;
        return c01870_Kq.aos == this.aos && c01870_Kq.aot == this.aot;
    }

    @Override
    public /* synthetic */ C01863_Kj KC() {
        return this.KL();
    }

    @Override
    public /* synthetic */ Object clone() {
        return this.KL();
    }
}

