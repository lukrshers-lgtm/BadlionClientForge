/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer.entity;

import net.badlion.a.C02797_aCO;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.C06404_l;
import net.badlion.clientcommon.mods.render.C06804_f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public class RenderFish
extends Render<EntityFishHook> {
    private static final ResourceLocation FISH_PARTICLES = new ResourceLocation("textures/particle/particles.png");

    public RenderFish(RenderManager renderManager) {
        super(renderManager);
    }

    @Override
    public void doRender(EntityFishHook entityFishHook, double d2, double d3, double d4, float f2, float f3) {
        boolean bl = Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled() && Wrapper.getInstance().getActiveModProfile().getAnimations().bda().isTrue();
        int n = bl ? -1 : 1;
        GlStateManager.pushMatrix();
        GlStateManager.translate((float)d2, (float)d3, (float)d4);
        GlStateManager.enableRescaleNormal();
        GlStateManager.scale(0.5f, 0.5f, 0.5f);
        this.bindEntityTexture(entityFishHook);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        boolean bl2 = true;
        int n2 = 2;
        float f4 = 0.0625f;
        float f5 = 0.125f;
        float f6 = 0.125f;
        float f7 = 0.1875f;
        float f8 = 1.0f;
        float f9 = 0.5f;
        float f10 = 0.5f;
        GlStateManager.rotate(180.0f - this.renderManager.playerViewY, 0.0f, 1.0f, 0.0f);
        GlStateManager.rotate(-this.renderManager.playerViewX, 1.0f, 0.0f, 0.0f);
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_NORMAL);
        worldRenderer.pos(-0.5, -0.5, 0.0).tex(0.0625, 0.1875).normal(0.0f, 1.0f, 0.0f).endVertex();
        worldRenderer.pos(0.5, -0.5, 0.0).tex(0.125, 0.1875).normal(0.0f, 1.0f, 0.0f).endVertex();
        worldRenderer.pos(0.5, 0.5, 0.0).tex(0.125, 0.125).normal(0.0f, 1.0f, 0.0f).endVertex();
        worldRenderer.pos(-0.5, 0.5, 0.0).tex(0.0625, 0.125).normal(0.0f, 1.0f, 0.0f).endVertex();
        tessellator.draw();
        GlStateManager.disableRescaleNormal();
        GlStateManager.popMatrix();
        if (entityFishHook.angler != null) {
            float f11 = entityFishHook.angler.getSwingProgress(f3);
            float f12 = MathHelper.sin(MathHelper.sqrt_float(f11) * (float)Math.PI);
            C06804_f c06804_f = Wrapper.getInstance().getActiveModProfile().getAnimations();
            Vec3 vec3 = c06804_f.isEnabled() && c06804_f.bcM().isTrue() ? new Vec3((double)n * -0.225, 0.01, 0.35) : new Vec3((double)n * -0.36, 0.03, 0.35);
            vec3 = vec3.rotatePitch(-(entityFishHook.angler.prevRotationPitch + (entityFishHook.angler.rotationPitch - entityFishHook.angler.prevRotationPitch) * f3) * (float)Math.PI / 180.0f);
            vec3 = vec3.rotateYaw(-(entityFishHook.angler.prevRotationYaw + (entityFishHook.angler.rotationYaw - entityFishHook.angler.prevRotationYaw) * f3) * (float)Math.PI / 180.0f);
            vec3 = vec3.rotateYaw(f12 * 0.5f);
            vec3 = vec3.rotatePitch(-f12 * 0.7f);
            double d5 = entityFishHook.angler.prevPosX + (entityFishHook.angler.posX - entityFishHook.angler.prevPosX) * (double)f3 + vec3.xCoord;
            double d6 = entityFishHook.angler.prevPosY + (entityFishHook.angler.posY - entityFishHook.angler.prevPosY) * (double)f3 + vec3.yCoord;
            double d7 = entityFishHook.angler.prevPosZ + (entityFishHook.angler.posZ - entityFishHook.angler.prevPosZ) * (double)f3 + vec3.zCoord;
            double d8 = entityFishHook.angler.getEyeHeight();
            if (this.renderManager.options != null && this.renderManager.options.thirdPersonView > 0 || entityFishHook.angler != Minecraft.getMinecraft().thePlayer) {
                float f13 = (entityFishHook.angler.prevRenderYawOffset + (entityFishHook.angler.renderYawOffset - entityFishHook.angler.prevRenderYawOffset) * f3) * (float)Math.PI / 180.0f;
                double d9 = MathHelper.sin(f13);
                double d10 = MathHelper.cos(f13);
                double d11 = (double)n * 0.35;
                double d12 = 0.8;
                d5 = entityFishHook.angler.prevPosX + (entityFishHook.angler.posX - entityFishHook.angler.prevPosX) * (double)f3 - d10 * 0.35 - d9 * 0.8;
                d6 = entityFishHook.angler.prevPosY + d8 + (entityFishHook.angler.posY - entityFishHook.angler.prevPosY) * (double)f3 - 0.45;
                d7 = entityFishHook.angler.prevPosZ + (entityFishHook.angler.posZ - entityFishHook.angler.prevPosZ) * (double)f3 - d9 * 0.35 + d10 * 0.8;
                d8 = entityFishHook.angler.isSneaking() ? -0.1875 : 0.0;
            }
            double d13 = entityFishHook.prevPosX + (entityFishHook.posX - entityFishHook.prevPosX) * (double)f3;
            double d14 = entityFishHook.prevPosY + (entityFishHook.posY - entityFishHook.prevPosY) * (double)f3 + 0.25;
            double d15 = entityFishHook.prevPosZ + (entityFishHook.posZ - entityFishHook.prevPosZ) * (double)f3;
            double d16 = (float)(d5 - d13);
            double d17 = (double)((float)(d6 - d14)) + d8;
            double d18 = (float)(d7 - d15);
            GlStateManager.disableTexture2D();
            GlStateManager.disableLighting();
            worldRenderer.begin(3, DefaultVertexFormats.POSITION_COLOR);
            int n3 = 16;
            GL11.glLineWidth((float)Wrapper.getInstance().getActiveModProfile().getPackTweaks().aro());
            C02797_aCO c02797_aCO = Wrapper.getInstance().getActiveModProfile().getPackTweaks().arn();
            c02797_aCO.awr();
            for (int i = 0; i <= 16; ++i) {
                float f14 = (float)i / 16.0f;
                worldRenderer.pos(d2 + d16 * (double)f14, d3 + d17 * (double)(f14 * f14 + f14) * 0.5 + 0.25, d4 + d18 * (double)f14).color(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            }
            tessellator.draw();
            GL11.glLineWidth((float)1.0f);
            GlStateManager.enableLighting();
            GlStateManager.enableTexture2D();
            super.doRender(entityFishHook, d2, d3, d4, f2, f3);
            Vec3 vec32 = entityFishHook.getPositionEyes(f3);
            C06404_l.a(entityFishHook.angler.getBadlionEntity(), (float)vec32.xCoord, (float)vec32.yCoord, (float)vec32.zCoord);
        }
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityFishHook entityFishHook) {
        return FISH_PARTICLES;
    }
}

