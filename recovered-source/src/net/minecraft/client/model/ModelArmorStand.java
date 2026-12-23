/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelArmorStandArmor;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityArmorStand;

public class ModelArmorStand
extends ModelArmorStandArmor {
    public ModelRenderer standRightSide;
    public ModelRenderer standLeftSide;
    public ModelRenderer standWaist;
    public ModelRenderer standBase;

    public ModelArmorStand() {
        this(0.0f);
    }

    public ModelArmorStand(float f2) {
        super(f2, 64, 64);
        this.bipedHead = new ModelRenderer(this, 0, 0);
        this.bipedHead.addBox(-1.0f, -7.0f, -1.0f, 2, 7, 2, f2);
        this.bipedHead.setRotationPoint(0.0f, 0.0f, 0.0f);
        this.bipedBody = new ModelRenderer(this, 0, 26);
        this.bipedBody.addBox(-6.0f, 0.0f, -1.5f, 12, 3, 3, f2);
        this.bipedBody.setRotationPoint(0.0f, 0.0f, 0.0f);
        this.bipedRightArm = new ModelRenderer(this, 24, 0);
        this.bipedRightArm.addBox(-2.0f, -2.0f, -1.0f, 2, 12, 2, f2);
        this.bipedRightArm.setRotationPoint(-5.0f, 2.0f, 0.0f);
        this.bipedLeftArm = new ModelRenderer(this, 32, 16);
        this.bipedLeftArm.mirror = true;
        this.bipedLeftArm.addBox(0.0f, -2.0f, -1.0f, 2, 12, 2, f2);
        this.bipedLeftArm.setRotationPoint(5.0f, 2.0f, 0.0f);
        this.bipedRightLeg = new ModelRenderer(this, 8, 0);
        this.bipedRightLeg.addBox(-1.0f, 0.0f, -1.0f, 2, 11, 2, f2);
        this.bipedRightLeg.setRotationPoint(-1.9f, 12.0f, 0.0f);
        this.bipedLeftLeg = new ModelRenderer(this, 40, 16);
        this.bipedLeftLeg.mirror = true;
        this.bipedLeftLeg.addBox(-1.0f, 0.0f, -1.0f, 2, 11, 2, f2);
        this.bipedLeftLeg.setRotationPoint(1.9f, 12.0f, 0.0f);
        this.standRightSide = new ModelRenderer(this, 16, 0);
        this.standRightSide.addBox(-3.0f, 3.0f, -1.0f, 2, 7, 2, f2);
        this.standRightSide.setRotationPoint(0.0f, 0.0f, 0.0f);
        this.standRightSide.showModel = true;
        this.standLeftSide = new ModelRenderer(this, 48, 16);
        this.standLeftSide.addBox(1.0f, 3.0f, -1.0f, 2, 7, 2, f2);
        this.standLeftSide.setRotationPoint(0.0f, 0.0f, 0.0f);
        this.standWaist = new ModelRenderer(this, 0, 48);
        this.standWaist.addBox(-4.0f, 10.0f, -1.0f, 8, 2, 2, f2);
        this.standWaist.setRotationPoint(0.0f, 0.0f, 0.0f);
        this.standBase = new ModelRenderer(this, 0, 32);
        this.standBase.addBox(-6.0f, 11.0f, -6.0f, 12, 1, 12, f2);
        this.standBase.setRotationPoint(0.0f, 12.0f, 0.0f);
    }

    @Override
    public void setRotationAngles(float f2, float f3, float f4, float f5, float f6, float f7, Entity entity) {
        super.setRotationAngles(f2, f3, f4, f5, f6, f7, entity);
        if (!(entity instanceof EntityArmorStand)) {
            return;
        }
        EntityArmorStand entityArmorStand = (EntityArmorStand)entity;
        this.bipedLeftArm.showModel = entityArmorStand.getShowArms();
        this.bipedRightArm.showModel = entityArmorStand.getShowArms();
        this.standBase.showModel = !entityArmorStand.hasNoBasePlate();
        this.bipedLeftLeg.setRotationPoint(1.9f, 12.0f, 0.0f);
        this.bipedRightLeg.setRotationPoint(-1.9f, 12.0f, 0.0f);
        this.standRightSide.rotateAngleX = (float)Math.PI / 180 * entityArmorStand.getBodyRotation().getX();
        this.standRightSide.rotateAngleY = (float)Math.PI / 180 * entityArmorStand.getBodyRotation().getY();
        this.standRightSide.rotateAngleZ = (float)Math.PI / 180 * entityArmorStand.getBodyRotation().getZ();
        this.standLeftSide.rotateAngleX = (float)Math.PI / 180 * entityArmorStand.getBodyRotation().getX();
        this.standLeftSide.rotateAngleY = (float)Math.PI / 180 * entityArmorStand.getBodyRotation().getY();
        this.standLeftSide.rotateAngleZ = (float)Math.PI / 180 * entityArmorStand.getBodyRotation().getZ();
        this.standWaist.rotateAngleX = (float)Math.PI / 180 * entityArmorStand.getBodyRotation().getX();
        this.standWaist.rotateAngleY = (float)Math.PI / 180 * entityArmorStand.getBodyRotation().getY();
        this.standWaist.rotateAngleZ = (float)Math.PI / 180 * entityArmorStand.getBodyRotation().getZ();
        float \u26032 = (entityArmorStand.getLeftLegRotation().getX() + entityArmorStand.getRightLegRotation().getX()) / 2.0f;
        float \u26033 = (entityArmorStand.getLeftLegRotation().getY() + entityArmorStand.getRightLegRotation().getY()) / 2.0f;
        float \u26034 = (entityArmorStand.getLeftLegRotation().getZ() + entityArmorStand.getRightLegRotation().getZ()) / 2.0f;
        this.standBase.rotateAngleX = 0.0f;
        this.standBase.rotateAngleY = (float)Math.PI / 180 * -entity.rotationYaw;
        this.standBase.rotateAngleZ = 0.0f;
    }

    @Override
    public void render(Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
        super.render(entity, f2, f3, f4, f5, f6, f7);
        GlStateManager.pushMatrix();
        if (this.isChild) {
            \u2603 = 2.0f;
            GlStateManager.scale(1.0f / \u2603, 1.0f / \u2603, 1.0f / \u2603);
            GlStateManager.translate(0.0f, 24.0f * f7, 0.0f);
            this.standRightSide.render(f7);
            this.standLeftSide.render(f7);
            this.standWaist.render(f7);
            this.standBase.render(f7);
        } else {
            if (entity.isSneaking()) {
                GlStateManager.translate(0.0f, 0.2f, 0.0f);
            }
            this.standRightSide.render(f7);
            this.standLeftSide.render(f7);
            this.standWaist.render(f7);
            this.standBase.render(f7);
        }
        GlStateManager.popMatrix();
    }

    @Override
    public void postRenderArm(float f2) {
        boolean bl = this.bipedRightArm.showModel;
        this.bipedRightArm.showModel = true;
        super.postRenderArm(f2);
        this.bipedRightArm.showModel = bl;
    }
}

