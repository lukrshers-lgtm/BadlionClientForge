/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.init.Blocks;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderTNTPrimed
extends Render<EntityTNTPrimed> {
    public RenderTNTPrimed(RenderManager renderManager) {
        super(renderManager);
        this.shadowSize = 0.5f;
    }

    @Override
    public void doRender(EntityTNTPrimed entityTNTPrimed2, double d2, double d3, double d4, float f2, float f3) {
        EntityTNTPrimed entityTNTPrimed2;
        float \u26032;
        BlockRendererDispatcher blockRendererDispatcher = Minecraft.getMinecraft().getBlockRendererDispatcher();
        GlStateManager.pushMatrix();
        GlStateManager.translate((float)d2, (float)d3 + 0.5f, (float)d4);
        if ((float)entityTNTPrimed2.fuse - f3 + 1.0f < 10.0f) {
            \u26032 = 1.0f - ((float)entityTNTPrimed2.fuse - f3 + 1.0f) / 10.0f;
            \u26032 = MathHelper.clamp_float(\u26032, 0.0f, 1.0f);
            \u26032 *= \u26032;
            \u26032 *= \u26032;
            \u2603 = 1.0f + \u26032 * 0.3f;
            GlStateManager.scale(\u2603, \u2603, \u2603);
        }
        \u26032 = (1.0f - ((float)entityTNTPrimed2.fuse - f3 + 1.0f) / 100.0f) * 0.8f;
        this.bindEntityTexture(entityTNTPrimed2);
        GlStateManager.translate(-0.5f, -0.5f, 0.5f);
        blockRendererDispatcher.renderBlockBrightness(Blocks.tnt.getDefaultState(), entityTNTPrimed2.getBrightness(f3));
        GlStateManager.translate(0.0f, 0.0f, 1.0f);
        if (entityTNTPrimed2.fuse / 5 % 2 == 0) {
            GlStateManager.disableTexture2D();
            GlStateManager.disableLighting();
            GlStateManager.enableBlend();
            GlStateManager.blendFunc(770, 772);
            GlStateManager.color(1.0f, 1.0f, 1.0f, \u26032);
            GlStateManager.doPolygonOffset(-3.0f, -3.0f);
            GlStateManager.enablePolygonOffset();
            blockRendererDispatcher.renderBlockBrightness(Blocks.tnt.getDefaultState(), 1.0f);
            GlStateManager.doPolygonOffset(0.0f, 0.0f);
            GlStateManager.disablePolygonOffset();
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.disableBlend();
            GlStateManager.enableLighting();
            GlStateManager.enableTexture2D();
        }
        GlStateManager.popMatrix();
        super.doRender(entityTNTPrimed2, d2, d3, d4, f2, f3);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityTNTPrimed entityTNTPrimed) {
        return TextureMap.locationBlocksTexture;
    }
}

