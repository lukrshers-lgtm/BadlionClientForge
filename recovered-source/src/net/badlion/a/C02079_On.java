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
import net.badlion.a.C02105_PM;
import org.joml.Vector3fc;

public class C02079_On
extends C01994_NH {
    private static final C02105_PM aDc = C01996_NJ.dk("lightning_boots_cloud");

    public C02079_On() {
        super(false);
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

    @Override
    public void a(Vector3fc vector3fc) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        float f2 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.15f;
        float f3 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.15f;
        float f4 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.15f;
        this.k(vector3fc.x() + f2, vector3fc.y() + f3, vector3fc.z() + f4);
        this.l((threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.01f, 0.0f, (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.01f);
        this.size = threadLocalRandom.nextFloat() * 0.15f + 0.1f;
    }
}

