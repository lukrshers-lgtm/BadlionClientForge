/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3i;

public class Vec3 {
    public double xCoord;
    public double yCoord;
    public double zCoord;

    public Vec3(double d2, double d3, double d4) {
        if (d2 == -0.0) {
            d2 = 0.0;
        }
        if (d3 == -0.0) {
            d3 = 0.0;
        }
        if (d4 == -0.0) {
            d4 = 0.0;
        }
        this.xCoord = d2;
        this.yCoord = d3;
        this.zCoord = d4;
    }

    public Vec3(Vec3i vec3i) {
        this(vec3i.getX(), vec3i.getY(), vec3i.getZ());
    }

    public Vec3 subtractReverse(Vec3 vec3) {
        return new Vec3(vec3.xCoord - this.xCoord, vec3.yCoord - this.yCoord, vec3.zCoord - this.zCoord);
    }

    public Vec3 normalize() {
        double d2 = MathHelper.sqrt_double(this.xCoord * this.xCoord + this.yCoord * this.yCoord + this.zCoord * this.zCoord);
        return d2 < 1.0E-4 ? new Vec3(0.0, 0.0, 0.0) : new Vec3(this.xCoord / d2, this.yCoord / d2, this.zCoord / d2);
    }

    public double dotProduct(Vec3 vec3) {
        return this.xCoord * vec3.xCoord + this.yCoord * vec3.yCoord + this.zCoord * vec3.zCoord;
    }

    public Vec3 crossProduct(Vec3 vec3) {
        return new Vec3(this.yCoord * vec3.zCoord - this.zCoord * vec3.yCoord, this.zCoord * vec3.xCoord - this.xCoord * vec3.zCoord, this.xCoord * vec3.yCoord - this.yCoord * vec3.xCoord);
    }

    public Vec3 subtract(Vec3 vec3) {
        return this.subtract(vec3.xCoord, vec3.yCoord, vec3.zCoord);
    }

    public Vec3 subtract(double d2, double d3, double d4) {
        return this.addVector(-d2, -d3, -d4);
    }

    public Vec3 add(Vec3 vec3) {
        return this.addVector(vec3.xCoord, vec3.yCoord, vec3.zCoord);
    }

    public Vec3 addVector(double d2, double d3, double d4) {
        return new Vec3(this.xCoord + d2, this.yCoord + d3, this.zCoord + d4);
    }

    public double distanceTo(Vec3 vec3) {
        double d2 = vec3.xCoord - this.xCoord;
        double d3 = vec3.yCoord - this.yCoord;
        double d4 = vec3.zCoord - this.zCoord;
        return MathHelper.sqrt_double(d2 * d2 + d3 * d3 + d4 * d4);
    }

    public double squareDistanceTo(Vec3 vec3) {
        double d2 = vec3.xCoord - this.xCoord;
        double d3 = vec3.yCoord - this.yCoord;
        double d4 = vec3.zCoord - this.zCoord;
        return d2 * d2 + d3 * d3 + d4 * d4;
    }

    public double lengthVector() {
        return MathHelper.sqrt_double(this.xCoord * this.xCoord + this.yCoord * this.yCoord + this.zCoord * this.zCoord);
    }

    public Vec3 getIntermediateWithXValue(Vec3 vec3, double d2) {
        double d3 = vec3.xCoord - this.xCoord;
        double d4 = vec3.yCoord - this.yCoord;
        double d5 = vec3.zCoord - this.zCoord;
        if (d3 * d3 < (double)1.0E-7f) {
            return null;
        }
        double d6 = (d2 - this.xCoord) / d3;
        return d6 >= 0.0 && d6 <= 1.0 ? new Vec3(this.xCoord + d3 * d6, this.yCoord + d4 * d6, this.zCoord + d5 * d6) : null;
    }

    public Vec3 getIntermediateWithYValue(Vec3 vec3, double d2) {
        double d3 = vec3.xCoord - this.xCoord;
        double d4 = vec3.yCoord - this.yCoord;
        double d5 = vec3.zCoord - this.zCoord;
        if (d4 * d4 < (double)1.0E-7f) {
            return null;
        }
        double d6 = (d2 - this.yCoord) / d4;
        return d6 >= 0.0 && d6 <= 1.0 ? new Vec3(this.xCoord + d3 * d6, this.yCoord + d4 * d6, this.zCoord + d5 * d6) : null;
    }

    public Vec3 getIntermediateWithZValue(Vec3 vec3, double d2) {
        double d3 = vec3.xCoord - this.xCoord;
        double d4 = vec3.yCoord - this.yCoord;
        double d5 = vec3.zCoord - this.zCoord;
        if (d5 * d5 < (double)1.0E-7f) {
            return null;
        }
        double d6 = (d2 - this.zCoord) / d5;
        return d6 >= 0.0 && d6 <= 1.0 ? new Vec3(this.xCoord + d3 * d6, this.yCoord + d4 * d6, this.zCoord + d5 * d6) : null;
    }

    public String toString() {
        return "(" + this.xCoord + ", " + this.yCoord + ", " + this.zCoord + ")";
    }

    public Vec3 rotatePitch(float f2) {
        float f3 = MathHelper.cos(f2);
        float f4 = MathHelper.sin(f2);
        double d2 = this.xCoord;
        double d3 = this.yCoord * (double)f3 + this.zCoord * (double)f4;
        double d4 = this.zCoord * (double)f3 - this.yCoord * (double)f4;
        return new Vec3(d2, d3, d4);
    }

    public Vec3 rotateYaw(float f2) {
        float f3 = MathHelper.cos(f2);
        float f4 = MathHelper.sin(f2);
        double d2 = this.xCoord * (double)f3 + this.zCoord * (double)f4;
        double d3 = this.yCoord;
        double d4 = this.zCoord * (double)f3 - this.xCoord * (double)f4;
        return new Vec3(d2, d3, d4);
    }

    public Vec3 set(double d2, double d3, double d4) {
        this.xCoord = d2;
        this.yCoord = d3;
        this.zCoord = d4;
        return this;
    }

    public Vec3 addThis(double d2, double d3, double d4) {
        this.xCoord += d2;
        this.yCoord += d3;
        this.zCoord += d4;
        return this;
    }

    public Vec3 normalizeThis() {
        double d2 = MathHelper.sqrt_double(this.xCoord * this.xCoord + this.yCoord * this.yCoord + this.zCoord * this.zCoord);
        return d2 < 1.0E-4 ? this.set(0.0, 0.0, 0.0) : this.set(this.xCoord / d2, this.yCoord / d2, this.zCoord / d2);
    }
}

