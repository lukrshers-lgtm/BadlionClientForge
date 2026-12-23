/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.mods.render.keystrokes.animations.C06816_f;

public class C04739_avM
implements C06816_f {
    private final long duration;
    private long mu;
    private double ciP;
    private boolean qU;

    public C04739_avM(double d2) {
        this.duration = (long)(d2 * 1.0E9);
    }

    @Override
    public void bjv() {
        this.ciP = this.bjt();
        this.qU = true;
        this.mu = System.nanoTime();
    }

    @Override
    public void bjw() {
        this.ciP = 1.0 + (double)(1.0f - this.bjt());
        this.qU = false;
        this.mu = System.nanoTime();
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
        d2 *= 2.0;
        if ((d2 += this.ciP) > 1.0 && this.qU) {
            return 1.0f;
        }
        if (d2 > 2.0) {
            return 2.0f;
        }
        return (float)d2;
    }
}

