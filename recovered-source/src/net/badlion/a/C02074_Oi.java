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

public class C02074_Oi
extends C02000_NN {
    private static final C02105_PM aDj = C01996_NJ.dk("moon_smoke_1");
    private static final C02105_PM aDk = C01996_NJ.dk("moon_smoke_2");
    private static final Vector4f aDl = new Vector4f(0.3f, 0.3f, 0.45f, 0.6f);
    private final C02105_PM aCH = ThreadLocalRandom.current().nextBoolean() ? aDj : aDk;

    public C02074_Oi(C02366_UI c02366_UI, C02804_aCV c02804_aCV) {
        super(c02366_UI, c02804_aCV);
        this.aCl = c02804_aCV.brw() == C03374_aNI.WINGS ? 10 : 60;
        this.aCo.set((Vector4fc)C02074_Oi.aDl).w = 0.0f;
        this.Vh = (float)Math.toRadians(ThreadLocalRandom.current().nextFloat() * 40.0f - 20.0f);
        this.aCu = c02804_aCV.brw() == C03374_aNI.HAT && ThreadLocalRandom.current().nextFloat() > 0.8f;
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
        this.aCj.y += 5.0E-6f;
        float f2 = this.Rh();
        if ((double)f2 > 1.0) {
            Vector4f vector4f = C07002_bi.bBU().set((Vector4fc)aDl);
            vector4f.w = 0.0f;
            float f3 = this.Ri();
            this.aCo.lerp((Vector4fc)vector4f, f3);
        } else {
            this.aCo.lerp((Vector4fc)aDl, f2);
        }
    }

    private float Rh() {
        return (float)this.aCk / ((float)this.aCl / 10.0f);
    }

    private float Ri() {
        float f2 = (float)this.aCk - ((float)this.aCl - (float)this.aCl / 2.0f);
        return Math.max(0.0f, f2 / ((float)this.aCl / 2.0f));
    }

    @Override
    protected void d(Vector3fc vector3fc) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        float f2 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.2f;
        float f3 = threadLocalRandom.nextFloat() * 0.1f + 0.1f;
        float f4 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.2f;
        this.k(vector3fc.x() + f2, vector3fc.y() + f3, vector3fc.z() + f4);
        this.l((threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.005f, threadLocalRandom.nextFloat() * 0.01f, (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.005f);
        this.size = threadLocalRandom.nextFloat() * 0.15f + 0.1f;
    }
}

