/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

final class C04437_apc {
    private static final double bET = 2.5;
    private double x = Double.NaN;
    private double y = Double.NaN;
    private double z = Double.NaN;
    private double byF = Double.NaN;
    private double byG = Double.NaN;
    private double byH = Double.NaN;

    public boolean i(double d2, double d3, double d4, double d5) {
        double d6 = 0.0;
        d6 = Math.max(d6, Math.abs(this.x - this.byF));
        d6 = Math.max(d6, Math.abs(this.y - this.byG));
        d6 = Math.max(d6, Math.abs(this.z - this.byH));
        d6 += d5;
        return this.x - (d6 *= 2.5) <= d2 && d2 <= this.x + d6 && this.y - d6 <= d3 && d3 <= this.y + d6 && this.z - d6 <= d4 && d4 <= this.z + d6;
    }

    public void S(double d2, double d3, double d4) {
        this.byF = this.x;
        this.byG = this.y;
        this.byH = this.z;
        this.x = d2;
        this.y = d3;
        this.z = d4;
    }
}

