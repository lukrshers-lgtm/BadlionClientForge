/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.badlion.a.C02797_aCO;
import net.badlion.clientcommon.util.C06910_W;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;

public class Gui {
    public static final ResourceLocation optionsBackground = new ResourceLocation("textures/gui/options_background.png");
    public static final ResourceLocation statIcons = new ResourceLocation("textures/gui/container/stats_icons.png");
    public static final ResourceLocation icons = new ResourceLocation("textures/gui/icons.png");
    protected float zLevel;

    public boolean isButtonOccludedByOtherGui(int n, int n2) {
        return false;
    }

    protected void drawHorizontalLine(int n, int n2, int n3, int n4) {
        if (n2 < n) {
            int n5 = n;
            n = n2;
            n2 = n5;
        }
        Gui.drawRect(n, n3, n2 + 1, n3 + 1, n4);
    }

    protected void drawVerticalLine(int n, int n2, int n3, int n4) {
        if (n3 < n2) {
            int n5 = n2;
            n2 = n3;
            n3 = n5;
        }
        Gui.drawRect(n, n2 + 1, n + 1, n3, n4);
    }

    public static void drawRect(int n, int n2, int n3, int n4, int n5) {
        int n6;
        if (n < n3) {
            n6 = n;
            n = n3;
            n3 = n6;
        }
        if (n2 < n4) {
            n6 = n2;
            n2 = n4;
            n4 = n6;
        }
        float f2 = (float)(n5 >> 24 & 0xFF) / 255.0f;
        float f3 = (float)(n5 >> 16 & 0xFF) / 255.0f;
        float f4 = (float)(n5 >> 8 & 0xFF) / 255.0f;
        float f5 = (float)(n5 & 0xFF) / 255.0f;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        GlStateManager.enableBlend();
        GlStateManager.disableTexture2D();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(f3, f4, f5, f2);
        worldRenderer.begin(7, DefaultVertexFormats.POSITION);
        worldRenderer.pos(n, n4, 0.0).endVertex();
        worldRenderer.pos(n3, n4, 0.0).endVertex();
        worldRenderer.pos(n3, n2, 0.0).endVertex();
        worldRenderer.pos(n, n2, 0.0).endVertex();
        tessellator.draw();
        GlStateManager.enableTexture2D();
        GlStateManager.disableBlend();
    }

