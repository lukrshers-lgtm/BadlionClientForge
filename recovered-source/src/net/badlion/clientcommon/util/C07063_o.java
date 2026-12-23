/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.concurrent.TimeUnit;

public class C07063_o {
    private long tL = -1L;
    private double cDe = 0.0;
    private long cDf;

    public void tick() {
        long l = this.cDf = System.nanoTime();
        if (this.tL == -1L) {
            this.tL = l;
            return;
        }
        long l2 = l - this.tL;
        this.tL = l;
        double d2 = (double)l2 / 1.0E9;
        this.cDe += d2;
    }

    public float ea(float f2) {
        double d2 = this.cDe * (double)f2;
        return (float)(d2 % 1.0);
    }

    public float eb(float f2) {
        double d2 = this.cDe * (double)f2;
        float f3 = (float)((d2 %= 2.0) <= 1.0 ? d2 : 2.0 - d2);
        f3 *= f3 * f3;
        return 1.0f - f3;
    }

    public double bAq() {
        return this.cDe;
    }

    public long bAr() {
        return TimeUnit.NANOSECONDS.toMillis(this.cDf);
    }
}

