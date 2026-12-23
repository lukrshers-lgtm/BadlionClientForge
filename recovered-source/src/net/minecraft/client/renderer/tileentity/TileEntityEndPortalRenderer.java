/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.tileentity;

import java.nio.FloatBuffer;
import java.util.Random;
import net.badlion.a.EntityVisibilityHooks;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.tileentity.TileEntityEndPortal;
import net.minecraft.util.ResourceLocation;

public class TileEntityEndPortalRenderer
extends TileEntitySpecialRenderer<TileEntityEndPortal> {
    private static final ResourceLocation END_SKY_TEXTURE = new ResourceLocation("textures/environment/end_sky.png");
    public static final ResourceLocation END_PORTAL_TEXTURE = new ResourceLocation("textures/entity/end_portal.png");
    private static final Random field_147527_e = new Random(31100L);
    FloatBuffer field_147528_b = GLAllocation.createDirectFloatBuffer(16);

    @Override
    public void renderTileEntityAt(TileEntityEndPortal tileEntityEndPortal, double d2, double d3, double d4, float f2, int n) {
        if (EntityVisibilityHooks.renderMinimalEndPortal(d2, d3, d4)) {
            return;
        }
        float f3 = (float)this.rendererDispatcher.entityX;
        float f4 = (float)this.rendererDispatcher.entityY;
        float f5 = (float)this.rendererDispatcher.entityZ;
        GlStateManager.disableLighting();
        field_147527_e.setSeed(31100L);
        float f6 = 0.75f;
        for (int i = 0; i < 16; ++i) {
            GlStateManager.pushMatrix();
            float f7 = 16 - i;
            float f8 = 0.0625f;
            float f9 = 1.0f / (f7 + 1.0f);
            if (i == 0) {
                this.bindTexture(END_SKY_TEXTURE);
                f9 = 0.1f;
                f7 = 65.0f;
                f8 = 0.125f;
                GlStateManager.enableBlend();
                GlStateManager.blendFunc(770, 771);
            }
            if (i >= 1) {
                this.bindTexture(END_PORTAL_TEXTURE);
            }
            if (i == 1) {
                GlStateManager.enableBlend();
                GlStateManager.blendFunc(1, 1);
                f8 = 0.5f;
            }
            float f10 = (float)(-(d3 + (double)f6));
            float f11 = f10 + (float)ActiveRenderInfo.getPosition().yCoord;
            float f12 = f10 + f7 + (float)ActiveRenderInfo.getPosition().yCoord;
            float f13 = f11 / f12;
            f13 = (float)(d3 + (double)f6) + f13;
            GlStateManager.translate(f3, f13, f5);
            GlStateManager.texGen(GlStateManager.TexGen.S, 9217);
            GlStateManager.texGen(GlStateManager.TexGen.T, 9217);
            GlStateManager.texGen(GlStateManager.TexGen.R, 9217);
            GlStateManager.texGen(GlStateManager.TexGen.Q, 9216);
            GlStateManager.texGen(GlStateManager.TexGen.S, 9473, this.func_147525_a(1.0f, 0.0f, 0.0f, 0.0f));
            GlStateManager.texGen(GlStateManager.TexGen.T, 9473, this.func_147525_a(0.0f, 0.0f, 1.0f, 0.0f));
            GlStateManager.texGen(GlStateManager.TexGen.R, 9473, this.func_147525_a(0.0f, 0.0f, 0.0f, 1.0f));
            GlStateManager.texGen(GlStateManager.TexGen.Q, 9474, this.func_147525_a(0.0f, 1.0f, 0.0f, 0.0f));
            GlStateManager.enableTexGenCoord(GlStateManager.TexGen.S);
            GlStateManager.enableTexGenCoord(GlStateManager.TexGen.T);
            GlStateManager.enableTexGenCoord(GlStateManager.TexGen.R);
            GlStateManager.enableTexGenCoord(GlStateManager.TexGen.Q);
            GlStateManager.popMatrix();
            GlStateManager.matrixMode(5890);
            GlStateManager.pushMatrix();
            GlStateManager.loadIdentity();
            GlStateManager.translate(0.0f, (float)(Minecraft.getSystemTime() % 700000L) / 700000.0f, 0.0f);
            GlStateManager.scale(f8, f8, f8);
            GlStateManager.translate(0.5f, 0.5f, 0.0f);
            GlStateManager.rotate((float)(i * i * 4321 + i * 9) * 2.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.translate(-0.5f, -0.5f, 0.0f);
            GlStateManager.translate(-f3, -f5, -f4);
            f11 = f10 + (float)ActiveRenderInfo.getPosition().yCoord;
            GlStateManager.translate((float)ActiveRenderInfo.getPosition().xCoord * f7 / f11, (float)ActiveRenderInfo.getPosition().zCoord * f7 / f11, -f4);
            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer worldRenderer = tessellator.getWorldRenderer();
            worldRenderer.begin(7, DefaultVertexFormats.POSITION_COLOR);
            float f14 = (field_147527_e.nextFloat() * 0.5f + 0.1f) * f9;
            float f15 = (field_147527_e.nextFloat() * 0.5f + 0.4f) * f9;
            float f16 = (field_147527_e.nextFloat() * 0.5f + 0.5f) * f9;
            if (i == 0) {
                f15 = f16 = 1.0f * f9;
                f14 = f16;
            }
            worldRenderer.pos(d2, d3 + (double)f6, d4).color(f14, f15, f16, 1.0f).endVertex();
            worldRenderer.pos(d2, d3 + (double)f6, d4 + 1.0).color(f14, f15, f16, 1.0f).endVertex();
            worldRenderer.pos(d2 + 1.0, d3 + (double)f6, d4 + 1.0).color(f14, f15, f16, 1.0f).endVertex();
            worldRenderer.pos(d2 + 1.0, d3 + (double)f6, d4).color(f14, f15, f16, 1.0f).endVertex();
            tessellator.draw();
            GlStateManager.popMatrix();
            GlStateManager.matrixMode(5888);
            this.bindTexture(END_SKY_TEXTURE);
        }
        GlStateManager.disableBlend();
        GlStateManager.disableTexGenCoord(GlStateManager.TexGen.S);
        GlStateManager.disableTexGenCoord(GlStateManager.TexGen.T);
        GlStateManager.disableTexGenCoord(GlStateManager.TexGen.R);
        GlStateManager.disableTexGenCoord(GlStateManager.TexGen.Q);
        GlStateManager.enableLighting();
    }

    private FloatBuffer func_147525_a(float f2, float f3, float f4, float f5) {
        this.field_147528_b.clear();
        this.field_147528_b.put(f2).put(f3).put(f4).put(f5);
        this.field_147528_b.flip();
        return this.field_147528_b;
    }
}

