/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.Unpooled
 */
package net.badlion.client.mods.render;

import io.netty.buffer.Unpooled;
import java.nio.charset.StandardCharsets;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03365_aN;
import net.badlion.a.C03462_aOr;
import net.badlion.a.C03610_aX;
import net.badlion.a.C04829_awx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05253_fx;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06785_d;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.particle.EntityAuraFX;
import net.minecraft.client.particle.EntityBubbleFX;
import net.minecraft.client.particle.EntityCrit2FX;
import net.minecraft.client.particle.EntityCritFX;
import net.minecraft.client.particle.EntityDiggingFX;
import net.minecraft.client.particle.EntityDropParticleFX;
import net.minecraft.client.particle.EntityEnchantmentTableParticleFX;
import net.minecraft.client.particle.EntityExplodeFX;
import net.minecraft.client.particle.EntityFishWakeFX;
import net.minecraft.client.particle.EntityFlameFX;
import net.minecraft.client.particle.EntityHeartFX;
import net.minecraft.client.particle.EntityHugeExplodeFX;
import net.minecraft.client.particle.EntityLargeExplodeFX;
import net.minecraft.client.particle.EntityLavaFX;
import net.minecraft.client.particle.EntityNoteFX;
import net.minecraft.client.particle.EntityPortalFX;
import net.minecraft.client.particle.EntityReddustFX;
import net.minecraft.client.particle.EntitySmokeFX;
import net.minecraft.client.particle.EntitySpellParticleFX;
import net.minecraft.client.particle.EntitySplashFX;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.server.S3FPacketCustomPayload;
import net.minecraft.util.ResourceLocation;

