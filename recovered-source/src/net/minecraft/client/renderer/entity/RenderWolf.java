/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerWolfCollar;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.util.ResourceLocation;

public class RenderWolf
extends RenderLiving<EntityWolf> {
    private static final ResourceLocation wolfTextures = new ResourceLocation("textures/entity/wolf/wolf.png");
    private static final ResourceLocation tamedWolfTextures = new ResourceLocation("textures/entity/wolf/wolf_tame.png");
    private static final ResourceLocation anrgyWolfTextures = new ResourceLocation("textures/entity/wolf/wolf_angry.png");

    public RenderWolf(RenderManager renderManager, ModelBase modelBase, float f2) {
        super(renderManager, modelBase, f2);
        this.addLayer(new LayerWolfCollar(this));
    }

    @Override
    protected float handleRotationFloat(EntityWolf entityWolf, float f2) {
        return entityWolf.getTailRotation();
    }

    @Override
    public void doRender(EntityWolf entityWolf, double d2, double d3, double d4, float f2, float f3) {
        if (entityWolf.isWolfWet()) {
            \u2603 = entityWolf.getBrightness(f3) * entityWolf.getShadingWhileWet(f3);
            GlStateManager.color(\u2603, \u2603, \u2603);
        }
        super.doRender(entityWolf, d2, d3, d4, f2, f3);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityWolf entityWolf) {
        if (entityWolf.isTamed()) {
            return tamedWolfTextures;
        }
        if (entityWolf.isAngry()) {
            return anrgyWolfTextures;
        }
        return wolfTextures;
    }

    @Override
    protected /* synthetic */ float handleRotationFloat(EntityLivingBase entityLivingBase, float f2) {
        return this.handleRotationFloat((EntityWolf)entityLivingBase, f2);
    }
}

