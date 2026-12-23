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

public class C02089_Ox
extends C02090_Oy {
    private static final C02105_PM aDv = C01996_NJ.dk("water_drop");

    public C02089_Ox() {
        super(0.4f, 0.4f, ThreadLocalRandom.current().nextFloat() * 0.3f + 0.7f, 50);
    }

    @Override
    public void bL(float f2) {
        super.bL(f2);
        C01994_NH.a(aDv, this.aCn);
    }

    @Override
    public void a(Vector3fc vector3fc) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        this.setSize(threadLocalRandom.nextFloat() * 0.05f + 0.05f);
        this.QM().set((threadLocalRandom.nextFloat() - 0.5f) * 0.04f, threadLocalRandom.nextFloat() * 0.05f + 0.03f, (threadLocalRandom.nextFloat() - 0.5f) * 0.04f);
        super.a(vector3fc);
    }

    @Override
    public void tick() {
        this.aCQ.w = Math.max(this.aCo.w - 0.02f, 0.0f);
        this.aCj.mul(0.995f);
        this.aCj.add(0.0f, -0.004f, 0.0f);
        super.tick();
    }
}

