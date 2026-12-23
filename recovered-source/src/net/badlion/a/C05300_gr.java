/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;

@C02744_aBO
@Deprecated
public class C05300_gr
implements Cloneable {
    private int xBox;
    private int yBox;
    private double xOffset;
    private double yOffset;

    public C05300_gr(double d2, double d3) {
        this.xBox = (int)Math.floor(d2);
        this.xOffset = d2 - (double)this.xBox;
        this.yBox = (int)Math.floor(d3);
        this.yOffset = d3 - (double)this.yBox;
    }

    public C05300_gr(C05300_gr c05300_gr) {
        this.xBox = c05300_gr.xBox;
        this.yBox = c05300_gr.yBox;
        this.xOffset = c05300_gr.xOffset;
        this.yOffset = c05300_gr.yOffset;
    }

    public C05300_gr(int n, int n2, double d2, double d3) {
        this.xBox = n;
        this.yBox = n2;
        this.xOffset = d2;
        this.yOffset = d3;
    }

    public double e(double d2) {
        return (double)this.xBox * d2 + d2 * this.xOffset;
    }

    public double f(double d2) {
        return (double)this.yBox * d2 + d2 * this.yOffset;
    }

    public C05300_gr mE() {
        return new C05300_gr(this);
    }

    public /* synthetic */ Object clone() {
        return this.mE();
    }
}

