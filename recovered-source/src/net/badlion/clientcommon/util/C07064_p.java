/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.C02524_XH;

public class C07064_p {
    private final N08660_a cDg;
    private double value;
    private long cDh = 0L;
    private double cDi = 0.0;
    private long cDj = 0L;
    private boolean animationEnabled = true;

    public C07064_p(double d2, N08660_a n08660_a) {
        this.value = d2;
        this.cDg = n08660_a;
    }

    public void hk(boolean bl) {
        this.animationEnabled = bl;
    }

    public double getValue() {
        long l = System.currentTimeMillis();
        if (!this.animationEnabled || l >= this.cDh) {
            return this.value;
        }
        double d2 = 1.0 - ((double)this.cDh - (double)l) / (double)this.cDj;
        switch (this.cDg) {
            case LINEAR: {
                break;
            }
            case SIN_OUT: {
                d2 = C02524_XH.sin(1.5707963267948966 * d2);
                break;
            }
            case SIN_IN: {
                d2 = C02524_XH.sin(1.5707963267948966 * d2 - 1.5707963267948966) + 1.0;
                break;
            }
            case SIN_IN_OUT: {
                d2 = (C02524_XH.sin(Math.PI * d2 - 1.5707963267948966) + 1.0) / 2.0;
                break;
            }
            default: {
                throw new IllegalStateException();
            }
        }
        return this.cDi + d2 * (this.value - this.cDi);
    }

    public void d(double d2, long l) {
        if (this.value == d2) {
            return;
        }
        this.a(this.getValue(), d2, l);
    }

    public void a(double d2, double d3, long l) {
        this.cDi = d2;
        this.cDj = l;
        this.cDh = System.currentTimeMillis() + l;
        this.value = d3;
    }

    public boolean zE() {
        long l = System.currentTimeMillis();
        return l < this.cDh;
    }

    public static enum N08660_a {
        SIN_IN_OUT,
        SIN_IN,
        SIN_OUT,
        LINEAR;

    }
}

