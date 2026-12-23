/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02524_XH;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06816_f;

public class C04737_avK
implements C06816_f {
    private final long mu = System.nanoTime();
    private final long duration;

    public C04737_avK(double d2) {
        this.duration = (long)(d2 * 1.0E9);
    }

    @Override
    public float bjt() {
        float f2 = this.bju();
        if (f2 > 1.0f) {
            f2 = 2.0f - f2;
        }
        return f2;
    }

    @Override
    public float bju() {
        long l = System.nanoTime() - this.mu;
        double d2 = (double)l / (double)this.duration;
        return C02524_XH.v((float)(d2 *= 2.0), 0.0f, 2.0f);
    }

    @Override
    public void bjv() {
    }

    @Override
    public void bjw() {
    }
}

