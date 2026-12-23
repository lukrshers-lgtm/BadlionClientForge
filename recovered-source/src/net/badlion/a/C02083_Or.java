/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01994_NH;
import net.badlion.a.C03374_aNI;
import org.joml.Vector3fc;

public abstract class C02083_Or
extends C01994_NH {
    protected final C03374_aNI type;

    public C02083_Or(C03374_aNI c03374_aNI) {
        super(false);
        this.type = c03374_aNI;
    }

    @Override
    public void a(Vector3fc vector3fc) {
        switch (this.type) {
            case SHIELD: {
                this.c(vector3fc);
                return;
            }
            case BANDANA: {
                this.f(vector3fc);
            }
        }
    }

    private void c(Vector3fc vector3fc) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        float f2 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.1f;
        float f3 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.15f;
        float f4 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.1f;
        this.k(vector3fc.x() + f2, vector3fc.y() + f3 + 0.1f, vector3fc.z() + f4);
        this.l((threadLocalRandom.nextFloat() - 0.5f) * 0.01f, 0.0f, (threadLocalRandom.nextFloat() - 0.5f) * 0.01f);
        this.size = threadLocalRandom.nextFloat() * 0.1f + 0.05f;
    }

    private void f(Vector3fc vector3fc) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        float f2 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.3f;
        float f3 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.1f;
        float f4 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.3f;
        this.k(vector3fc.x() + f2, vector3fc.y() + f3, vector3fc.z() + f4);
        this.l((threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.01f, (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.01f, (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.01f);
        this.size = threadLocalRandom.nextFloat() * 0.15f + 0.1f;
    }
}

