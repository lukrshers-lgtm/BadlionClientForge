/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class EntityBreakingFX
extends EntityFX {
    protected EntityBreakingFX(World world, double d2, double d3, double d4, Item item) {
        this(world, d2, d3, d4, item, 0);
    }

    protected EntityBreakingFX(World world, double d2, double d3, double d4, double d5, double d6, double d7, Item item, int n) {
        this(world, d2, d3, d4, item, n);
        this.motionX *= (double)0.1f;
        this.motionY *= (double)0.1f;
        this.motionZ *= (double)0.1f;
        this.motionX += d5;
        this.motionY += d6;
        this.motionZ += d7;
    }

    protected EntityBreakingFX(World world, double d2, double d3, double d4, Item item, int n) {
        super(world, d2, d3, d4, 0.0, 0.0, 0.0);
        this.setParticleIcon(Minecraft.getMinecraft().getRenderItem().getItemModelMesher().getParticleIcon(item, n));
        this.particleBlue = 1.0f;
        this.particleGreen = 1.0f;
        this.particleRed = 1.0f;
        this.particleGravity = Blocks.snow.blockParticleGravity;
        this.particleScale /= 2.0f;
    }

    @Override
    public int getFXLayer() {
        return 1;
    }

    @Override
    public void renderParticle(WorldRenderer worldRenderer, Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
        \u2603 = ((float)this.particleTextureIndexX + this.particleTextureJitterX / 4.0f) / 16.0f;
        \u2603 = \u2603 + 0.015609375f;
        \u2603 = ((float)this.particleTextureIndexY + this.particleTextureJitterY / 4.0f) / 16.0f;
        \u2603 = \u2603 + 0.015609375f;
        \u2603 = 0.1f * this.particleScale;
        if (this.particleIcon != null) {
            \u2603 = this.particleIcon.getInterpolatedU(this.particleTextureJitterX / 4.0f * 16.0f);
            \u2603 = this.particleIcon.getInterpolatedU((this.particleTextureJitterX + 1.0f) / 4.0f * 16.0f);
            \u2603 = this.particleIcon.getInterpolatedV(this.particleTextureJitterY / 4.0f * 16.0f);
            \u2603 = this.particleIcon.getInterpolatedV((this.particleTextureJitterY + 1.0f) / 4.0f * 16.0f);
        }
        \u2603 = (float)(this.prevPosX + (this.posX - this.prevPosX) * (double)f2 - interpPosX);
        \u2603 = (float)(this.prevPosY + (this.posY - this.prevPosY) * (double)f2 - interpPosY);
        \u2603 = (float)(this.prevPosZ + (this.posZ - this.prevPosZ) * (double)f2 - interpPosZ);
        int n = this.getBrightnessForRender(f2);
        \u2603 = n >> 16 & 0xFFFF;
        \u2603 = n & 0xFFFF;
        worldRenderer.pos(\u2603 - f3 * \u2603 - f6 * \u2603, \u2603 - f4 * \u2603, \u2603 - f5 * \u2603 - f7 * \u2603).tex(\u2603, \u2603).color(this.particleRed, this.particleGreen, this.particleBlue, 1.0f).lightmap(\u2603, \u2603).endVertex();
        worldRenderer.pos(\u2603 - f3 * \u2603 + f6 * \u2603, \u2603 + f4 * \u2603, \u2603 - f5 * \u2603 + f7 * \u2603).tex(\u2603, \u2603).color(this.particleRed, this.particleGreen, this.particleBlue, 1.0f).lightmap(\u2603, \u2603).endVertex();
        worldRenderer.pos(\u2603 + f3 * \u2603 + f6 * \u2603, \u2603 + f4 * \u2603, \u2603 + f5 * \u2603 + f7 * \u2603).tex(\u2603, \u2603).color(this.particleRed, this.particleGreen, this.particleBlue, 1.0f).lightmap(\u2603, \u2603).endVertex();
        worldRenderer.pos(\u2603 + f3 * \u2603 - f6 * \u2603, \u2603 - f4 * \u2603, \u2603 + f5 * \u2603 - f7 * \u2603).tex(\u2603, \u2603).color(this.particleRed, this.particleGreen, this.particleBlue, 1.0f).lightmap(\u2603, \u2603).endVertex();
    }

    public static class SnowballFactory
    implements IParticleFactory {
        @Override
        public EntityFX getEntityFX(int n, World world, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
            return new EntityBreakingFX(world, d2, d3, d4, Items.snowball);
        }
    }

    public static class SlimeFactory
    implements IParticleFactory {
        @Override
        public EntityFX getEntityFX(int n, World world, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
            return new EntityBreakingFX(world, d2, d3, d4, Items.slime_ball);
        }
    }

    public static class Factory
    implements IParticleFactory {
        @Override
        public EntityFX getEntityFX(int n, World world, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
            int n2 = nArray.length > 1 ? nArray[1] : 0;
            return new EntityBreakingFX(world, d2, d3, d4, d5, d6, d7, Item.getItemById(nArray[0]), n2);
        }
    }
}

