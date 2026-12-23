/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;

public class EntityLookHelper {
    private EntityLiving entity;
    private float deltaLookYaw;
    private float deltaLookPitch;
    private boolean isLooking;
    private double posX;
    private double posY;
    private double posZ;

    public EntityLookHelper(EntityLiving entityLiving) {
        this.entity = entityLiving;
    }

    public void setLookPositionWithEntity(Entity entity, float f2, float f3) {
        this.posX = entity.posX;
        this.posY = entity instanceof EntityLivingBase ? entity.posY + (double)entity.getEyeHeight() : (entity.getEntityBoundingBox().minY + entity.getEntityBoundingBox().maxY) / 2.0;
        this.posZ = entity.posZ;
        this.deltaLookYaw = f2;
        this.deltaLookPitch = f3;
        this.isLooking = true;
    }

    public void setLookPosition(double d2, double d3, double d4, float f2, float f3) {
        this.posX = d2;
        this.posY = d3;
        this.posZ = d4;
        this.deltaLookYaw = f2;
        this.deltaLookPitch = f3;
        this.isLooking = true;
    }

    public void onUpdateLook() {
        this.entity.rotationPitch = 0.0f;
        if (this.isLooking) {
            this.isLooking = false;
            double d2 = this.posX - this.entity.posX;
            \u2603 = this.posY - (this.entity.posY + (double)this.entity.getEyeHeight());
            \u2603 = this.posZ - this.entity.posZ;
            \u2603 = MathHelper.sqrt_double(d2 * d2 + \u2603 * \u2603);
            float \u26032 = (float)(MathHelper.atan2(\u2603, d2) * 180.0 / 3.1415927410125732) - 90.0f;
            float \u26033 = (float)(-(MathHelper.atan2(\u2603, \u2603) * 180.0 / 3.1415927410125732));
            this.entity.rotationPitch = this.updateRotation(this.entity.rotationPitch, \u26033, this.deltaLookPitch);
            this.entity.rotationYawHead = this.updateRotation(this.entity.rotationYawHead, \u26032, this.deltaLookYaw);
        } else {
            this.entity.rotationYawHead = this.updateRotation(this.entity.rotationYawHead, this.entity.renderYawOffset, 10.0f);
        }
        float f2 = MathHelper.wrapAngleTo180_float(this.entity.rotationYawHead - this.entity.renderYawOffset);
        if (!this.entity.getNavigator().noPath()) {
            if (f2 < -75.0f) {
                this.entity.rotationYawHead = this.entity.renderYawOffset - 75.0f;
            }
            if (f2 > 75.0f) {
                this.entity.rotationYawHead = this.entity.renderYawOffset + 75.0f;
            }
        }
    }

    private float updateRotation(float f2, float f3, float f4) {
        \u2603 = MathHelper.wrapAngleTo180_float(f3 - f2);
        if (\u2603 > f4) {
            \u2603 = f4;
        }
        if (\u2603 < -f4) {
            \u2603 = -f4;
        }
        return f2 + \u2603;
    }

    public boolean getIsLooking() {
        return this.isLooking;
    }

    public double getLookPosX() {
        return this.posX;
    }

    public double getLookPosY() {
        return this.posY;
    }

    public double getLookPosZ() {
        return this.posZ;
    }
}

