/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C03370_aNE;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06310_zu;

public class C01598_Fj<T extends C01598_Fj<?>>
extends C06310_zu<T> {
    private float afS = 0.0f;
    private final C03370_aNE afT = new C03370_aNE(this.afS, 5.0f);

    public C01598_Fj() {
        this.c(C01856_Kc.RENDER);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        this.afT.update();
        C05269_gM<?> c05269_gM = this.nv();
        C01809_Ji c01809_Ji = c05269_gM.oe();
        C05265_gI.b(this.x, this.y, this.width, this.height, c01809_Ji.IA() ? c01809_Ji.IB() : 0.0f, c05269_gM.getColor());
        C05265_gI.b(this.x, this.y, this.width * this.afT.bHp().floatValue(), this.height, c01809_Ji.IA() ? c01809_Ji.IB() : 0.0f, c05269_gM.oh());
        this.a(c05269_gM.op(), c01809_Ji);
    }

    public C01598_Fj<?> aG(float f2) {
        this.afS = f2;
        this.afT.g(Float.valueOf(this.afS));
        return this;
    }

    public boolean isFinished() {
        return (double)Math.abs(this.afT.bHp().floatValue() - 1.0f) < 1.0E-6;
    }
}

