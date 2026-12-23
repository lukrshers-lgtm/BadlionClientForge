/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Queues
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.world.chunk;

import com.google.common.base.Predicate;
import com.google.common.collect.Maps;
import com.google.common.collect.Queues;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.badlion.a.C02039_O;
import net.badlion.a.C03532_aQH;
import net.badlion.a.C05125_db;
import net.badlion.a.C05172_eV;
import net.badlion.a.C05176_eZ;
import net.badlion.client.Wrapper;
import net.minecraft.block.Block;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ClassInheritanceMultiMap;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ReportedException;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManager;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.chunk.NibbleArray;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.world.gen.ChunkProviderDebug;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Chunk {
    private static final Logger logger = LogManager.getLogger();
    private final ExtendedBlockStorage[] storageArrays;
    private final byte[] blockBiomeArray;
    private final int[] precipitationHeightMap;
    private final boolean[] updateSkylightColumns;
    private boolean isChunkLoaded;
    private final World worldObj;
    private final int[] heightMap;
    public final int xPosition;
    public final int zPosition;
    private boolean isGapLightingUpdated;
    private final Map<BlockPos, TileEntity> chunkTileEntityMap;
    private final ClassInheritanceMultiMap<Entity>[] entityLists;
    private boolean isTerrainPopulated;
    private boolean isLightPopulated;
    private boolean field_150815_m;
    private boolean isModified;
    public boolean hasEntities;
    private long lastSaveTime;
    private int heightMapMinimum;
    private long inhabitedTime;
    private int queuedLightChecks = 4096;
    private ConcurrentLinkedQueue<BlockPos> tileEntityPosQueue;
    private final BlockPos.MutableBlockPos relightPos = new BlockPos.MutableBlockPos();

    public Chunk(World world, int n, int n2) {
        this.storageArrays = new ExtendedBlockStorage[16];
        this.blockBiomeArray = new byte[256];
        this.precipitationHeightMap = new int[256];
        this.updateSkylightColumns = new boolean[256];
        this.chunkTileEntityMap = Maps.newHashMap();
        this.tileEntityPosQueue = Queues.newConcurrentLinkedQueue();
        this.entityLists = new ClassInheritanceMultiMap[16];
        this.worldObj = world;
        this.xPosition = n;
        this.zPosition = n2;
        this.heightMap = new int[256];
        for (int i = 0; i < this.entityLists.length; ++i) {
            this.entityLists[i] = new ClassInheritanceMultiMap<Entity>(Entity.class);
        }
        Arrays.fill(this.precipitationHeightMap, -999);
        Arrays.fill(this.blockBiomeArray, (byte)-1);
    }

    public Chunk(World world, ChunkPrimer chunkPrimer, int n, int n2) {
        this(world, n, n2);
        int n3 = 256;
        boolean bl = !world.provider.getHasNoSky();
        for (int i = 0; i < 16; ++i) {
            for (int j = 0; j < 16; ++j) {
                for (int k = 0; k < n3; ++k) {
                    int n4 = i * n3 * 16 | j * n3 | k;
                    IBlockState iBlockState = chunkPrimer.getBlockState(n4);
                    if (iBlockState.getBlock().getMaterial() == Material.air) continue;
                    int n5 = k >> 4;
                    if (this.storageArrays[n5] == null) {
                        this.storageArrays[n5] = new ExtendedBlockStorage(n5 << 4, bl);
                    }
                    this.storageArrays[n5].set(i, k & 0xF, j, iBlockState);
                }
            }
        }
    }

    public boolean isAtLocation(int n, int n2) {
        return n == this.xPosition && n2 == this.zPosition;
    }

    public int getHeight(BlockPos blockPos) {
        return this.getHeightValue(blockPos.getX() & 0xF, blockPos.getZ() & 0xF);
    }

    public int getHeightValue(int n, int n2) {
        return this.heightMap[n2 << 4 | n];
    }

    public int getTopFilledSegment() {
        for (int i = this.storageArrays.length - 1; i >= 0; --i) {
            if (this.storageArrays[i] == null) continue;
            return this.storageArrays[i].getYLocation();
        }
        return 0;
    }

    public ExtendedBlockStorage[] getBlockStorageArray() {
        return this.storageArrays;
    }

    protected void generateHeightMap() {
        int n = this.getTopFilledSegment();
        this.heightMapMinimum = Integer.MAX_VALUE;
        for (int i = 0; i < 16; ++i) {
            block1: for (int j = 0; j < 16; ++j) {
                this.precipitationHeightMap[i + (j << 4)] = -999;
                for (int k = n + 16; k > 0; --k) {
                    Block block = this.getBlock0(i, k - 1, j);
                    if (block.getLightOpacity() == 0) continue;
                    this.heightMap[j << 4 | i] = k;
                    if (k >= this.heightMapMinimum) continue block1;
                    this.heightMapMinimum = k;
                    continue block1;
                }
            }
        }
        this.isModified = true;
        C02039_O.a(this);
    }

    public void generateSkylightMap() {
        int n = this.getTopFilledSegment();
        this.heightMapMinimum = Integer.MAX_VALUE;
        BlockPos.MutableBlockPos mutableBlockPos = C03532_aQH.av(0, 0, 0);
        for (int i = 0; i < 16; ++i) {
            for (int j = 0; j < 16; ++j) {
                int n2;
                this.precipitationHeightMap[i + (j << 4)] = -999;
                for (n2 = n + 16; n2 > 0; --n2) {
                    if (this.getBlockLightOpacity(i, n2 - 1, j) == 0) continue;
                    this.heightMap[j << 4 | i] = n2;
                    if (n2 >= this.heightMapMinimum) break;
                    this.heightMapMinimum = n2;
                    break;
                }
                if (this.worldObj.provider.getHasNoSky()) continue;
                n2 = 15;
                int n3 = n + 16 - 1;
                do {
                    ExtendedBlockStorage extendedBlockStorage;
                    int n4;
                    if ((n4 = this.getBlockLightOpacity(i, n3, j)) == 0 && n2 != 15) {
                        n4 = 1;
                    }
                    if ((n2 -= n4) <= 0 || (extendedBlockStorage = this.storageArrays[n3 >> 4]) == null) continue;
                    extendedBlockStorage.setExtSkylightValue(i, n3 & 0xF, j, n2);
                    this.worldObj.notifyLightSet(mutableBlockPos.set((this.xPosition << 4) + i, n3, (this.zPosition << 4) + j));
                } while (--n3 > 0 && n2 > 0);
            }
        }
        this.isModified = true;
    }

    private void propagateSkylightOcclusion(int n, int n2) {
        this.updateSkylightColumns[n + n2 * 16] = true;
        this.isGapLightingUpdated = true;
    }

    private void recheckGaps(boolean bl) {
        if (Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getSmoothLightning().isFalse()) {
            this.recheckGapsInternal(bl);
            return;
        }
        this.worldObj.lightingExecutor.a(bl, this);
    }

    public void recheckGapsInternal(boolean bl) {
        this.worldObj.theProfiler.startSection("recheckGaps");
        if (this.worldObj.isAreaLoaded(new BlockPos(this.xPosition * 16 + 8, 0, this.zPosition * 16 + 8), 16)) {
            for (int i = 0; i < 16; ++i) {
                for (int j = 0; j < 16; ++j) {
                    if (!this.updateSkylightColumns[i + j * 16]) continue;
                    this.updateSkylightColumns[i + j * 16] = false;
                    int n = this.getHeightValue(i, j);
                    int n2 = this.xPosition * 16 + i;
                    int n3 = this.zPosition * 16 + j;
                    int n4 = Integer.MAX_VALUE;
                    for (EnumFacing enumFacing : EnumFacing.Plane.HORIZONTAL) {
                        n4 = Math.min(n4, this.worldObj.getChunksLowestHorizon(n2 + enumFacing.getFrontOffsetX(), n3 + enumFacing.getFrontOffsetZ()));
                    }
                    this.checkSkylightNeighborHeight(n2, n3, n4);
                    for (EnumFacing enumFacing : EnumFacing.Plane.HORIZONTAL) {
                        this.checkSkylightNeighborHeight(n2 + enumFacing.getFrontOffsetX(), n3 + enumFacing.getFrontOffsetZ(), n);
                    }
                    if (!bl) continue;
                    this.worldObj.theProfiler.endSection();
                    return;
                }
            }
            this.isGapLightingUpdated = false;
        }
        this.worldObj.theProfiler.endSection();
    }

    private void checkSkylightNeighborHeight(int n, int n2, int n3) {
        int n4 = this.worldObj.getHeight(new BlockPos(n, 0, n2)).getY();
        if (n4 > n3) {
            this.updateSkylightNeighborHeight(n, n2, n3, n4 + 1);
        } else if (n4 < n3) {
            this.updateSkylightNeighborHeight(n, n2, n4, n3 + 1);
        }
    }

    private void updateSkylightNeighborHeight(int n, int n2, int n3, int n4) {
        if (n4 > n3 && this.worldObj.isAreaLoaded(new BlockPos(n, 0, n2), 16)) {
            for (int i = n3; i < n4; ++i) {
                this.worldObj.checkLightFor(EnumSkyBlock.SKY, new BlockPos(n, i, n2));
            }
            this.isModified = true;
        }
    }

    private void relightBlock(int n, int n2, int n3) {
        int n4;
        int n5 = n4 = this.heightMap[n3 << 4 | n] & 0xFF;
        if (n2 > n4) {
            n5 = n2;
        }
        while (n5 > 0 && this.getBlockLightOpacity(n, n5 - 1, n3) == 0) {
            --n5;
        }
        if (n5 != n4) {
            int n6;
            this.worldObj.markBlocksDirtyVertical(n + this.xPosition * 16, n3 + this.zPosition * 16, n5, n4);
            this.heightMap[n3 << 4 | n] = n5;
            int n7 = this.xPosition * 16 + n;
            int n8 = this.zPosition * 16 + n3;
            if (!this.worldObj.provider.getHasNoSky()) {
                ExtendedBlockStorage extendedBlockStorage;
                if (n5 < n4) {
                    for (n6 = n5; n6 < n4; ++n6) {
                        extendedBlockStorage = this.storageArrays[n6 >> 4];
                        if (extendedBlockStorage == null) continue;
                        extendedBlockStorage.setExtSkylightValue(n, n6 & 0xF, n3, 15);
                        this.worldObj.notifyLightSet(new BlockPos((this.xPosition << 4) + n, n6, (this.zPosition << 4) + n3));
                    }
                } else {
                    for (n6 = n4; n6 < n5; ++n6) {
                        extendedBlockStorage = this.storageArrays[n6 >> 4];
                        if (extendedBlockStorage == null) continue;
                        extendedBlockStorage.setExtSkylightValue(n, n6 & 0xF, n3, 0);
                        this.worldObj.notifyLightSet(new BlockPos((this.xPosition << 4) + n, n6, (this.zPosition << 4) + n3));
                    }
                }
                n6 = 15;
                while (n5 > 0 && n6 > 0) {
                    ExtendedBlockStorage extendedBlockStorage2;
                    int n9;
                    if ((n9 = this.getBlockLightOpacity(n, --n5, n3)) == 0) {
                        n9 = 1;
                    }
                    if ((n6 -= n9) < 0) {
                        n6 = 0;
                    }
                    if ((extendedBlockStorage2 = this.storageArrays[n5 >> 4]) == null) continue;
                    extendedBlockStorage2.setExtSkylightValue(n, n5 & 0xF, n3, n6);
                }
            }
            n6 = this.heightMap[n3 << 4 | n];
            int n10 = n4;
            int n11 = n6;
            if (n6 < n4) {
                n10 = n6;
                n11 = n4;
            }
            if (n6 < this.heightMapMinimum) {
                this.heightMapMinimum = n6;
            }
            if (!this.worldObj.provider.getHasNoSky()) {
                for (EnumFacing enumFacing : EnumFacing.Plane.HORIZONTAL) {
                    this.updateSkylightNeighborHeight(n7 + enumFacing.getFrontOffsetX(), n8 + enumFacing.getFrontOffsetZ(), n10, n11);
                }
                this.updateSkylightNeighborHeight(n7, n8, n10, n11);
            }
            this.isModified = true;
        }
        if (this.isModified) {
            Wrapper.getInstance().getActiveModProfile().getNewMiniMap().bE(this.xPosition, this.zPosition);
        }
    }

    public int getBlockLightOpacity(BlockPos blockPos) {
        return this.getBlock(blockPos).getLightOpacity();
    }

    private int getBlockLightOpacity(int n, int n2, int n3) {
        return this.getBlock0(n, n2, n3).getLightOpacity();
    }

    public Block getBlock0(int n, int n2, int n3) {
        ExtendedBlockStorage extendedBlockStorage;
        Block block = Blocks.air;
        if (n2 >= 0 && n2 >> 4 < this.storageArrays.length && (extendedBlockStorage = this.storageArrays[n2 >> 4]) != null) {
            try {
                block = extendedBlockStorage.getBlockByExtId(n, n2 & 0xF, n3);
            }
            catch (Throwable throwable) {
                CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Getting block");
                throw new ReportedException(crashReport);
            }
        }
        return block;
    }

    public Block getBlock(final int n, final int n2, final int n3) {
        try {
            return this.getBlock0(n & 0xF, n2, n3 & 0xF);
        }
        catch (ReportedException reportedException) {
            CrashReportCategory crashReportCategory = reportedException.getCrashReport().makeCategory("Block being got");
            crashReportCategory.addCrashSectionCallable("Location", new Callable<String>(){

                @Override
                public String call() {
                    return CrashReportCategory.getCoordinateInfo(new BlockPos(Chunk.this.xPosition * 16 + n, n2, Chunk.this.zPosition * 16 + n3));
                }

                @Override
                public /* synthetic */ Object call() {
                    return this.call();
                }
            });
            throw reportedException;
        }
    }

    public Block getBlock(final BlockPos blockPos) {
        try {
            return this.getBlock0(blockPos.getX() & 0xF, blockPos.getY(), blockPos.getZ() & 0xF);
        }
        catch (ReportedException reportedException) {
            CrashReportCategory crashReportCategory = reportedException.getCrashReport().makeCategory("Block being got");
            crashReportCategory.addCrashSectionCallable("Location", new Callable<String>(){

                @Override
                public String call() {
                    return CrashReportCategory.getCoordinateInfo(blockPos);
                }

                @Override
                public /* synthetic */ Object call() {
                    return this.call();
                }
            });
            throw reportedException;
        }
    }

    public IBlockState getBlockState(final int n, final int n2, final int n3) {
        if (this.worldObj.getWorldType() == WorldType.DEBUG_WORLD) {
            IBlockState iBlockState = null;
            if (n2 == 60) {
                iBlockState = Blocks.barrier.getDefaultState();
            }
            if (n2 == 70) {
                iBlockState = ChunkProviderDebug.func_177461_b(n, n3);
            }
            return iBlockState == null ? Blocks.air.getDefaultState() : iBlockState;
        }
        try {
            ExtendedBlockStorage extendedBlockStorage;
            if (n2 >= 0 && n2 >> 4 < this.storageArrays.length && (extendedBlockStorage = this.storageArrays[n2 >> 4]) != null) {
                int n4 = n & 0xF;
                int n5 = n2 & 0xF;
                int n6 = n3 & 0xF;
                return extendedBlockStorage.get(n4, n5, n6);
            }
            return Blocks.air.getDefaultState();
        }
        catch (Throwable throwable) {
            CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Getting block state");
            CrashReportCategory crashReportCategory = crashReport.makeCategory("Block being got");
            crashReportCategory.addCrashSectionCallable("Location", new Callable<String>(){

                @Override
                public String call() {
                    return CrashReportCategory.getCoordinateInfo(new BlockPos(n, n2, n3));
                }

                @Override
                public /* synthetic */ Object call() {
                    return this.call();
                }
            });
            throw new ReportedException(crashReport);
        }
    }

    public IBlockState getBlockState(BlockPos blockPos) {
        return this.getBlockState(blockPos.getX(), blockPos.getY(), blockPos.getZ());
    }

    private int getBlockMetadata(int n, int n2, int n3) {
        if (n2 >> 4 >= this.storageArrays.length) {
            return 0;
        }
        ExtendedBlockStorage extendedBlockStorage = this.storageArrays[n2 >> 4];
        return extendedBlockStorage != null ? extendedBlockStorage.getExtBlockMetadata(n, n2 & 0xF, n3) : 0;
    }

    public int getBlockMetadata(BlockPos blockPos) {
        return this.getBlockMetadata(blockPos.getX() & 0xF, blockPos.getY(), blockPos.getZ() & 0xF);
    }

    public IBlockState setBlockState(BlockPos blockPos, IBlockState iBlockState) {
        TileEntity tileEntity;
        int n;
        int n2;
        int n3 = blockPos.getX() & 0xF;
        int n4 = blockPos.getY();
        if (n4 >= this.precipitationHeightMap[n2 = (n = blockPos.getZ() & 0xF) << 4 | n3] - 1) {
            this.precipitationHeightMap[n2] = -999;
        }
        int n5 = this.heightMap[n2];
        IBlockState iBlockState2 = this.getBlockState(blockPos);
        if (iBlockState2 == iBlockState) {
            return null;
        }
        Block block = iBlockState.getBlock();
        Block block2 = iBlockState2.getBlock();
        ExtendedBlockStorage extendedBlockStorage = this.storageArrays[n4 >> 4];
        boolean bl = false;
        if (extendedBlockStorage == null) {
            if (block == Blocks.air) {
                return null;
            }
            extendedBlockStorage = this.setStorageAt(n4 >> 4);
            bl = n4 >= n5;
        }
        extendedBlockStorage.set(n3, n4 & 0xF, n, iBlockState);
        if (block2 != block) {
            if (!this.worldObj.isRemote) {
                block2.breakBlock(this.worldObj, blockPos, iBlockState2);
            } else if (block2 instanceof ITileEntityProvider) {
                this.worldObj.removeTileEntity(blockPos);
            }
        }
        if (extendedBlockStorage.getBlockByExtId(n3, n4 & 0xF, n) != block) {
            return null;
        }
        if (bl) {
            this.generateSkylightMap();
        } else {
            int n6 = block.getLightOpacity();
            int n7 = block2.getLightOpacity();
            if (n6 > 0) {
                if (n4 >= n5) {
                    this.relightBlock(n3, n4 + 1, n);
                }
            } else if (n4 == n5 - 1) {
                this.relightBlock(n3, n4, n);
            }
            if (n6 != n7 && (n6 < n7 || this.getLightFor(EnumSkyBlock.SKY, blockPos) > 0 || this.getLightFor(EnumSkyBlock.BLOCK, blockPos) > 0)) {
                this.propagateSkylightOcclusion(n3, n);
            }
        }
        if (block2 instanceof ITileEntityProvider && (tileEntity = this.getTileEntity(blockPos, EnumCreateEntityType.CHECK)) != null) {
            tileEntity.updateContainingBlockInfo();
        }
        if (!this.worldObj.isRemote && block2 != block) {
            block.onBlockAdded(this.worldObj, blockPos, iBlockState);
        }
        if (block instanceof ITileEntityProvider) {
            TileEntity tileEntity2 = this.getTileEntity(blockPos, EnumCreateEntityType.CHECK);
            if (tileEntity2 == null) {
                tileEntity2 = ((ITileEntityProvider)((Object)block)).createNewTileEntity(this.worldObj, block.getMetaFromState(iBlockState));
                this.worldObj.setTileEntity(blockPos, tileEntity2);
            }
            if (tileEntity2 != null) {
                tileEntity2.updateContainingBlockInfo();
            }
        }
        this.isModified = true;
        return iBlockState2;
    }

    public int getLightFor(EnumSkyBlock enumSkyBlock, int n, int n2, int n3) {
        int n4 = n & 0xF;
        int n5 = n3 & 0xF;
        ExtendedBlockStorage extendedBlockStorage = this.storageArrays[n2 >> 4];
        return extendedBlockStorage == null ? (this.canSeeSky(n, n2, n3) ? enumSkyBlock.defaultLightValue : 0) : (enumSkyBlock == EnumSkyBlock.SKY ? (this.worldObj.provider.getHasNoSky() ? 0 : extendedBlockStorage.getExtSkylightValue(n4, n2 & 0xF, n5)) : (enumSkyBlock == EnumSkyBlock.BLOCK ? extendedBlockStorage.getExtBlocklightValue(n4, n2 & 0xF, n5) : enumSkyBlock.defaultLightValue));
    }

    public int getLightFor(EnumSkyBlock enumSkyBlock, BlockPos blockPos) {
        return this.getLightFor(enumSkyBlock, blockPos.getX(), blockPos.getY(), blockPos.getZ());
    }

    public void setLightFor(EnumSkyBlock enumSkyBlock, int n, int n2, int n3, int n4) {
        int n5 = n & 0xF;
        int n6 = n3 & 0xF;
        ExtendedBlockStorage extendedBlockStorage = this.storageArrays[n2 >> 4];
        if (extendedBlockStorage == null) {
            extendedBlockStorage = this.setStorageAt(n2 >> 4);
            this.generateSkylightMap();
        }
        this.isModified = true;
        if (enumSkyBlock == EnumSkyBlock.SKY) {
            if (!this.worldObj.provider.getHasNoSky()) {
                extendedBlockStorage.setExtSkylightValue(n5, n2 & 0xF, n6, n4);
            }
        } else if (enumSkyBlock == EnumSkyBlock.BLOCK) {
            extendedBlockStorage.setExtBlocklightValue(n5, n2 & 0xF, n6, n4);
        }
    }

    public void setLightFor(EnumSkyBlock enumSkyBlock, BlockPos blockPos, int n) {
        this.setLightFor(enumSkyBlock, blockPos.getX(), blockPos.getY(), blockPos.getZ(), n);
    }

    public int getLightSubtracted(int n, int n2, int n3, int n4) {
        int n5 = n & 0xF;
        int n6 = n3 & 0xF;
        ExtendedBlockStorage extendedBlockStorage = this.storageArrays[n2 >> 4];
        if (extendedBlockStorage == null) {
            return !this.worldObj.provider.getHasNoSky() && n4 < EnumSkyBlock.SKY.defaultLightValue ? EnumSkyBlock.SKY.defaultLightValue - n4 : 0;
        }
        int n7 = this.worldObj.provider.getHasNoSky() ? 0 : extendedBlockStorage.getExtSkylightValue(n5, n2 & 0xF, n6);
        int n8 = extendedBlockStorage.getExtBlocklightValue(n5, n2 & 0xF, n6);
        if (n8 > (n7 -= n4)) {
            n7 = n8;
        }
        return n7;
    }

    public int getLightSubtracted(BlockPos blockPos, int n) {
        return this.getLightSubtracted(blockPos.getX(), blockPos.getY(), blockPos.getZ(), n);
    }

    public void addEntity(Entity entity) {
        int n;
        this.hasEntities = true;
        int n2 = MathHelper.floor_double(entity.posX / 16.0);
        int n3 = MathHelper.floor_double(entity.posZ / 16.0);
        if (n2 != this.xPosition || n3 != this.zPosition) {
            logger.warn("Wrong location! (" + n2 + ", " + n3 + ") should be (" + this.xPosition + ", " + this.zPosition + "), " + entity, new Object[]{entity});
            entity.setDead();
        }
        if ((n = MathHelper.floor_double(entity.posY / 16.0)) < 0) {
            n = 0;
        }
        if (n >= this.entityLists.length) {
            n = this.entityLists.length - 1;
        }
        C05125_db.getInstance().getWrapper().getActiveModProfile().passEvent(new C05172_eV(entity.getBadlionEntity(), this.xPosition, this.zPosition));
        entity.addedToChunk = true;
        entity.chunkCoordX = this.xPosition;
        entity.chunkCoordY = n;
        entity.chunkCoordZ = this.zPosition;
        this.entityLists[n].add(entity);
    }

    public void removeEntity(Entity entity) {
        C05125_db.getInstance().getWrapper().getActiveModProfile().passEvent(new C05176_eZ(entity.getBadlionEntity()));
        this.removeEntityAtIndex(entity, entity.chunkCoordY);
    }

    public void removeEntityAtIndex(Entity entity, int n) {
        if (n < 0) {
            n = 0;
        }
        if (n >= this.entityLists.length) {
            n = this.entityLists.length - 1;
        }
        this.entityLists[n].remove(entity);
    }

    public boolean canSeeSky(int n, int n2, int n3) {
        int n4 = n3 & 0xF;
        int n5 = n & 0xF;
        return n2 >= this.heightMap[n4 << 4 | n5];
    }

    public boolean canSeeSky(BlockPos blockPos) {
        int n;
        int n2 = blockPos.getX() & 0xF;
        int n3 = blockPos.getY();
        return n3 >= this.heightMap[(n = blockPos.getZ() & 0xF) << 4 | n2];
    }

    private TileEntity createNewTileEntity(BlockPos blockPos) {
        Block block = this.getBlock(blockPos);
        return !block.hasTileEntity() ? null : ((ITileEntityProvider)((Object)block)).createNewTileEntity(this.worldObj, this.getBlockMetadata(blockPos));
    }

    public TileEntity getTileEntity(BlockPos blockPos, EnumCreateEntityType enumCreateEntityType) {
        TileEntity tileEntity = this.chunkTileEntityMap.get(blockPos);
        if (tileEntity == null) {
            if (enumCreateEntityType == EnumCreateEntityType.IMMEDIATE) {
                tileEntity = this.createNewTileEntity(blockPos);
                this.worldObj.setTileEntity(blockPos, tileEntity);
            } else if (enumCreateEntityType == EnumCreateEntityType.QUEUED) {
                this.tileEntityPosQueue.add(blockPos);
            }
        } else if (tileEntity.isInvalid()) {
            this.chunkTileEntityMap.remove(blockPos);
            return null;
        }
        return tileEntity;
    }

    public void addTileEntity(TileEntity tileEntity) {
        this.addTileEntity(tileEntity.getPos(), tileEntity);
        if (this.isChunkLoaded) {
            this.worldObj.addTileEntity(tileEntity);
        }
    }

    public void addTileEntity(BlockPos blockPos, TileEntity tileEntity) {
        tileEntity.setWorldObj(this.worldObj);
        tileEntity.setPos(blockPos);
        if (this.getBlock(blockPos) instanceof ITileEntityProvider) {
            if (this.chunkTileEntityMap.containsKey(blockPos)) {
                this.chunkTileEntityMap.get(blockPos).invalidate();
            }
            tileEntity.validate();
            this.chunkTileEntityMap.put(blockPos, tileEntity);
        }
    }

    public void removeTileEntity(BlockPos blockPos) {
        TileEntity tileEntity;
        if (this.isChunkLoaded && (tileEntity = this.chunkTileEntityMap.remove(blockPos)) != null) {
            tileEntity.invalidate();
        }
    }

    public void onChunkLoad() {
        this.isChunkLoaded = true;
        this.worldObj.addTileEntities(this.chunkTileEntityMap.values());
        for (int i = 0; i < this.entityLists.length; ++i) {
            for (Entity entity : this.entityLists[i]) {
                entity.onChunkLoad();
            }
            this.worldObj.loadEntities(this.entityLists[i]);
        }
    }

    public void onChunkUnload() {
        this.isChunkLoaded = false;
        for (TileEntity object : this.chunkTileEntityMap.values()) {
            this.worldObj.markTileEntityForRemoval(object);
        }
        for (int i = 0; i < this.entityLists.length; ++i) {
            if (C05125_db.getInstance().fC().ayx()) {
                for (Entity entity : this.entityLists[i]) {
                    if (!(entity instanceof EntityOtherPlayerMP)) continue;
                    double d2 = (double)entity.serverPosX / 32.0;
                    double d3 = (double)entity.serverPosY / 32.0;
                    double d4 = (double)entity.serverPosZ / 32.0;
                    int n = MathHelper.floor_double(d2 / 16.0);
                    int n2 = MathHelper.floor_double(d4 / 16.0);
                    if (n == this.xPosition && n2 == this.zPosition) continue;
                    this.removeEntityAtIndex(entity, entity.chunkCoordY);
                    entity.lastTickPosX = entity.posX = d2;
                    entity.lastTickPosY = entity.posY = d3;
                    entity.lastTickPosZ = entity.posZ = d4;
                    if (this.worldObj.isBlockLoaded(new BlockPos(n * 16, 1, n2 * 16))) {
                        this.worldObj.getChunkFromChunkCoords(n, n2).addEntity(entity);
                        entity.addedToChunk = true;
                        continue;
                    }
                    entity.addedToChunk = false;
                }
            }
            this.worldObj.unloadEntities(this.entityLists[i]);
        }
    }

    public void setChunkModified() {
        this.isModified = true;
    }

    public void getEntitiesWithinAABBForEntity(Entity entity, AxisAlignedBB axisAlignedBB, List<Entity> list, Predicate<? super Entity> predicate) {
        int n = MathHelper.floor_double((axisAlignedBB.minY - 2.0) / 16.0);
        int n2 = MathHelper.floor_double((axisAlignedBB.maxY + 2.0) / 16.0);
        n = MathHelper.clamp_int(n, 0, this.entityLists.length - 1);
        n2 = MathHelper.clamp_int(n2, 0, this.entityLists.length - 1);
        for (int i = n; i <= n2; ++i) {
            if (this.entityLists[i].isEmpty()) continue;
            for (Entity entity2 : this.entityLists[i]) {
                Entity[] entityArray;
                if (!entity2.getEntityBoundingBox().intersectsWith(axisAlignedBB) || entity2 == entity) continue;
                if (predicate == null || predicate.apply((Object)entity2)) {
                    list.add(entity2);
                }
                if ((entityArray = entity2.getParts()) == null) continue;
                for (int j = 0; j < entityArray.length; ++j) {
                    entity2 = entityArray[j];
                    if (entity2 == entity || !entity2.getEntityBoundingBox().intersectsWith(axisAlignedBB) || predicate != null && !predicate.apply((Object)entity2)) continue;
                    list.add(entity2);
                }
            }
        }
    }

    public <T extends Entity> void getEntitiesOfTypeWithinAAAB(Class<? extends T> clazz, AxisAlignedBB axisAlignedBB, List<T> list, Predicate<? super T> predicate) {
        int n = MathHelper.floor_double((axisAlignedBB.minY - 2.0) / 16.0);
        int n2 = MathHelper.floor_double((axisAlignedBB.maxY + 2.0) / 16.0);
        n = MathHelper.clamp_int(n, 0, this.entityLists.length - 1);
        n2 = MathHelper.clamp_int(n2, 0, this.entityLists.length - 1);
        for (int i = n; i <= n2; ++i) {
            for (Entity entity : this.entityLists[i].getByClass(clazz)) {
                if (!entity.getEntityBoundingBox().intersectsWith(axisAlignedBB) || predicate != null && !predicate.apply((Object)entity)) continue;
                list.add(entity);
            }
        }
    }

    public boolean needsSaving(boolean bl) {
        if (bl ? this.hasEntities && this.worldObj.getTotalWorldTime() != this.lastSaveTime || this.isModified : this.hasEntities && this.worldObj.getTotalWorldTime() >= this.lastSaveTime + 600L) {
            return true;
        }
        return this.isModified;
    }

    public Random getRandomWithSeed(long l) {
        return new Random(this.worldObj.getSeed() + (long)(this.xPosition * this.xPosition * 4987142) + (long)(this.xPosition * 5947611) + (long)(this.zPosition * this.zPosition) * 4392871L + (long)(this.zPosition * 389711) ^ l);
    }

    public boolean isEmpty() {
        return false;
    }

    public void populateChunk(IChunkProvider iChunkProvider, IChunkProvider iChunkProvider2, int n, int n2) {
        Chunk chunk;
        boolean bl = iChunkProvider.chunkExists(n, n2 - 1);
        boolean bl2 = iChunkProvider.chunkExists(n + 1, n2);
        boolean bl3 = iChunkProvider.chunkExists(n, n2 + 1);
        boolean bl4 = iChunkProvider.chunkExists(n - 1, n2);
        boolean bl5 = iChunkProvider.chunkExists(n - 1, n2 - 1);
        boolean bl6 = iChunkProvider.chunkExists(n + 1, n2 + 1);
        boolean bl7 = iChunkProvider.chunkExists(n - 1, n2 + 1);
        boolean bl8 = iChunkProvider.chunkExists(n + 1, n2 - 1);
        if (bl2 && bl3 && bl6) {
            if (!this.isTerrainPopulated) {
                iChunkProvider.populate(iChunkProvider2, n, n2);
            } else {
                iChunkProvider.populateChunk(iChunkProvider2, this, n, n2);
            }
        }
        if (bl4 && bl3 && bl7) {
            chunk = iChunkProvider.provideChunk(n - 1, n2);
            if (!chunk.isTerrainPopulated) {
                iChunkProvider.populate(iChunkProvider2, n - 1, n2);
            } else {
                iChunkProvider.populateChunk(iChunkProvider2, chunk, n - 1, n2);
            }
        }
        if (bl && bl2 && bl8) {
            chunk = iChunkProvider.provideChunk(n, n2 - 1);
            if (!chunk.isTerrainPopulated) {
                iChunkProvider.populate(iChunkProvider2, n, n2 - 1);
            } else {
                iChunkProvider.populateChunk(iChunkProvider2, chunk, n, n2 - 1);
            }
        }
        if (bl5 && bl && bl4) {
            chunk = iChunkProvider.provideChunk(n - 1, n2 - 1);
            if (!chunk.isTerrainPopulated) {
                iChunkProvider.populate(iChunkProvider2, n - 1, n2 - 1);
            } else {
                iChunkProvider.populateChunk(iChunkProvider2, chunk, n - 1, n2 - 1);
            }
        }
    }

    public int getPrecipitationHeight(int n, int n2) {
        int n3;
        int n4 = n & 0xF;
        int n5 = n2 & 0xF;
        int n6 = n4 | n5 << 4;
        int n7 = n3 = this.precipitationHeightMap[n6];
        if (n3 == -999) {
            n3 = this.getTopFilledSegment() + 15;
            n7 = -1;
            while (n3 > 0 && n7 == -1) {
                Block block = this.getBlock(n, n3, n2);
                Material material = block.getMaterial();
                if (!material.blocksMovement() && !material.isLiquid()) {
                    --n3;
                    continue;
                }
                n7 = n3 + 1;
            }
            this.precipitationHeightMap[n6] = n7;
        }
        return n7;
    }

    public BlockPos getPrecipitationHeight(BlockPos blockPos) {
        int n = blockPos.getX();
        int n2 = blockPos.getZ();
        return new BlockPos(n, this.getPrecipitationHeight(n, n2), n2);
    }

    public void func_150804_b(boolean bl) {
        if (this.isGapLightingUpdated && !this.worldObj.provider.getHasNoSky() && !bl) {
            this.recheckGaps(this.worldObj.isRemote);
        }
        this.field_150815_m = true;
        if (!this.isLightPopulated && this.isTerrainPopulated) {
            this.func_150809_p();
        }
        while (!this.tileEntityPosQueue.isEmpty()) {
            BlockPos blockPos = this.tileEntityPosQueue.poll();
            if (this.getTileEntity(blockPos, EnumCreateEntityType.CHECK) != null || !this.getBlock(blockPos).hasTileEntity()) continue;
            TileEntity tileEntity = this.createNewTileEntity(blockPos);
            this.worldObj.setTileEntity(blockPos, tileEntity);
            this.worldObj.markBlockRangeForRenderUpdate(blockPos, blockPos);
        }
    }

    public boolean isPopulated() {
        return this.field_150815_m && this.isTerrainPopulated && this.isLightPopulated;
    }

    public ChunkCoordIntPair getChunkCoordIntPair() {
        return new ChunkCoordIntPair(this.xPosition, this.zPosition);
    }

    public boolean getAreLevelsEmpty(int n, int n2) {
        if (n < 0) {
            n = 0;
        }
        if (n2 >= 256) {
            n2 = 255;
        }
        for (int i = n; i <= n2; i += 16) {
            ExtendedBlockStorage extendedBlockStorage = this.storageArrays[i >> 4];
            if (extendedBlockStorage == null || extendedBlockStorage.isEmpty()) continue;
            return false;
        }
        return true;
    }

    public void setStorageArrays(ExtendedBlockStorage[] extendedBlockStorageArray) {
        if (this.storageArrays.length != extendedBlockStorageArray.length) {
            logger.warn("Could not set level chunk sections, array length is " + extendedBlockStorageArray.length + " instead of " + this.storageArrays.length);
        } else {
            for (int i = 0; i < this.storageArrays.length; ++i) {
                this.storageArrays[i] = extendedBlockStorageArray[i];
            }
        }
    }

    public void fillChunk(byte[] byArray, int n, boolean bl) {
        int n2;
        int n3 = 0;
        boolean bl2 = !this.worldObj.provider.getHasNoSky();
        for (n2 = 0; n2 < this.storageArrays.length; ++n2) {
            if ((n & 1 << n2) != 0) {
                if (this.storageArrays[n2] == null) {
                    this.storageArrays[n2] = new ExtendedBlockStorage(n2 << 4, bl2);
                }
                char[] object2 = this.storageArrays[n2].getData();
                for (int i = 0; i < object2.length; ++i) {
                    object2[i] = (char)((byArray[n3 + 1] & 0xFF) << 8 | byArray[n3] & 0xFF);
                    n3 += 2;
                }
                continue;
            }
            if (!bl || this.storageArrays[n2] == null) continue;
            this.storageArrays[n2] = null;
        }
        for (n2 = 0; n2 < this.storageArrays.length; ++n2) {
            if ((n & 1 << n2) == 0 || this.storageArrays[n2] == null) continue;
            NibbleArray nibbleArray = this.storageArrays[n2].getBlocklightArray();
            System.arraycopy(byArray, n3, nibbleArray.getData(), 0, nibbleArray.getData().length);
            n3 += nibbleArray.getData().length;
        }
        if (bl2) {
            for (n2 = 0; n2 < this.storageArrays.length; ++n2) {
                if ((n & 1 << n2) == 0 || this.storageArrays[n2] == null) continue;
                NibbleArray nibbleArray = this.storageArrays[n2].getSkylightArray();
                System.arraycopy(byArray, n3, nibbleArray.getData(), 0, nibbleArray.getData().length);
                n3 += nibbleArray.getData().length;
            }
        }
        if (bl) {
            System.arraycopy(byArray, n3, this.blockBiomeArray, 0, this.blockBiomeArray.length);
            n2 = n3 + this.blockBiomeArray.length;
        }
        for (n2 = 0; n2 < this.storageArrays.length; ++n2) {
            if (this.storageArrays[n2] == null || (n & 1 << n2) == 0) continue;
            this.storageArrays[n2].removeInvalidBlocks();
        }
        this.isLightPopulated = true;
        this.isTerrainPopulated = true;
        this.generateHeightMap();
        for (TileEntity tileEntity : this.chunkTileEntityMap.values()) {
            tileEntity.updateContainingBlockInfo();
        }
    }

    public BiomeGenBase getBiome(BlockPos blockPos, WorldChunkManager worldChunkManager) {
        BiomeGenBase biomeGenBase;
        int n = blockPos.getX() & 0xF;
        int n2 = blockPos.getZ() & 0xF;
        int n3 = this.blockBiomeArray[n2 << 4 | n] & 0xFF;
        if (n3 == 255) {
            biomeGenBase = this.worldObj.getSeed() == 0L ? BiomeGenBase.plains : worldChunkManager.getBiomeGenerator(blockPos, BiomeGenBase.plains);
            n3 = biomeGenBase.biomeID;
            this.blockBiomeArray[n2 << 4 | n] = (byte)(n3 & 0xFF);
        }
        return (biomeGenBase = BiomeGenBase.getBiome(n3)) == null ? BiomeGenBase.plains : biomeGenBase;
    }

    public byte[] getBiomeArray() {
        return this.blockBiomeArray;
    }

    public void setBiomeArray(byte[] byArray) {
        if (this.blockBiomeArray.length != byArray.length) {
            logger.warn("Could not set level chunk biomes, array length is " + byArray.length + " instead of " + this.blockBiomeArray.length);
        } else {
            for (int i = 0; i < this.blockBiomeArray.length; ++i) {
                this.blockBiomeArray[i] = byArray[i];
            }
        }
    }

    public void resetRelightChecks() {
        this.queuedLightChecks = 0;
    }

    public void enqueueRelightChecks() {
        int n = this.xPosition << 4;
        int n2 = this.zPosition << 4;
        BlockPos.MutableBlockPos mutableBlockPos = this.relightPos;
        for (int i = 0; i < 8; ++i) {
            if (this.queuedLightChecks >= 4096) {
                return;
            }
            int n3 = this.queuedLightChecks % 16;
            int n4 = this.queuedLightChecks / 16 % 16;
            int n5 = this.queuedLightChecks / 256;
            ++this.queuedLightChecks;
            for (int j = 0; j < 16; ++j) {
                boolean bl;
                int n6 = n + n4;
                int n7 = (n3 << 4) + j;
                int n8 = n2 + n5;
                boolean bl2 = bl = j == 0 || j == 15 || n4 == 0 || n4 == 15 || n5 == 0 || n5 == 15;
                if ((this.storageArrays[n3] != null || !bl) && (this.storageArrays[n3] == null || this.storageArrays[n3].getBlockByExtId(n4, j, n5).getMaterial() != Material.air)) continue;
                for (EnumFacing enumFacing : EnumFacing.VALUES) {
                    mutableBlockPos.set(n6 + enumFacing.getFrontOffsetX(), n7 + enumFacing.getFrontOffsetY(), n8 + enumFacing.getFrontOffsetZ());
                    if (this.worldObj.getBlockState(mutableBlockPos).getBlock().getLightValue() <= 0) continue;
                    this.worldObj.checkLight(mutableBlockPos);
                }
                this.worldObj.checkLight(mutableBlockPos.set(n6, n7, n8));
            }
        }
    }

    public void func_150809_p() {
        this.isTerrainPopulated = true;
        this.isLightPopulated = true;
        BlockPos blockPos = new BlockPos(this.xPosition << 4, 0, this.zPosition << 4);
        if (!this.worldObj.provider.getHasNoSky()) {
            if (this.worldObj.isAreaLoaded(blockPos.add(-1, 0, -1), blockPos.add(16, this.worldObj.getSeaLevel(), 16))) {
                block0: for (int i = 0; i < 16; ++i) {
                    for (int j = 0; j < 16; ++j) {
                        if (this.func_150811_f(i, j)) continue;
                        this.isLightPopulated = false;
                        break block0;
                    }
                }
                if (this.isLightPopulated) {
                    for (EnumFacing enumFacing : EnumFacing.Plane.HORIZONTAL) {
                        int n = enumFacing.getAxisDirection() == EnumFacing.AxisDirection.POSITIVE ? 16 : 1;
                        this.worldObj.getChunkFromBlockCoords(blockPos.offset(enumFacing, n)).func_180700_a(enumFacing.getOpposite());
                    }
                    this.func_177441_y();
                }
            } else {
                this.isLightPopulated = false;
            }
        }
    }

    private void func_177441_y() {
        for (int i = 0; i < this.updateSkylightColumns.length; ++i) {
            this.updateSkylightColumns[i] = true;
        }
        this.recheckGaps(false);
    }

    private void func_180700_a(EnumFacing enumFacing) {
        block4: {
            block7: {
                block6: {
                    block5: {
                        if (!this.isTerrainPopulated) break block4;
                        if (enumFacing != EnumFacing.EAST) break block5;
                        for (int i = 0; i < 16; ++i) {
                            this.func_150811_f(15, i);
                        }
                        break block4;
                    }
                    if (enumFacing != EnumFacing.WEST) break block6;
                    for (int i = 0; i < 16; ++i) {
                        this.func_150811_f(0, i);
                    }
                    break block4;
                }
                if (enumFacing != EnumFacing.SOUTH) break block7;
                for (int i = 0; i < 16; ++i) {
                    this.func_150811_f(i, 15);
                }
                break block4;
            }
            if (enumFacing != EnumFacing.NORTH) break block4;
            for (int i = 0; i < 16; ++i) {
                this.func_150811_f(i, 0);
            }
        }
    }

    private boolean func_150811_f(int n, int n2) {
        int n3;
        int n4 = this.getTopFilledSegment();
        boolean bl = false;
        boolean bl2 = false;
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos((this.xPosition << 4) + n, 0, (this.zPosition << 4) + n2);
        for (n3 = n4 + 16 - 1; n3 > this.worldObj.getSeaLevel() || n3 > 0 && !bl2; --n3) {
            mutableBlockPos.set(mutableBlockPos.getX(), n3, mutableBlockPos.getZ());
            int n5 = this.getBlockLightOpacity(mutableBlockPos);
            if (n5 == 255 && mutableBlockPos.getY() < this.worldObj.getSeaLevel()) {
                bl2 = true;
            }
            if (!bl && n5 > 0) {
                bl = true;
                continue;
            }
            if (!bl || n5 != 0 || this.worldObj.checkLight(mutableBlockPos)) continue;
            return false;
        }
        for (n3 = mutableBlockPos.getY(); n3 > 0; --n3) {
            mutableBlockPos.set(mutableBlockPos.getX(), n3, mutableBlockPos.getZ());
            if (this.getBlock(mutableBlockPos).getLightValue() <= 0) continue;
            this.worldObj.checkLight(mutableBlockPos);
        }
        return true;
    }

    public boolean isLoaded() {
        return this.isChunkLoaded;
    }

    public void setChunkLoaded(boolean bl) {
        this.isChunkLoaded = bl;
    }

    public World getWorld() {
        return this.worldObj;
    }

    public int[] getHeightMap() {
        return this.heightMap;
    }

    public void setHeightMap(int[] nArray) {
        if (this.heightMap.length != nArray.length) {
            logger.warn("Could not set level chunk heightmap, array length is " + nArray.length + " instead of " + this.heightMap.length);
        } else {
            for (int i = 0; i < this.heightMap.length; ++i) {
                this.heightMap[i] = nArray[i];
            }
        }
    }

    public Map<BlockPos, TileEntity> getTileEntityMap() {
        return this.chunkTileEntityMap;
    }

    public ClassInheritanceMultiMap<Entity>[] getEntityLists() {
        return this.entityLists;
    }

    public boolean isTerrainPopulated() {
        return this.isTerrainPopulated;
    }

    public void setTerrainPopulated(boolean bl) {
        this.isTerrainPopulated = bl;
    }

    public boolean isLightPopulated() {
        return this.isLightPopulated;
    }

    public void setLightPopulated(boolean bl) {
        this.isLightPopulated = bl;
    }

    public void setModified(boolean bl) {
        this.isModified = bl;
    }

    public void setHasEntities(boolean bl) {
        this.hasEntities = bl;
    }

    public void setLastSaveTime(long l) {
        this.lastSaveTime = l;
    }

    public int getLowestHeight() {
        return this.heightMapMinimum;
    }

    public long getInhabitedTime() {
        return this.inhabitedTime;
    }

    public void setInhabitedTime(long l) {
        this.inhabitedTime = l;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private ExtendedBlockStorage setStorageAt(int n) {
        ExtendedBlockStorage[] extendedBlockStorageArray = this.storageArrays;
        ExtendedBlockStorage extendedBlockStorage = extendedBlockStorageArray[n];
        if (extendedBlockStorage == null) {
            Chunk chunk = this;
            synchronized (chunk) {
                extendedBlockStorage = extendedBlockStorageArray[n];
                if (extendedBlockStorage == null) {
                    extendedBlockStorageArray[n] = extendedBlockStorage = new ExtendedBlockStorage(n << 4, !this.worldObj.provider.getHasNoSky());
                }
            }
        }
        return extendedBlockStorage;
    }

    public static enum EnumCreateEntityType {
        IMMEDIATE,
        QUEUED,
        CHECK;

    }
}

