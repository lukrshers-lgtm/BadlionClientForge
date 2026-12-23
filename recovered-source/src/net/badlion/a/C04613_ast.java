/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class C04613_ast {
    public final double minX;
    public final double minY;
    public final double minZ;
    public final double maxX;
    public final double maxY;
    public final double maxZ;

    public C04613_ast(double d2, double d3, double d4, double d5, double d6, double d7) {
        this.minX = Math.min(d2, d5);
        this.minY = Math.min(d3, d6);
        this.minZ = Math.min(d4, d7);
        this.maxX = Math.max(d2, d5);
        this.maxY = Math.max(d3, d6);
        this.maxZ = Math.max(d4, d7);
    }

    public boolean V(double d2, double d3, double d4) {
        return d2 > this.minX && d3 < this.maxX && d3 > this.minY && d3 < this.maxY && d4 > this.minZ && d4 < this.maxZ;
    }

    public C04613_ast W(double d2, double d3, double d4) {
        double d5 = this.minX;
        double d6 = this.minY;
        double d7 = this.minZ;
        double d8 = this.maxX;
        double d9 = this.maxY;
        double d10 = this.maxZ;
        if (d2 < 0.0) {
            d5 += d2;
        } else if (d2 > 0.0) {
            d8 += d2;
        }
        if (d3 < 0.0) {
            d6 += d3;
        } else if (d3 > 0.0) {
            d9 += d3;
        }
        if (d4 < 0.0) {
            d7 += d4;
        } else if (d4 > 0.0) {
            d10 += d4;
        }
        return new C04613_ast(d5, d6, d7, d8, d9, d10);
    }

    public C04613_ast X(double d2, double d3, double d4) {
        return new C04613_ast(this.minX + d2, this.minY + d3, this.minZ + d4, this.maxX + d2, this.maxY + d3, this.maxZ + d4);
    }
}

