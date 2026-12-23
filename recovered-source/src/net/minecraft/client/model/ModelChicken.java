/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelChicken
extends ModelBase {
    public ModelRenderer head;
    public ModelRenderer body;
    public ModelRenderer rightLeg;
    public ModelRenderer leftLeg;
    public ModelRenderer rightWing;
    public ModelRenderer leftWing;
    public ModelRenderer bill;
    public ModelRenderer chin;

    public ModelChicken() {
        int n = 16;
        this.head = new ModelRenderer(this, 0, 0);
        this.head.addBox(-2.0f, -6.0f, -2.0f, 4, 6, 3, 0.0f);
        this.head.setRotationPoint(0.0f, -1 + n, -4.0f);
        this.bill = new ModelRenderer(this, 14, 0);
        this.bill.addBox(-2.0f, -4.0f, -4.0f, 4, 2, 2, 0.0f);
        this.bill.setRotationPoint(0.0f, -1 + n, -4.0f);
        this.chin = new ModelRenderer(this, 14, 4);
        this.chin.addBox(-1.0f, -2.0f, -3.0f, 2, 2, 2, 0.0f);
        this.chin.setRotationPoint(0.0f, -1 + n, -4.0f);
        this.body = new ModelRenderer(this, 0, 9);
        this.body.addBox(-3.0f, -4.0f, -3.0f, 6, 8, 6, 0.0f);
        this.body.setRotationPoint(0.0f, n, 0.0f);
        this.rightLeg = new ModelRenderer(this, 26, 0);
        this.rightLeg.addBox(-1.0f, 0.0f, -3.0f, 3, 5, 3);
        this.rightLeg.setRotationPoint(-2.0f, 3 + n, 1.0f);
        this.leftLeg = new ModelRenderer(this, 26, 0);
        this.leftLeg.addBox(-1.0f, 0.0f, -3.0f, 3, 5, 3);
        this.leftLeg.setRotationPoint(1.0f, 3 + n, 1.0f);
        this.rightWing = new ModelRenderer(this, 24, 13);
        this.rightWing.addBox(0.0f, 0.0f, -3.0f, 1, 4, 6);
        this.rightWing.setRotationPoint(-4.0f, -3 + n, 0.0f);
        this.leftWing = new ModelRenderer(this, 24, 13);
        this.leftWing.addBox(-1.0f, 0.0f, -3.0f, 1, 4, 6);
        this.leftWing.setRotationPoint(4.0f, -3 + n, 0.0f);
    }

    @Override
    public void render(Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.setRotationAngles(f2, f3, f4, f5, f6, f7, entity);
        if (this.isChild) {
            \u2603 = 2.0f;
            GlStateManager.pushMatrix();
            GlStateManager.translate(0.0f, 5.0f * f7, 2.0f * f7);
            this.head.render(f7);
            this.bill.render(f7);
            this.chin.render(f7);
            GlStateManager.popMatrix();
            GlStateManager.pushMatrix();
            GlStateManager.scale(1.0f / \u2603, 1.0f / \u2603, 1.0f / \u2603);
            GlStateManager.translate(0.0f, 24.0f * f7, 0.0f);
            this.body.render(f7);
            this.rightLeg.render(f7);
            this.leftLeg.render(f7);
            this.rightWing.render(f7);
            this.leftWing.render(f7);
            GlStateManager.popMatrix();
        } else {
            this.head.render(f7);
            this.bill.render(f7);
            this.chin.render(f7);
            this.body.render(f7);
            this.rightLeg.render(f7);
            this.leftLeg.render(f7);
            this.rightWing.render(f7);
            this.leftWing.render(f7);
        }
    }

    @Override
    public void setRotationAngles(float f2, float f3, float f4, float f5, float f6, float f7, Entity entity) {
        this.head.rotateAngleX = f6 / 57.295776f;
        this.head.rotateAngleY = f5 / 57.295776f;
        this.bill.rotateAngleX = this.head.rotateAngleX;
        this.bill.rotateAngleY = this.head.rotateAngleY;
        this.chin.rotateAngleX = this.head.rotateAngleX;
        this.chin.rotateAngleY = this.head.rotateAngleY;
        this.body.rotateAngleX = 1.5707964f;
        this.rightLeg.rotateAngleX = MathHelper.cos(f2 * 0.6662f) * 1.4f * f3;
        this.leftLeg.rotateAngleX = MathHelper.cos(f2 * 0.6662f + (float)Math.PI) * 1.4f * f3;
        this.rightWing.rotateAngleZ = f4;
        this.leftWing.rotateAngleZ = -f4;
    }
}

