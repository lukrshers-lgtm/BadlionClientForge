/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.C06804_f;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelBiped
extends ModelBase {
    public ModelRenderer bipedHead;
    public ModelRenderer bipedHeadwear;
    public ModelRenderer bipedBody;
    public ModelRenderer bipedRightArm;
    public ModelRenderer bipedLeftArm;
    public ModelRenderer bipedRightLeg;
    public ModelRenderer bipedLeftLeg;
    public int heldItemLeft;
    public int heldItemRight;
    public boolean isSneak;
    public boolean aimedBow;

    public ModelBiped() {
        this(0.0f);
    }

    public ModelBiped(float f2) {
        this(f2, 0.0f, 64, 32);
    }

    public ModelBiped(float f2, float f3, int n, int n2) {
        this.textureWidth = n;
        this.textureHeight = n2;
        this.bipedHead = new ModelRenderer(this, 0, 0);
        this.bipedHead.addBox(-4.0f, -8.0f, -4.0f, 8, 8, 8, f2);
        this.bipedHead.setRotationPoint(0.0f, 0.0f + f3, 0.0f);
        this.bipedHeadwear = new ModelRenderer(this, 32, 0);
        this.bipedHeadwear.addBox(-4.0f, -8.0f, -4.0f, 8, 8, 8, f2 + 0.5f);
        this.bipedHeadwear.setRotationPoint(0.0f, 0.0f + f3, 0.0f);
        this.bipedBody = new ModelRenderer(this, 16, 16);
        this.bipedBody.addBox(-4.0f, 0.0f, -2.0f, 8, 12, 4, f2);
        this.bipedBody.setRotationPoint(0.0f, 0.0f + f3, 0.0f);
        this.bipedRightArm = new ModelRenderer(this, 40, 16);
        this.bipedRightArm.addBox(-3.0f, -2.0f, -2.0f, 4, 12, 4, f2);
        this.bipedRightArm.setRotationPoint(-5.0f, 2.0f + f3, 0.0f);
        this.bipedLeftArm = new ModelRenderer(this, 40, 16);
        this.bipedLeftArm.mirror = true;
        this.bipedLeftArm.addBox(-1.0f, -2.0f, -2.0f, 4, 12, 4, f2);
        this.bipedLeftArm.setRotationPoint(5.0f, 2.0f + f3, 0.0f);
        this.bipedRightLeg = new ModelRenderer(this, 0, 16);
        this.bipedRightLeg.addBox(-2.0f, 0.0f, -2.0f, 4, 12, 4, f2);
        this.bipedRightLeg.setRotationPoint(-1.9f, 12.0f + f3, 0.0f);
        this.bipedLeftLeg = new ModelRenderer(this, 0, 16);
        this.bipedLeftLeg.mirror = true;
        this.bipedLeftLeg.addBox(-2.0f, 0.0f, -2.0f, 4, 12, 4, f2);
        this.bipedLeftLeg.setRotationPoint(1.9f, 12.0f + f3, 0.0f);
    }

    @Override
    public void render(Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.setRotationAngles(f2, f3, f4, f5, f6, f7, entity);
        GlStateManager.pushMatrix();
        if (this.isChild) {
            float f8 = 2.0f;
            GlStateManager.scale(1.5f / f8, 1.5f / f8, 1.5f / f8);
            GlStateManager.translate(0.0f, 16.0f * f7, 0.0f);
            this.bipedHead.render(f7);
            GlStateManager.popMatrix();
            GlStateManager.pushMatrix();
            GlStateManager.scale(1.0f / f8, 1.0f / f8, 1.0f / f8);
            GlStateManager.translate(0.0f, 24.0f * f7, 0.0f);
            this.bipedBody.render(f7);
            this.bipedRightArm.render(f7);
            this.bipedLeftArm.render(f7);
            this.bipedRightLeg.render(f7);
            this.bipedLeftLeg.render(f7);
            this.bipedHeadwear.render(f7);
        } else {
            if (entity.isSneaking()) {
                GlStateManager.translate(0.0f, 0.2f, 0.0f);
            }
            this.bipedHead.render(f7);
            this.bipedBody.render(f7);
            this.bipedRightArm.render(f7);
            this.bipedLeftArm.render(f7);
            this.bipedRightLeg.render(f7);
            this.bipedLeftLeg.render(f7);
            this.bipedHeadwear.render(f7);
        }
        GlStateManager.popMatrix();
    }

    @Override
    public void setRotationAngles(float f2, float f3, float f4, float f5, float f6, float f7, Entity entity) {
        float f8;
        this.bipedHead.rotateAngleY = f5 / 57.295776f;
        this.bipedHead.rotateAngleX = f6 / 57.295776f;
        this.bipedRightArm.rotateAngleX = MathHelper.cos(f2 * 0.6662f + (float)Math.PI) * 2.0f * f3 * 0.5f;
        this.bipedLeftArm.rotateAngleX = MathHelper.cos(f2 * 0.6662f) * 2.0f * f3 * 0.5f;
        this.bipedRightArm.rotateAngleZ = 0.0f;
        this.bipedLeftArm.rotateAngleZ = 0.0f;
        this.bipedRightLeg.rotateAngleX = MathHelper.cos(f2 * 0.6662f) * 1.4f * f3;
        this.bipedLeftLeg.rotateAngleX = MathHelper.cos(f2 * 0.6662f + (float)Math.PI) * 1.4f * f3;
        this.bipedRightLeg.rotateAngleY = 0.0f;
        this.bipedLeftLeg.rotateAngleY = 0.0f;
        if (this.isRiding) {
            this.bipedRightArm.rotateAngleX += -0.62831855f;
            this.bipedLeftArm.rotateAngleX += -0.62831855f;
            this.bipedRightLeg.rotateAngleX = -1.2566371f;
            this.bipedLeftLeg.rotateAngleX = -1.2566371f;
            this.bipedRightLeg.rotateAngleY = 0.31415927f;
            this.bipedLeftLeg.rotateAngleY = -0.31415927f;
        }
        if (this.heldItemLeft != 0) {
            this.bipedLeftArm.rotateAngleX = this.bipedLeftArm.rotateAngleX * 0.5f - 0.31415927f * (float)this.heldItemLeft;
        }
        this.bipedRightArm.rotateAngleY = 0.0f;
        this.bipedRightArm.rotateAngleZ = 0.0f;
        switch (this.heldItemRight) {
            default: {
                break;
            }
            case 1: {
                this.bipedRightArm.rotateAngleX = this.bipedRightArm.rotateAngleX * 0.5f - 0.31415927f * (float)this.heldItemRight;
                break;
            }
            case 3: {
                this.bipedRightArm.rotateAngleX = this.bipedRightArm.rotateAngleX * 0.5f - 0.31415927f * (float)this.heldItemRight;
                C06804_f c06804_f = Wrapper.getInstance().getActiveModProfile().getAnimations();
                if (c06804_f.isEnabled() && !c06804_f.bcH().isFalse()) break;
                this.bipedRightArm.rotateAngleY = -0.5235988f;
            }
        }
        this.bipedLeftArm.rotateAngleY = 0.0f;
        if (this.swingProgress > -9990.0f) {
            float f9 = this.swingProgress;
            this.bipedBody.rotateAngleY = MathHelper.sin(MathHelper.sqrt_float(f9) * (float)Math.PI * 2.0f) * 0.2f;
            this.bipedRightArm.rotationPointZ = MathHelper.sin(this.bipedBody.rotateAngleY) * 5.0f;
            this.bipedRightArm.rotationPointX = -MathHelper.cos(this.bipedBody.rotateAngleY) * 5.0f;
            this.bipedLeftArm.rotationPointZ = -MathHelper.sin(this.bipedBody.rotateAngleY) * 5.0f;
            this.bipedLeftArm.rotationPointX = MathHelper.cos(this.bipedBody.rotateAngleY) * 5.0f;
            this.bipedRightArm.rotateAngleY += this.bipedBody.rotateAngleY;
            this.bipedLeftArm.rotateAngleY += this.bipedBody.rotateAngleY;
            this.bipedLeftArm.rotateAngleX += this.bipedBody.rotateAngleY;
            f9 = 1.0f - this.swingProgress;
            f9 *= f9;
            f9 *= f9;
            f9 = 1.0f - f9;
            f8 = MathHelper.sin(f9 * (float)Math.PI);
            float f10 = MathHelper.sin(this.swingProgress * (float)Math.PI) * -(this.bipedHead.rotateAngleX - 0.7f) * 0.75f;
            this.bipedRightArm.rotateAngleX = (float)((double)this.bipedRightArm.rotateAngleX - ((double)f8 * 1.2 + (double)f10));
            this.bipedRightArm.rotateAngleY += this.bipedBody.rotateAngleY * 2.0f;
            this.bipedRightArm.rotateAngleZ += MathHelper.sin(this.swingProgress * (float)Math.PI) * -0.4f;
        }
        if (this.isSneak) {
            this.bipedBody.rotateAngleX = 0.5f;
            this.bipedRightArm.rotateAngleX += 0.4f;
            this.bipedLeftArm.rotateAngleX += 0.4f;
            this.bipedRightLeg.rotationPointZ = 4.0f;
            this.bipedLeftLeg.rotationPointZ = 4.0f;
            this.bipedRightLeg.rotationPointY = 9.0f;
            this.bipedLeftLeg.rotationPointY = 9.0f;
            this.bipedHead.rotationPointY = 1.0f;
        } else {
            this.bipedBody.rotateAngleX = 0.0f;
            this.bipedRightLeg.rotationPointZ = 0.1f;
            this.bipedLeftLeg.rotationPointZ = 0.1f;
            this.bipedRightLeg.rotationPointY = 12.0f;
            this.bipedLeftLeg.rotationPointY = 12.0f;
            this.bipedHead.rotationPointY = 0.0f;
        }
        this.bipedRightArm.rotateAngleZ += MathHelper.cos(f4 * 0.09f) * 0.05f + 0.05f;
        this.bipedLeftArm.rotateAngleZ -= MathHelper.cos(f4 * 0.09f) * 0.05f + 0.05f;
        this.bipedRightArm.rotateAngleX += MathHelper.sin(f4 * 0.067f) * 0.05f;
        this.bipedLeftArm.rotateAngleX -= MathHelper.sin(f4 * 0.067f) * 0.05f;
        if (this.aimedBow) {
            float f11 = 0.0f;
            f8 = 0.0f;
            this.bipedRightArm.rotateAngleZ = 0.0f;
            this.bipedLeftArm.rotateAngleZ = 0.0f;
            this.bipedRightArm.rotateAngleY = -(0.1f - f11 * 0.6f) + this.bipedHead.rotateAngleY;
            this.bipedLeftArm.rotateAngleY = 0.1f - f11 * 0.6f + this.bipedHead.rotateAngleY + 0.4f;
            this.bipedRightArm.rotateAngleX = -1.5707964f + this.bipedHead.rotateAngleX;
            this.bipedLeftArm.rotateAngleX = -1.5707964f + this.bipedHead.rotateAngleX;
            this.bipedRightArm.rotateAngleX -= f11 * 1.2f - f8 * 0.4f;
            this.bipedLeftArm.rotateAngleX -= f11 * 1.2f - f8 * 0.4f;
            this.bipedRightArm.rotateAngleZ += MathHelper.cos(f4 * 0.09f) * 0.05f + 0.05f;
            this.bipedLeftArm.rotateAngleZ -= MathHelper.cos(f4 * 0.09f) * 0.05f + 0.05f;
            this.bipedRightArm.rotateAngleX += MathHelper.sin(f4 * 0.067f) * 0.05f;
            this.bipedLeftArm.rotateAngleX -= MathHelper.sin(f4 * 0.067f) * 0.05f;
        }
        ModelBiped.copyModelAngles(this.bipedHead, this.bipedHeadwear);
    }

    @Override
    public void setModelAttributes(ModelBase modelBase) {
        super.setModelAttributes(modelBase);
        if (modelBase instanceof ModelBiped) {
            ModelBiped modelBiped = (ModelBiped)modelBase;
            this.heldItemLeft = modelBiped.heldItemLeft;
            this.heldItemRight = modelBiped.heldItemRight;
            this.isSneak = modelBiped.isSneak;
            this.aimedBow = modelBiped.aimedBow;
        }
    }

    public void setInvisible(boolean bl) {
        this.bipedHead.showModel = bl;
        this.bipedHeadwear.showModel = bl;
        this.bipedBody.showModel = bl;
        this.bipedRightArm.showModel = bl;
        this.bipedLeftArm.showModel = bl;
        this.bipedRightLeg.showModel = bl;
        this.bipedLeftLeg.showModel = bl;
    }

    public void postRenderArm(float f2) {
        this.bipedRightArm.postRender(f2);
    }
}

