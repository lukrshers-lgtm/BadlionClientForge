/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C06210_y;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class C06157_x
extends EntityFX {
    public static final ResourceLocation cZ = new ResourceLocation("blc/textures/slideout/emotes/particles.png");
    public static ModelRenderer da;

    public C06157_x(World world, double d2, double d3, double d4, double d5, double d6, double d7) {
        super(world, d2, d3, d4);
        this.particleGravity = 0.5f;
        this.particleMaxAge = 20 + this.rand.nextInt(10);
        this.motionX = d5;
        this.motionZ = d6;
        this.motionY = d7;
        if (da == null) {
            C06210_y c06210_y = new C06210_y(this);
            c06210_y.textureWidth = 64;
            c06210_y.textureHeight = 64;
            da = new ModelRenderer(c06210_y, 0, 0);
            da.addBox(-0.5f, -0.5f, 0.5f, 1, 1, 1);
        }
    }

    @Override
    public void renderParticle(WorldRenderer worldRenderer, Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
        float f8 = (float)(this.prevPosX + (this.posX - this.prevPosX) * (double)f2 - EntityFX.interpPosX);
        float f9 = (float)(this.prevPosY + (this.posY - this.prevPosY) * (double)f2 - EntityFX.interpPosY);
        float f10 = (float)(this.prevPosZ + (this.posZ - this.prevPosZ) * (double)f2 - EntityFX.interpPosZ);
        int n = this.particleMaxAge - this.particleAge;
        float f11 = 0.5f * (n < 5 ? (float)n / 5.0f : 1.0f);
        Minecraft.getMinecraft().getTextureManager().bindTexture(cZ);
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
        da.render(0.0625f);
        RenderHelper.disableStandardItemLighting();
        GlStateManager.popMatrix();
    }

    @Override
    public int getFXLayer() {
        return 3;
    }
}

