/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerSlimeGel;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.util.ResourceLocation;

public class RenderSlime
extends RenderLiving<EntitySlime> {
    private static final ResourceLocation slimeTextures = new ResourceLocation("textures/entity/slime/slime.png");

    public RenderSlime(RenderManager renderManager, ModelBase modelBase, float f2) {
        super(renderManager, modelBase, f2);
        this.addLayer(new LayerSlimeGel(this));
    }

    @Override
    public void doRender(EntitySlime entitySlime, double d2, double d3, double d4, float f2, float f3) {
        this.shadowSize = 0.25f * (float)entitySlime.getSlimeSize();
        super.doRender(entitySlime, d2, d3, d4, f2, f3);
    }

    @Override
    protected void preRenderCallback(EntitySlime entitySlime, float f2) {
        \u2603 = entitySlime.getSlimeSize();
        \u2603 = (entitySlime.prevSquishFactor + (entitySlime.squishFactor - entitySlime.prevSquishFactor) * f2) / (\u2603 * 0.5f + 1.0f);
        \u2603 = 1.0f / (\u2603 + 1.0f);
        GlStateManager.scale(\u2603 * \u2603, 1.0f / \u2603 * \u2603, \u2603 * \u2603);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntitySlime entitySlime) {
        return slimeTextures;
    }
}

