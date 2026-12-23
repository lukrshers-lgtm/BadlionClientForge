/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01994_NH;
import net.badlion.a.C01996_NJ;
import net.badlion.a.C02000_NN;
import net.badlion.a.C02105_PM;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02804_aCV;

public class C02011_NY
extends C02000_NN {
    private static final C02105_PM aDc = C01996_NJ.dk("lightning_boots_cloud");

    public C02011_NY(C02366_UI c02366_UI, C02804_aCV c02804_aCV) {
        super(c02366_UI, c02804_aCV);
        this.aCl = 30;
        this.aCo.set(0.4f, 0.4f, 0.4f, 0.6f);
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        this.aCm = this.Vh = threadLocalRandom.nextFloat() * (float)Math.PI;
        this.size = 2.0f;
    }

    @Override
    public void bL(float f2) {
        super.bL(f2);
        C01994_NH.a(aDc, this.aCn);
    }

    @Override
    public void tick() {
        super.tick();
        this.aCo.w = 0.6f - (float)this.aCk / (float)this.aCl * 0.6f;
    }
}

