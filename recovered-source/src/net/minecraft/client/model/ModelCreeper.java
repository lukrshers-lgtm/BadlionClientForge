/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelCreeper
extends ModelBase {
    public ModelRenderer head;
    public ModelRenderer creeperArmor;
    public ModelRenderer body;
    public ModelRenderer leg1;
    public ModelRenderer leg2;
    public ModelRenderer leg3;
    public ModelRenderer leg4;

    public ModelCreeper() {
        this(0.0f);
    }

    public ModelCreeper(float f2) {
        int n = 6;
        this.head = new ModelRenderer(this, 0, 0);
        this.head.addBox(-4.0f, -8.0f, -4.0f, 8, 8, 8, f2);
        this.head.setRotationPoint(0.0f, n, 0.0f);
        this.creeperArmor = new ModelRenderer(this, 32, 0);
        this.creeperArmor.addBox(-4.0f, -8.0f, -4.0f, 8, 8, 8, f2 + 0.5f);
        this.creeperArmor.setRotationPoint(0.0f, n, 0.0f);
        this.body = new ModelRenderer(this, 16, 16);
        this.body.addBox(-4.0f, 0.0f, -2.0f, 8, 12, 4, f2);
        this.body.setRotationPoint(0.0f, n, 0.0f);
        this.leg1 = new ModelRenderer(this, 0, 16);
        this.leg1.addBox(-2.0f, 0.0f, -2.0f, 4, 6, 4, f2);
        this.leg1.setRotationPoint(-2.0f, 12 + n, 4.0f);
        this.leg2 = new ModelRenderer(this, 0, 16);
        this.leg2.addBox(-2.0f, 0.0f, -2.0f, 4, 6, 4, f2);
        this.leg2.setRotationPoint(2.0f, 12 + n, 4.0f);
        this.leg3 = new ModelRenderer(this, 0, 16);
        this.leg3.addBox(-2.0f, 0.0f, -2.0f, 4, 6, 4, f2);
        this.leg3.setRotationPoint(-2.0f, 12 + n, -4.0f);
        this.leg4 = new ModelRenderer(this, 0, 16);
        this.leg4.addBox(-2.0f, 0.0f, -2.0f, 4, 6, 4, f2);
        this.leg4.setRotationPoint(2.0f, 12 + n, -4.0f);
    }

    @Override
    public void render(Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.setRotationAngles(f2, f3, f4, f5, f6, f7, entity);
        this.head.render(f7);
        this.body.render(f7);
        this.leg1.render(f7);
        this.leg2.render(f7);
        this.leg3.render(f7);
        this.leg4.render(f7);
    }

    @Override
    public void setRotationAngles(float f2, float f3, float f4, float f5, float f6, float f7, Entity entity) {
        this.head.rotateAngleY = f5 / 57.295776f;
        this.head.rotateAngleX = f6 / 57.295776f;
        this.leg1.rotateAngleX = MathHelper.cos(f2 * 0.6662f) * 1.4f * f3;
        this.leg2.rotateAngleX = MathHelper.cos(f2 * 0.6662f + (float)Math.PI) * 1.4f * f3;
        this.leg3.rotateAngleX = MathHelper.cos(f2 * 0.6662f + (float)Math.PI) * 1.4f * f3;
        this.leg4.rotateAngleX = MathHelper.cos(f2 * 0.6662f) * 1.4f * f3;
    }
}

