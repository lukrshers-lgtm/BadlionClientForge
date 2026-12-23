/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01863_Kj;
import net.badlion.a.C01865_Kl;
import net.badlion.a.C06310_zu;

public class C01866_Km
extends C01863_Kj {
    private float aok = Float.MAX_VALUE;
    private final float aom;

    public C01866_Km(float f2) {
        this.aom = f2;
    }

    public float KE() {
        return this.aom;
    }

    public void bo(float f2) {
        this.aok = f2;
        this.initialized = true;
    }

    @Override
    public void a(C06310_zu<?> c06310_zu, C01863_Kj c01863_Kj, C06310_zu<?> c06310_zu2, C01863_Kj.N02659_a n02659_a) {
    }

    @Override
    public float Ky() {
        return this.aok;
    }

    @Override
    public C01865_Kl Kz() {
        return C01865_Kl.SPECIAL;
    }

    @Override
    public String KA() {
        return this.aom + "msl";
    }

    public C01866_Km KF() {
        return new C01866_Km(this.aom);
    }

    public boolean equals(Object object) {
        if (!(object instanceof C01866_Km)) {
            return false;
        }
        C01866_Km c01866_Km = (C01866_Km)object;
        return c01866_Km.aom == this.aom;
    }

    @Override
    public /* synthetic */ C01863_Kj KC() {
        return this.KF();
    }

    @Override
    public /* synthetic */ Object clone() {
        return this.KF();
    }
}

