/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Quaternionf
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.awt.Color;
import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01994_NH;
import net.badlion.a.C01996_NJ;
import net.badlion.a.C02000_NN;
import net.badlion.a.C02105_PM;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03374_aNI;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class C02007_NU
extends C02000_NN {
    private static final C02105_PM aCV = C01996_NJ.dk("bubble_boots");
    private static final C02105_PM aCW = C01996_NJ.dk("bubble_boots_pop");
    private final boolean aCX;

    public C02007_NU(C02366_UI c02366_UI, C02804_aCV c02804_aCV, C02797_aCO c02797_aCO) {
        super(c02366_UI, c02804_aCV);
        this.aCl = 30;
        this.aCo.set(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha());
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        float[] fArray = new float[3];
        Color.RGBtoHSB((int)(this.aCo.x * 255.0f), (int)(this.aCo.y * 255.0f), (int)(this.aCo.z * 255.0f), fArray);
        int n = Color.HSBtoRGB(C02524_XH.v(fArray[0] + threadLocalRandom.nextFloat() * 0.075f, 0.0f, 1.0f), C02524_XH.v(fArray[1] - threadLocalRandom.nextFloat() * 0.3f, 0.0f, 1.0f), C02524_XH.v(fArray[2] - threadLocalRandom.nextFloat() * 0.1f, 0.0f, 1.0f));
        this.aCo.set((float)(n >> 16 & 0xFF) / 255.0f, (float)(n >> 8 & 0xFF) / 255.0f, (float)(n & 0xFF) / 255.0f, this.aCo.w);
        this.aCX = threadLocalRandom.nextFloat() < 0.8f;
    }

    @Override
    public void bL(float f2) {
        super.bL(f2);
        if (this.aCk >= this.aCl - 2) {
            C01994_NH.a(aCW, this.aCn);
        } else {
            C01994_NH.a(aCV, this.aCn);
        }
    }

    @Override
    public void tick() {
        super.tick();
        this.aCj.mul(0.9f);
        if (this.aCk >= this.aCl - 2) {
            this.aCm = this.Vh = ThreadLocalRandom.current().nextFloat() * (float)Math.PI * 2.0f;
        }
    }

    @Override
    protected void e(Vector3fc vector3fc) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        float f2 = threadLocalRandom.nextFloat() * (float)Math.PI * 2.0f;
        float f3 = (float)Math.cos(f2) * 0.2f;
        float f4 = (threadLocalRandom.nextFloat() * 2.0f - 0.5f) * 0.3f;
        float f5 = (float)Math.sin(f2) * 0.2f;
        this.k(vector3fc.x() + f3, vector3fc.y() + f4, vector3fc.z() + f5);
        this.l((threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.01f, 0.0f, (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.01f);
        this.size = threadLocalRandom.nextFloat() * 0.15f + 0.035f;
    }

    @Override
    public void c(Vector3f vector3f) {
        if (this.aCX) {
            super.c(vector3f);
        } else if (this.aCM.brw() != C03374_aNI.BANDANA) {
            ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
            float f2 = threadLocalRandom.nextFloat() * (float)Math.PI * 2.0f;
            float f3 = (float)Math.cos(f2) * 0.2f;
            float f4 = (threadLocalRandom.nextFloat() * 2.0f - 0.5f) * 0.3f;
            float f5 = (float)Math.sin(f2) * 0.2f;
            this.k(vector3f.x + f3, vector3f.y + f4, vector3f.z + f5);
        } else {
            this.b((Vector3fc)this.getPosition().add((Vector3fc)vector3f));
        }
    }

    @Override
    public void a(Quaternionf quaternionf) {
        if (this.aCX) {
            super.a(quaternionf);
        }
    }

    @Override
    protected void f(Vector3fc vector3fc) {
        super.f(vector3fc);
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        float f2 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.05f;
        float f3 = (threadLocalRandom.nextFloat() * 2.0f - 0.5f) * 0.05f;
        float f4 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.05f;
        this.b((Vector3fc)this.getPosition().add(f2, f3, f4));
        this.size = threadLocalRandom.nextFloat() * 0.1f + 0.05f;
    }
}

