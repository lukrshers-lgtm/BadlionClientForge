/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;

public class EntityBodyHelper {
    private EntityLivingBase theLiving;
    private int rotationTickCounter;
    private float prevRenderYawHead;

    public EntityBodyHelper(EntityLivingBase entityLivingBase) {
        this.theLiving = entityLivingBase;
    }

    public void updateRenderAngles() {
        double d2 = this.theLiving.posX - this.theLiving.prevPosX;
        \u2603 = this.theLiving.posZ - this.theLiving.prevPosZ;
        if (d2 * d2 + \u2603 * \u2603 > 2.500000277905201E-7) {
            this.theLiving.renderYawOffset = this.theLiving.rotationYaw;
            this.prevRenderYawHead = this.theLiving.rotationYawHead = this.computeAngleWithBound(this.theLiving.renderYawOffset, this.theLiving.rotationYawHead, 75.0f);
            this.rotationTickCounter = 0;
            return;
        }
        float \u26032 = 75.0f;
        if (Math.abs(this.theLiving.rotationYawHead - this.prevRenderYawHead) > 15.0f) {
            this.rotationTickCounter = 0;
            this.prevRenderYawHead = this.theLiving.rotationYawHead;
        } else {
            ++this.rotationTickCounter;
            int n = 10;
            if (this.rotationTickCounter > 10) {
                \u26032 = Math.max(1.0f - (float)(this.rotationTickCounter - 10) / 10.0f, 0.0f) * 75.0f;
            }
        }
        this.theLiving.renderYawOffset = this.computeAngleWithBound(this.theLiving.rotationYawHead, this.theLiving.renderYawOffset, \u26032);
    }

    private float computeAngleWithBound(float f2, float f3, float f4) {
        \u2603 = MathHelper.wrapAngleTo180_float(f2 - f3);
        if (\u2603 < -f4) {
            \u2603 = -f4;
        }
        if (\u2603 >= f4) {
            \u2603 = f4;
        }
        return f2 - \u2603;
    }
}

