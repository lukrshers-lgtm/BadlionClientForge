/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3fc
 *  org.joml.Vector4f
 *  org.joml.Vector4fc
 */
package net.badlion.a;

import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01994_NH;
import net.badlion.a.C01996_NJ;
import net.badlion.a.C02000_NN;
import net.badlion.a.C02105_PM;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03374_aNI;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public class C02075_Oj
extends C02000_NN {
    private static final C02105_PM aDm = C01996_NJ.dk("moon_star_1");
    private static final C02105_PM aDn = C01996_NJ.dk("moon_star_2");
    private final C02105_PM aCH = ThreadLocalRandom.current().nextBoolean() ? aDm : aDn;

    public C02075_Oj(C02366_UI c02366_UI, C02804_aCV c02804_aCV, Vector4f vector4f) {
        super(c02366_UI, c02804_aCV);
        this.aCl = c02804_aCV.brw() == C03374_aNI.WINGS ? 10 : 30;
        this.aCo.set((Vector4fc)vector4f);
        this.aCp = 0xF000F0;
        this.aCu = c02804_aCV.brw() != C03374_aNI.HAT;
    }

    @Override
    public void bL(float f2) {
        super.bL(f2);
        C01994_NH.a(this.aCH, this.aCn);
    }

    @Override
    public void tick() {
        super.tick();
        this.aCj.x *= 0.95f;
        this.aCj.z *= 0.95f;
    }

    @Override
    public void a(Vector3fc vector3fc) {
        super.a(vector3fc);
        this.size *= 0.4f;
    }

    @Override
    protected void d(Vector3fc vector3fc) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        float f2 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.2f;
        float f3 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.1f + 0.1f;
        float f4 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.2f;
        this.k(vector3fc.x() + f2, vector3fc.y() + f3, vector3fc.z() + f4);
        this.l((threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.01f, threadLocalRandom.nextFloat() * 0.01f, (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.01f);
        this.size = threadLocalRandom.nextFloat() * 0.15f + 0.1f;
    }
}

