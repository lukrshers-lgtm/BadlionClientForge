/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01863_Kj;
import net.badlion.a.C01865_Kl;
import net.badlion.a.C06310_zu;

public class C01867_Kn
extends C01863_Kj {
    private final C01863_Kj aon;
    private final C01863_Kj aoo;
    private float aop = 0.0f;

    public C01867_Kn(C01863_Kj c01863_Kj, C01863_Kj c01863_Kj2) {
        this.aon = c01863_Kj;
        this.aoo = c01863_Kj2;
    }

    @Override
    public void a(C06310_zu<?> c06310_zu, C01863_Kj c01863_Kj, C06310_zu<?> c06310_zu2, C01863_Kj.N02659_a n02659_a) {
        if (!this.aon.isInitialized()) {
            this.aon.a(c06310_zu, c01863_Kj, c06310_zu2, n02659_a);
        }
        if (!this.aoo.isInitialized()) {
            this.aoo.a(c06310_zu, c01863_Kj, c06310_zu2, n02659_a);
        }
    }

    @Override
    public boolean isInitialized() {
        return this.initialized && this.aon.isInitialized() && this.aoo.isInitialized();
    }

    @Override
    public void invalidate() {
        super.invalidate();
        this.aon.invalidate();
        this.aoo.invalidate();
    }

    @Override
    public float Ky() {
        return this.aop;
    }

    @Override
    public C01865_Kl Kz() {
        return C01865_Kl.CHILDREN;
    }

    @Override
    public String KA() {
        return (int)this.aop + "px computed, min: " + this.aon.KA() + " max: " + this.aoo.KA();
    }

    public void bp(float f2) {
        this.aop = f2;
        this.initialized = true;
    }

    public C01863_Kj KG() {
        return this.aon;
    }

    public C01863_Kj KH() {
        return this.aoo;
    }

    public C01867_Kn KI() {
        C01867_Kn c01867_Kn = new C01867_Kn(this.aon.KC(), this.aoo.KC());
        if (this.initialized) {
            c01867_Kn.initialized = true;
            c01867_Kn.aop = this.aop;
        }
        return c01867_Kn;
    }

    public boolean equals(Object object) {
        if (!(object instanceof C01867_Kn)) {
            return false;
        }
        C01867_Kn c01867_Kn = (C01867_Kn)object;
        return c01867_Kn.aon.equals(this.aon) && c01867_Kn.aoo.equals(this.aoo);
    }

    @Override
    public /* synthetic */ C01863_Kj KC() {
        return this.KI();
    }

    @Override
    public /* synthetic */ Object clone() {
        return this.KI();
    }
}

