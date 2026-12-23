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
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public class C02090_Oy
extends C01994_NH {
    protected final float Vi;
    protected final Vector4f aCQ;

    public C02090_Oy(float f2, float f3, float f4, int n) {
        super(false);
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        this.Vi = threadLocalRandom.nextFloat() * 0.1f;
        this.Vh = threadLocalRandom.nextFloat() * 2.0f * (float)Math.PI;
        this.aCo.set(f2, f3, f4, 0.8f);
        this.aCQ = new Vector4f((Vector4fc)this.aCo);
        this.aCl = n;
    }

    @Override
    public void bL(float f2) {
        this.aCo.lerp((Vector4fc)this.aCQ, f2);
        super.bL(f2);
    }

    @Override
    public void a(Vector3fc vector3fc) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        this.k(vector3fc.x() + threadLocalRandom.nextFloat() * 0.02f, vector3fc.y() + threadLocalRandom.nextFloat() * 0.02f + 0.2f, vector3fc.z() + threadLocalRandom.nextFloat() * 0.02f);
    }

    @Override
    public void tick() {
        super.tick();
        this.Vh += this.Vi;
        float f2 = (float)Math.PI * 2;
        if (this.Vh >= f2) {
            this.Vh -= f2;
        }
    }
}

