/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class EntityFootStepFX
extends EntityFX {
    private static final ResourceLocation FOOTPRINT_TEXTURE = new ResourceLocation("textures/particle/footprint.png");
    private int footstepAge;
    private int footstepMaxAge;
    private TextureManager currentFootSteps;

    protected EntityFootStepFX(TextureManager textureManager, World world, double d2, double d3, double d4) {
        super(world, d2, d3, d4, 0.0, 0.0, 0.0);
        this.currentFootSteps = textureManager;
        this.motionZ = 0.0;
        this.motionY = 0.0;
        this.motionX = 0.0;
        this.footstepMaxAge = 200;
    }

    @Override
    public void renderParticle(WorldRenderer worldRenderer, Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
        C04083_ait c04083_ait;
        float f8;
        float f9;
        float f10 = ((float)this.footstepAge + f2) / (float)this.footstepMaxAge;
        if ((f9 = 2.0f - (f10 *= f10) * 2.0f) > 1.0f) {
            f9 = 1.0f;
        }
        f9 *= 0.2f;
        GlStateManager.disableLighting();
        float f11 = 0.125f;
        float f12 = (float)(this.posX - interpPosX);
        float f13 = (float)(this.posY - interpPosY);
        float f14 = (float)(this.posZ - interpPosZ);
        float f15 = f8 = this.worldObj.getLightBrightness(new BlockPos(this));
        if (C04617_asx.isOnSkyblock() && C04617_asx.getCurrentLocation() != null && C04617_asx.getCurrentLocation().isInHub() && (c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons()).isEnabled() && c04083_ait.mythologicalRitualRedParticles.isTrue()) {
            f15 = 1.0f;
            f8 = 0.0f;
            f9 = 0.5f;
        }
        this.currentFootSteps.bindTexture(FOOTPRINT_TEXTURE);
        GlStateManager.enableBlend();
        GlStateManager.blendFunc(770, 771);
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
        worldRenderer.pos(f12 - 0.125f, f13, f14 + 0.125f).tex(0.0, 1.0).color(f15, f8, f8, f9).endVertex();
        worldRenderer.pos(f12 + 0.125f, f13, f14 + 0.125f).tex(1.0, 1.0).color(f15, f8, f8, f9).endVertex();
        worldRenderer.pos(f12 + 0.125f, f13, f14 - 0.125f).tex(1.0, 0.0).color(f15, f8, f8, f9).endVertex();
        worldRenderer.pos(f12 - 0.125f, f13, f14 - 0.125f).tex(0.0, 0.0).color(f15, f8, f8, f9).endVertex();
        Tessellator.getInstance().draw();
        GlStateManager.disableBlend();
        GlStateManager.enableLighting();
    }

    @Override
    public void onUpdate() {
        ++this.footstepAge;
        if (this.footstepAge == this.footstepMaxAge) {
            this.setDead();
        }
    }

    @Override
    public int getFXLayer() {
        return 3;
    }

    public static class Factory
    implements IParticleFactory {
        @Override
        public EntityFX getEntityFX(int n, World world, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
            return new EntityFootStepFX(Minecraft.getMinecraft().getTextureManager(), world, d2, d3, d4);
        }
    }
}

