/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.util.MathHelper;

public class ModelWolf
extends ModelBase {
    public ModelRenderer wolfHeadMain;
    public ModelRenderer wolfBody;
    public ModelRenderer wolfLeg1;
    public ModelRenderer wolfLeg2;
    public ModelRenderer wolfLeg3;
    public ModelRenderer wolfLeg4;
    ModelRenderer wolfTail;
    ModelRenderer wolfMane;

    public ModelWolf() {
        float f2 = 0.0f;
        \u2603 = 13.5f;
        this.wolfHeadMain = new ModelRenderer(this, 0, 0);
        this.wolfHeadMain.addBox(-3.0f, -3.0f, -2.0f, 6, 6, 4, f2);
        this.wolfHeadMain.setRotationPoint(-1.0f, \u2603, -7.0f);
        this.wolfBody = new ModelRenderer(this, 18, 14);
        this.wolfBody.addBox(-4.0f, -2.0f, -3.0f, 6, 9, 6, f2);
        this.wolfBody.setRotationPoint(0.0f, 14.0f, 2.0f);
        this.wolfMane = new ModelRenderer(this, 21, 0);
        this.wolfMane.addBox(-4.0f, -3.0f, -3.0f, 8, 6, 7, f2);
        this.wolfMane.setRotationPoint(-1.0f, 14.0f, 2.0f);
        this.wolfLeg1 = new ModelRenderer(this, 0, 18);
        this.wolfLeg1.addBox(-1.0f, 0.0f, -1.0f, 2, 8, 2, f2);
        this.wolfLeg1.setRotationPoint(-2.5f, 16.0f, 7.0f);
        this.wolfLeg2 = new ModelRenderer(this, 0, 18);
        this.wolfLeg2.addBox(-1.0f, 0.0f, -1.0f, 2, 8, 2, f2);
        this.wolfLeg2.setRotationPoint(0.5f, 16.0f, 7.0f);
        this.wolfLeg3 = new ModelRenderer(this, 0, 18);
        this.wolfLeg3.addBox(-1.0f, 0.0f, -1.0f, 2, 8, 2, f2);
        this.wolfLeg3.setRotationPoint(-2.5f, 16.0f, -4.0f);
        this.wolfLeg4 = new ModelRenderer(this, 0, 18);
        this.wolfLeg4.addBox(-1.0f, 0.0f, -1.0f, 2, 8, 2, f2);
        this.wolfLeg4.setRotationPoint(0.5f, 16.0f, -4.0f);
        this.wolfTail = new ModelRenderer(this, 9, 18);
        this.wolfTail.addBox(-1.0f, 0.0f, -1.0f, 2, 8, 2, f2);
        this.wolfTail.setRotationPoint(-1.0f, 12.0f, 8.0f);
        this.wolfHeadMain.setTextureOffset(16, 14).addBox(-3.0f, -5.0f, 0.0f, 2, 2, 1, f2);
        this.wolfHeadMain.setTextureOffset(16, 14).addBox(1.0f, -5.0f, 0.0f, 2, 2, 1, f2);
        this.wolfHeadMain.setTextureOffset(0, 10).addBox(-1.5f, 0.0f, -5.0f, 3, 3, 4, f2);
    }

    @Override
    public void render(Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
        super.render(entity, f2, f3, f4, f5, f6, f7);
        this.setRotationAngles(f2, f3, f4, f5, f6, f7, entity);
        if (this.isChild) {
            \u2603 = 2.0f;
            GlStateManager.pushMatrix();
            GlStateManager.translate(0.0f, 5.0f * f7, 2.0f * f7);
            this.wolfHeadMain.renderWithRotation(f7);
            GlStateManager.popMatrix();
            GlStateManager.pushMatrix();
            GlStateManager.scale(1.0f / \u2603, 1.0f / \u2603, 1.0f / \u2603);
            GlStateManager.translate(0.0f, 24.0f * f7, 0.0f);
            this.wolfBody.render(f7);
            this.wolfLeg1.render(f7);
            this.wolfLeg2.render(f7);
            this.wolfLeg3.render(f7);
            this.wolfLeg4.render(f7);
            this.wolfTail.renderWithRotation(f7);
            this.wolfMane.render(f7);
            GlStateManager.popMatrix();
        } else {
            this.wolfHeadMain.renderWithRotation(f7);
            this.wolfBody.render(f7);
            this.wolfLeg1.render(f7);
            this.wolfLeg2.render(f7);
            this.wolfLeg3.render(f7);
            this.wolfLeg4.render(f7);
            this.wolfTail.renderWithRotation(f7);
            this.wolfMane.render(f7);
        }
    }

    @Override
    public void setLivingAnimations(EntityLivingBase entityLivingBase, float f2, float f3, float f4) {
        EntityWolf entityWolf = (EntityWolf)entityLivingBase;
        this.wolfTail.rotateAngleY = entityWolf.isAngry() ? 0.0f : MathHelper.cos(f2 * 0.6662f) * 1.4f * f3;
        if (entityWolf.isSitting()) {
            this.wolfMane.setRotationPoint(-1.0f, 16.0f, -3.0f);
            this.wolfMane.rotateAngleX = 1.2566371f;
            this.wolfMane.rotateAngleY = 0.0f;
            this.wolfBody.setRotationPoint(0.0f, 18.0f, 0.0f);
            this.wolfBody.rotateAngleX = 0.7853982f;
            this.wolfTail.setRotationPoint(-1.0f, 21.0f, 6.0f);
            this.wolfLeg1.setRotationPoint(-2.5f, 22.0f, 2.0f);
            this.wolfLeg1.rotateAngleX = 4.712389f;
            this.wolfLeg2.setRotationPoint(0.5f, 22.0f, 2.0f);
            this.wolfLeg2.rotateAngleX = 4.712389f;
            this.wolfLeg3.rotateAngleX = 5.811947f;
            this.wolfLeg3.setRotationPoint(-2.49f, 17.0f, -4.0f);
            this.wolfLeg4.rotateAngleX = 5.811947f;
            this.wolfLeg4.setRotationPoint(0.51f, 17.0f, -4.0f);
        } else {
            this.wolfBody.setRotationPoint(0.0f, 14.0f, 2.0f);
            this.wolfBody.rotateAngleX = 1.5707964f;
            this.wolfMane.setRotationPoint(-1.0f, 14.0f, -3.0f);
            this.wolfMane.rotateAngleX = this.wolfBody.rotateAngleX;
            this.wolfTail.setRotationPoint(-1.0f, 12.0f, 8.0f);
            this.wolfLeg1.setRotationPoint(-2.5f, 16.0f, 7.0f);
            this.wolfLeg2.setRotationPoint(0.5f, 16.0f, 7.0f);
            this.wolfLeg3.setRotationPoint(-2.5f, 16.0f, -4.0f);
            this.wolfLeg4.setRotationPoint(0.5f, 16.0f, -4.0f);
            this.wolfLeg1.rotateAngleX = MathHelper.cos(f2 * 0.6662f) * 1.4f * f3;
            this.wolfLeg2.rotateAngleX = MathHelper.cos(f2 * 0.6662f + (float)Math.PI) * 1.4f * f3;
            this.wolfLeg3.rotateAngleX = MathHelper.cos(f2 * 0.6662f + (float)Math.PI) * 1.4f * f3;
            this.wolfLeg4.rotateAngleX = MathHelper.cos(f2 * 0.6662f) * 1.4f * f3;
        }
        this.wolfHeadMain.rotateAngleZ = entityWolf.getInterestedAngle(f4) + entityWolf.getShakeAngle(f4, 0.0f);
        this.wolfMane.rotateAngleZ = entityWolf.getShakeAngle(f4, -0.08f);
        this.wolfBody.rotateAngleZ = entityWolf.getShakeAngle(f4, -0.16f);
        this.wolfTail.rotateAngleZ = entityWolf.getShakeAngle(f4, -0.2f);
    }

    @Override
    public void setRotationAngles(float f2, float f3, float f4, float f5, float f6, float f7, Entity entity) {
        super.setRotationAngles(f2, f3, f4, f5, f6, f7, entity);
        this.wolfHeadMain.rotateAngleX = f6 / 57.295776f;
        this.wolfHeadMain.rotateAngleY = f5 / 57.295776f;
        this.wolfTail.rotateAngleX = f4;
    }
}

