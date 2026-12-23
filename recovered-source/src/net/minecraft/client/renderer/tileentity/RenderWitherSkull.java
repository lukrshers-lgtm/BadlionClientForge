/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.model.ModelSkeletonHead;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.util.ResourceLocation;

public class RenderWitherSkull
extends Render<EntityWitherSkull> {
    private static final ResourceLocation invulnerableWitherTextures = new ResourceLocation("textures/entity/wither/wither_invulnerable.png");
    private static final ResourceLocation witherTextures = new ResourceLocation("textures/entity/wither/wither.png");
    private final ModelSkeletonHead skeletonHeadModel = new ModelSkeletonHead();

    public RenderWitherSkull(RenderManager renderManager) {
        super(renderManager);
    }

    private float func_82400_a(float f2, float f3, float f4) {
        for (\u2603 = f3 - f2; \u2603 < -180.0f; \u2603 += 360.0f) {
        }
        while (\u2603 >= 180.0f) {
            \u2603 -= 360.0f;
        }
        return f2 + f4 * \u2603;
    }

    @Override
    public void doRender(EntityWitherSkull entityWitherSkull, double d2, double d3, double d4, float f2, float f3) {
        GlStateManager.pushMatrix();
        GlStateManager.disableCull();
        \u2603 = this.func_82400_a(entityWitherSkull.prevRotationYaw, entityWitherSkull.rotationYaw, f3);
        \u2603 = entityWitherSkull.prevRotationPitch + (entityWitherSkull.rotationPitch - entityWitherSkull.prevRotationPitch) * f3;
        GlStateManager.translate((float)d2, (float)d3, (float)d4);
        \u2603 = 0.0625f;
        GlStateManager.enableRescaleNormal();
        GlStateManager.scale(-1.0f, -1.0f, 1.0f);
        GlStateManager.enableAlpha();
        this.bindEntityTexture(entityWitherSkull);
        this.skeletonHeadModel.render(entityWitherSkull, 0.0f, 0.0f, 0.0f, \u2603, \u2603, \u2603);
        GlStateManager.popMatrix();
        super.doRender(entityWitherSkull, d2, d3, d4, f2, f3);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityWitherSkull entityWitherSkull) {
        return entityWitherSkull.isInvulnerable() ? invulnerableWitherTextures : witherTextures;
    }
}

