/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  javax.annotation.Nullable
 */
package net.minecraft.client.particle;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.annotation.Nullable;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C03463_aOs;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.a.C05249_ft;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.C06972_bE;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.particle.Barrier;
import net.minecraft.client.particle.EntityAuraFX;
import net.minecraft.client.particle.EntityBlockDustFX;
import net.minecraft.client.particle.EntityBreakingFX;
import net.minecraft.client.particle.EntityBubbleFX;
import net.minecraft.client.particle.EntityCloudFX;
import net.minecraft.client.particle.EntityCrit2FX;
import net.minecraft.client.particle.EntityCritFX;
import net.minecraft.client.particle.EntityDiggingFX;
import net.minecraft.client.particle.EntityDropParticleFX;
import net.minecraft.client.particle.EntityEnchantmentTableParticleFX;
import net.minecraft.client.particle.EntityExplodeFX;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.EntityFirework;
import net.minecraft.client.particle.EntityFishWakeFX;
import net.minecraft.client.particle.EntityFlameFX;
import net.minecraft.client.particle.EntityFootStepFX;
import net.minecraft.client.particle.EntityHeartFX;
import net.minecraft.client.particle.EntityHugeExplodeFX;
import net.minecraft.client.particle.EntityLargeExplodeFX;
import net.minecraft.client.particle.EntityLavaFX;
import net.minecraft.client.particle.EntityNoteFX;
import net.minecraft.client.particle.EntityParticleEmitter;
import net.minecraft.client.particle.EntityPortalFX;
import net.minecraft.client.particle.EntityRainFX;
import net.minecraft.client.particle.EntityReddustFX;
import net.minecraft.client.particle.EntitySmokeFX;
import net.minecraft.client.particle.EntitySnowShovelFX;
import net.minecraft.client.particle.EntitySpellParticleFX;
import net.minecraft.client.particle.EntitySplashFX;
import net.minecraft.client.particle.EntitySuspendFX;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.client.particle.MobAppearance;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class EffectRenderer {
    private static final ResourceLocation particleTextures = new ResourceLocation("textures/particle/particles.png");
    protected World worldObj;
    public List<EntityFX>[][] fxLayers = new List[4][];
    private List<EntityParticleEmitter> particleEmitters = new CopyOnWriteArrayList<EntityParticleEmitter>();
    private TextureManager renderer;
    private Random rand = new Random();
    private Map<Integer, IParticleFactory> particleTypes = Maps.newHashMap();
    private static final Map<C03456_aOl, EnumParticleTypes> particleConvert = new HashMap<C03456_aOl, EnumParticleTypes>();

    public EffectRenderer(World world, TextureManager textureManager) {
        this.worldObj = world;
        this.renderer = textureManager;
        for (int i = 0; i < 4; ++i) {
            this.fxLayers[i] = new List[2];
            for (int j = 0; j < 2; ++j) {
                this.fxLayers[i][j] = Lists.newArrayList();
            }
        }
        this.registerVanillaParticles();
    }

    private void registerVanillaParticles() {
        this.registerParticle(EnumParticleTypes.EXPLOSION_NORMAL.getParticleID(), new EntityExplodeFX.Factory());
        this.registerParticle(EnumParticleTypes.WATER_BUBBLE.getParticleID(), new EntityBubbleFX.Factory());
        this.registerParticle(EnumParticleTypes.WATER_SPLASH.getParticleID(), new EntitySplashFX.Factory());
        this.registerParticle(EnumParticleTypes.WATER_WAKE.getParticleID(), new EntityFishWakeFX.Factory());
        this.registerParticle(EnumParticleTypes.WATER_DROP.getParticleID(), new EntityRainFX.Factory());
        this.registerParticle(EnumParticleTypes.SUSPENDED.getParticleID(), new EntitySuspendFX.Factory());
        this.registerParticle(EnumParticleTypes.SUSPENDED_DEPTH.getParticleID(), new EntityAuraFX.Factory());
        this.registerParticle(EnumParticleTypes.CRIT.getParticleID(), new EntityCrit2FX.Factory());
        this.registerParticle(EnumParticleTypes.CRIT_MAGIC.getParticleID(), new EntityCrit2FX.MagicFactory());
        this.registerParticle(EnumParticleTypes.SMOKE_NORMAL.getParticleID(), new EntitySmokeFX.Factory());
        this.registerParticle(EnumParticleTypes.SMOKE_LARGE.getParticleID(), new EntityCritFX.Factory());
        this.registerParticle(EnumParticleTypes.SPELL.getParticleID(), new EntitySpellParticleFX.Factory());
        this.registerParticle(EnumParticleTypes.SPELL_INSTANT.getParticleID(), new EntitySpellParticleFX.InstantFactory());
        this.registerParticle(EnumParticleTypes.SPELL_MOB.getParticleID(), new EntitySpellParticleFX.MobFactory());
        this.registerParticle(EnumParticleTypes.SPELL_MOB_AMBIENT.getParticleID(), new EntitySpellParticleFX.AmbientMobFactory());
        this.registerParticle(EnumParticleTypes.SPELL_WITCH.getParticleID(), new EntitySpellParticleFX.WitchFactory());
        this.registerParticle(EnumParticleTypes.DRIP_WATER.getParticleID(), new EntityDropParticleFX.WaterFactory());
        this.registerParticle(EnumParticleTypes.DRIP_LAVA.getParticleID(), new EntityDropParticleFX.LavaFactory());
        this.registerParticle(EnumParticleTypes.VILLAGER_ANGRY.getParticleID(), new EntityHeartFX.AngryVillagerFactory());
        this.registerParticle(EnumParticleTypes.VILLAGER_HAPPY.getParticleID(), new EntityAuraFX.HappyVillagerFactory());
        this.registerParticle(EnumParticleTypes.TOWN_AURA.getParticleID(), new EntityAuraFX.Factory());
        this.registerParticle(EnumParticleTypes.NOTE.getParticleID(), new EntityNoteFX.Factory());
        this.registerParticle(EnumParticleTypes.PORTAL.getParticleID(), new EntityPortalFX.Factory());
        this.registerParticle(EnumParticleTypes.ENCHANTMENT_TABLE.getParticleID(), new EntityEnchantmentTableParticleFX.EnchantmentTable());
        this.registerParticle(EnumParticleTypes.FLAME.getParticleID(), new EntityFlameFX.Factory());
        this.registerParticle(EnumParticleTypes.LAVA.getParticleID(), new EntityLavaFX.Factory());
        this.registerParticle(EnumParticleTypes.FOOTSTEP.getParticleID(), new EntityFootStepFX.Factory());
        this.registerParticle(EnumParticleTypes.CLOUD.getParticleID(), new EntityCloudFX.Factory());
        this.registerParticle(EnumParticleTypes.REDSTONE.getParticleID(), new EntityReddustFX.Factory());
        this.registerParticle(EnumParticleTypes.SNOWBALL.getParticleID(), new EntityBreakingFX.SnowballFactory());
        this.registerParticle(EnumParticleTypes.SNOW_SHOVEL.getParticleID(), new EntitySnowShovelFX.Factory());
        this.registerParticle(EnumParticleTypes.SLIME.getParticleID(), new EntityBreakingFX.SlimeFactory());
        this.registerParticle(EnumParticleTypes.HEART.getParticleID(), new EntityHeartFX.Factory());
        this.registerParticle(EnumParticleTypes.BARRIER.getParticleID(), new Barrier.Factory());
        this.registerParticle(EnumParticleTypes.ITEM_CRACK.getParticleID(), new EntityBreakingFX.Factory());
        this.registerParticle(EnumParticleTypes.BLOCK_CRACK.getParticleID(), new EntityDiggingFX.Factory());
        this.registerParticle(EnumParticleTypes.BLOCK_DUST.getParticleID(), new EntityBlockDustFX.Factory());
        this.registerParticle(EnumParticleTypes.EXPLOSION_HUGE.getParticleID(), new EntityHugeExplodeFX.Factory());
        this.registerParticle(EnumParticleTypes.EXPLOSION_LARGE.getParticleID(), new EntityLargeExplodeFX.Factory());
        this.registerParticle(EnumParticleTypes.FIREWORKS_SPARK.getParticleID(), new EntityFirework.Factory());
        this.registerParticle(EnumParticleTypes.MOB_APPEARANCE.getParticleID(), new MobAppearance.Factory());
    }

    public void registerParticle(int n, IParticleFactory iParticleFactory) {
        this.particleTypes.put(n, iParticleFactory);
    }

    public void emitParticleAtEntity(Entity entity, EnumParticleTypes enumParticleTypes) {
        this.particleEmitters.add(new EntityParticleEmitter(this.worldObj, entity, enumParticleTypes));
    }

    public EntityFX spawnEffectParticle(int n, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
        EntityFX entityFX;
        IParticleFactory iParticleFactory = this.particleTypes.get(n);
        if (iParticleFactory != null && (entityFX = iParticleFactory.getEntityFX(n, this.worldObj, d2, d3, d4, d5, d6, d7, nArray)) != null) {
            C05249_ft c05249_ft = new C05249_ft(d2, d3, d4, d5, d6, d7, entityFX.getBadlionEntity());
            Wrapper.getInstance().getActiveModProfile().passEvent(c05249_ft);
            this.addEffect(entityFX);
            return entityFX;
        }
        return null;
    }

    public void addEffect(EntityFX entityFX) {
        int n;
        if (C04083_ait.bhz.aGr()) {
            C04083_ait.bhz.b(new C03463_aOs(entityFX));
        }
        int n2 = entityFX.getFXLayer();
        int n3 = n = entityFX.getAlpha() != 1.0f ? 0 : 1;
        if (this.fxLayers[n2][n].size() >= 4000) {
            this.fxLayers[n2][n].remove(0);
        }
        this.fxLayers[n2][n].add(entityFX);
    }

    public void updateEffects() {
        for (int i = 0; i < 4; ++i) {
            this.updateEffectLayer(i);
        }
        ArrayList arrayList = Lists.newArrayList();
        for (EntityParticleEmitter entityParticleEmitter : this.particleEmitters) {
            entityParticleEmitter.onUpdate();
            if (!entityParticleEmitter.isDead) continue;
            arrayList.add(entityParticleEmitter);
        }
        this.particleEmitters.removeAll(arrayList);
    }

    private void updateEffectLayer(int n) {
        for (int i = 0; i < 2; ++i) {
            this.updateEffectAlphaLayer(this.fxLayers[n][i]);
        }
    }

    private void updateEffectAlphaLayer(List<EntityFX> list) {
        int n;
        ArrayList arrayList = Lists.newArrayList();
        for (n = 0; n < list.size(); ++n) {
            EntityFX entityFX = list.get(n);
            this.tickParticle(entityFX);
            if (!entityFX.isDead) continue;
            arrayList.add(n);
        }
        if (!arrayList.isEmpty()) {
            for (n = arrayList.size() - 1; n >= 0; --n) {
                int n2 = (Integer)arrayList.get(n);
                list.remove(n2);
            }
        }
    }

    private void tickParticle(final EntityFX entityFX) {
        try {
            entityFX.onUpdate();
        }
        catch (Throwable throwable) {
            CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Ticking Particle");
            CrashReportCategory crashReportCategory = crashReport.makeCategory("Particle being ticked");
            final int n = entityFX.getFXLayer();
            crashReportCategory.addCrashSectionCallable("Particle", new Callable<String>(){

                @Override
                public String call() {
                    return entityFX.toString();
                }

                @Override
                public /* synthetic */ Object call() {
                    return this.call();
                }
            });
            crashReportCategory.addCrashSectionCallable("Particle Type", new Callable<String>(){

                @Override
                public String call() {
                    return n == 0 ? "MISC_TEXTURE" : (n == 1 ? "TERRAIN_TEXTURE" : (n == 3 ? "ENTITY_PARTICLE_TEXTURE" : "Unknown - " + n));
                }

                @Override
                public /* synthetic */ Object call() {
                    return this.call();
                }
            });
            throw new ReportedException(crashReport);
        }
    }

    public void renderParticles(Entity entity, float f2) {
        float f3 = ActiveRenderInfo.getRotationX();
        float f4 = ActiveRenderInfo.getRotationZ();
        float f5 = ActiveRenderInfo.getRotationYZ();
        float f6 = ActiveRenderInfo.getRotationXY();
        float f7 = ActiveRenderInfo.getRotationXZ();
        EntityFX.interpPosX = entity.lastTickPosX + (entity.posX - entity.lastTickPosX) * (double)f2;
        EntityFX.interpPosY = entity.lastTickPosY + (entity.posY - entity.lastTickPosY) * (double)f2;
        EntityFX.interpPosZ = entity.lastTickPosZ + (entity.posZ - entity.lastTickPosZ) * (double)f2;
        GlStateManager.enableBlend();
        GlStateManager.blendFunc(770, 771);
        GlStateManager.alphaFunc(516, 0.003921569f);
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 2; ++j) {
                if (this.fxLayers[i][j].isEmpty()) continue;
                switch (j) {
                    case 0: {
                        GlStateManager.depthMask(false);
                        break;
                    }
                    case 1: {
                        GlStateManager.depthMask(true);
                    }
                }
                switch (i) {
                    default: {
                        this.renderer.bindTexture(particleTextures);
                        break;
                    }
                    case 1: {
                        this.renderer.bindTexture(TextureMap.locationBlocksTexture);
                    }
                }
                GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                Tessellator tessellator = Tessellator.getInstance();
                WorldRenderer worldRenderer = tessellator.getWorldRenderer();
                worldRenderer.begin(7, DefaultVertexFormats.PARTICLE_POSITION_TEX_COLOR_LMAP);
                C06972_bE.Q(worldRenderer);
                ArrayList<EntityFX> arrayList = new ArrayList<EntityFX>();
                for (int k = 0; k < this.fxLayers[i][j].size(); ++k) {
                    final EntityFX entityFX = this.fxLayers[i][j].get(k);
                    if (entityFX == null) continue;
                    if (C05125_db.ju.a(entityFX.getBadlionEntity())) {
                        arrayList.add(entityFX);
                        continue;
                    }
                    try {
                        entityFX.renderParticle(worldRenderer, entity, f2, f3, f7, f4, f5, f6);
                        continue;
                    }
                    catch (Throwable throwable) {
                        CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Rendering Particle");
                        CrashReportCategory crashReportCategory = crashReport.makeCategory("Particle being rendered");
                        crashReportCategory.addCrashSectionCallable("Particle", new Callable<String>(){

                            @Override
                            public String call() {
                                return entityFX.toString();
                            }

                            @Override
                            public /* synthetic */ Object call() {
                                return this.call();
                            }
                        });
                        final int n = i;
                        crashReportCategory.addCrashSectionCallable("Particle Type", new Callable<String>(){

                            @Override
                            public String call() {
                                return n == 0 ? "MISC_TEXTURE" : (n == 1 ? "TERRAIN_TEXTURE" : (n == 3 ? "ENTITY_PARTICLE_TEXTURE" : "Unknown - " + n));
                            }

                            @Override
                            public /* synthetic */ Object call() {
                                return this.call();
                            }
                        });
                        throw new ReportedException(crashReport);
                    }
                }
                C06972_bE.bCz();
                tessellator.draw();
                if (arrayList.isEmpty()) continue;
                C05125_db.ju.LL();
                GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                worldRenderer.begin(7, DefaultVertexFormats.PARTICLE_POSITION_TEX_COLOR_LMAP);
                C06972_bE.Q(worldRenderer);
                for (final EntityFX entityFX : arrayList) {
                    entityFX.renderParticle(worldRenderer, entity, f2, f3, f7, f4, f5, f6);
                }
                C06972_bE.bCz();
                tessellator.draw();
                C05125_db.ju.LM();
            }
        }
        GlStateManager.depthMask(true);
        GlStateManager.disableBlend();
        GlStateManager.alphaFunc(516, 0.1f);
    }

    public void renderLitParticles(Entity entity, float f2) {
        float f3 = (float)Math.PI / 180;
        float f4 = MathHelper.cos(entity.rotationYaw * ((float)Math.PI / 180));
        float f5 = MathHelper.sin(entity.rotationYaw * ((float)Math.PI / 180));
        float f6 = -f5 * MathHelper.sin(entity.rotationPitch * ((float)Math.PI / 180));
        float f7 = f4 * MathHelper.sin(entity.rotationPitch * ((float)Math.PI / 180));
        float f8 = MathHelper.cos(entity.rotationPitch * ((float)Math.PI / 180));
        for (int i = 0; i < 2; ++i) {
            List<EntityFX> list = this.fxLayers[3][i];
            if (list.isEmpty()) continue;
            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer worldRenderer = tessellator.getWorldRenderer();
            for (int j = 0; j < list.size(); ++j) {
                EntityFX entityFX = list.get(j);
                entityFX.renderParticle(worldRenderer, entity, f2, f4, f8, f5, f6, f7);
            }
        }
    }

    public void clearEffects(World world) {
        this.worldObj = world;
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < 2; ++j) {
                this.fxLayers[i][j].clear();
            }
        }
        this.particleEmitters.clear();
    }

    public void addBlockDestroyEffects(BlockPos blockPos, IBlockState iBlockState) {
        if (!Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getBlockHarvestParticles().booleanValue()) {
            return;
        }
        if (iBlockState.getBlock().getMaterial() != Material.air) {
            iBlockState = iBlockState.getBlock().getActualState(iBlockState, this.worldObj, blockPos);
            int n = 4;
            for (int i = 0; i < n; ++i) {
                for (int j = 0; j < n; ++j) {
                    for (int k = 0; k < n; ++k) {
                        double d2 = (double)blockPos.getX() + ((double)i + 0.5) / (double)n;
                        double d3 = (double)blockPos.getY() + ((double)j + 0.5) / (double)n;
                        double d4 = (double)blockPos.getZ() + ((double)k + 0.5) / (double)n;
                        this.addEffect(new EntityDiggingFX(this.worldObj, d2, d3, d4, d2 - (double)blockPos.getX() - 0.5, d3 - (double)blockPos.getY() - 0.5, d4 - (double)blockPos.getZ() - 0.5, iBlockState).setBlockPos(blockPos));
                    }
                }
            }
        }
    }

    public void addBlockHitEffects(BlockPos blockPos, EnumFacing enumFacing) {
        if (!Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getBlockHarvestParticles().booleanValue()) {
            return;
        }
        IBlockState iBlockState = this.worldObj.getBlockState(blockPos);
        Block block = iBlockState.getBlock();
        if (block.getRenderType() != -1) {
            int n = blockPos.getX();
            int n2 = blockPos.getY();
            int n3 = blockPos.getZ();
            float f2 = 0.1f;
            double d2 = (double)n + this.rand.nextDouble() * (block.getBlockBoundsMaxX() - block.getBlockBoundsMinX() - (double)(f2 * 2.0f)) + (double)f2 + block.getBlockBoundsMinX();
            double d3 = (double)n2 + this.rand.nextDouble() * (block.getBlockBoundsMaxY() - block.getBlockBoundsMinY() - (double)(f2 * 2.0f)) + (double)f2 + block.getBlockBoundsMinY();
            double d4 = (double)n3 + this.rand.nextDouble() * (block.getBlockBoundsMaxZ() - block.getBlockBoundsMinZ() - (double)(f2 * 2.0f)) + (double)f2 + block.getBlockBoundsMinZ();
            if (enumFacing == EnumFacing.DOWN) {
                d3 = (double)n2 + block.getBlockBoundsMinY() - (double)f2;
            }
            if (enumFacing == EnumFacing.UP) {
                d3 = (double)n2 + block.getBlockBoundsMaxY() + (double)f2;
            }
            if (enumFacing == EnumFacing.NORTH) {
                d4 = (double)n3 + block.getBlockBoundsMinZ() - (double)f2;
            }
            if (enumFacing == EnumFacing.SOUTH) {
                d4 = (double)n3 + block.getBlockBoundsMaxZ() + (double)f2;
            }
            if (enumFacing == EnumFacing.WEST) {
                d2 = (double)n + block.getBlockBoundsMinX() - (double)f2;
            }
            if (enumFacing == EnumFacing.EAST) {
                d2 = (double)n + block.getBlockBoundsMaxX() + (double)f2;
            }
            this.addEffect(new EntityDiggingFX(this.worldObj, d2, d3, d4, 0.0, 0.0, 0.0, iBlockState).setBlockPos(blockPos).multiplyVelocity(0.2f).multipleParticleScaleBy(0.6f));
        }
    }

    public void moveToAlphaLayer(EntityFX entityFX) {
        this.moveToLayer(entityFX, 1, 0);
    }

    public void moveToNoAlphaLayer(EntityFX entityFX) {
        this.moveToLayer(entityFX, 0, 1);
    }

    private void moveToLayer(EntityFX entityFX, int n, int n2) {
        for (int i = 0; i < 4; ++i) {
            if (!this.fxLayers[i][n].contains(entityFX)) continue;
            this.fxLayers[i][n].remove(entityFX);
            this.fxLayers[i][n2].add(entityFX);
        }
    }

    public String getStatistics() {
        int n = 0;
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < 2; ++j) {
                n += this.fxLayers[i][j].size();
            }
        }
        return "" + n;
    }

    @Nullable
    public static EnumParticleTypes getParticle(C03456_aOl c03456_aOl) {
        return particleConvert.get((Object)c03456_aOl);
    }

    static {
        particleConvert.put(C03456_aOl.WATER_DROP, EnumParticleTypes.WATER_DROP);
        particleConvert.put(C03456_aOl.WATER_BUBBLE, EnumParticleTypes.WATER_BUBBLE);
        particleConvert.put(C03456_aOl.SPELL_MOB, EnumParticleTypes.SPELL_MOB);
        particleConvert.put(C03456_aOl.EXPLODE, EnumParticleTypes.EXPLOSION_NORMAL);
        particleConvert.put(C03456_aOl.SMOKE, EnumParticleTypes.SMOKE_NORMAL);
        particleConvert.put(C03456_aOl.SNOW_PUFF, EnumParticleTypes.SNOWBALL);
        particleConvert.put(C03456_aOl.FLAME, EnumParticleTypes.FLAME);
        particleConvert.put(C03456_aOl.CLOUD, EnumParticleTypes.CLOUD);
        particleConvert.put(C03456_aOl.NOTE, EnumParticleTypes.NOTE);
        particleConvert.put(C03456_aOl.HEART, EnumParticleTypes.HEART);
        particleConvert.put(C03456_aOl.VILLAGER_ANGRY, EnumParticleTypes.VILLAGER_ANGRY);
        particleConvert.put(C03456_aOl.VILLAGER_HAPPY, EnumParticleTypes.VILLAGER_HAPPY);
        particleConvert.put(C03456_aOl.CRIT, EnumParticleTypes.CRIT);
        particleConvert.put(C03456_aOl.CRIT_ENCHANT, EnumParticleTypes.CRIT_MAGIC);
        particleConvert.put(C03456_aOl.ENCHANT_GLYPHS, EnumParticleTypes.ENCHANTMENT_TABLE);
    }
}

