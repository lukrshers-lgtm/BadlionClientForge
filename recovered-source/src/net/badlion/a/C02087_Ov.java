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
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public class C02087_Ov
extends C02000_NN {
    private static final C02105_PM aDs = C01996_NJ.dk("sun_square");

    public C02087_Ov(C02366_UI c02366_UI, C02804_aCV c02804_aCV) {
        super(c02366_UI, c02804_aCV);
        this.aCl = c02804_aCV.brw() == C03374_aNI.WINGS ? 10 : 20;
        this.aCo.set(1.0f, 1.0f, 0.3f + ThreadLocalRandom.current().nextFloat() * 0.4f, 1.0f);
        this.aCp = 0xF000F0;
        this.aCu = c02804_aCV.brw() != C03374_aNI.HAT;
    }

    @Override
    public void bL(float f2) {
        super.bL(f2);
        C01994_NH.a(aDs, this.aCn);
    }

    @Override
    public void tick() {
        super.tick();
        this.aCj.x *= 0.95f;
        this.aCj.z *= 0.95f;
        this.aCj.y += 5.0E-4f;
        Vector4f vector4f = C07002_bi.bBU().set((Vector4fc)this.aCo);
        vector4f.w = 0.0f;
        float f2 = (float)this.aCl / 2.0f;
        float f3 = Math.max(0.0f, ((float)this.aCk - f2) / ((float)this.aCl - f2));
        this.aCo.lerp((Vector4fc)vector4f, f3);
    }

    @Override
    protected void d(Vector3fc vector3fc) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        float f2 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.2f;
        float f3 = threadLocalRandom.nextFloat() * 0.1f + 0.1f;
        float f4 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.2f;
        this.k(vector3fc.x() + f2, vector3fc.y() + f3, vector3fc.z() + f4);
        this.l((threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.005f, threadLocalRandom.nextFloat() * 0.01f, (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.005f);
        this.size = threadLocalRandom.nextFloat() * 0.2f + 0.1f;
    }
}

