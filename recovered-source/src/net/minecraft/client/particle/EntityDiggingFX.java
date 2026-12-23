/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.badlion.a.C02538_XV;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03567_aQq;
import net.badlion.a.C04828_aww;
import net.badlion.a.C05125_db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.C06785_d;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class EntityDiggingFX
extends EntityFX {
    private IBlockState sourceState;
    private BlockPos sourcePos;

    protected EntityDiggingFX(World world, double d2, double d3, double d4, double d5, double d6, double d7, IBlockState iBlockState) {
        super(world, d2, d3, d4, d5, d6, d7);
        this.sourceState = iBlockState;
        this.setParticleIcon(Minecraft.getMinecraft().getBlockRendererDispatcher().getBlockModelShapes().getTexture(iBlockState));
        this.particleGravity = iBlockState.getBlock().blockParticleGravity;
        this.particleBlue = 0.6f;
        this.particleGreen = 0.6f;
        this.particleRed = 0.6f;
        this.particleScale /= 2.0f;
    }

    public EntityDiggingFX setBlockPos(BlockPos blockPos) {
        this.sourcePos = blockPos;
        C02538_XV c02538_XV = Wrapper.getInstance().getActiveModProfile().getBedColorChanger().a(this.sourceState.getBlock() instanceof BlockBed, blockPos.getX(), blockPos.getZ());
        if (c02538_XV != null) {
            this.setParticleIcon(Minecraft.getMinecraft().getTextureMapBlocks().getAtlasSprite(C03567_aQq.cXg[c02538_XV.id()].toString()));
        }
        if (this.sourceState.getBlock() == Blocks.grass) {
            return this;
        }
        int n = this.sourceState.getBlock().colorMultiplier(this.worldObj, blockPos);
        this.particleRed *= (float)(n >> 16 & 0xFF) / 255.0f;
        this.particleGreen *= (float)(n >> 8 & 0xFF) / 255.0f;
        this.particleBlue *= (float)(n & 0xFF) / 255.0f;
        return this;
    }

    public EntityDiggingFX func_174845_l() {
        this.sourcePos = new BlockPos(this.posX, this.posY, this.posZ);
        Block block = this.sourceState.getBlock();
        if (block == Blocks.grass) {
            return this;
        }
        int n = block.getRenderColor(this.sourceState);
        this.particleRed *= (float)(n >> 16 & 0xFF) / 255.0f;
        this.particleGreen *= (float)(n >> 8 & 0xFF) / 255.0f;
        this.particleBlue *= (float)(n & 0xFF) / 255.0f;
        return this;
    }

    @Override
    public int getFXLayer() {
        return 1;
    }

    @Override
    public void renderParticle(WorldRenderer worldRenderer, Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
        C04828_aww c04828_aww;
        C06785_d c06785_d;
        float f8 = ((float)this.particleTextureIndexX + this.particleTextureJitterX / 4.0f) / 16.0f;
        float f9 = f8 + 0.015609375f;
        float f10 = ((float)this.particleTextureIndexY + this.particleTextureJitterY / 4.0f) / 16.0f;
        float f11 = f10 + 0.015609375f;
        float f12 = 0.1f * this.particleScale;
        if (this.particleIcon != null) {
            f8 = this.particleIcon.getInterpolatedU(this.particleTextureJitterX / 4.0f * 16.0f);
            f9 = this.particleIcon.getInterpolatedU((this.particleTextureJitterX + 1.0f) / 4.0f * 16.0f);
            f10 = this.particleIcon.getInterpolatedV(this.particleTextureJitterY / 4.0f * 16.0f);
            f11 = this.particleIcon.getInterpolatedV((this.particleTextureJitterY + 1.0f) / 4.0f * 16.0f);
        }
        if ((c06785_d = C05125_db.getInstance().getWrapper().getActiveModProfile().getParticles()).isEnabled() && (c04828_aww = c06785_d.getParticleSettings(this.getClass())) != null && c04828_aww.getEnabled().getValue().booleanValue()) {
            C02797_aCO c02797_aCO = c04828_aww.bkD();
            this.particleAlpha = c02797_aCO.getAlpha();
            f12 = c04828_aww.bkC().floatValue();
        }
        float f13 = (float)(this.prevPosX + (this.posX - this.prevPosX) * (double)f2 - interpPosX);
        float f14 = (float)(this.prevPosY + (this.posY - this.prevPosY) * (double)f2 - interpPosY);
        float f15 = (float)(this.prevPosZ + (this.posZ - this.prevPosZ) * (double)f2 - interpPosZ);
        int n = this.getBrightnessForRender(f2);
        int n2 = n >> 16 & 0xFFFF;
        int n3 = n & 0xFFFF;
        worldRenderer.pos(f13 - f3 * f12 - f6 * f12, f14 - f4 * f12, f15 - f5 * f12 - f7 * f12).tex(f8, f11).color(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha).lightmap(n2, n3).endVertex();
        worldRenderer.pos(f13 - f3 * f12 + f6 * f12, f14 + f4 * f12, f15 - f5 * f12 + f7 * f12).tex(f8, f10).color(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha).lightmap(n2, n3).endVertex();
        worldRenderer.pos(f13 + f3 * f12 + f6 * f12, f14 + f4 * f12, f15 + f5 * f12 + f7 * f12).tex(f9, f10).color(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha).lightmap(n2, n3).endVertex();
        worldRenderer.pos(f13 + f3 * f12 - f6 * f12, f14 - f4 * f12, f15 + f5 * f12 - f7 * f12).tex(f9, f11).color(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha).lightmap(n2, n3).endVertex();
    }

    @Override
    public int getBrightnessForRender(float f2) {
        int n = super.getBrightnessForRender(f2);
        int n2 = 0;
        if (this.worldObj.isBlockLoaded(this.sourcePos)) {
            n2 = this.worldObj.getCombinedLight(this.sourcePos, 0);
        }
        return n == 0 ? n2 : n;
    }

    public static class Factory
    implements IParticleFactory {
        @Override
        public EntityFX getEntityFX(int n, World world, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
            return new EntityDiggingFX(world, d2, d3, d4, d5, d6, d7, Block.getStateById(nArray[0])).func_174845_l();
        }
    }
}

