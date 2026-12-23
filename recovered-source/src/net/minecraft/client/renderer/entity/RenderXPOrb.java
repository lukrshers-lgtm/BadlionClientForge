/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.badlion.client.Wrapper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderXPOrb
extends Render<EntityXPOrb> {
    private static final ResourceLocation experienceOrbTextures = new ResourceLocation("textures/entity/experience_orb.png");

    public RenderXPOrb(RenderManager renderManager) {
        super(renderManager);
        this.shadowSize = 0.15f;
        this.shadowOpaque = 0.75f;
    }

    @Override
    public void doRender(EntityXPOrb entityXPOrb, double d2, double d3, double d4, float f2, float f3) {
        GlStateManager.pushMatrix();
        GlStateManager.translate((float)d2, (float)d3, (float)d4);
        this.bindEntityTexture(entityXPOrb);
        int n = entityXPOrb.getTextureByXP();
        float f4 = (float)(n % 4 * 16 + 0) / 64.0f;
        float f5 = (float)(n % 4 * 16 + 16) / 64.0f;
        float f6 = (float)(n / 4 * 16 + 0) / 64.0f;
        float f7 = (float)(n / 4 * 16 + 16) / 64.0f;
        float f8 = 1.0f;
        float f9 = 0.5f;
        float f10 = 0.25f;
        int n2 = entityXPOrb.getBrightnessForRender(f3);
        int n3 = n2 % 65536;
        int n4 = n2 / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, (float)n3 / 1.0f, (float)n4 / 1.0f);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        float f11 = 255.0f;
        float f12 = ((float)entityXPOrb.xpColor + f3) / 2.0f;
        n4 = (int)((MathHelper.sin(f12 + 0.0f) + 1.0f) * 0.5f * 255.0f);
        int n5 = 255;
        int n6 = (int)((MathHelper.sin(f12 + 4.1887903f) + 1.0f) * 0.1f * 255.0f);
        int n7 = 128;
        int n8 = n4;
        int n9 = 255;
        int n10 = n6;
        int n11 = Wrapper.getInstance().getActiveModProfile().getPackTweaks().eh(n7 << 24 | n8 << 16 | n9 << 8 | n10);
        n7 = n11 >> 24 & 0xFF;
        n8 = n11 >> 16 & 0xFF;
        n9 = n11 >> 8 & 0xFF;
        n10 = n11 & 0xFF;
        GlStateManager.rotate(180.0f - this.renderManager.playerViewY, 0.0f, 1.0f, 0.0f);
        GlStateManager.rotate(-this.renderManager.playerViewX, 1.0f, 0.0f, 0.0f);
        float f13 = 0.3f;
        GlStateManager.scale(0.3f, 0.3f, 0.3f);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        worldRenderer.pos(0.0f - f9, 0.0f - f10, 0.0).tex(f4, f7).color(n8, n9, n10, n7).normal(0.0f, 1.0f, 0.0f).endVertex();
        worldRenderer.pos(f8 - f9, 0.0f - f10, 0.0).tex(f5, f7).color(n8, n9, n10, n7).normal(0.0f, 1.0f, 0.0f).endVertex();
        worldRenderer.pos(f8 - f9, 1.0f - f10, 0.0).tex(f5, f6).color(n8, n9, n10, n7).normal(0.0f, 1.0f, 0.0f).endVertex();
        worldRenderer.pos(0.0f - f9, 1.0f - f10, 0.0).tex(f4, f6).color(n8, n9, n10, n7).normal(0.0f, 1.0f, 0.0f).endVertex();
        tessellator.draw();
        GlStateManager.disableBlend();
        GlStateManager.disableRescaleNormal();
        GlStateManager.popMatrix();
        super.doRender(entityXPOrb, d2, d3, d4, f2, f3);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityXPOrb entityXPOrb) {
        return experienceOrbTextures;
    }
}

