/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.util.ResourceLocation;

public class RenderSquid
extends RenderLiving<EntitySquid> {
    private static final ResourceLocation squidTextures = new ResourceLocation("textures/entity/squid.png");

    public RenderSquid(RenderManager renderManager, ModelBase modelBase, float f2) {
        super(renderManager, modelBase, f2);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntitySquid entitySquid) {
        return squidTextures;
    }

    @Override
    protected void rotateCorpse(EntitySquid entitySquid, float f2, float f3, float f4) {
        \u2603 = entitySquid.prevSquidPitch + (entitySquid.squidPitch - entitySquid.prevSquidPitch) * f4;
        \u2603 = entitySquid.prevSquidYaw + (entitySquid.squidYaw - entitySquid.prevSquidYaw) * f4;
        GlStateManager.translate(0.0f, 0.5f, 0.0f);
        GlStateManager.rotate(180.0f - f3, 0.0f, 1.0f, 0.0f);
        GlStateManager.rotate(\u2603, 1.0f, 0.0f, 0.0f);
        GlStateManager.rotate(\u2603, 0.0f, 1.0f, 0.0f);
        GlStateManager.translate(0.0f, -1.2f, 0.0f);
    }

    @Override
    protected float handleRotationFloat(EntitySquid entitySquid, float f2) {
        return entitySquid.lastTentacleAngle + (entitySquid.tentacleAngle - entitySquid.lastTentacleAngle) * f2;
    }

    @Override
    protected /* synthetic */ float handleRotationFloat(EntityLivingBase entityLivingBase, float f2) {
        return this.handleRotationFloat((EntitySquid)entityLivingBase, f2);
    }
}

