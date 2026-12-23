/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01863_Kj;
import net.badlion.a.C01865_Kl;

public class C01862_Ki
extends C01863_Kj {
    private final float size;

    public C01862_Ki(float f2) {
        this.size = f2 * this.getScaleFactor();
    }

    @Override
    public float Ky() {
        return this.size;
    }

    @Override
    public C01865_Kl Kz() {
        return C01865_Kl.STANDALONE;
    }

    @Override
    public String KA() {
        return (int)this.size + "px Fixed";
    }

    public C01862_Ki KD() {
        return new C01862_Ki(this.size);
    }

    public boolean equals(Object object) {
        if (!(object instanceof C01862_Ki)) {
            return false;
        }
        C01862_Ki c01862_Ki = (C01862_Ki)object;
        return c01862_Ki.size == this.size;
    }

    @Override
    public /* synthetic */ C01863_Kj KC() {
        return this.KD();
    }

    @Override
    public /* synthetic */ Object clone() {
        return this.KD();
    }
}

