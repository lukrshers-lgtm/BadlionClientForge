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
import net.badlion.a.C02105_PM;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public class C02002_NP
extends C01994_NH {
    protected static final C02105_PM aCP = C01996_NJ.dk("fire");
    protected final float Vi;
    protected final Vector4f aCQ;

    public C02002_NP() {
        super(false);
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        this.Vi = threadLocalRandom.nextFloat() * 0.3f;
        this.Vh = threadLocalRandom.nextFloat() * 2.0f * (float)Math.PI;
        this.aCo.set(1.0f, threadLocalRandom.nextFloat() * 0.3f + 0.7f, 0.0f, 0.8f);
        this.aCQ = this.aCo;
    }

    @Override
    public void bL(float f2) {
        C01994_NH.a(aCP, this.aCn);
        this.aCo.lerp((Vector4fc)this.aCQ, f2);
        super.bL(f2);
    }

    @Override
    public void a(Vector3fc vector3fc) {
        this.b(vector3fc);
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        this.l(threadLocalRandom.nextFloat() * 0.02f - 0.01f, threadLocalRandom.nextFloat() * 0.02f - 0.01f, threadLocalRandom.nextFloat() * 0.02f + 0.05f);
    }

    @Override
    public void tick() {
        this.aCQ.y = Math.max(this.aCo.y - 0.04f, 0.0f);
        this.aCQ.w = Math.max(this.aCo.w - 0.03f, 0.0f);
        this.size += 0.006f;
        this.aCj.mul(0.95f);
        super.tick();
        this.Vh += this.Vi;
        float f2 = (float)Math.PI * 2;
        if (this.Vh >= f2) {
            this.Vh -= f2;
        }
    }
}

