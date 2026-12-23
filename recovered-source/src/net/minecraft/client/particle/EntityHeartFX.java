/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityHeartFX
extends EntityFX {
    float particleScaleOverTime;

    protected EntityHeartFX(World world, double d2, double d3, double d4, double d5, double d6, double d7) {
        this(world, d2, d3, d4, d5, d6, d7, 2.0f);
    }

    protected EntityHeartFX(World world, double d2, double d3, double d4, double d5, double d6, double d7, float f2) {
        super(world, d2, d3, d4, 0.0, 0.0, 0.0);
        this.motionX *= (double)0.01f;
        this.motionY *= (double)0.01f;
        this.motionZ *= (double)0.01f;
        this.motionY += 0.1;
        this.particleScale *= 0.75f;
        this.particleScale *= f2;
        this.particleScaleOverTime = this.particleScale;
        this.particleMaxAge = 16;
        this.noClip = false;
        this.setParticleTextureIndex(80);
    }

    @Override
    public void renderParticle(WorldRenderer worldRenderer, Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
        \u2603 = ((float)this.particleAge + f2) / (float)this.particleMaxAge * 32.0f;
        \u2603 = MathHelper.clamp_float(\u2603, 0.0f, 1.0f);
        this.particleScale = this.particleScaleOverTime * \u2603;
        super.renderParticle(worldRenderer, entity, f2, f3, f4, f5, f6, f7);
    }

    @Override
    public void onUpdate() {
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        if (this.particleAge++ >= this.particleMaxAge) {
            this.setDead();
        }
        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        if (this.posY == this.prevPosY) {
            this.motionX *= 1.1;
            this.motionZ *= 1.1;
        }
        this.motionX *= (double)0.86f;
        this.motionY *= (double)0.86f;
        this.motionZ *= (double)0.86f;
        if (this.onGround) {
            this.motionX *= (double)0.7f;
            this.motionZ *= (double)0.7f;
        }
    }

    public static class AngryVillagerFactory
    implements IParticleFactory {
        @Override
        public EntityFX getEntityFX(int n, World world, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
            EntityHeartFX entityHeartFX = new EntityHeartFX(world, d2, d3 + 0.5, d4, d5, d6, d7);
            entityHeartFX.setParticleTextureIndex(81);
            entityHeartFX.setRBGColorF(1.0f, 1.0f, 1.0f);
            return entityHeartFX;
        }
    }

    public static class Factory
    implements IParticleFactory {
        @Override
        public EntityFX getEntityFX(int n, World world, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
            return new EntityHeartFX(world, d2, d3, d4, d5, d6, d7);
        }
    }
}

