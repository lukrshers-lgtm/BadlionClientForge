/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelZombieVillager
extends ModelBiped {
    public ModelZombieVillager() {
        this(0.0f, 0.0f, false);
    }

    public ModelZombieVillager(float f2, float f3, boolean bl) {
        super(f2, 0.0f, 64, bl ? 32 : 64);
        if (bl) {
            this.bipedHead = new ModelRenderer(this, 0, 0);
            this.bipedHead.addBox(-4.0f, -10.0f, -4.0f, 8, 8, 8, f2);
            this.bipedHead.setRotationPoint(0.0f, 0.0f + f3, 0.0f);
        } else {
            this.bipedHead = new ModelRenderer(this);
            this.bipedHead.setRotationPoint(0.0f, 0.0f + f3, 0.0f);
            this.bipedHead.setTextureOffset(0, 32).addBox(-4.0f, -10.0f, -4.0f, 8, 10, 8, f2);
            this.bipedHead.setTextureOffset(24, 32).addBox(-1.0f, -3.0f, -6.0f, 2, 4, 2, f2);
        }
    }

    @Override
    public void setRotationAngles(float f2, float f3, float f4, float f5, float f6, float f7, Entity entity) {
        super.setRotationAngles(f2, f3, f4, f5, f6, f7, entity);
        float f8 = MathHelper.sin(this.swingProgress * (float)Math.PI);
        \u2603 = MathHelper.sin((1.0f - (1.0f - this.swingProgress) * (1.0f - this.swingProgress)) * (float)Math.PI);
        this.bipedRightArm.rotateAngleZ = 0.0f;
        this.bipedLeftArm.rotateAngleZ = 0.0f;
        this.bipedRightArm.rotateAngleY = -(0.1f - f8 * 0.6f);
        this.bipedLeftArm.rotateAngleY = 0.1f - f8 * 0.6f;
        this.bipedRightArm.rotateAngleX = -1.5707964f;
        this.bipedLeftArm.rotateAngleX = -1.5707964f;
        this.bipedRightArm.rotateAngleX -= f8 * 1.2f - \u2603 * 0.4f;
        this.bipedLeftArm.rotateAngleX -= f8 * 1.2f - \u2603 * 0.4f;
        this.bipedRightArm.rotateAngleZ += MathHelper.cos(f4 * 0.09f) * 0.05f + 0.05f;
        this.bipedLeftArm.rotateAngleZ -= MathHelper.cos(f4 * 0.09f) * 0.05f + 0.05f;
        this.bipedRightArm.rotateAngleX += MathHelper.sin(f4 * 0.067f) * 0.05f;
        this.bipedLeftArm.rotateAngleX -= MathHelper.sin(f4 * 0.067f) * 0.05f;
    }
}

