/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nonnull
 */
package net.badlion.a;

import javax.annotation.Nonnull;
import net.badlion.a.C02797_aCO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class C03610_aX
extends EntityFX {
    private static final ResourceLocation fp = new ResourceLocation("blc/textures/particles/blood.png");
    private final C02797_aCO modColor;

    public C03610_aX(World world, double d2, double d3, double d4, double d5, double d6, double d7, C02797_aCO c02797_aCO) {
        super(world, d2, d3, d4, d5, d6, d7);
        this.modColor = c02797_aCO;
        this.particleGravity = Blocks.redstone_block.blockParticleGravity;
        this.particleScale /= 2.0f;
        this.particleTextureJitterX /= 6.0f;
        this.particleTextureJitterY /= 6.0f;
    }

    @Override
    public void renderParticle(@Nonnull WorldRenderer worldRenderer, @Nonnull Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
        Minecraft.getMinecraft().getTextureManager().bindTexture(fp);
        this.particleRed = this.modColor.bra();
        this.particleGreen = this.modColor.brb();
        this.particleBlue = this.modColor.brc();
        this.particleAlpha = this.modColor.getAlpha();
        float f8 = this.particleTextureJitterX;
        float f9 = f8 + 0.5f;
        float f10 = this.particleTextureJitterY;
        float f11 = f10 + 0.5f;
        float f12 = 0.1f * this.particleScale;
        float f13 = (float)(this.prevPosX + (this.posX - this.prevPosX) * (double)f2 - EntityFX.interpPosX);
        float f14 = (float)(this.prevPosY + (this.posY - this.prevPosY) * (double)f2 - EntityFX.interpPosY);
        float f15 = (float)(this.prevPosZ + (this.posZ - this.prevPosZ) * (double)f2 - EntityFX.interpPosZ);
        int n = this.getBrightnessForRender(f2);
        int n2 = n >> 16 & 0xFFFF;
        int n3 = n & 0xFFFF;
        worldRenderer.pos(f13 - f3 * f12 - f6 * f12, f14 - f4 * f12, f15 - f5 * f12 - f7 * f12).tex(f8, f11).color(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha).lightmap(n2, n3).endVertex();
        worldRenderer.pos(f13 - f3 * f12 + f6 * f12, f14 + f4 * f12, f15 - f5 * f12 + f7 * f12).tex(f8, f10).color(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha).lightmap(n2, n3).endVertex();
        worldRenderer.pos(f13 + f3 * f12 + f6 * f12, f14 + f4 * f12, f15 + f5 * f12 + f7 * f12).tex(f9, f10).color(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha).lightmap(n2, n3).endVertex();
        worldRenderer.pos(f13 + f3 * f12 - f6 * f12, f14 - f4 * f12, f15 + f5 * f12 - f7 * f12).tex(f9, f11).color(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha).lightmap(n2, n3).endVertex();
        Tessellator.getInstance().draw();
        worldRenderer.begin(7, DefaultVertexFormats.PARTICLE_POSITION_TEX_COLOR_LMAP);
    }

    @Override
    public int getFXLayer() {
        return 2;
    }
}

