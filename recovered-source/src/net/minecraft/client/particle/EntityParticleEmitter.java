/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06785_d;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public class EntityParticleEmitter
extends EntityFX {
    private Entity attachedEntity;
    private int age;
    private int lifetime;
    private EnumParticleTypes particleTypes;

    public EntityParticleEmitter(World world, Entity entity, EnumParticleTypes enumParticleTypes) {
        super(world, entity.posX, entity.getEntityBoundingBox().minY + (double)(entity.height / 2.0f), entity.posZ, entity.motionX, entity.motionY, entity.motionZ);
        this.attachedEntity = entity;
        this.lifetime = 3;
        this.particleTypes = enumParticleTypes;
        this.onUpdate();
    }

    @Override
    public void renderParticle(WorldRenderer worldRenderer, Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
    }

    @Override
    public void onUpdate() {
        int n = 16;
        if (this.particleTypes == EnumParticleTypes.CRIT || this.particleTypes == EnumParticleTypes.CRIT_MAGIC) {
            C06785_d c06785_d = C05125_db.getInstance().getActiveModProfile().getParticles();
            n = c06785_d.getParticleSpawnLoopAmount(this.particleTypes == EnumParticleTypes.CRIT_MAGIC);
        }
        for (int i = 0; i < n; ++i) {
            double d2;
            double d3;
            double d4 = this.rand.nextFloat() * 2.0f - 1.0f;
            if (!(d4 * d4 + (d3 = (double)(this.rand.nextFloat() * 2.0f - 1.0f)) * d3 + (d2 = (double)(this.rand.nextFloat() * 2.0f - 1.0f)) * d2 <= 1.0)) continue;
            double d5 = this.attachedEntity.posX + d4 * (double)this.attachedEntity.width / 4.0;
            double d6 = this.attachedEntity.getEntityBoundingBox().minY + (double)(this.attachedEntity.height / 2.0f) + d3 * (double)this.attachedEntity.height / 4.0;
            double d7 = this.attachedEntity.posZ + d2 * (double)this.attachedEntity.width / 4.0;
            this.worldObj.spawnParticle(this.particleTypes, false, d5, d6, d7, d4, d3 + 0.2, d2, new int[0]);
        }
        ++this.age;
        if (this.age >= this.lifetime) {
            this.setDead();
        }
    }

    @Override
    public int getFXLayer() {
        return 3;
    }
}

