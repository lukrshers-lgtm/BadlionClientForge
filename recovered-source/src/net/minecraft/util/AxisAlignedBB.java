/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public class AxisAlignedBB {
    public double minX;
    public double minY;
    public double minZ;
    public double maxX;
    public double maxY;
    public double maxZ;

    public AxisAlignedBB(double d2, double d3, double d4, double d5, double d6, double d7) {
        this.minX = Math.min(d2, d5);
        this.minY = Math.min(d3, d6);
        this.minZ = Math.min(d4, d7);
        this.maxX = Math.max(d2, d5);
        this.maxY = Math.max(d3, d6);
        this.maxZ = Math.max(d4, d7);
    }

    public AxisAlignedBB(BlockPos blockPos, BlockPos blockPos2) {
        this.minX = blockPos.getX();
        this.minY = blockPos.getY();
        this.minZ = blockPos.getZ();
        this.maxX = blockPos2.getX();
        this.maxY = blockPos2.getY();
        this.maxZ = blockPos2.getZ();
    }

    public AxisAlignedBB addCoord(double d2, double d3, double d4) {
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
        return new AxisAlignedBB(d5, d6, d7, d8, d9, d10);
    }

    public AxisAlignedBB expand(double d2, double d3, double d4) {
        double d5 = this.minX - d2;
        double d6 = this.minY - d3;
        double d7 = this.minZ - d4;
        double d8 = this.maxX + d2;
        double d9 = this.maxY + d3;
        double d10 = this.maxZ + d4;
        return new AxisAlignedBB(d5, d6, d7, d8, d9, d10);
    }

    public AxisAlignedBB union(AxisAlignedBB axisAlignedBB) {
        double d2 = Math.min(this.minX, axisAlignedBB.minX);
        double d3 = Math.min(this.minY, axisAlignedBB.minY);
        double d4 = Math.min(this.minZ, axisAlignedBB.minZ);
        double d5 = Math.max(this.maxX, axisAlignedBB.maxX);
        double d6 = Math.max(this.maxY, axisAlignedBB.maxY);
        double d7 = Math.max(this.maxZ, axisAlignedBB.maxZ);
        return new AxisAlignedBB(d2, d3, d4, d5, d6, d7);
    }

    public static AxisAlignedBB fromBounds(double d2, double d3, double d4, double d5, double d6, double d7) {
        double d8 = Math.min(d2, d5);
        double d9 = Math.min(d3, d6);
        double d10 = Math.min(d4, d7);
        double d11 = Math.max(d2, d5);
        double d12 = Math.max(d3, d6);
        double d13 = Math.max(d4, d7);
        return new AxisAlignedBB(d8, d9, d10, d11, d12, d13);
    }

    public AxisAlignedBB offset(double d2, double d3, double d4) {
        return new AxisAlignedBB(this.minX + d2, this.minY + d3, this.minZ + d4, this.maxX + d2, this.maxY + d3, this.maxZ + d4);
    }

    public double calculateXOffset(AxisAlignedBB axisAlignedBB, double d2) {
        if (axisAlignedBB.maxY > this.minY && axisAlignedBB.minY < this.maxY && axisAlignedBB.maxZ > this.minZ && axisAlignedBB.minZ < this.maxZ) {
            double d3;
            if (d2 > 0.0 && axisAlignedBB.maxX <= this.minX) {
                double d4 = this.minX - axisAlignedBB.maxX;
                if (d4 < d2) {
                    d2 = d4;
                }
            } else if (d2 < 0.0 && axisAlignedBB.minX >= this.maxX && (d3 = this.maxX - axisAlignedBB.minX) > d2) {
                d2 = d3;
            }
            return d2;
        }
        return d2;
    }

    public double calculateYOffset(AxisAlignedBB axisAlignedBB, double d2) {
        if (axisAlignedBB.maxX > this.minX && axisAlignedBB.minX < this.maxX && axisAlignedBB.maxZ > this.minZ && axisAlignedBB.minZ < this.maxZ) {
            double d3;
            if (d2 > 0.0 && axisAlignedBB.maxY <= this.minY) {
                double d4 = this.minY - axisAlignedBB.maxY;
                if (d4 < d2) {
                    d2 = d4;
                }
            } else if (d2 < 0.0 && axisAlignedBB.minY >= this.maxY && (d3 = this.maxY - axisAlignedBB.minY) > d2) {
                d2 = d3;
            }
            return d2;
        }
        return d2;
    }

    public double calculateZOffset(AxisAlignedBB axisAlignedBB, double d2) {
        if (axisAlignedBB.maxX > this.minX && axisAlignedBB.minX < this.maxX && axisAlignedBB.maxY > this.minY && axisAlignedBB.minY < this.maxY) {
            double d3;
            if (d2 > 0.0 && axisAlignedBB.maxZ <= this.minZ) {
                double d4 = this.minZ - axisAlignedBB.maxZ;
                if (d4 < d2) {
                    d2 = d4;
                }
            } else if (d2 < 0.0 && axisAlignedBB.minZ >= this.maxZ && (d3 = this.maxZ - axisAlignedBB.minZ) > d2) {
                d2 = d3;
            }
            return d2;
        }
        return d2;
    }

    public boolean intersectsWith(AxisAlignedBB axisAlignedBB) {
        return axisAlignedBB.maxX > this.minX && axisAlignedBB.minX < this.maxX ? (axisAlignedBB.maxY > this.minY && axisAlignedBB.minY < this.maxY ? axisAlignedBB.maxZ > this.minZ && axisAlignedBB.minZ < this.maxZ : false) : false;
    }

    public boolean isVecInside(Vec3 vec3) {
        return vec3.xCoord > this.minX && vec3.xCoord < this.maxX ? (vec3.yCoord > this.minY && vec3.yCoord < this.maxY ? vec3.zCoord > this.minZ && vec3.zCoord < this.maxZ : false) : false;
    }

    public double getAverageEdgeLength() {
        double d2 = this.maxX - this.minX;
        double d3 = this.maxY - this.minY;
        double d4 = this.maxZ - this.minZ;
        return (d2 + d3 + d4) / 3.0;
    }

    public AxisAlignedBB contract(double d2, double d3, double d4) {
        double d5 = this.minX + d2;
        double d6 = this.minY + d3;
        double d7 = this.minZ + d4;
        double d8 = this.maxX - d2;
        double d9 = this.maxY - d3;
        double d10 = this.maxZ - d4;
        return new AxisAlignedBB(d5, d6, d7, d8, d9, d10);
    }

    public MovingObjectPosition calculateIntercept(Vec3 vec3, Vec3 vec32) {
        Vec3 vec33 = vec3.getIntermediateWithXValue(vec32, this.minX);
        Vec3 vec34 = vec3.getIntermediateWithXValue(vec32, this.maxX);
        Vec3 vec35 = vec3.getIntermediateWithYValue(vec32, this.minY);
        Vec3 vec36 = vec3.getIntermediateWithYValue(vec32, this.maxY);
        Vec3 vec37 = vec3.getIntermediateWithZValue(vec32, this.minZ);
        Vec3 vec38 = vec3.getIntermediateWithZValue(vec32, this.maxZ);
        if (!this.isVecInYZ(vec33)) {
            vec33 = null;
        }
        if (!this.isVecInYZ(vec34)) {
            vec34 = null;
        }
        if (!this.isVecInXZ(vec35)) {
            vec35 = null;
        }
        if (!this.isVecInXZ(vec36)) {
            vec36 = null;
        }
        if (!this.isVecInXY(vec37)) {
            vec37 = null;
        }
        if (!this.isVecInXY(vec38)) {
            vec38 = null;
        }
        Vec3 vec39 = null;
        if (vec33 != null) {
            vec39 = vec33;
        }
        if (vec34 != null && (vec39 == null || vec3.squareDistanceTo(vec34) < vec3.squareDistanceTo(vec39))) {
            vec39 = vec34;
        }
        if (vec35 != null && (vec39 == null || vec3.squareDistanceTo(vec35) < vec3.squareDistanceTo(vec39))) {
            vec39 = vec35;
        }
        if (vec36 != null && (vec39 == null || vec3.squareDistanceTo(vec36) < vec3.squareDistanceTo(vec39))) {
            vec39 = vec36;
        }
        if (vec37 != null && (vec39 == null || vec3.squareDistanceTo(vec37) < vec3.squareDistanceTo(vec39))) {
            vec39 = vec37;
        }
        if (vec38 != null && (vec39 == null || vec3.squareDistanceTo(vec38) < vec3.squareDistanceTo(vec39))) {
            vec39 = vec38;
        }
        if (vec39 == null) {
            return null;
        }
        EnumFacing enumFacing = null;
        enumFacing = vec39 == vec33 ? EnumFacing.WEST : (vec39 == vec34 ? EnumFacing.EAST : (vec39 == vec35 ? EnumFacing.DOWN : (vec39 == vec36 ? EnumFacing.UP : (vec39 == vec37 ? EnumFacing.NORTH : EnumFacing.SOUTH))));
        return new MovingObjectPosition(vec39, enumFacing);
    }

    private boolean isVecInYZ(Vec3 vec3) {
        return vec3 == null ? false : vec3.yCoord >= this.minY && vec3.yCoord <= this.maxY && vec3.zCoord >= this.minZ && vec3.zCoord <= this.maxZ;
    }

    private boolean isVecInXZ(Vec3 vec3) {
        return vec3 == null ? false : vec3.xCoord >= this.minX && vec3.xCoord <= this.maxX && vec3.zCoord >= this.minZ && vec3.zCoord <= this.maxZ;
    }

    private boolean isVecInXY(Vec3 vec3) {
        return vec3 == null ? false : vec3.xCoord >= this.minX && vec3.xCoord <= this.maxX && vec3.yCoord >= this.minY && vec3.yCoord <= this.maxY;
    }

    public String toString() {
        return "box[" + this.minX + ", " + this.minY + ", " + this.minZ + " -> " + this.maxX + ", " + this.maxY + ", " + this.maxZ + "]";
    }

    public boolean hasNaN() {
        return Double.isNaN(this.minX) || Double.isNaN(this.minY) || Double.isNaN(this.minZ) || Double.isNaN(this.maxX) || Double.isNaN(this.maxY) || Double.isNaN(this.maxZ);
    }

    public AxisAlignedBB set(double d2, double d3, double d4, double d5, double d6, double d7) {
        this.minX = Math.min(d2, d5);
        this.minY = Math.min(d3, d6);
        this.minZ = Math.min(d4, d7);
        this.maxX = Math.max(d2, d5);
        this.maxY = Math.max(d3, d6);
        this.maxZ = Math.max(d4, d7);
        return this;
    }

    public AxisAlignedBB addCoordThis(double d2, double d3, double d4) {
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
        return this.set(d5, d6, d7, d8, d9, d10);
    }

    public AxisAlignedBB expandThis(double d2, double d3, double d4) {
        double d5 = this.minX - d2;
        double d6 = this.minY - d3;
        double d7 = this.minZ - d4;
        double d8 = this.maxX + d2;
        double d9 = this.maxY + d3;
        double d10 = this.maxZ + d4;
        return this.set(d5, d6, d7, d8, d9, d10);
    }

    public AxisAlignedBB unionThis(AxisAlignedBB axisAlignedBB) {
        double d2 = Math.min(this.minX, axisAlignedBB.minX);
        double d3 = Math.min(this.minY, axisAlignedBB.minY);
        double d4 = Math.min(this.minZ, axisAlignedBB.minZ);
        double d5 = Math.max(this.maxX, axisAlignedBB.maxX);
        double d6 = Math.max(this.maxY, axisAlignedBB.maxY);
        double d7 = Math.max(this.maxZ, axisAlignedBB.maxZ);
        return this.set(d2, d3, d4, d5, d6, d7);
    }

    public AxisAlignedBB offsetThis(double d2, double d3, double d4) {
        return this.set(this.minX + d2, this.minY + d3, this.minZ + d4, this.maxX + d2, this.maxY + d3, this.maxZ + d4);
    }

    public AxisAlignedBB contractThis(double d2, double d3, double d4) {
        double d5 = this.minX + d2;
        double d6 = this.minY + d3;
        double d7 = this.minZ + d4;
        double d8 = this.maxX - d2;
        double d9 = this.maxY - d3;
        double d10 = this.maxZ - d4;
        return this.set(d5, d6, d7, d8, d9, d10);
    }

    public AxisAlignedBB copy() {
        return new AxisAlignedBB(this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ);
    }

    public AxisAlignedBB copyFrom(AxisAlignedBB axisAlignedBB) {
        this.minX = axisAlignedBB.minX;
        this.minY = axisAlignedBB.minY;
        this.minZ = axisAlignedBB.minZ;
        this.maxX = axisAlignedBB.maxX;
        this.maxY = axisAlignedBB.maxY;
        this.maxZ = axisAlignedBB.maxZ;
        return this;
    }
}

