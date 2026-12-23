/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;

public class C05297_go {
    protected int screenWidth;
    protected int screenHeight;
    public static final double rZ = 32.0;

    public void p(int n, int n2) {
        this.screenWidth = n;
        this.screenHeight = n2;
    }

    public int ab(int n) {
        double d2 = (double)C05125_db.minecraft.UI() / 32.0;
        return (int)Math.floor((double)n / d2);
    }

    public int ac(int n) {
        double d2 = (double)C05125_db.minecraft.UJ() / 32.0;
        return (int)Math.floor((double)n / d2);
    }

    public double a(double d2, int n) {
        double d3 = (double)C05125_db.minecraft.UI() / 32.0;
        return d2 - d3 * (double)n;
    }

    public double b(double d2, int n) {
        double d3 = (double)C05125_db.minecraft.UJ() / 32.0;
        return d2 - d3 * (double)n;
    }

    public double mw() {
        return (double)C05125_db.minecraft.UI() / 32.0;
    }

    public double mx() {
        return (double)C05125_db.minecraft.UJ() / 32.0;
    }

    public double ad(int n) {
        return (double)n / 32.0;
    }

    public double ae(int n) {
        return (double)n / 32.0;
    }
}

