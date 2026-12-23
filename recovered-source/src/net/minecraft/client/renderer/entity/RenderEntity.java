/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class RenderEntity
extends Render<Entity> {
    public RenderEntity(RenderManager renderManager) {
        super(renderManager);
    }

    @Override
    public void doRender(Entity entity, double d2, double d3, double d4, float f2, float f3) {
        GlStateManager.pushMatrix();
        RenderEntity.renderOffsetAABB(entity.getEntityBoundingBox(), d2 - entity.lastTickPosX, d3 - entity.lastTickPosY, d4 - entity.lastTickPosZ);
        GlStateManager.popMatrix();
        super.doRender(entity, d2, d3, d4, f2, f3);
    }

    @Override
    protected ResourceLocation getEntityTexture(Entity entity) {
        return null;
    }
}

