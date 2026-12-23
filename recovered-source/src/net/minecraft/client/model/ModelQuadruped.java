/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelQuadruped
extends ModelBase {
    public ModelRenderer head = new ModelRenderer(this, 0, 0);
    public ModelRenderer body;
    public ModelRenderer leg1;
    public ModelRenderer leg2;
    public ModelRenderer leg3;
    public ModelRenderer leg4;
    protected float childYOffset = 8.0f;
    protected float childZOffset = 4.0f;

    public ModelQuadruped(int n, float f2) {
        this.head.addBox(-4.0f, -4.0f, -8.0f, 8, 8, 8, f2);
        this.head.setRotationPoint(0.0f, 18 - n, -6.0f);
        this.body = new ModelRenderer(this, 28, 8);
        this.body.addBox(-5.0f, -10.0f, -7.0f, 10, 16, 8, f2);
        this.body.setRotationPoint(0.0f, 17 - n, 2.0f);
        this.leg1 = new ModelRenderer(this, 0, 16);
        this.leg1.addBox(-2.0f, 0.0f, -2.0f, 4, n, 4, f2);
        this.leg1.setRotationPoint(-3.0f, 24 - n, 7.0f);
        this.leg2 = new ModelRenderer(this, 0, 16);
        this.leg2.addBox(-2.0f, 0.0f, -2.0f, 4, n, 4, f2);
        this.leg2.setRotationPoint(3.0f, 24 - n, 7.0f);
        this.leg3 = new ModelRenderer(this, 0, 16);
        this.leg3.addBox(-2.0f, 0.0f, -2.0f, 4, n, 4, f2);
        this.leg3.setRotationPoint(-3.0f, 24 - n, -5.0f);
        this.leg4 = new ModelRenderer(this, 0, 16);
        this.leg4.addBox(-2.0f, 0.0f, -2.0f, 4, n, 4, f2);
        this.leg4.setRotationPoint(3.0f, 24 - n, -5.0f);
    }

    @Override
    public void render(Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.setRotationAngles(f2, f3, f4, f5, f6, f7, entity);
        if (this.isChild) {
            \u2603 = 2.0f;
            GlStateManager.pushMatrix();
            GlStateManager.translate(0.0f, this.childYOffset * f7, this.childZOffset * f7);
            this.head.render(f7);
            GlStateManager.popMatrix();
            GlStateManager.pushMatrix();
            GlStateManager.scale(1.0f / \u2603, 1.0f / \u2603, 1.0f / \u2603);
            GlStateManager.translate(0.0f, 24.0f * f7, 0.0f);
            this.body.render(f7);
            this.leg1.render(f7);
            this.leg2.render(f7);
            this.leg3.render(f7);
            this.leg4.render(f7);
            GlStateManager.popMatrix();
        } else {
            this.head.render(f7);
            this.body.render(f7);
            this.leg1.render(f7);
            this.leg2.render(f7);
            this.leg3.render(f7);
            this.leg4.render(f7);
        }
    }

    @Override
    public void setRotationAngles(float f2, float f3, float f4, float f5, float f6, float f7, Entity entity) {
        float f8 = 57.295776f;
        this.head.rotateAngleX = f6 / 57.295776f;
        this.head.rotateAngleY = f5 / 57.295776f;
        this.body.rotateAngleX = 1.5707964f;
        this.leg1.rotateAngleX = MathHelper.cos(f2 * 0.6662f) * 1.4f * f3;
        this.leg2.rotateAngleX = MathHelper.cos(f2 * 0.6662f + (float)Math.PI) * 1.4f * f3;
        this.leg3.rotateAngleX = MathHelper.cos(f2 * 0.6662f + (float)Math.PI) * 1.4f * f3;
        this.leg4.rotateAngleX = MathHelper.cos(f2 * 0.6662f) * 1.4f * f3;
    }
}

