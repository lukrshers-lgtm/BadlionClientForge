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
import net.badlion.a.C02797_aCO;
import org.joml.Vector3fc;

public class C02080_Oo
extends C01994_NH {
    private static final C02105_PM aDd = C01996_NJ.dk("lightning_boots");

    public C02080_Oo(C02797_aCO c02797_aCO) {
        super(false);
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        this.aCp = 0xF000F0;
        this.aCl = threadLocalRandom.nextInt(1, 5);
        this.aCo.set(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha());
        this.aCm = this.Vh = threadLocalRandom.nextFloat() * (float)Math.PI;
    }

    @Override
    public void bL(float f2) {
        super.bL(f2);
        C01994_NH.a(aDd, this.aCn);
    }

    @Override
    public void tick() {
        super.tick();
        this.aCo.w *= 0.75f;
    }

    @Override
    public void a(Vector3fc vector3fc) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        float f2 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.2f;
        float f3 = (threadLocalRandom.nextFloat() * 2.0f - 0.5f) * 0.2f;
        float f4 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.2f;
        this.k(vector3fc.x() + f2, vector3fc.y() + f3, vector3fc.z() + f4);
        this.size = threadLocalRandom.nextFloat() * 0.4f;
    }
}

