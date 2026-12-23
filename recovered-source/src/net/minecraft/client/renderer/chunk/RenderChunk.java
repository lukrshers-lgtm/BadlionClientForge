/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  org.joml.Vector3i
 */
package net.minecraft.client.renderer.chunk;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import net.badlion.a.C03568_aQr;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.C06395_c;
import net.badlion.clientcommon.mods.render.C06835_w;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RegionRenderCache;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.chunk.ChunkCompileTaskGenerator;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.VisGraph;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.World;
import org.joml.Vector3i;

public class RenderChunk {
    private static final EnumWorldBlockLayer[] BLOCK_LAYERS = EnumWorldBlockLayer.values();
    protected World world;
    private final RenderGlobal renderGlobal;
    public static int renderChunksUpdated;
    private final BlockPos position = new BlockPos.MutableBlockPos();
    public CompiledChunk compiledChunk = CompiledChunk.DUMMY;
    private final ReentrantLock lockCompileTask = new ReentrantLock();
    private final ReentrantLock lockCompiledChunk = new ReentrantLock();
    private ChunkCompileTaskGenerator compileTask = null;
    private final Set<TileEntity> setTileEntities = Sets.newHashSet();
    private final int index;
    private final VertexBuffer[] vertexBuffers = new VertexBuffer[BLOCK_LAYERS.length];
    public AxisAlignedBB boundingBox;
    private int frameIndex = -1;
    public boolean needsUpdate = true;
    private EnumMap<EnumFacing, BlockPos> mapEnumFacing = Maps.newEnumMap(EnumFacing.class);

    public RenderChunk(World world, RenderGlobal renderGlobal, BlockPos blockPos, int n) {
        this.world = world;
        this.renderGlobal = renderGlobal;
        this.index = n;
        if (!blockPos.equals(this.getPosition())) {
            this.setPosition(blockPos);
        }
        if (OpenGlHelper.useVbo()) {
            for (int i = 0; i < BLOCK_LAYERS.length; ++i) {
                this.vertexBuffers[i] = new VertexBuffer(DefaultVertexFormats.BLOCK);
            }
        }
    }

    public boolean setFrameIndex(int n) {
        if (this.frameIndex == n) {
            return false;
        }
        this.frameIndex = n;
        return true;
    }

    public VertexBuffer getVertexBufferByLayer(int n) {
        return this.vertexBuffers[n];
    }

    public void setPosition(int n, int n2, int n3) {
        this.stopCompileTask();
        ((BlockPos.MutableBlockPos)this.position).set(n, n2, n3);
        this.boundingBox = new AxisAlignedBB(n, n2, n3, n + 16, n2 + 16, n3 + 16);
        for (EnumFacing enumFacing : EnumFacing.VALUES) {
            this.mapEnumFacing.put(enumFacing, this.position.offset(enumFacing, 16));
        }
        this.initModelviewMatrix();
    }

    public void setPosition(BlockPos blockPos) {
        this.setPosition(blockPos.getX(), blockPos.getY(), blockPos.getZ());
    }

    public void resortTransparency(float f2, float f3, float f4, ChunkCompileTaskGenerator chunkCompileTaskGenerator) {
        CompiledChunk compiledChunk = chunkCompileTaskGenerator.getCompiledChunk();
        if (compiledChunk.getState() != null && !compiledChunk.isLayerEmpty(EnumWorldBlockLayer.TRANSLUCENT)) {
            this.preRenderBlocks(chunkCompileTaskGenerator.getRegionRenderCacheBuilder().getWorldRendererByLayer(EnumWorldBlockLayer.TRANSLUCENT), this.position);
            chunkCompileTaskGenerator.getRegionRenderCacheBuilder().getWorldRendererByLayer(EnumWorldBlockLayer.TRANSLUCENT).setVertexState(compiledChunk.getState());
            this.postRenderBlocks(EnumWorldBlockLayer.TRANSLUCENT, f2, f3, f4, chunkCompileTaskGenerator.getRegionRenderCacheBuilder().getWorldRendererByLayer(EnumWorldBlockLayer.TRANSLUCENT), compiledChunk);
        }
    }

