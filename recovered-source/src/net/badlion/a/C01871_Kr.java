/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01863_Kj;
import net.badlion.a.C01865_Kl;
import net.badlion.a.C05125_db;

public class C01871_Kr
extends C01863_Kj {
    private final boolean aou;
    private final float aoq;

    public C01871_Kr(boolean bl) {
        this(bl, 1.0f);
    }

    public C01871_Kr(boolean bl, float f2) {
        this.aou = bl;
        this.aoq = f2;
    }

    @Override
    public float Ky() {
        return (float)(this.aou ? C05125_db.minecraft.UI() : C05125_db.minecraft.UJ()) * this.aoq;
    }

    @Override
    public C01865_Kl Kz() {
        return C01865_Kl.STANDALONE;
    }

    @Override
    public String KA() {
        return "Screen Length " + (this.aou ? "X " : "Y ") + this.aoq * 100.0f + "%";
    }

    public C01871_Kr KM() {
        return new C01871_Kr(this.aou, this.aoq);
    }

    public boolean equals(Object object) {
        if (!(object instanceof C01871_Kr)) {
            return false;
        }
        C01871_Kr c01871_Kr = (C01871_Kr)object;
        return c01871_Kr.aou == this.aou && c01871_Kr.aoq == this.aoq;
    }

    @Override
    public /* synthetic */ C01863_Kj KC() {
        return this.KM();
    }

    @Override
    public /* synthetic */ Object clone() {
        return this.KM();
    }
}

