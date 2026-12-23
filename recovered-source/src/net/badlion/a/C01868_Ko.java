/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01796_JV;
import net.badlion.a.C01798_JX;
import net.badlion.a.C01799_JY;
import net.badlion.a.C01863_Kj;
import net.badlion.a.C01865_Kl;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;

public class C01868_Ko
extends C01863_Kj {
    private final float aoq;
    private float aok;

    public C01868_Ko(float f2) {
        this.aoq = f2;
    }

    @Override
    public float Ky() {
        return this.aok;
    }

    @Override
    public void a(C06310_zu<?> c06310_zu, C01863_Kj c01863_Kj, C06310_zu<?> c06310_zu2, C01863_Kj.N02659_a n02659_a) {
        Cloneable cloneable;
        if (c01863_Kj == null) {
            return;
        }
        float f2 = c01863_Kj.Ky();
        if (c06310_zu != null && !(c06310_zu2 instanceof C06312_zw)) {
            C01798_JX c01798_JX;
            Cloneable cloneable2;
            cloneable = c06310_zu.nv();
            if (c06310_zu instanceof C06312_zw) {
                cloneable = c06310_zu.Bd().nv();
            }
            if (((C05269_gM)cloneable).nn() != null) {
                cloneable2 = ((C05269_gM)cloneable).nn();
                f2 = n02659_a == C01863_Kj.N02659_a.WIDTH ? (f2 -= ((C01799_JY)cloneable2).Kq() + ((C01799_JY)cloneable2).Kp()) : (f2 -= ((C01799_JY)cloneable2).Kn() + ((C01799_JY)cloneable2).Ko());
            }
            cloneable2 = ((C05269_gM)cloneable).nT();
            if (n02659_a == C01863_Kj.N02659_a.WIDTH && cloneable2 != null && ((C01796_JV)cloneable2).Bx() == C06312_zw.N07718_d.SCROLL && (c01798_JX = ((C05269_gM)cloneable).nV().nm()) != null) {
                f2 -= c01798_JX.Kh() + c01798_JX.Kg() + 9.0f;
            }
        }
        if (c06310_zu2 != null && !(c06310_zu2 instanceof C06312_zw) && c06310_zu2.nm() != null) {
            cloneable = c06310_zu2.nm();
            f2 = n02659_a == C01863_Kj.N02659_a.WIDTH ? (f2 -= ((C01798_JX)cloneable).Kh() + ((C01798_JX)cloneable).Kg()) : (f2 -= ((C01798_JX)cloneable).Ke() + ((C01798_JX)cloneable).Kf());
        }
        this.aok = f2 * this.aoq;
        if (this.aoq == 0.0f || this.aok > 0.0f) {
            super.a(c06310_zu, c01863_Kj, c06310_zu2, n02659_a);
        }
    }

    @Override
    public C01865_Kl Kz() {
        return C01865_Kl.PARENT;
    }

    @Override
    public String KA() {
        return (int)(this.aoq * 100.0f) + "% | " + (int)this.aok + "px";
    }

    public C01868_Ko KJ() {
        C01868_Ko c01868_Ko = new C01868_Ko(this.aoq);
        if (this.initialized) {
            c01868_Ko.initialized = true;
            c01868_Ko.aok = this.aok;
        }
        return c01868_Ko;
    }

    public boolean equals(Object object) {
        if (!(object instanceof C01868_Ko)) {
            return false;
        }
        C01868_Ko c01868_Ko = (C01868_Ko)object;
        return c01868_Ko.aoq == this.aoq;
    }

    @Override
    public /* synthetic */ C01863_Kj KC() {
        return this.KJ();
    }

    @Override
    public /* synthetic */ Object clone() {
        return this.KJ();
    }
}

