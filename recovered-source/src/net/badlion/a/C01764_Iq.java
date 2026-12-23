/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.math.BigDecimal;
import java.math.RoundingMode;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01768_Iu;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01857_Kd;
import net.badlion.a.C02524_XH;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06956_ap;

public abstract class C01764_Iq<T extends C01764_Iq<?>>
extends C06310_zu<T>
implements C01768_Iu<T> {
    public boolean akU;
    public float VJ = -1.0f;
    protected float aeQ;
    protected float aeR;
    protected boolean sliding;
    protected N02551_a akV;
    protected float value;

    public C01764_Iq(N02551_a n02551_a) {
        this.akV = n02551_a;
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_ACTION, C01856_Kc.CURSOR_TYPE);
    }

    @Override
    public float AG() {
        return this.VJ;
    }

    public T aM(float f2) {
        this.VJ = f2;
        return (T)this;
    }

    @Override
    public float getValue() {
        return this.value;
    }

    public T aN(float f2) {
        this.value = C02524_XH.v(f2, this.aeQ, this.aeR);
        if (this.akU) {
            this.value = Math.round(this.value);
        } else if (this.VJ != -1.0f) {
            float f3 = this.aeQ + (float)Math.round((f2 - this.aeQ) / this.VJ) * this.VJ;
            BigDecimal bigDecimal = new BigDecimal(f3).setScale(5, RoundingMode.HALF_EVEN);
            this.value = C02524_XH.v(bigDecimal.floatValue(), this.aeQ, this.aeR);
        }
        return (T)this;
    }

    @Override
    public long getLongValue() {
        return (long)(this.value * 1000.0f);
    }

    public T a(float f2, float f3, boolean bl) {
        this.D(f2, f3);
        this.akU = bl;
        return (T)this;
    }

    public T D(float f2, float f3) {
        this.aeQ = f2;
        this.aeR = f3;
        this.value = C02524_XH.v(this.value, this.aeQ, this.aeR);
        return (T)this;
    }

    public T a(N02551_a n02551_a) {
        this.akV = n02551_a;
        return (T)this;
    }

    @Override
    public N02551_a Go() {
        return this.akV;
    }

    @Override
    public float Gp() {
        return this.aeR;
    }

    @Override
    public float Gq() {
        return this.aeQ;
    }

    @Override
    public boolean Gr() {
        return this.sliding;
    }

    @Override
    public boolean a(int n, int n2, int n3, C01857_Kd.N02652_a n02652_a) {
        if (super.a(n, n2, n3, n02652_a)) {
            return true;
        }
        if (n02652_a == C01857_Kd.N02652_a.PRESS && n3 == 0 && this.ag(n, n2)) {
            this.sliding = true;
            return true;
        }
        return false;
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        if (this.sliding || C06956_ap.b(n, n2, (double)this.x, this.y, (double)this.width, this.height + 5.0f)) {
            return C05263_gG.N06624_a.HAND;
        }
        return super.B(n, n2);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        if (this.sliding) {
            this.ah(this.Bm(), this.Bn());
            if (!C05125_db.minecraft.cG(0)) {
                this.FM();
                this.sliding = false;
                if (this.akV != null) {
                    this.akV.slide(this, this.value);
                }
            }
        }
    }

    protected boolean ag(int n, int n2) {
        return C06956_ap.b(n, n2, (double)this.x, this.y, (double)this.width, this.height + 5.0f);
    }

    protected void ah(int n, int n2) {
        float f2 = C02524_XH.v(((float)n - this.Gs()) / this.Gt(), 0.0f, 1.0f);
        float f3 = this.aeQ + (this.aeR - this.aeQ) * f2;
        if (f3 != this.value) {
            this.aN(f3);
            if (this.akV != null) {
                this.akV.slide(this, this.value);
            }
        }
    }

    protected float Gs() {
        return this.x;
    }

    protected float Gt() {
        return this.width;
    }

    protected void FM() {
    }

    @Override
    public /* synthetic */ Object b(N02551_a n02551_a) {
        return this.a(n02551_a);
    }

    @Override
    public /* synthetic */ Object E(float f2, float f3) {
        return this.D(f2, f3);
    }

    @Override
    public /* synthetic */ Object b(float f2, float f3, boolean bl) {
        return this.a(f2, f3, bl);
    }

    @Override
    public /* synthetic */ Object aO(float f2) {
        return this.aN(f2);
    }

    @Override
    public /* synthetic */ Object aP(float f2) {
        return this.aM(f2);
    }

    public static enum N02552_b {
        ROUNDED,
        SQUARE;

    }

    public static interface N02551_a {
        public void slide(C01764_Iq<?> var1, float var2);
    }
}

