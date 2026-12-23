/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.badlion.a.C02368_UK;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04828_aww;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06785_d;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityCrit2FX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityFX
extends Entity {
    protected int particleTextureIndexX;
    protected int particleTextureIndexY;
    protected float particleTextureJitterX;
    protected float particleTextureJitterY;
    protected int particleAge;
    protected int particleMaxAge;
    protected float particleScale;
    protected float particleGravity;
    protected float particleRed;
    protected float particleGreen;
    protected float particleBlue;
    protected float particleAlpha = 1.0f;
    protected TextureAtlasSprite particleIcon;
    public static double interpPosX;
    public static double interpPosY;
    public static double interpPosZ;
    protected float particlesPerLine = 16.0f;

    protected EntityFX(World world, double d2, double d3, double d4) {
        super(world);
        this.setSize(0.2f, 0.2f);
        this.setPosition(d2, d3, d4);
        this.lastTickPosX = this.prevPosX = d2;
        this.lastTickPosY = this.prevPosY = d3;
        this.lastTickPosZ = this.prevPosZ = d4;
        this.particleBlue = 1.0f;
        this.particleGreen = 1.0f;
        this.particleRed = 1.0f;
        this.particleTextureJitterX = this.rand.nextFloat() * 3.0f;
        this.particleTextureJitterY = this.rand.nextFloat() * 3.0f;
        this.particleScale = (this.rand.nextFloat() * 0.5f + 0.5f) * 2.0f;
        this.particleMaxAge = (int)(4.0f / (this.rand.nextFloat() * 0.9f + 0.1f));
        this.particleAge = 0;
    }

    public EntityFX(World world, double d2, double d3, double d4, double d5, double d6, double d7) {
        this(world, d2, d3, d4);
        this.motionX = d5 + (Math.random() * 2.0 - 1.0) * (double)0.4f;
        this.motionY = d6 + (Math.random() * 2.0 - 1.0) * (double)0.4f;
        this.motionZ = d7 + (Math.random() * 2.0 - 1.0) * (double)0.4f;
        float f2 = (float)(Math.random() + Math.random() + 1.0) * 0.15f;
        float f3 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionY * this.motionY + this.motionZ * this.motionZ);
        this.motionX = this.motionX / (double)f3 * (double)f2 * (double)0.4f;
        this.motionY = this.motionY / (double)f3 * (double)f2 * (double)0.4f + (double)0.1f;
        this.motionZ = this.motionZ / (double)f3 * (double)f2 * (double)0.4f;
    }

    public EntityFX multiplyVelocity(float f2) {
        this.motionX *= (double)f2;
        this.motionY = (this.motionY - (double)0.1f) * (double)f2 + (double)0.1f;
        this.motionZ *= (double)f2;
        return this;
    }

    public EntityFX multipleParticleScaleBy(float f2) {
        this.setSize(0.2f * f2, 0.2f * f2);
        this.particleScale *= f2;
        return this;
    }

    public void setRBGColorF(float f2, float f3, float f4) {
        this.particleRed = f2;
        this.particleGreen = f3;
        this.particleBlue = f4;
    }

    public void setAlphaF(float f2) {
        if (this.particleAlpha == 1.0f && f2 < 1.0f) {
            Minecraft.getMinecraft().effectRenderer.moveToAlphaLayer(this);
        } else if (this.particleAlpha < 1.0f && f2 == 1.0f) {
            Minecraft.getMinecraft().effectRenderer.moveToNoAlphaLayer(this);
        }
        this.particleAlpha = f2;
    }

    public float getRedColorF() {
        return this.particleRed;
    }

    public float getGreenColorF() {
        return this.particleGreen;
    }

    public float getBlueColorF() {
        return this.particleBlue;
    }

    public float getAlpha() {
        return this.particleAlpha;
    }

    @Override
    protected boolean canTriggerWalking() {
        return false;
    }

    @Override
    protected void entityInit() {
    }

    @Override
    public void onUpdate() {
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        if (this.particleAge++ >= this.particleMaxAge) {
            this.setDead();
        }
        this.motionY -= 0.04 * (double)this.particleGravity;
        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        this.motionX *= (double)0.98f;
        this.motionY *= (double)0.98f;
        this.motionZ *= (double)0.98f;
        if (this.onGround) {
            this.motionX *= (double)0.7f;
            this.motionZ *= (double)0.7f;
        }
    }

    public void renderParticle(WorldRenderer worldRenderer, Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
        C04828_aww c04828_aww;
        C06785_d c06785_d;
        float f8 = (float)this.particleTextureIndexX / this.particlesPerLine;
        float f9 = f8 + 1.0f / this.particlesPerLine;
        float f10 = (float)this.particleTextureIndexY / this.particlesPerLine;
        float f11 = f10 + 1.0f / this.particlesPerLine;
        float f12 = 0.1f * this.particleScale;
        if (this.particleIcon != null) {
            f8 = this.particleIcon.getMinU();
            f9 = this.particleIcon.getMaxU();
            f10 = this.particleIcon.getMinV();
            f11 = this.particleIcon.getMaxV();
        }
        if ((c06785_d = C05125_db.getInstance().getWrapper().getActiveModProfile().getParticles()).isEnabled() && c06785_d.getRemoveDefaultColorFilter().isTrue() && this instanceof EntityCrit2FX) {
            this.particleBlue = 1.0f;
            this.particleGreen = 1.0f;
            this.particleRed = 1.0f;
        }
        if (c06785_d.isEnabled() && (c04828_aww = c06785_d.getParticleSettings(this.getClass())) != null && c04828_aww.getEnabled().getValue().booleanValue()) {
            C02797_aCO c02797_aCO = c04828_aww.bkD();
            if (c06785_d.particleTypeOverridesColor(this.getClass())) {
                this.particleRed = c02797_aCO.bra();
                this.particleGreen = c02797_aCO.brb();
                this.particleBlue = c02797_aCO.brc();
            }
            this.particleAlpha = c02797_aCO.getAlpha();
            f12 = c04828_aww.bkC().floatValue();
        }
        float f13 = (float)(this.prevPosX + (this.posX - this.prevPosX) * (double)f2 - interpPosX);
        float f14 = (float)(this.prevPosY + (this.posY - this.prevPosY) * (double)f2 - interpPosY);
        float f15 = (float)(this.prevPosZ + (this.posZ - this.prevPosZ) * (double)f2 - interpPosZ);
        int n = this.getBrightnessForRender(f2);
        int n2 = n >> 16 & 0xFFFF;
        int n3 = n & 0xFFFF;
        worldRenderer.pos(f13 - f3 * f12 - f6 * f12, f14 - f4 * f12, f15 - f5 * f12 - f7 * f12).tex(f9, f11).color(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha).lightmap(n2, n3).endVertex();
        worldRenderer.pos(f13 - f3 * f12 + f6 * f12, f14 + f4 * f12, f15 - f5 * f12 + f7 * f12).tex(f9, f10).color(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha).lightmap(n2, n3).endVertex();
        worldRenderer.pos(f13 + f3 * f12 + f6 * f12, f14 + f4 * f12, f15 + f5 * f12 + f7 * f12).tex(f8, f10).color(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha).lightmap(n2, n3).endVertex();
        worldRenderer.pos(f13 + f3 * f12 - f6 * f12, f14 - f4 * f12, f15 + f5 * f12 - f7 * f12).tex(f8, f11).color(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha).lightmap(n2, n3).endVertex();
    }

    public int getFXLayer() {
        return 0;
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
    }

    public void setParticleIcon(TextureAtlasSprite textureAtlasSprite) {
        int n = this.getFXLayer();
        if (n != 1) {
            throw new RuntimeException("Invalid call to Particle.setTex, use coordinate methods");
        }
        this.particleIcon = textureAtlasSprite;
    }

    public void setParticleTextureIndex(int n) {
        if (this.getFXLayer() != 0) {
            throw new RuntimeException("Invalid call to Particle.setMiscTex");
        }
        this.particleTextureIndexX = n % 16;
        this.particleTextureIndexY = n / 16;
    }

    public void nextTextureIndexX() {
        ++this.particleTextureIndexX;
    }

    @Override
    public boolean canAttackWithItem() {
        return false;
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + ", Pos (" + this.posX + "," + this.posY + "," + this.posZ + "), RGBA (" + this.particleRed + "," + this.particleGreen + "," + this.particleBlue + "," + this.particleAlpha + "), Age " + this.particleAge;
    }

    @Override
    public C02368_UK getBadlionEntity() {
        return (C02368_UK)super.getBadlionEntity();
    }
}

