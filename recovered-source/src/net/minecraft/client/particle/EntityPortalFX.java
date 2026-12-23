/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class EntityPortalFX
extends EntityFX {
    private float portalParticleScale;
    private double portalPosX;
    private double portalPosY;
    private double portalPosZ;

    protected EntityPortalFX(World world, double d2, double d3, double d4, double d5, double d6, double d7) {
        super(world, d2, d3, d4, d5, d6, d7);
        this.motionX = d5;
        this.motionY = d6;
        this.motionZ = d7;
        this.portalPosX = this.posX = d2;
        this.portalPosY = this.posY = d3;
        this.portalPosZ = this.posZ = d4;
        float f2 = this.rand.nextFloat() * 0.6f + 0.4f;
        this.portalParticleScale = this.particleScale = this.rand.nextFloat() * 0.2f + 0.5f;
        this.particleGreen = this.particleBlue = 1.0f * f2;
        this.particleRed = this.particleBlue;
        this.particleGreen *= 0.3f;
        this.particleRed *= 0.9f;
        this.particleMaxAge = (int)(Math.random() * 10.0) + 40;
        this.noClip = true;
        this.setParticleTextureIndex((int)(Math.random() * 8.0));
    }

    @Override
    public void renderParticle(WorldRenderer worldRenderer, Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
        \u2603 = ((float)this.particleAge + f2) / (float)this.particleMaxAge;
        \u2603 = 1.0f - \u2603;
        \u2603 *= \u2603;
        \u2603 = 1.0f - \u2603;
        this.particleScale = this.portalParticleScale * \u2603;
        super.renderParticle(worldRenderer, entity, f2, f3, f4, f5, f6, f7);
    }

    @Override
    public int getBrightnessForRender(float f2) {
        int n = super.getBrightnessForRender(f2);
        float \u26032 = (float)this.particleAge / (float)this.particleMaxAge;
        \u26032 *= \u26032;
        \u26032 *= \u26032;
        \u2603 = n & 0xFF;
        \u2603 = n >> 16 & 0xFF;
        if ((\u2603 += (int)(\u26032 * 15.0f * 16.0f)) > 240) {
            \u2603 = 240;
        }
        return \u2603 | \u2603 << 16;
    }

    @Override
    public float getBrightness(float f2) {
        \u2603 = super.getBrightness(f2);
        \u2603 = (float)this.particleAge / (float)this.particleMaxAge;
        \u2603 = \u2603 * \u2603 * \u2603 * \u2603;
        return \u2603 * (1.0f - \u2603) + \u2603;
    }

    @Override
    public void onUpdate() {
        float f2;
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        \u2603 = f2 = (float)this.particleAge / (float)this.particleMaxAge;
        f2 = -f2 + f2 * f2 * 2.0f;
        f2 = 1.0f - f2;
        this.posX = this.portalPosX + this.motionX * (double)f2;
        this.posY = this.portalPosY + this.motionY * (double)f2 + (double)(1.0f - \u2603);
        this.posZ = this.portalPosZ + this.motionZ * (double)f2;
        if (this.particleAge++ >= this.particleMaxAge) {
            this.setDead();
        }
    }

    public static class Factory
    implements IParticleFactory {
        @Override
        public EntityFX getEntityFX(int n, World world, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
            return new EntityPortalFX(world, d2, d3, d4, d5, d6, d7);
        }
    }
}

