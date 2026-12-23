/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C06104_w;
import net.badlion.a.C06157_x;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class C06051_v
extends EntityFX {
    public static ModelRenderer cV;
    public static ModelRenderer cW;
    public static ModelRenderer cX;
    protected int color;

    public C06051_v(World world, double d2, double d3, double d4, double d5) {
        super(world, d2, d3, d4);
        this.particleGravity = 0.5f;
        this.particleMaxAge = 20 + this.rand.nextInt(10);
        this.motionX = this.rand.nextFloat() * 0.05f;
        this.motionZ = this.rand.nextFloat() * 0.05f;
        double d6 = this.motionY = d5 == 0.0 ? d5 : this.rand.nextDouble() * (double)0.1f + d5;
        if (cV == null) {
            C06104_w c06104_w = new C06104_w(this);
            c06104_w.textureWidth = 64;
            c06104_w.textureHeight = 64;
            cV = new ModelRenderer(c06104_w, 0, 2);
            cV.addBox(-0.5f, -0.5f, 0.5f, 1, 1, 1);
            cW = new ModelRenderer(c06104_w, 0, 4);
            cW.addBox(-0.5f, -0.5f, 0.5f, 1, 1, 1);
            cX = new ModelRenderer(c06104_w, 0, 6);
            cX.addBox(-0.5f, -0.5f, 0.5f, 1, 1, 1);
        }
        this.color = this.rand.nextInt(2);
    }

    @Override
    public void renderParticle(WorldRenderer worldRenderer, Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
        float f8 = (float)(this.prevPosX + (this.posX - this.prevPosX) * (double)f2 - EntityFX.interpPosX);
        float f9 = (float)(this.prevPosY + (this.posY - this.prevPosY) * (double)f2 - EntityFX.interpPosY);
        float f10 = (float)(this.prevPosZ + (this.posZ - this.prevPosZ) * (double)f2 - EntityFX.interpPosZ);
        int n = this.particleMaxAge - this.particleAge;
        float f11 = 0.75f * (n < 5 ? (float)n / 5.0f : 1.0f);
        ModelRenderer modelRenderer = cV;
        if (this.color == 1) {
            modelRenderer = cW;
        } else if (this.color == 2) {
            modelRenderer = cX;
        }
        Minecraft.getMinecraft().getTextureManager().bindTexture(C06157_x.cZ);
        int n2 = entity.getBrightnessForRender(f2);
        if (entity.isBurning()) {
            n2 = 0xF000F0;
        }
        int n3 = n2 % 65536;
        int n4 = n2 / 65536;
        GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, n3, n4);
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.pushMatrix();
        GlStateManager.translate(f8, f9, f10);
        GlStateManager.scale(f11, f11, f11);
        RenderHelper.enableStandardItemLighting();
        modelRenderer.render(0.0625f);
        RenderHelper.disableStandardItemLighting();
        GlStateManager.popMatrix();
    }

    @Override
    public int getFXLayer() {
        return 3;
    }
}

