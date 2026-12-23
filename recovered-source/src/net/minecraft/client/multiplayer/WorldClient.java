/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 */
package net.minecraft.client.multiplayer;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import net.badlion.a.C03688_abV;
import net.badlion.a.C03897_afS;
import net.badlion.a.C05125_db;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.MovingSoundMinecart;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.multiplayer.ChunkProviderClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.particle.EntityFirework;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.profiler.Profiler;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.storage.SaveDataMemoryStorage;
import net.minecraft.world.storage.SaveHandlerMP;
import net.minecraft.world.storage.WorldInfo;

public class WorldClient
extends World {
    private NetHandlerPlayClient sendQueue;
    public ChunkProviderClient clientChunkProvider;
    private final Set<Entity> entityList = Sets.newHashSet();
    private final Set<Entity> entitySpawnQueue = Sets.newHashSet();
    private final HashMap<String, UUID> playerNameToUUID = Maps.newHashMap();
    private final Minecraft mc = Minecraft.getMinecraft();
    private final Set<ChunkCoordIntPair> previousActiveChunkSet = Sets.newHashSet();

    public WorldClient(NetHandlerPlayClient netHandlerPlayClient, WorldSettings worldSettings, int n, EnumDifficulty enumDifficulty, Profiler profiler) {
        super(new SaveHandlerMP(), new WorldInfo(worldSettings, "MpServer"), WorldProvider.getProviderForDimension(n), profiler, true);
        this.sendQueue = netHandlerPlayClient;
        this.getWorldInfo().setDifficulty(enumDifficulty);
        this.setSpawnPoint(new BlockPos(8, 64, 8));
        this.provider.registerWorld(this);
        this.chunkProvider = this.createChunkProvider();
        this.mapStorage = new SaveDataMemoryStorage();
        this.calculateInitialSkylight();
        this.calculateInitialWeather();
    }

    @Override
    public void tick() {
        super.tick();
        this.setTotalWorldTime(this.getTotalWorldTime() + 1L);
        if (this.getGameRules().getBoolean("doDaylightCycle")) {
            this.setWorldTime(this.getWorldTime() + 1L);
        }
        this.theProfiler.startSection("reEntryProcessing");
        for (int i = 0; i < 10 && !this.entitySpawnQueue.isEmpty(); ++i) {
            Entity entity = this.entitySpawnQueue.iterator().next();
            this.entitySpawnQueue.remove(entity);
            if (this.loadedEntityList.contains(entity)) continue;
            if (C05125_db.getInstance().fC().ayx() && entity instanceof EntityPlayer) {
                Iterator iterator = this.playerEntities.iterator();
                while (iterator.hasNext()) {
                    if (iterator.next() != entity) continue;
                    iterator.remove();
                }
            }
            this.spawnEntityInWorld(entity);
        }
        this.theProfiler.endStartSection("chunkCache");
        this.clientChunkProvider.unloadQueuedChunks();
        this.theProfiler.endStartSection("blocks");
        this.updateBlocks();
        this.theProfiler.endSection();
    }

    public void invalidateBlockReceiveRegion(int n, int n2, int n3, int n4, int n5, int n6) {
    }

    @Override
    protected IChunkProvider createChunkProvider() {
        this.clientChunkProvider = new ChunkProviderClient(this);
        return this.clientChunkProvider;
    }

    @Override
    protected void updateBlocks() {
        super.updateBlocks();
        this.previousActiveChunkSet.retainAll(this.activeChunkSet);
        if (this.previousActiveChunkSet.size() == this.activeChunkSet.size()) {
            this.previousActiveChunkSet.clear();
        }
        int n = 0;
        for (ChunkCoordIntPair chunkCoordIntPair : this.activeChunkSet) {
            if (!this.previousActiveChunkSet.add(chunkCoordIntPair)) continue;
            int n2 = chunkCoordIntPair.chunkXPos * 16;
            int n3 = chunkCoordIntPair.chunkZPos * 16;
            this.theProfiler.startSection("getChunk");
            Chunk chunk = this.getChunkFromChunkCoords(chunkCoordIntPair.chunkXPos, chunkCoordIntPair.chunkZPos);
            this.playMoodSoundAndCheckLight(n2, n3, chunk);
            this.theProfiler.endSection();
            if (++n < 10) continue;
            return;
        }
    }

    public void doPreChunk(int n, int n2, boolean bl) {
        if (bl) {
            this.clientChunkProvider.loadChunk(n, n2);
        } else {
            this.clientChunkProvider.unloadChunk(n, n2);
        }
        if (!bl) {
            this.markBlockRangeForRenderUpdate(n * 16, 0, n2 * 16, n * 16 + 15, 256, n2 * 16 + 15);
        }
    }

    @Override
    public boolean spawnEntityInWorld(Entity entity) {
        boolean bl = super.spawnEntityInWorld(entity);
        this.entityList.add(entity);
        if (!bl) {
            this.entitySpawnQueue.add(entity);
        } else if (entity instanceof EntityMinecart) {
            this.mc.getSoundHandler().playSound(new MovingSoundMinecart((EntityMinecart)entity));
        }
        if (entity instanceof AbstractClientPlayer && entity.getUniqueID().version() == 4) {
            this.playerNameToUUID.put(entity.getName(), entity.getUniqueID());
        }
        return bl;
    }

    @Override
    public void removeEntity(Entity entity) {
        C03897_afS c03897_afS = C05125_db.getInstance().fC();
        if (entity instanceof EntityItemFrame && c03897_afS.ayw()) {
            return;
        }
        super.removeEntity(entity);
        this.entityList.remove(entity);
    }

    @Override
    protected void onEntityAdded(Entity entity) {
        super.onEntityAdded(entity);
        if (this.entitySpawnQueue.contains(entity)) {
            this.entitySpawnQueue.remove(entity);
        }
    }

    @Override
    protected void onEntityRemoved(Entity entity) {
        super.onEntityRemoved(entity);
        boolean bl = false;
        if (this.entityList.contains(entity)) {
            if (entity.isEntityAlive()) {
                this.entitySpawnQueue.add(entity);
                bl = true;
            } else {
                this.entityList.remove(entity);
            }
        }
    }

    public void addEntityToWorld(int n, Entity entity) {
        Entity entity2 = this.getEntityByID(n);
        if (entity2 != null) {
            this.removeEntity(entity2);
        }
        this.entityList.add(entity);
        entity.setEntityId(n);
        if (!this.spawnEntityInWorld(entity)) {
            this.entitySpawnQueue.add(entity);
        }
        if (entity instanceof AbstractClientPlayer && entity.getUniqueID().version() == 4) {
            this.playerNameToUUID.put(entity.getName(), entity.getUniqueID());
        }
        this.entitiesById.addKey(n, entity);
    }

    @Override
    public Entity getEntityByID(int n) {
        return n == this.mc.thePlayer.getEntityId() ? this.mc.thePlayer : super.getEntityByID(n);
    }

    public UUID getPlayerUUIDByName(String string) {
        return this.playerNameToUUID.get(string);
    }

    public Entity removeEntityFromWorld(int n) {
        Entity entity = (Entity)this.entitiesById.removeObject(n);
        if (entity != null) {
            this.entityList.remove(entity);
            this.removeEntity(entity);
        }
        return entity;
    }

    public boolean invalidateRegionAndSetBlock(BlockPos blockPos, IBlockState iBlockState) {
        int n = blockPos.getX();
        int n2 = blockPos.getY();
        int n3 = blockPos.getZ();
        this.invalidateBlockReceiveRegion(n, n2, n3, n, n2, n3);
        return super.setBlockState(blockPos, iBlockState, 3);
    }

    @Override
    public void sendQuittingDisconnectingPacket() {
        this.sendQueue.getNetworkManager().closeChannel(new ChatComponentText("Quitting"));
    }

    @Override
    protected void updateWeather() {
    }

    @Override
    protected int getRenderDistanceChunks() {
        return this.mc.gameSettings.renderDistanceChunks;
    }

    public void doVoidFogParticles(int n, int n2, int n3) {
        int n4 = 16;
        Random random = this.rand;
        ItemStack itemStack = this.mc.thePlayer.getHeldItem();
        boolean bl = this.mc.playerController.getCurrentGameType() == WorldSettings.GameType.CREATIVE && itemStack != null && Block.getBlockFromItem(itemStack.getItem()) == Blocks.barrier;
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        for (int i = 0; i < 100; ++i) {
            int n5 = n + random.nextInt(n4) - random.nextInt(n4);
            int n6 = n2 + random.nextInt(n4) - random.nextInt(n4);
            int n7 = n3 + random.nextInt(n4) - random.nextInt(n4);
            mutableBlockPos.set(n5, n6, n7);
            IBlockState iBlockState = this.getBlockState(mutableBlockPos);
            iBlockState.getBlock().randomDisplayTick(this, mutableBlockPos, iBlockState, random);
            if (!bl || iBlockState.getBlock() != Blocks.barrier) continue;
            this.spawnParticle(EnumParticleTypes.BARRIER, (float)n5 + 0.5f, (double)((float)n6 + 0.5f), (double)((float)n7 + 0.5f), 0.0, 0.0, 0.0, new int[0]);
        }
    }

    public void removeAllEntities() {
        int n;
        int n2;
        if (!this.unloadedEntityList.isEmpty()) {
            this.loadedEntityList.removeAll(this.unloadedEntityList);
            for (Entity entity : this.unloadedEntityList) {
                n2 = entity.chunkCoordX;
                n = entity.chunkCoordZ;
                if (entity.addedToChunk && this.isChunkLoaded(n2, n, true)) {
                    this.getChunkFromChunkCoords(n2, n).removeEntity(entity);
                }
                this.onEntityRemoved(entity);
            }
            this.unloadedEntityList.clear();
        }
        for (int i = 0; i < this.loadedEntityList.size(); ++i) {
            Entity entity;
            entity = (Entity)this.loadedEntityList.get(i);
            if (entity.ridingEntity != null) {
                if (!entity.ridingEntity.isDead && entity.ridingEntity.riddenByEntity == entity) continue;
                entity.ridingEntity.riddenByEntity = null;
                entity.ridingEntity = null;
            }
            if (!entity.isDead) continue;
            n2 = entity.chunkCoordX;
            n = entity.chunkCoordZ;
            if (entity.addedToChunk && this.isChunkLoaded(n2, n, true)) {
                this.getChunkFromChunkCoords(n2, n).removeEntity(entity);
            }
            this.loadedEntityList.remove(i--);
            this.onEntityRemoved(entity);
        }
    }

    @Override
    public CrashReportCategory addWorldInfoToCrashReport(CrashReport crashReport) {
        CrashReportCategory crashReportCategory = super.addWorldInfoToCrashReport(crashReport);
        crashReportCategory.addCrashSectionCallable("Forced entities", new Callable<String>(){

            @Override
            public String call() {
                return WorldClient.this.entityList.size() + " total; " + WorldClient.this.entityList.toString();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.call();
            }
        });
        crashReportCategory.addCrashSectionCallable("Retry entities", new Callable<String>(){

            @Override
            public String call() {
                return WorldClient.this.entitySpawnQueue.size() + " total; " + WorldClient.this.entitySpawnQueue.toString();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.call();
            }
        });
        crashReportCategory.addCrashSectionCallable("Server brand", new Callable<String>(){

            @Override
            public String call() {
                return ((WorldClient)WorldClient.this).mc.thePlayer.getClientBrand();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.call();
            }
        });
        crashReportCategory.addCrashSectionCallable("Server type", new Callable<String>(){

            @Override
            public String call() {
                return WorldClient.this.mc.getIntegratedServer() == null ? "Non-integrated multiplayer server" : "Integrated singleplayer server";
            }

            @Override
            public /* synthetic */ Object call() {
                return this.call();
            }
        });
        return crashReportCategory;
    }

    public void playSoundAtPos(BlockPos blockPos, String string, float f2, float f3, boolean bl) {
        this.playSound((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5, string, f2, f3, bl);
    }

    @Override
    public void playSound(double d2, double d3, double d4, String string, float f2, float f3, boolean bl) {
        double d5 = this.mc.getRenderViewEntity().getDistanceSq(d2, d3, d4);
        PositionedSoundRecord positionedSoundRecord = new PositionedSoundRecord(new ResourceLocation(string), f2, f3, (float)d2, (float)d3, (float)d4);
        if (bl && d5 > 100.0) {
            double d6 = Math.sqrt(d5) / 40.0;
            this.mc.getSoundHandler().playDelayedSound(positionedSoundRecord, (int)(d6 * 20.0));
        } else {
            this.mc.getSoundHandler().playSound(positionedSoundRecord);
        }
    }

    @Override
    public void makeFireworks(double d2, double d3, double d4, double d5, double d6, double d7, NBTTagCompound nBTTagCompound) {
        this.mc.effectRenderer.addEffect(new EntityFirework.StarterFX(this, d2, d3, d4, d5, d6, d7, this.mc.effectRenderer, nBTTagCompound));
    }

    public void setWorldScoreboard(Scoreboard scoreboard) {
        this.worldScoreboard = scoreboard;
    }

    @Override
    public void setWorldTime(long l) {
        if (l < 0L) {
            l = -l;
            this.getGameRules().setOrCreateGameRule("doDaylightCycle", "false");
        } else {
            this.getGameRules().setOrCreateGameRule("doDaylightCycle", "true");
        }
        super.setWorldTime(l);
    }

    @Override
    public float getRainStrength(float f2) {
        C03688_abV c03688_abV = C05125_db.getInstance().getWrapper().getActiveModProfile().getWeatherChanger();
        if (c03688_abV.isEnabled()) {
            return c03688_abV.asq();
        }
        return super.getRainStrength(f2);
    }

    @Override
    public float getThunderStrength(float f2) {
        C03688_abV c03688_abV = C05125_db.getInstance().getWrapper().getActiveModProfile().getWeatherChanger();
        if (c03688_abV.isEnabled()) {
            return c03688_abV.ast();
        }
        return super.getThunderStrength(f2);
    }

    @Override
    public void updateEntities() {
        C03688_abV c03688_abV = C05125_db.getInstance().getWrapper().getActiveModProfile().getWeatherChanger();
        if (c03688_abV.asr() && this.playerEntities.size() > 0) {
            EntityPlayer entityPlayer = (EntityPlayer)this.playerEntities.get(0);
            if (Math.random() < 0.002 * (double)c03688_abV.asu()) {
                double[] dArray = c03688_abV.asw();
                dArray[0] = dArray[0] + entityPlayer.posX;
                dArray[1] = dArray[1] + entityPlayer.posY;
                dArray[2] = dArray[2] + entityPlayer.posZ;
                this.addWeatherEffect(new EntityLightningBolt(this, dArray[0], dArray[1], dArray[2]));
                if (c03688_abV.ass()) {
                    this.playSound(dArray[0], dArray[1], dArray[2], "ambient.weather.thunder", 10000.0f, 0.8f + this.rand.nextFloat() * 0.2f, false);
                    this.playSound(dArray[0], dArray[1], dArray[2], "random.explode", 2.0f, 0.5f + this.rand.nextFloat() * 0.2f, false);
                }
            }
        }
        super.updateEntities();
    }
}

