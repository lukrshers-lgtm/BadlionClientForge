/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02000_NN;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02804_aCV;

public abstract class C02066_Oa
extends C02000_NN {
    public C02066_Oa(C02366_UI c02366_UI, C02804_aCV c02804_aCV) {
        super(c02366_UI, c02804_aCV);
        this.aCo.set(1.0f);
        this.aCl = 20;
    }

    @Override
    public void tick() {
        super.tick();
        this.aCj.mul(0.995f);
        this.aCo.w = Math.max(0.0f, this.aCo.w - 1.0f / (float)this.aCl);
    }
}

