/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02172_Qa;
import net.badlion.a.C02178_Qg;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02396_Um;

public class C02180_Qi
extends C02178_Qg<Float> {
    private final float aeQ;
    private final float aeR;
    private final boolean aHx;
    private float value;

    public C02180_Qi(C02172_Qa c02172_Qa, int n, int n2, float f2, float f3, boolean bl, C02396_Um<Float> c02396_Um, C02392_Ui<Float> c02392_Ui) {
        super(c02172_Qa, n, n2, c02396_Um, c02392_Ui);
        this.aeQ = f2;
        this.aeR = f3;
        this.aHx = bl;
    }

    public void c(Float f2) {
        this.value = Math.min(this.aeR, Math.max(this.aeQ, f2.floatValue()));
        super.bT((this.value - this.aeQ) / (this.aeR - this.aeQ));
    }

    public Float TU() {
        return Float.valueOf(this.value);
    }

    @Override
    protected void bS(float f2) {
        f2 *= this.aeR - this.aeQ;
        this.value = f2 += this.aeQ;
        this.value = this.aHx ? (float)((int)this.value) : (float)((int)(this.value * 100.0f)) / 100.0f;
    }

    @Override
    public /* synthetic */ Object TQ() {
        return this.TU();
    }

    @Override
    public /* synthetic */ void u(Object object) {
        this.c((Float)object);
    }
}

