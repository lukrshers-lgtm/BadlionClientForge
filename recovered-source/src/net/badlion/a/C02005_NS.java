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
import net.badlion.a.C02002_NP;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public class C02005_NS
extends C01994_NH {
    protected final float Vi = ThreadLocalRandom.current().nextFloat() * 0.3f;
    protected final Vector4f aCQ;

    public C02005_NS() {
        super(false);
        this.Vh = ThreadLocalRandom.current().nextFloat() * 2.0f * (float)Math.PI;
        this.aCo.set(1.0f, ThreadLocalRandom.current().nextFloat() * 0.3f + 0.7f, 0.0f, 0.8f);
        this.aCQ = this.aCo;
        this.aCl = 30;
    }

    @Override
    public void bL(float f2) {
        this.aCo.lerp((Vector4fc)this.aCQ, f2);
        super.bL(f2);
        C01994_NH.a(C02002_NP.aCP, this.aCn);
    }

    @Override
    public void a(Vector3fc vector3fc) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        this.b(vector3fc);
        this.setSize(threadLocalRandom.nextFloat() * 0.05f + 0.05f);
        this.l((threadLocalRandom.nextFloat() - 0.5f) * 0.03f, (threadLocalRandom.nextFloat() - 0.5f) * 0.03f, (threadLocalRandom.nextFloat() - 0.5f) * 0.03f);
    }

    @Override
    public void tick() {
        this.aCQ.y = Math.max(this.aCo.y - 0.02f, 0.0f);
        this.aCQ.w = Math.max(this.aCo.w - 0.035f, 0.0f);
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

