/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05203_f;

public class C05301_gs {
    private double sg;
    private double sh;
    private double si;
    private double sj;
    private double sk;
    private double sl;

    public C05301_gs(double d2, double d3, double d4, double d5) {
        this.sg = d2;
        this.si = d3;
        this.sh = d2 + d4;
        this.sj = d3 + d5;
        this.sl = d2 + d4 / 2.0;
        this.sk = d3 + d5 / 2.0;
    }

    public C05301_gs(C05203_f c05203_f) {
        this.sg = c05203_f.getX();
        this.si = c05203_f.getY();
        this.sh = c05203_f.getX() + c05203_f.getWidth();
        this.sj = c05203_f.getY() + c05203_f.getHeight();
        this.sl = (double)c05203_f.getX() + (double)c05203_f.getWidth() / 2.0;
        this.sk = (double)c05203_f.getY() + (double)c05203_f.getHeight() / 2.0;
    }

    public boolean a(C05301_gs c05301_gs) {
        double d2 = this.sh - this.sg;
        double d3 = this.sj - this.si;
        double d4 = c05301_gs.sh - c05301_gs.sg;
        double d5 = c05301_gs.sj - c05301_gs.si;
        if (d4 <= 0.0 || d5 <= 0.0 || d2 <= 0.0 || d3 <= 0.0) {
            return false;
        }
        double d6 = this.sg;
        double d7 = this.si;
        double d8 = c05301_gs.sg;
        double d9 = c05301_gs.si;
        return ((d4 += d8) < d8 || d4 > d6) && ((d5 += d9) < d9 || d5 > d7) && ((d2 += d6) < d6 || d2 > d8) && ((d3 += d7) < d7 || d3 > d9);
    }

    public double mF() {
        return this.sj;
    }

    public double mG() {
        return this.sg;
    }

    public double mH() {
        return this.si;
    }

    public double mI() {
        return this.sh;
    }

    public double getCenterX() {
        return this.sl;
    }

    public double getCenterY() {
        return this.sk;
    }
}

