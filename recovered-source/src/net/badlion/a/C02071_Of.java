/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3fc
 *  org.joml.Vector4f
 *  org.joml.Vector4fc
 */
package net.badlion.a;

import net.badlion.a.C01994_NH;
import net.badlion.a.C01996_NJ;
import net.badlion.a.C02000_NN;
import net.badlion.a.C02105_PM;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02804_aCV;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public class C02071_Of
extends C02000_NN {
    private static final C02105_PM aDg = C01996_NJ.dk("heart_double_dot");

    public C02071_Of(C02366_UI c02366_UI, C02804_aCV c02804_aCV, Vector4f vector4f) {
        super(c02366_UI, c02804_aCV);
        this.aCo.set((Vector4fc)vector4f);
        this.aCl = 20;
    }

    @Override
    public void bL(float f2) {
        super.bL(f2);
        C01994_NH.a(aDg, this.aCn);
    }

    @Override
    public void a(Vector3fc vector3fc) {
        super.a(vector3fc);
        this.size *= 0.5f;
    }

    @Override
    public void tick() {
        super.tick();
        this.aCj.mul(0.995f);
        this.aCo.w = Math.max(0.0f, this.aCo.w - 1.0f / (float)this.aCl);
    }
}

