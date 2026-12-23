/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public class EntityHugeExplodeFX
extends EntityFX {
    private int timeSinceStart;
    private int maximumTime = 8;

    protected EntityHugeExplodeFX(World world, double d2, double d3, double d4, double d5, double d6, double d7) {
        super(world, d2, d3, d4, 0.0, 0.0, 0.0);
    }

    @Override
    public void renderParticle(WorldRenderer worldRenderer, Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
    }

    @Override
    public void onUpdate() {
        for (int i = 0; i < 6; ++i) {
            double d2 = this.posX + (this.rand.nextDouble() - this.rand.nextDouble()) * 4.0;
            \u2603 = this.posY + (this.rand.nextDouble() - this.rand.nextDouble()) * 4.0;
            \u2603 = this.posZ + (this.rand.nextDouble() - this.rand.nextDouble()) * 4.0;
            this.worldObj.spawnParticle(EnumParticleTypes.EXPLOSION_LARGE, d2, \u2603, \u2603, (double)((float)this.timeSinceStart / (float)this.maximumTime), 0.0, 0.0, new int[0]);
        }
        ++this.timeSinceStart;
        if (this.timeSinceStart == this.maximumTime) {
            this.setDead();
        }
    }

    @Override
    public int getFXLayer() {
        return 1;
    }

    public static class Factory
    implements IParticleFactory {
        @Override
        public EntityFX getEntityFX(int n, World world, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
            return new EntityHugeExplodeFX(world, d2, d3, d4, d5, d6, d7);
        }
    }
}

