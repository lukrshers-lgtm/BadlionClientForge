/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelBook
extends ModelBase {
    public ModelRenderer coverRight = new ModelRenderer(this).setTextureOffset(0, 0).addBox(-6.0f, -5.0f, 0.0f, 6, 10, 0);
    public ModelRenderer coverLeft = new ModelRenderer(this).setTextureOffset(16, 0).addBox(0.0f, -5.0f, 0.0f, 6, 10, 0);
    public ModelRenderer pagesRight;
    public ModelRenderer pagesLeft;
    public ModelRenderer flippingPageRight;
    public ModelRenderer flippingPageLeft;
    public ModelRenderer bookSpine = new ModelRenderer(this).setTextureOffset(12, 0).addBox(-1.0f, -5.0f, 0.0f, 2, 10, 0);

    public ModelBook() {
        this.pagesRight = new ModelRenderer(this).setTextureOffset(0, 10).addBox(0.0f, -4.0f, -0.99f, 5, 8, 1);
        this.pagesLeft = new ModelRenderer(this).setTextureOffset(12, 10).addBox(0.0f, -4.0f, -0.01f, 5, 8, 1);
        this.flippingPageRight = new ModelRenderer(this).setTextureOffset(24, 10).addBox(0.0f, -4.0f, 0.0f, 5, 8, 0);
        this.flippingPageLeft = new ModelRenderer(this).setTextureOffset(24, 10).addBox(0.0f, -4.0f, 0.0f, 5, 8, 0);
        this.coverRight.setRotationPoint(0.0f, 0.0f, -1.0f);
        this.coverLeft.setRotationPoint(0.0f, 0.0f, 1.0f);
        this.bookSpine.rotateAngleY = 1.5707964f;
    }

    @Override
    public void render(Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.setRotationAngles(f2, f3, f4, f5, f6, f7, entity);
        this.coverRight.render(f7);
        this.coverLeft.render(f7);
        this.bookSpine.render(f7);
        this.pagesRight.render(f7);
        this.pagesLeft.render(f7);
        this.flippingPageRight.render(f7);
        this.flippingPageLeft.render(f7);
    }

    @Override
    public void setRotationAngles(float f2, float f3, float f4, float f5, float f6, float f7, Entity entity) {
        float f8 = (MathHelper.sin(f2 * 0.02f) * 0.1f + 1.25f) * f5;
        this.coverRight.rotateAngleY = (float)Math.PI + f8;
        this.coverLeft.rotateAngleY = -f8;
        this.pagesRight.rotateAngleY = f8;
        this.pagesLeft.rotateAngleY = -f8;
        this.flippingPageRight.rotateAngleY = f8 - f8 * 2.0f * f3;
        this.flippingPageLeft.rotateAngleY = f8 - f8 * 2.0f * f4;
        this.pagesRight.rotationPointX = MathHelper.sin(f8);
        this.pagesLeft.rotationPointX = MathHelper.sin(f8);
        this.flippingPageRight.rotationPointX = MathHelper.sin(f8);
        this.flippingPageLeft.rotationPointX = MathHelper.sin(f8);
    }
}

