/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01994_NH;
import net.badlion.a.C01996_NJ;
import net.badlion.a.C02000_NN;
import net.badlion.a.C02105_PM;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02804_aCV;

public class C02082_Oq
extends C02000_NN {
    private static final C02105_PM aDp = C01996_NJ.dk("skull_smoke");

    public C02082_Oq(C02366_UI c02366_UI, C02804_aCV c02804_aCV) {
        super(c02366_UI, c02804_aCV);
        this.aCo.set(1.0f, 1.0f, 1.0f, 1.0f);
        this.aCl = 20;
    }

    @Override
    public void bL(float f2) {
        super.bL(f2);
        C01994_NH.a(aDp, this.aCn);
    }

    @Override
    public void tick() {
        super.tick();
        this.aCj.mul(0.995f);
        this.aCj.add(0.0f, -0.001f, 0.0f);
        this.aCj.y = Math.max(this.aCj.y, -0.02f);
        this.aCo.w *= 0.95f;
    }
}

