/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01863_Kj;
import net.badlion.a.C01865_Kl;
import net.badlion.a.C06310_zu;

public class C01864_Kk
extends C01863_Kj {
    private float aok;

    @Override
    public void a(C06310_zu<?> c06310_zu, C01863_Kj c01863_Kj, C06310_zu<?> c06310_zu2, C01863_Kj.N02659_a n02659_a) {
        this.aok = c06310_zu2.getHeight();
        super.a(c06310_zu, c01863_Kj, c06310_zu2, n02659_a);
    }

    @Override
    public float Ky() {
        return this.aok;
    }

    @Override
    public C01865_Kl Kz() {
        return C01865_Kl.CHILDREN;
    }

    @Override
    public String KA() {
        return "Based on Height | " + this.aok + "px";
    }

    @Override
    public C01863_Kj KC() {
        C01864_Kk c01864_Kk = new C01864_Kk();
        if (this.initialized) {
            c01864_Kk.initialized = true;
            c01864_Kk.aok = this.aok;
        }
        return c01864_Kk;
    }

    public boolean equals(Object object) {
        if (object instanceof C01864_Kk) {
            C01864_Kk c01864_Kk = (C01864_Kk)object;
            return c01864_Kk.aok == this.aok;
        }
        return false;
    }

    @Override
    public /* synthetic */ Object clone() {
        return this.KC();
    }
}

