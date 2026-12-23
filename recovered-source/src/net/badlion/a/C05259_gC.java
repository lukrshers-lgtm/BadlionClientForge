/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05203_f;

public class C05259_gC {
    private double x;
    private double y;
    private double width;
    private double height;
    private boolean sN;

    public C05259_gC(C05203_f c05203_f) {
        this(c05203_f.getX(), c05203_f.getY(), c05203_f.getWidth(), c05203_f.getHeight());
    }

    public C05259_gC(double d2, double d3, double d4, double d5) {
        this(d2, d3, d4, d5, false);
    }

    public C05259_gC(double d2, double d3, double d4, double d5, boolean bl) {
        this.x = d2;
        this.y = d3;
        this.width = d4;
        this.height = d5;
        this.sN = bl;
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public double getWidth() {
        return this.width;
    }

    public double getHeight() {
        return this.height;
    }

    public boolean nb() {
        return this.sN;
    }
}

