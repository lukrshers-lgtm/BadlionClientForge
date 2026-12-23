/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01994_NH;
import net.badlion.a.C01996_NJ;
import net.badlion.a.C02083_Or;
import net.badlion.a.C02105_PM;
import net.badlion.a.C03374_aNI;

public class C02085_Ot
extends C02083_Or {
    private static final C02105_PM aDq = C01996_NJ.dk("snow");

    public C02085_Ot(C03374_aNI c03374_aNI) {
        super(c03374_aNI);
        float f2 = 0.5f + ThreadLocalRandom.current().nextFloat() * 0.5f;
        this.aCo.set(f2, Math.min(f2 * 2.0f, 1.0f), 1.0f, 1.0f);
        this.aCl = 40;
        this.aCm = this.Vh = (float)((double)ThreadLocalRandom.current().nextInt(0, 4) * Math.PI / 2.0);
    }

    @Override
    public void bL(float f2) {
        super.bL(f2);
        C01994_NH.a(aDq, this.aCn);
    }

    @Override
    public void tick() {
        super.tick();
        this.aCj.mul(0.995f);
        this.aCj.add(0.0f, -0.001f, 0.0f);
        this.aCj.y = Math.max(this.aCj.y, -0.005f);
        if (this.aCk > 10) {
            this.aCo.w *= 0.95f;
        }
    }
}

