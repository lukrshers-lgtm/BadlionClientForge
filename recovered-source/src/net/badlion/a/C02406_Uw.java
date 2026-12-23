/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02554_Xl;

public class C02406_Uw {
    public final double minX;
    public final double minY;
    public final double minZ;
    public final double maxX;
    public final double maxY;
    public final double maxZ;

    public C02406_Uw(C02554_Xl c02554_Xl) {
        this.minX = c02554_Xl.getX();
        this.minY = c02554_Xl.getY();
        this.minZ = c02554_Xl.getZ();
        this.maxX = (double)c02554_Xl.getX() + 1.0;
        this.maxY = (double)c02554_Xl.getY() + 1.0;
        this.maxZ = (double)c02554_Xl.getZ() + 1.0;
    }

    public C02406_Uw(double d2, double d3, double d4, double d5, double d6, double d7) {
        this.minX = Math.min(d2, d5);
        this.minY = Math.min(d3, d6);
        this.minZ = Math.min(d4, d7);
        this.maxX = Math.max(d2, d5);
        this.maxY = Math.max(d3, d6);
        this.maxZ = Math.max(d4, d7);
    }

    public C02406_Uw(double d2, double d3, double d4, double d5, double d6, double d7, boolean bl) {
        this.minX = d2;
        this.minY = d3;
        this.minZ = d4;
        this.maxX = d5;
        this.maxY = d6;
        this.maxZ = d7;
    }

    public C02406_Uw t(double d2, double d3, double d4) {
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
        return new C02406_Uw(d5, d6, d7, d8, d9, d10);
    }

    public C02406_Uw u(double d2, double d3, double d4) {
        double d5 = this.minX - d2;
        double d6 = this.minY - d3;
        double d7 = this.minZ - d4;
        double d8 = this.maxX + d2;
        double d9 = this.maxY + d3;
        double d10 = this.maxZ + d4;
        return new C02406_Uw(d5, d6, d7, d8, d9, d10);
    }

    public C02406_Uw a(C02406_Uw c02406_Uw) {
        double d2 = Math.min(this.minX, c02406_Uw.minX);
        double d3 = Math.min(this.minY, c02406_Uw.minY);
        double d4 = Math.min(this.minZ, c02406_Uw.minZ);
        double d5 = Math.max(this.maxX, c02406_Uw.maxX);
        double d6 = Math.max(this.maxY, c02406_Uw.maxY);
        double d7 = Math.max(this.maxZ, c02406_Uw.maxZ);
        return new C02406_Uw(d2, d3, d4, d5, d6, d7);
    }

    public C02406_Uw v(double d2, double d3, double d4) {
        return new C02406_Uw(this.minX + d2, this.minY + d3, this.minZ + d4, this.maxX + d2, this.maxY + d3, this.maxZ + d4);
    }

    public double a(C02406_Uw c02406_Uw, double d2) {
        if (c02406_Uw.maxY > this.minY && c02406_Uw.minY < this.maxY && c02406_Uw.maxZ > this.minZ && c02406_Uw.minZ < this.maxZ) {
            double d3;
            if (d2 > 0.0 && c02406_Uw.maxX <= this.minX) {
                double d4 = this.minX - c02406_Uw.maxX;
                if (d4 < d2) {
                    d2 = d4;
                }
            } else if (d2 < 0.0 && c02406_Uw.minX >= this.maxX && (d3 = this.maxX - c02406_Uw.minX) > d2) {
                d2 = d3;
            }
        }
        return d2;
    }

    public double b(C02406_Uw c02406_Uw, double d2) {
        if (c02406_Uw.maxX > this.minX && c02406_Uw.minX < this.maxX && c02406_Uw.maxZ > this.minZ && c02406_Uw.minZ < this.maxZ) {
            double d3;
            if (d2 > 0.0 && c02406_Uw.maxY <= this.minY) {
                double d4 = this.minY - c02406_Uw.maxY;
                if (d4 < d2) {
                    d2 = d4;
                }
            } else if (d2 < 0.0 && c02406_Uw.minY >= this.maxY && (d3 = this.maxY - c02406_Uw.minY) > d2) {
                d2 = d3;
            }
        }
        return d2;
    }

    public double c(C02406_Uw c02406_Uw, double d2) {
        if (c02406_Uw.maxX > this.minX && c02406_Uw.minX < this.maxX && c02406_Uw.maxY > this.minY && c02406_Uw.minY < this.maxY) {
            double d3;
            if (d2 > 0.0 && c02406_Uw.maxZ <= this.minZ) {
                double d4 = this.minZ - c02406_Uw.maxZ;
                if (d4 < d2) {
                    d2 = d4;
                }
            } else if (d2 < 0.0 && c02406_Uw.minZ >= this.maxZ && (d3 = this.maxZ - c02406_Uw.minZ) > d2) {
                d2 = d3;
            }
        }
        return d2;
    }

    public boolean b(C02406_Uw c02406_Uw) {
        return c02406_Uw.maxX > this.minX && c02406_Uw.minX < this.maxX && c02406_Uw.maxY > this.minY && c02406_Uw.minY < this.maxY && c02406_Uw.maxZ > this.minZ && c02406_Uw.minZ < this.maxZ;
    }

    public double Wn() {
        double d2 = this.maxX - this.minX;
        double d3 = this.maxY - this.minY;
        double d4 = this.maxZ - this.minZ;
        return (d2 + d3 + d4) / 3.0;
    }

    public C02406_Uw w(double d2, double d3, double d4) {
        double d5 = this.minX + d2;
        double d6 = this.minY + d3;
        double d7 = this.minZ + d4;
        double d8 = this.maxX - d2;
        double d9 = this.maxY - d3;
        double d10 = this.maxZ - d4;
        return new C02406_Uw(d5, d6, d7, d8, d9, d10);
    }

    public String toString() {
        return "box[" + this.minX + ", " + this.minY + ", " + this.minZ + " -> " + this.maxX + ", " + this.maxY + ", " + this.maxZ + "]";
    }
}