    protected RegionRenderCache createRegionRenderCache(World world, BlockPos blockPos, BlockPos blockPos2, int n) {
        return new RegionRenderCache(this.world, blockPos, blockPos2, n);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void rebuildChunk(float f2, float f3, float f4, ChunkCompileTaskGenerator chunkCompileTaskGenerator) {
        Object object;
        Object object2;
        RegionRenderCache regionRenderCache;
        CompiledChunk compiledChunk = new CompiledChunk();
        boolean bl = true;
        BlockPos blockPos = new BlockPos(this.position);
        BlockPos blockPos2 = blockPos.add(15, 15, 15);
        chunkCompileTaskGenerator.getLock().lock();
        try {
            if (chunkCompileTaskGenerator.getStatus() != ChunkCompileTaskGenerator.Status.COMPILING) {
                return;
            }
            regionRenderCache = this.createRegionRenderCache(this.world, blockPos.add(-1, -1, -1), blockPos2.add(1, 1, 1), 1);
            chunkCompileTaskGenerator.setCompiledChunk(compiledChunk);
        }
        finally {
            chunkCompileTaskGenerator.getLock().unlock();
        }
        VisGraph visGraph = new VisGraph();
        HashSet hashSet = Sets.newHashSet();
        C06395_c.aoz.remove(new Vector3i(this.position.getX() >> 4, this.position.getY() / 16, this.position.getZ() >> 4));
        C06835_w c06835_w = Wrapper.getInstance().getActiveModProfile().getBedColorChanger();
        if (!regionRenderCache.extendedLevelsInChunkCache()) {
            ++renderChunksUpdated;
            object2 = new boolean[BLOCK_LAYERS.length];
            object = Minecraft.getMinecraft().getBlockRendererDispatcher();
            for (BlockPos.MutableBlockPos mutableBlockPos : BlockPos.getAllInBoxMutable(blockPos, blockPos2)) {
                Object object3;
                IBlockState iBlockState = regionRenderCache.getBlockState(mutableBlockPos);
                Block object4 = iBlockState.getBlock();
                if (object4.isOpaqueCube()) {
                    visGraph.func_178606_a(mutableBlockPos);
                }
                boolean bl2 = c06835_w.gi(object4 instanceof BlockBed);
                if (object4.hasTileEntity() || bl2) {
                    Object object5;
                    if (bl2) {
                        object5 = new BlockPos(mutableBlockPos);
                        object3 = new C03568_aQr(EnumDyeColor.RED, (BlockPos)object5, this.world);
                        compiledChunk.addTileEntity((TileEntity)object3);
                        hashSet.add(object3);
                    } else {
                        object3 = regionRenderCache.getTileEntity(new BlockPos(mutableBlockPos));
                    }
                    object5 = TileEntityRendererDispatcher.instance.getSpecialRenderer((TileEntity)object3);
                    if (object3 != null && object5 != null) {
                        compiledChunk.addTileEntity((TileEntity)object3);
                        if (((TileEntitySpecialRenderer)object5).forceTileEntityRender()) {
                            hashSet.add(object3);
                        }
                    }
                }
                if (bl2) continue;
                object3 = object4.getBlockLayer();
                int n = object3.ordinal();
                if (object4.getRenderType() == -1) continue;
                WorldRenderer worldRenderer = chunkCompileTaskGenerator.getRegionRenderCacheBuilder().getWorldRendererByLayerId(n);
                if (!compiledChunk.isLayerStarted((EnumWorldBlockLayer)((Object)object3))) {
                    compiledChunk.setLayerStarted((EnumWorldBlockLayer)((Object)object3));
                    this.preRenderBlocks(worldRenderer, blockPos);
                }
                Object object6 = object2;
                int n2 = n;
                object6[n2] = object6[n2] | ((BlockRendererDispatcher)object).renderBlock(iBlockState, mutableBlockPos, regionRenderCache, worldRenderer);
            }
            for (EnumWorldBlockLayer enumWorldBlockLayer : EnumWorldBlockLayer.values()) {
                if (object2[enumWorldBlockLayer.ordinal()] != false) {
                    compiledChunk.setLayerUsed(enumWorldBlockLayer);
                }
                if (!compiledChunk.isLayerStarted(enumWorldBlockLayer)) continue;
                this.postRenderBlocks(enumWorldBlockLayer, f2, f3, f4, chunkCompileTaskGenerator.getRegionRenderCacheBuilder().getWorldRendererByLayer(enumWorldBlockLayer), compiledChunk);
            }
            for (EnumWorldBlockLayer enumWorldBlockLayer : EnumWorldBlockLayer.values()) {
                if (!chunkCompileTaskGenerator.getRegionRenderCacheBuilder().getWorldRendererByLayer((EnumWorldBlockLayer)enumWorldBlockLayer).isDrawing) continue;
                throw new RuntimeException("All world renderers should be finished drawing by now. Layer used:" + (boolean)object2[enumWorldBlockLayer.ordinal()]);
            }
        }
        compiledChunk.setVisibility(visGraph.computeVisibility());
        this.lockCompileTask.lock();
        try {
            object2 = Sets.newHashSet((Iterable)hashSet);
            object = Sets.newHashSet(this.setTileEntities);
            object2.removeAll(this.setTileEntities);
            object.removeAll(hashSet);
            this.setTileEntities.clear();
            this.setTileEntities.addAll(hashSet);
            this.renderGlobal.updateTileEntities((Collection<TileEntity>)object, (Collection<TileEntity>)object2);
        }
        finally {
            this.lockCompileTask.unlock();
        }
    }

    protected void finishCompileTask() {
        this.lockCompileTask.lock();
        try {
            if (this.compileTask != null && this.compileTask.getStatus() != ChunkCompileTaskGenerator.Status.DONE) {
                this.compileTask.finish();
                this.compileTask = null;
            }
        }
        finally {
            this.lockCompileTask.unlock();
        }
    }

    public ReentrantLock getLockCompileTask() {
        return this.lockCompileTask;
    }

    public ChunkCompileTaskGenerator makeCompileTaskChunk() {
        ChunkCompileTaskGenerator chunkCompileTaskGenerator;
        this.lockCompileTask.lock();
        try {
            this.finishCompileTask();
            chunkCompileTaskGenerator = this.compileTask = new ChunkCompileTaskGenerator(this, ChunkCompileTaskGenerator.Type.REBUILD_CHUNK);
        }
        finally {
            this.lockCompileTask.unlock();
        }
        return chunkCompileTaskGenerator;
    }

    public ChunkCompileTaskGenerator makeCompileTaskTransparency() {
        ChunkCompileTaskGenerator chunkCompileTaskGenerator;
        this.lockCompileTask.lock();
        try {
            if (this.compileTask == null || this.compileTask.getStatus() != ChunkCompileTaskGenerator.Status.PENDING) {
                ChunkCompileTaskGenerator chunkCompileTaskGenerator2;
                if (this.compileTask != null && this.compileTask.getStatus() != ChunkCompileTaskGenerator.Status.DONE) {
                    this.compileTask.finish();
                    this.compileTask = null;
                }
                this.compileTask = new ChunkCompileTaskGenerator(this, ChunkCompileTaskGenerator.Type.RESORT_TRANSPARENCY);
                this.compileTask.setCompiledChunk(this.compiledChunk);
                ChunkCompileTaskGenerator chunkCompileTaskGenerator3 = chunkCompileTaskGenerator2 = this.compileTask;
                return chunkCompileTaskGenerator3;
            }
            chunkCompileTaskGenerator = null;
        }
        finally {
            this.lockCompileTask.unlock();
        }
        return chunkCompileTaskGenerator;
    }

    protected void preRenderBlocks(WorldRenderer worldRenderer, BlockPos blockPos) {
        worldRenderer.begin(7, DefaultVertexFormats.BLOCK);
        worldRenderer.setTranslation(-blockPos.getX(), -blockPos.getY(), -blockPos.getZ());
    }

    protected void postRenderBlocks(EnumWorldBlockLayer enumWorldBlockLayer, float f2, float f3, float f4, WorldRenderer worldRenderer, CompiledChunk compiledChunk) {
        if (enumWorldBlockLayer == EnumWorldBlockLayer.TRANSLUCENT && !compiledChunk.isLayerEmpty(enumWorldBlockLayer)) {
            worldRenderer.sortVertexData(f2, f3, f4);
            compiledChunk.setState(worldRenderer.getVertexState());
        }
        worldRenderer.finishDrawing();
    }

    private void initModelviewMatrix() {
    }

    public void multModelviewMatrix() {
        GlStateManager.translate(-8.0f, -8.0f, -8.0f);
        GlStateManager.scale(1.000001f, 1.000001f, 1.000001f);
        GlStateManager.translate(8.0f, 8.0f, 8.0f);
    }

    public CompiledChunk getCompiledChunk() {
        return this.compiledChunk;
    }

    public void setCompiledChunk(CompiledChunk compiledChunk) {
        this.lockCompiledChunk.lock();
        try {
            this.compiledChunk = compiledChunk;
        }
        finally {
            this.lockCompiledChunk.unlock();
        }
    }

    public void stopCompileTask() {
        this.finishCompileTask();
        this.compiledChunk = CompiledChunk.DUMMY;
    }

    public void deleteGlResources() {
        this.stopCompileTask();
        for (int i = 0; i < BLOCK_LAYERS.length; ++i) {
            if (this.vertexBuffers[i] == null) continue;
            this.vertexBuffers[i].deleteGlBuffers();
        }
    }

    public BlockPos getPosition() {
        return this.position;
    }

    public void setNeedsUpdate(boolean bl) {
        this.needsUpdate = bl;
    }

    public void clearNeedsUpdate() {
        this.needsUpdate = false;
    }

    public boolean isNeedsUpdate() {
        return this.needsUpdate;
    }

    public BlockPos getBlockPosOffset16(EnumFacing enumFacing) {
        return this.mapEnumFacing.get(enumFacing);
    }
}

