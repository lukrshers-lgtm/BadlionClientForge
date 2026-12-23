/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04785_awF;
import net.badlion.a.C05000_bI;
import net.badlion.a.C05075_ce;
import net.minecraft.client.renderer.RegionRenderCache;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.chunk.ChunkCompileTaskGenerator;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.chunk.SetVisibility;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class C05013_bV
extends RenderChunk {
    public C05013_bV(World world, RenderGlobal renderGlobal, BlockPos blockPos, int n) {
        super(world, renderGlobal, blockPos, n);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void rebuildChunk(float f2, float f3, float f4, ChunkCompileTaskGenerator chunkCompileTaskGenerator) {
        chunkCompileTaskGenerator.getLock().lock();
        try {
            C04785_awF.gI(true);
            if (chunkCompileTaskGenerator.getStatus() == ChunkCompileTaskGenerator.Status.COMPILING) {
                BlockPos blockPos = this.getPosition();
                C05075_ce c05075_ce = (C05075_ce)this.world;
                if (blockPos.getX() < 0 || blockPos.getZ() < 0 || blockPos.getX() >= c05075_ce.eh().getWidth() || blockPos.getZ() >= c05075_ce.eh().getLength()) {
                    SetVisibility setVisibility = new SetVisibility();
                    setVisibility.setAllVisible(true);
                    CompiledChunk compiledChunk = new CompiledChunk();
                    compiledChunk.setVisibility(setVisibility);
                    chunkCompileTaskGenerator.setCompiledChunk(compiledChunk);
                    return;
                }
            }
        }
        finally {
            C04785_awF.gI(false);
            chunkCompileTaskGenerator.getLock().unlock();
        }
        super.rebuildChunk(f2, f3, f4, chunkCompileTaskGenerator);
    }

    @Override
    protected RegionRenderCache createRegionRenderCache(World world, BlockPos blockPos, BlockPos blockPos2, int n) {
        return new C05000_bI(world, blockPos, blockPos2, n);
    }
}

