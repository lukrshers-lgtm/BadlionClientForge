/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelSkeletonHead;
import net.minecraft.entity.Entity;

public class ModelHumanoidHead
extends ModelSkeletonHead {
    private final ModelRenderer head = new ModelRenderer(this, 32, 0);

    public ModelHumanoidHead() {
        super(0, 0, 64, 64);
        this.head.addBox(-4.0f, -8.0f, -4.0f, 8, 8, 8, 0.25f);
        this.head.setRotationPoint(0.0f, 0.0f, 0.0f);
    }

    @Override
    public void render(Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
        super.render(entity, f2, f3, f4, f5, f6, f7);
        this.head.render(f7);
    }

    @Override
    public void setRotationAngles(float f2, float f3, float f4, float f5, float f6, float f7, Entity entity) {
        super.setRotationAngles(f2, f3, f4, f5, f6, f7, entity);
        this.head.rotateAngleY = this.skeletonHead.rotateAngleY;
        this.head.rotateAngleX = this.skeletonHead.rotateAngleX;
    }
}

