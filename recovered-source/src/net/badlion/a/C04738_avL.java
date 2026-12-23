/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02524_XH;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06816_f;

public class C04738_avL
implements C06816_f {
    private final long duration;
    private final long mu;

    public C04738_avL(double d2) {
        this.duration = (long)(d2 * 1.0E9);
        this.mu = System.nanoTime();
    }

    @Override
    public float bjt() {
        return C02524_XH.v((float)((double)(System.nanoTime() - this.mu) / (double)this.duration), 0.0f, 1.0f);
    }

    @Override
    public float bju() {
        return this.bjt();
    }

    @Override
    public void bjv() {
    }

    @Override
    public void bjw() {
    }

    @Override
    public boolean isDone() {
        return this.bjt() == 1.0f;
    }
}

