/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class C05998_u
extends EntityFX {
    public static final ResourceLocation cT = new ResourceLocation("blc/textures/slideout/emotes/mc-particles.png");
    private int cU = 8;

    public C05998_u(World world, double d2, double d3, double d4, double d5, double d6, double d7) {
        super(world, d2, d3, d4, d5, d6, d7);
        this.motionX = d5;
        this.motionY = d6;
        this.motionZ = d7;
        this.particleScale *= 0.75f;
        this.particleMaxAge = 60 + this.rand.nextInt(12);
        this.particleTextureIndexX = 0;
        this.particleTextureIndexY = 11;
    }

    @Override
    public void renderParticle(WorldRenderer worldRenderer, Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
        Minecraft.getMinecraft().getTextureManager().bindTexture(cT);
        if (worldRenderer != null) {
            super.renderParticle(worldRenderer, entity, f2, f3, f4, f5, f6, f7);
        }
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        this.particleTextureIndexX = this.cU - 1 - this.particleAge * this.cU / this.particleMaxAge;
    }

    @Override
    public int getFXLayer() {
        return 2;
    }
}

