/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 *  org.joml.Vector4fc
 */
package net.badlion.a;

import java.awt.Color;
import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01994_NH;
import net.badlion.a.C01996_NJ;
import net.badlion.a.C02000_NN;
import net.badlion.a.C02105_PM;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03374_aNI;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public class C02008_NV
extends C02000_NN {
    private static final C02105_PM aCY = C01996_NJ.dk("fire_boots");
    private final Vector4f aCZ = new Vector4f();
    private final Vector4f aDa = new Vector4f();

    public C02008_NV(C02366_UI c02366_UI, C02804_aCV c02804_aCV, C02797_aCO c02797_aCO) {
        super(c02366_UI, c02804_aCV);
        this.aCo.set(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha() * 0.8f);
        this.aCl = 50;
        this.aCp = 0xF000F0;
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        this.aCm = this.Vh = threadLocalRandom.nextFloat() * 2.0f * (float)Math.PI;
        float[] fArray = new float[3];
        Color.RGBtoHSB((int)(this.aCo.x * 255.0f), (int)(this.aCo.y * 255.0f), (int)(this.aCo.z * 255.0f), fArray);
        int n = Color.HSBtoRGB(fArray[0] - 0.13333f, fArray[1], fArray[2]);
        this.aCZ.set(this.aCo.x, this.aCo.y, this.aCo.z, c02797_aCO.getAlpha() * 0.8f);
        this.aDa.set((float)(n >> 16 & 0xFF) / 255.0f, (float)(n >> 8 & 0xFF) / 255.0f, (float)(n & 0xFF) / 255.0f, 0.0f);
    }

    @Override
    public void bL(float f2) {
        super.bL(f2);
        C01994_NH.a(aCY, this.aCn);
    }

    @Override
    public void tick() {
        super.tick();
        this.aCj.x *= 0.95f;
        this.aCj.z *= 0.95f;
        this.aCj.y = this.aCM.brw() == C03374_aNI.BANDANA ? (this.aCj.y += 5.0E-4f) : (this.aCj.y += 0.001f);
        float f2 = (float)this.aCk / (float)this.aCl * 1.3f;
        this.aCZ.lerp((Vector4fc)this.aDa, Math.min(1.0f, f2), this.aCo);
    }
}

