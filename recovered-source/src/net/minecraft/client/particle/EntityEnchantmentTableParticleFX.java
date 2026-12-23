/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.world.World;

public class EntityEnchantmentTableParticleFX
extends EntityFX {
    private float field_70565_a;
    private double coordX;
    private double coordY;
    private double coordZ;

    protected EntityEnchantmentTableParticleFX(World world, double d2, double d3, double d4, double d5, double d6, double d7) {
        super(world, d2, d3, d4, d5, d6, d7);
        this.motionX = d5;
        this.motionY = d6;
        this.motionZ = d7;
        this.coordX = d2;
        this.coordY = d3;
        this.coordZ = d4;
        this.posX = this.prevPosX = d2 + d5;
        this.posY = this.prevPosY = d3 + d6;
        this.posZ = this.prevPosZ = d4 + d7;
        float f2 = this.rand.nextFloat() * 0.6f + 0.4f;
        this.field_70565_a = this.particleScale = this.rand.nextFloat() * 0.5f + 0.2f;
        this.particleGreen = this.particleBlue = 1.0f * f2;
        this.particleRed = this.particleBlue;
        this.particleGreen *= 0.9f;
        this.particleRed *= 0.9f;
        this.particleMaxAge = (int)(Math.random() * 10.0) + 30;
        this.noClip = true;
        this.setParticleTextureIndex((int)(Math.random() * 26.0 + 1.0 + 224.0));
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
        \u2603 *= \u2603;
        \u2603 *= \u2603;
        return \u2603 * (1.0f - \u2603) + \u2603;
    }

    @Override
    public void onUpdate() {
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        float f2 = (float)this.particleAge / (float)this.particleMaxAge;
        f2 = 1.0f - f2;
        \u2603 = 1.0f - f2;
        \u2603 *= \u2603;
        \u2603 *= \u2603;
        this.posX = this.coordX + this.motionX * (double)f2;
        this.posY = this.coordY + this.motionY * (double)f2 - (double)(\u2603 * 1.2f);
        this.posZ = this.coordZ + this.motionZ * (double)f2;
        if (this.particleAge++ >= this.particleMaxAge) {
            this.setDead();
        }
    }

    public static class EnchantmentTable
    implements IParticleFactory {
        @Override
        public EntityFX getEntityFX(int n, World world, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
            return new EntityEnchantmentTableParticleFX(world, d2, d3, d4, d5, d6, d7);
        }
    }
}

