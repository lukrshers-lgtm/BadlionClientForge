/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.MathHelper;

public class EntityMoveHelper {
    protected EntityLiving entity;
    protected double posX;
    protected double posY;
    protected double posZ;
    protected double speed;
    protected boolean update;

    public EntityMoveHelper(EntityLiving entityLiving) {
        this.entity = entityLiving;
        this.posX = entityLiving.posX;
        this.posY = entityLiving.posY;
        this.posZ = entityLiving.posZ;
    }

    public boolean isUpdating() {
        return this.update;
    }

    public double getSpeed() {
        return this.speed;
    }

    public void setMoveTo(double d2, double d3, double d4, double d5) {
        this.posX = d2;
        this.posY = d3;
        this.posZ = d4;
        this.speed = d5;
        this.update = true;
    }

    public void onUpdateMoveHelper() {
        this.entity.setMoveForward(0.0f);
        if (!this.update) {
            return;
        }
        this.update = false;
        double d2 = this.posX - this.entity.posX;
        int \u26032 = MathHelper.floor_double(this.entity.getEntityBoundingBox().minY + 0.5);
        \u2603 = this.posY - (double)\u26032;
        \u2603 = d2 * d2 + \u2603 * \u2603 + (\u2603 = this.posZ - this.entity.posZ) * \u2603;
        if (\u2603 < 2.500000277905201E-7) {
            return;
        }
        float \u26033 = (float)(MathHelper.atan2(\u2603, d2) * 180.0 / 3.1415927410125732) - 90.0f;
        this.entity.rotationYaw = this.limitAngle(this.entity.rotationYaw, \u26033, 30.0f);
        this.entity.setAIMoveSpeed((float)(this.speed * this.entity.getEntityAttribute(SharedMonsterAttributes.movementSpeed).getAttributeValue()));
        if (\u2603 > 0.0 && d2 * d2 + \u2603 * \u2603 < 1.0) {
            this.entity.getJumpHelper().setJumping();
        }
    }

    protected float limitAngle(float f2, float f3, float f4) {
        \u2603 = MathHelper.wrapAngleTo180_float(f3 - f2);
        if (\u2603 > f4) {
            \u2603 = f4;
        }
        if (\u2603 < -f4) {
            \u2603 = -f4;
        }
        if ((\u2603 = f2 + \u2603) < 0.0f) {
            \u2603 += 360.0f;
        } else if (\u2603 > 360.0f) {
            \u2603 -= 360.0f;
        }
        return \u2603;
    }

    public double getX() {
        return this.posX;
    }

    public double getY() {
        return this.posY;
    }

    public double getZ() {
        return this.posZ;
    }
}

