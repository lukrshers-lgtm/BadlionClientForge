/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelLeashKnot;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLeashKnot;
import net.minecraft.util.ResourceLocation;

public class RenderLeashKnot
extends Render<EntityLeashKnot> {
    private static final ResourceLocation leashKnotTextures = new ResourceLocation("textures/entity/lead_knot.png");
    private ModelLeashKnot leashKnotModel = new ModelLeashKnot();

    public RenderLeashKnot(RenderManager renderManager) {
        super(renderManager);
    }

    @Override
    public void doRender(EntityLeashKnot entityLeashKnot, double d2, double d3, double d4, float f2, float f3) {
        GlStateManager.pushMatrix();
        GlStateManager.disableCull();
        GlStateManager.translate((float)d2, (float)d3, (float)d4);
        \u2603 = 0.0625f;
        GlStateManager.enableRescaleNormal();
        GlStateManager.scale(-1.0f, -1.0f, 1.0f);
        GlStateManager.enableAlpha();
        this.bindEntityTexture(entityLeashKnot);
        this.leashKnotModel.render(entityLeashKnot, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, \u2603);
        GlStateManager.popMatrix();
        super.doRender(entityLeashKnot, d2, d3, d4, f2, f3);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityLeashKnot entityLeashKnot) {
        return leashKnotTextures;
    }
}

