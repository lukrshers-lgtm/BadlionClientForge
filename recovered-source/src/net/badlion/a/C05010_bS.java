/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02525_XI;
import net.badlion.a.C04785_awF;
import net.badlion.a.C04996_bE;
import net.badlion.a.C05002_bK;
import net.badlion.a.C05075_ce;
import net.badlion.a.C05125_db;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RegionRenderCache;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.chunk.ChunkCompileTaskGenerator;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.chunk.VisGraph;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.World;

public class C05010_bS
extends RenderChunk {
    private final VertexBuffer gE = OpenGlHelper.useVbo() ? new VertexBuffer(DefaultVertexFormats.POSITION_COLOR) : null;

    public C05010_bS(World world, RenderGlobal renderGlobal, BlockPos blockPos, int n) {
        super(world, renderGlobal, blockPos, n);
    }

    @Override
    public VertexBuffer getVertexBufferByLayer(int n) {
        return this.gE;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void rebuildChunk(float f2, float f3, float f4, ChunkCompileTaskGenerator chunkCompileTaskGenerator) {
        C05002_bK c05002_bK = new C05002_bK();
        BlockPos blockPos = this.getPosition();
        BlockPos blockPos2 = blockPos.add(15, 15, 15);
        chunkCompileTaskGenerator.getLock().lock();
        C05075_ce c05075_ce = (C05075_ce)this.world;
        C04785_awF.gI(true);
        try {
            VisGraph visGraph;
            block29: {
                RegionRenderCache regionRenderCache;
                try {
                    if (chunkCompileTaskGenerator.getStatus() != ChunkCompileTaskGenerator.Status.COMPILING) {
                        return;
                    }
                    if (blockPos.getX() < 0 || blockPos.getZ() < 0 || blockPos.getX() >= c05075_ce.eh().getWidth() || blockPos.getZ() >= c05075_ce.eh().getLength()) {
                        chunkCompileTaskGenerator.setCompiledChunk(CompiledChunk.DUMMY);
                        return;
                    }
                    regionRenderCache = new RegionRenderCache(this.world, blockPos.add(-1, -1, -1), blockPos2.add(1, 1, 1), 1);
                    chunkCompileTaskGenerator.setCompiledChunk(c05002_bK);
                }
                finally {
                    chunkCompileTaskGenerator.getLock().unlock();
                }
                visGraph = new VisGraph();
                if (regionRenderCache.extendedLevelsInChunkCache()) break block29;
                ++renderChunksUpdated;
                WorldClient worldClient = Minecraft.getMinecraft().theWorld;
                C04785_awF c04785_awF = C05125_db.getInstance().getWrapper().getActiveModProfile().getSchematica();
                EnumWorldBlockLayer enumWorldBlockLayer = EnumWorldBlockLayer.TRANSLUCENT;
                WorldRenderer worldRenderer = chunkCompileTaskGenerator.getRegionRenderCacheBuilder().getWorldRendererByLayer(enumWorldBlockLayer);
                C04996_bE.d(c04785_awF.blockDelta.doubleValue());
                for (BlockPos blockPos3 : BlockPos.getAllInBox(blockPos, blockPos2)) {
                    int n;
                    int n2;
                    boolean bl;
                    block30: {
                        Block block;
                        block31: {
                            boolean bl2;
                            block32: {
                                if (!c05075_ce.I(blockPos3) || !c05075_ce.ej().shouldUseLayer(c05075_ce, blockPos3.getY())) continue;
                                bl = false;
                                n2 = 0;
                                n = 0;
                                IBlockState iBlockState = c05075_ce.getBlockState(blockPos3);
                                block = iBlockState.getBlock();
                                if (block.isOpaqueCube()) {
                                    visGraph.func_178606_a(blockPos3);
                                }
                                C02525_XI c02525_XI = c05075_ce.em();
                                BlockPos blockPos4 = blockPos3.add(c02525_XI.getX(), c02525_XI.getY(), c02525_XI.getZ());
                                IBlockState iBlockState2 = worldClient.getBlockState(blockPos4);
                                Block block2 = iBlockState2.getBlock();
                                bl2 = c05075_ce.isAirBlock(blockPos3);
                                boolean bl3 = worldClient.isAirBlock(blockPos4);
                                if (!bl3 && bl2 && c04785_awF.highlightAir.isTrue()) {
                                    bl = true;
                                    n2 = 63;
                                    n = 0xBF00BF;
                                }
                                if (bl) break block30;
                                if (!c04785_awF.highlight.isTrue()) break block31;
                                if (bl3) break block32;
                                if (block != block2) {
                                    bl = true;
                                    n = 0xFF0000;
                                    break block31;
                                } else if (block.getMetaFromState(iBlockState) != block2.getMetaFromState(iBlockState2)) {
                                    bl = true;
                                    n = 12541696;
                                }
                                break block31;
                            }
                            if (!bl2) {
                                bl = true;
                                n = 49151;
                            }
                        }
                        if (bl) {
                            if (block.shouldSideBeRendered(c05075_ce, blockPos3.offset(EnumFacing.DOWN), EnumFacing.DOWN)) {
                                n2 |= 1;
                            }
                            if (block.shouldSideBeRendered(c05075_ce, blockPos3.offset(EnumFacing.UP), EnumFacing.UP)) {
                                n2 |= 2;
                            }
                            if (block.shouldSideBeRendered(c05075_ce, blockPos3.offset(EnumFacing.NORTH), EnumFacing.NORTH)) {
                                n2 |= 4;
                            }
                            if (block.shouldSideBeRendered(c05075_ce, blockPos3.offset(EnumFacing.SOUTH), EnumFacing.SOUTH)) {
                                n2 |= 8;
                            }
                            if (block.shouldSideBeRendered(c05075_ce, blockPos3.offset(EnumFacing.WEST), EnumFacing.WEST)) {
                                n2 |= 0x10;
                            }
                            if (block.shouldSideBeRendered(c05075_ce, blockPos3.offset(EnumFacing.EAST), EnumFacing.EAST)) {
                                n2 |= 0x20;
                            }
                        }
                    }
                    if (!bl || n2 == 0) continue;
                    if (!c05002_bK.isLayerStarted(enumWorldBlockLayer)) {
                        c05002_bK.setLayerStarted(enumWorldBlockLayer);
                        this.preRenderBlocks(worldRenderer, blockPos);
                    }
                    C04996_bE.a(worldRenderer, blockPos3, n2, 0x3F000000 | n);
                    c05002_bK.setLayerUsed(enumWorldBlockLayer);
                }
                if (c05002_bK.isLayerStarted(enumWorldBlockLayer)) {
                    this.postRenderBlocks(enumWorldBlockLayer, f2, f3, f4, worldRenderer, c05002_bK);
                }
            }
            c05002_bK.setVisibility(visGraph.computeVisibility());
            return;
        }
        finally {
            C04785_awF.gI(false);
        }
    }

    @Override
    public void preRenderBlocks(WorldRenderer worldRenderer, BlockPos blockPos) {
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_COLOR);
        worldRenderer.setTranslation(-blockPos.getX(), -blockPos.getY(), -blockPos.getZ());
    }

    @Override
    public void deleteGlResources() {
        super.deleteGlResources();
        if (this.gE != null) {
            this.gE.deleteGlBuffers();
        }
    }
}