@C02746_aBQ
public class Particles
extends C06785_d {
    @Override
    public void createParticles(C05253_fx c05253_fx) {
        Entity entity;
        Minecraft minecraft = Minecraft.getMinecraft();
        EntityPlayerSP entityPlayerSP = minecraft.thePlayer;
        if (entityPlayerSP != null && (entity = ((C03462_aOr)c05253_fx.lu()).bJf()) != null) {
            if (!c05253_fx.lv() && this.sharpnessParticles.isTrue()) {
                ((EntityPlayer)entityPlayerSP).onEnchantmentCritical(entity);
            }
            if (this.showBloodParticles.isTrue() && this.onlyShowSelfBloodParticles.isTrue() && (!this.onlyShowPlayersBloodParticles.isTrue() || entity instanceof EntityPlayer) && this.checkBloodParticlesCooldown()) {
                double d2 = entity.posX - (double)entity.width / 2.0;
                double d3 = this.bloodParticlesOnHead.isTrue() ? entity.posY + (double)entity.getEyeHeight() : entity.boundingBox.minY + (double)entity.height / 2.0;
                double d4 = entity.posZ - (double)entity.width / 2.0;
                for (int i = 0; i < this.bloodParticlesMultiplier.intValue(); ++i) {
                    this.addBloodParticle(minecraft, d2, d3, d4);
                }
            }
        }
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05223_fT) {
            Minecraft minecraft = Minecraft.getMinecraft();
            WorldClient worldClient = minecraft.theWorld;
            if (this.isEnabled() && worldClient != null && this.showBloodParticles.isTrue() && !this.onlyShowSelfBloodParticles.isTrue()) {
                for (Entity entity : worldClient.getLoadedEntityList()) {
                    if (!(entity instanceof EntityLivingBase)) continue;
                    EntityLivingBase entityLivingBase = (EntityLivingBase)entity;
                    if (entityLivingBase.hurtTime <= 0 || entityLivingBase.hurtTime != entityLivingBase.maxHurtTime || this.onlyShowPlayersBloodParticles.isTrue() && !(entity instanceof EntityPlayer)) continue;
                    double d2 = entity.posX - (double)entity.width / 2.0;
                    double d3 = this.bloodParticlesOnHead.isTrue() ? entity.posY + (double)entity.getEyeHeight() : entity.boundingBox.minY + (double)entity.height / 2.0;
                    double d4 = entity.posZ - (double)entity.width / 2.0;
                    for (int i = 0; i < this.bloodParticlesMultiplier.intValue(); ++i) {
                        this.addBloodParticle(minecraft, d2, d3, d4);
                    }
                }
            }
        }
        super.onEvent(event);
    }

    @Override
    public void initialiseParticleClassTypes() {
        this.particleClassTypes.put(EntityDiggingFX.class, C04829_awx.BLOCKBREAK);
        this.particleClassTypes.put(EntityCrit2FX.class, C04829_awx.MELEE);
        this.particleClassTypes.put(EntityPortalFX.class, C04829_awx.PORTAL);
        this.particleClassTypes.put(EntityReddustFX.class, C04829_awx.REDSTONE);
        this.particleClassTypes.put(EntitySpellParticleFX.class, C04829_awx.POTION);
        this.particleClassTypes.put(EntityExplodeFX.class, C04829_awx.EXPLOSION);
        this.particleClassTypes.put(EntityHugeExplodeFX.class, C04829_awx.EXPLOSION);
        this.particleClassTypes.put(EntityLargeExplodeFX.class, C04829_awx.EXPLOSION);
        this.particleClassTypes.put(EntityFlameFX.class, C04829_awx.FLAME);
        this.particleClassTypes.put(EntitySmokeFX.class, C04829_awx.SMALL_SMOKE);
        this.particleClassTypes.put(EntityCritFX.class, C04829_awx.SMOKE);
        this.particleClassTypes.put(EntityBubbleFX.class, C04829_awx.BUBBLE);
        this.particleClassTypes.put(EntityFishWakeFX.class, C04829_awx.CAUGHT_FISH);
        this.particleClassTypes.put(EntitySplashFX.class, C04829_awx.SPLASH);
        this.particleClassTypes.put(EntityAuraFX.class, C04829_awx.BONEMEAL);
        this.particleClassTypes.put(EntityHeartFX.class, C04829_awx.HEART);
        this.particleClassTypes.put(EntityEnchantmentTableParticleFX.class, C04829_awx.ENCHANT);
        this.particleClassTypes.put(EntityNoteFX.class, C04829_awx.NOTE);
        this.particleClassTypes.put(EntityLavaFX.class, C04829_awx.LAVA);
        this.particleClassTypes.put(EntityDropParticleFX.class, C04829_awx.DRIP);
    }

    private void addBloodParticle(Minecraft minecraft, double d2, double d3, double d4) {
        int n = 3;
        WorldClient worldClient = Minecraft.getMinecraft().theWorld;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                for (int k = 0; k < n; ++k) {
                    double d5 = d2 + ((double)i + 0.5) / (double)n;
                    double d6 = d3 + ((double)j + 0.5) / (double)n;
                    double d7 = d4 + ((double)k + 0.5) / (double)n;
                    if (C05125_db.getInstance().fC().isRecording()) {
                        String string = d5 + ":" + d6 + ":" + d7 + ":" + (d5 - d2 - 0.5) + ":" + (d6 - d3 - 0.5) + ":" + (d7 - d4 - 0.5);
                        PacketBuffer packetBuffer = new PacketBuffer(Unpooled.buffer());
                        packetBuffer.writeByteArray(string.getBytes(StandardCharsets.UTF_8));
                        S3FPacketCustomPayload s3FPacketCustomPayload = new S3FPacketCustomPayload("badlion:bp", packetBuffer);
                        C05125_db.getInstance().fC().d(new C03365_aN(s3FPacketCustomPayload));
                    }
                    minecraft.effectRenderer.addEffect(new C03610_aX(worldClient, d5, d6, d7, d5 - d2 - 0.5, d6 - d3 - 0.5, d7 - d4 - 0.5, this.bloodParticlesColor));
                }
            }
        }
        if (this.bloodParticlesSound.isTrue()) {
            Block block = Blocks.redstone_block;
            minecraft.getSoundHandler().playSound(new PositionedSoundRecord(new ResourceLocation(block.stepSound.getBreakSound()), (block.stepSound.getVolume() + 1.0f) / 2.0f, block.stepSound.getFrequency() * 0.8f, (float)d2, (float)d3, (float)d4));
        }
    }
}

