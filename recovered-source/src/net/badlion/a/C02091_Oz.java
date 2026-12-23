/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01994_NH;
import net.badlion.a.C01996_NJ;
import net.badlion.a.C02090_Oy;
import net.badlion.a.C02105_PM;
import org.joml.Vector3fc;

public class C02091_Oz
extends C02090_Oy {
    private static final C02105_PM aDw = C01996_NJ.dk("water_splash");

    public C02091_Oz() {
        super(0.3f, 0.3f, ThreadLocalRandom.current().nextFloat() * 0.1f + 0.8f, 30);
    }

    @Override
    public void bL(float f2) {
        super.bL(f2);
        C01994_NH.a(aDw, this.aCn);
    }

    @Override
    public void a(Vector3fc vector3fc) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        this.setSize(threadLocalRandom.nextFloat() * 0.1f + 0.1f);
        this.QM().set((threadLocalRandom.nextFloat() - 0.5f) * 0.04f, threadLocalRandom.nextFloat() * 0.03f + 0.02f, (threadLocalRandom.nextFloat() - 0.5f) * 0.04f);
        super.a(vector3fc);
    }

    @Override
    public void tick() {
        this.aCQ.x = Math.min(this.aCo.x + 0.04f, 1.0f);
        this.aCQ.y = Math.min(this.aCo.y + 0.04f, 1.0f);
        this.aCQ.z = Math.min(this.aCo.z + 0.04f, 1.0f);
        this.aCQ.w = Math.max(this.aCo.w - 0.03f, 0.0f);
        this.aCj.mul(0.995f);
        this.aCj.add(0.0f, -0.003f, 0.0f);
        this.size = Math.max(0.0f, this.size - 0.005f);
        super.tick();
    }
}