    public static void drawChromaRect(float f2, float f3, float f4, float f5, C02797_aCO c02797_aCO) {
        int n;
        int n2;
        int n3;
        int n4;
        if (c02797_aCO.bqV() == C02797_aCO.N03726_a.GRADIENT) {
            n4 = c02797_aCO.a(C02797_aCO.N03727_b.TOP_LEFT, f2, f3, f4 - f2, f5 - f3);
            n3 = c02797_aCO.a(C02797_aCO.N03727_b.TOP_RIGHT, f2, f3, f4 - f2, f5 - f3);
            n2 = c02797_aCO.a(C02797_aCO.N03727_b.BOTTOM_RIGHT, f2, f3, f4 - f2, f5 - f3);
            n = c02797_aCO.a(C02797_aCO.N03727_b.BOTTOM_LEFT, f2, f3, f4 - f2, f5 - f3);
        } else {
            n4 = C06910_W.a(c02797_aCO.bre(), (double)f2, (double)f3);
            n3 = C06910_W.a(c02797_aCO.bre(), (double)f4, (double)f3);
            n2 = C06910_W.a(c02797_aCO.bre(), (double)f4, (double)f5);
            n = C06910_W.a(c02797_aCO.bre(), (double)f2, (double)f5);
        }
        float f6 = (float)(n4 >> 24 & 0xFF) / 255.0f * c02797_aCO.getAlpha();
        float f7 = (float)(n4 >> 16 & 0xFF) / 255.0f;
        float f8 = (float)(n4 >> 8 & 0xFF) / 255.0f;
        float f9 = (float)(n4 & 0xFF) / 255.0f;
        float f10 = (float)(n3 >> 24 & 0xFF) / 255.0f * c02797_aCO.getAlpha();
        float f11 = (float)(n3 >> 16 & 0xFF) / 255.0f;
        float f12 = (float)(n3 >> 8 & 0xFF) / 255.0f;
        float f13 = (float)(n3 & 0xFF) / 255.0f;
        float f14 = (float)(n2 >> 24 & 0xFF) / 255.0f * c02797_aCO.getAlpha();
        float f15 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        float f16 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        float f17 = (float)(n2 & 0xFF) / 255.0f;
        float f18 = (float)(n >> 24 & 0xFF) / 255.0f * c02797_aCO.getAlpha();
        float f19 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f20 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f21 = (float)(n & 0xFF) / 255.0f;
        GlStateManager.disableTexture2D();
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.shadeModel(7425);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_COLOR);
        worldRenderer.pos(f4, f3, 0.0).color(f11, f12, f13, f10).endVertex();
        worldRenderer.pos(f2, f3, 0.0).color(f7, f8, f9, f6).endVertex();
        worldRenderer.pos(f2, f5, 0.0).color(f19, f20, f21, f18).endVertex();
        worldRenderer.pos(f4, f5, 0.0).color(f15, f16, f17, f14).endVertex();
        tessellator.draw();
        GlStateManager.shadeModel(7424);
        GlStateManager.disableBlend();
        GlStateManager.enableTexture2D();
    }

    protected void drawGradientRect(int n, int n2, int n3, int n4, int n5, int n6) {
        float f2 = (float)(n5 >> 24 & 0xFF) / 255.0f;
        float f3 = (float)(n5 >> 16 & 0xFF) / 255.0f;
        float f4 = (float)(n5 >> 8 & 0xFF) / 255.0f;
        float f5 = (float)(n5 & 0xFF) / 255.0f;
        float f6 = (float)(n6 >> 24 & 0xFF) / 255.0f;
        float f7 = (float)(n6 >> 16 & 0xFF) / 255.0f;
        float f8 = (float)(n6 >> 8 & 0xFF) / 255.0f;
        float f9 = (float)(n6 & 0xFF) / 255.0f;
        GlStateManager.disableTexture2D();
        GlStateManager.enableBlend();
        GlStateManager.disableAlpha();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.shadeModel(7425);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_COLOR);
        worldRenderer.pos(n3, n2, this.zLevel).color(f3, f4, f5, f2).endVertex();
        worldRenderer.pos(n, n2, this.zLevel).color(f3, f4, f5, f2).endVertex();
        worldRenderer.pos(n, n4, this.zLevel).color(f7, f8, f9, f6).endVertex();
        worldRenderer.pos(n3, n4, this.zLevel).color(f7, f8, f9, f6).endVertex();
        tessellator.draw();
        GlStateManager.shadeModel(7424);
        GlStateManager.disableBlend();
        GlStateManager.enableAlpha();
        GlStateManager.enableTexture2D();
    }

    public void drawCenteredString(FontRenderer fontRenderer, String string, int n, int n2, int n3) {
        fontRenderer.drawStringWithShadow(string, n - fontRenderer.getStringWidth(string) / 2, n2, n3);
    }

    public void drawString(FontRenderer fontRenderer, String string, int n, int n2, int n3) {
        fontRenderer.drawStringWithShadow(string, n, n2, n3);
    }

    public void drawTexturedModalRect(int n, int n2, int n3, int n4, int n5, int n6) {
        float f2 = 0.00390625f;
        float f3 = 0.00390625f;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer.pos(n + 0, n2 + n6, this.zLevel).tex((float)(n3 + 0) * f2, (float)(n4 + n6) * f3).endVertex();
        worldRenderer.pos(n + n5, n2 + n6, this.zLevel).tex((float)(n3 + n5) * f2, (float)(n4 + n6) * f3).endVertex();
        worldRenderer.pos(n + n5, n2 + 0, this.zLevel).tex((float)(n3 + n5) * f2, (float)(n4 + 0) * f3).endVertex();
        worldRenderer.pos(n + 0, n2 + 0, this.zLevel).tex((float)(n3 + 0) * f2, (float)(n4 + 0) * f3).endVertex();
        tessellator.draw();
    }

    public void drawTexturedModalRect(float f2, float f3, int n, int n2, int n3, int n4) {
        float f4 = 0.00390625f;
        float f5 = 0.00390625f;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer.pos(f2 + 0.0f, f3 + (float)n4, this.zLevel).tex((float)(n + 0) * f4, (float)(n2 + n4) * f5).endVertex();
        worldRenderer.pos(f2 + (float)n3, f3 + (float)n4, this.zLevel).tex((float)(n + n3) * f4, (float)(n2 + n4) * f5).endVertex();
        worldRenderer.pos(f2 + (float)n3, f3 + 0.0f, this.zLevel).tex((float)(n + n3) * f4, (float)(n2 + 0) * f5).endVertex();
        worldRenderer.pos(f2 + 0.0f, f3 + 0.0f, this.zLevel).tex((float)(n + 0) * f4, (float)(n2 + 0) * f5).endVertex();
        tessellator.draw();
    }

    public void drawTexturedModalRect(int n, int n2, TextureAtlasSprite textureAtlasSprite, int n3, int n4) {
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer.pos(n + 0, n2 + n4, this.zLevel).tex(textureAtlasSprite.getMinU(), textureAtlasSprite.getMaxV()).endVertex();
        worldRenderer.pos(n + n3, n2 + n4, this.zLevel).tex(textureAtlasSprite.getMaxU(), textureAtlasSprite.getMaxV()).endVertex();
        worldRenderer.pos(n + n3, n2 + 0, this.zLevel).tex(textureAtlasSprite.getMaxU(), textureAtlasSprite.getMinV()).endVertex();
        worldRenderer.pos(n + 0, n2 + 0, this.zLevel).tex(textureAtlasSprite.getMinU(), textureAtlasSprite.getMinV()).endVertex();
        tessellator.draw();
    }

    public static void drawModalRectWithCustomSizedTexture(int n, int n2, float f2, float f3, int n3, int n4, float f4, float f5) {
        float f6 = 1.0f / f4;
        float f7 = 1.0f / f5;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer.pos(n, n2 + n4, 0.0).tex(f2 * f6, (f3 + (float)n4) * f7).endVertex();
        worldRenderer.pos(n + n3, n2 + n4, 0.0).tex((f2 + (float)n3) * f6, (f3 + (float)n4) * f7).endVertex();
        worldRenderer.pos(n + n3, n2, 0.0).tex((f2 + (float)n3) * f6, f3 * f7).endVertex();
        worldRenderer.pos(n, n2, 0.0).tex(f2 * f6, f3 * f7).endVertex();
        tessellator.draw();
    }

    public static void drawScaledCustomSizeModalRect(int n, int n2, float f2, float f3, int n3, int n4, int n5, int n6, float f4, float f5) {
        Gui.drawScaledCustomSizeModalRect((double)n, (double)n2, f2, f3, (double)n3, (double)n4, (double)n5, (double)n6, f4, f5);
    }

    public static void drawScaledCustomSizeModalRect(double d2, double d3, float f2, float f3, double d4, double d5, double d6, double d7, float f4, float f5) {
        float f6 = 1.0f / f4;
        float f7 = 1.0f / f5;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer.pos(d2, d3 + d7, 0.0).tex(f2 * f6, (f3 + (float)d5) * f7).endVertex();
        worldRenderer.pos(d2 + d6, d3 + d7, 0.0).tex((f2 + (float)d4) * f6, (f3 + (float)d5) * f7).endVertex();
        worldRenderer.pos(d2 + d6, d3, 0.0).tex((f2 + (float)d4) * f6, f3 * f7).endVertex();
        worldRenderer.pos(d2, d3, 0.0).tex(f2 * f6, f3 * f7).endVertex();
        tessellator.draw();
    }
}

