/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C06298_zi;
import net.badlion.a.C06310_zu;

public class C06301_zl
implements C06298_zi {
    private final C06310_zu<?> VI;
    private final float radius;
    private final float VJ;

    public C06301_zl(C06310_zu<?> c06310_zu) {
        this(c06310_zu, 0.0f);
    }

    public C06301_zl(C06310_zu<?> c06310_zu, float f2) {
        this(c06310_zu, f2, 0.0f);
    }

    public C06301_zl(C06310_zu<?> c06310_zu, float f2, float f3) {
        this.VI = c06310_zu;
        this.radius = f2;
        this.VJ = f3;
    }

    @Override
    public float getX() {
        return this.VI.getX() - this.radius;
    }

    @Override
    public float getY() {
        return this.VI.getY() - this.radius;
    }

    @Override
    public float getWidth() {
        return this.VI.getWidth() + this.radius * 2.0f;
    }

    @Override
    public float getHeight() {
        return this.VI.getHeight() + this.radius * 2.0f;
    }

    @Override
    public float AG() {
        return this.VJ;
    }
}

