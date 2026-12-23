/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03371_aNF;

public class C03370_aNE
implements C03371_aNF<Float> {
    private float ale;
    private float afR;
    private float afQ;
    private long tL = -1L;

    public C03370_aNE(float f2, float f3) {
        this.afR = f2;
        this.afQ = f2;
        this.ale = f3;
    }

    @Override
    public void update() {
        long l = System.nanoTime();
        float f2 = 0.0f;
        if (this.tL != -1L) {
            f2 = (float)(l - this.tL) / 1.0E9f;
        }
        this.tL = l;
        float f3 = this.afR - this.afQ;
        float f4 = f3 * Math.min(1.0f, f2 * this.ale);
        this.afQ += f4;
        if (Math.abs(this.afQ - this.afR) < 0.001f) {
            this.afQ = this.afR;
        }
    }

    public Float bHp() {
        return Float.valueOf(this.afQ);
    }

    public Float bHq() {
        return Float.valueOf(this.afR);
    }

    public void g(Float f2) {
        this.afR = f2.floatValue();
    }

    @Override
    public void ej(float f2) {
        this.ale = f2;
    }

    public void h(Float f2) {
        this.afQ = f2.floatValue();
    }

    @Override
    public boolean isFinished() {
        return this.afQ == this.afR;
    }

    @Override
    public /* synthetic */ void ab(Object object) {
        this.h((Float)object);
    }

    @Override
    public /* synthetic */ void setTarget(Object object) {
        this.g((Float)object);
    }

    @Override
    public /* synthetic */ Object getTarget() {
        return this.bHq();
    }

    @Override
    public /* synthetic */ Object get() {
        return this.bHp();
    }
}

