/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.chunk.IRenderChunkFactory;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class ViewFrustum {
    protected final RenderGlobal renderGlobal;
    protected final World world;
    protected int countChunksY;
    protected int countChunksX;
    protected int countChunksZ;
    public RenderChunk[] renderChunks;

    public ViewFrustum(World world, int n, RenderGlobal renderGlobal, IRenderChunkFactory iRenderChunkFactory) {
        this.renderGlobal = renderGlobal;
        this.world = world;
        this.setCountChunksXYZ(n);
        this.createRenderChunks(iRenderChunkFactory);
    }

    protected void createRenderChunks(IRenderChunkFactory iRenderChunkFactory) {
        int n = this.countChunksX * this.countChunksY * this.countChunksZ;
        this.renderChunks = new RenderChunk[n];
        int n2 = 0;
        for (int i = 0; i < this.countChunksY; ++i) {
            for (int j = 0; j < this.countChunksX; ++j) {
                for (int k = 0; k < this.countChunksZ; ++k) {
                    int n3 = (k * this.countChunksY + i) * this.countChunksX + j;
                    RenderChunk renderChunk = iRenderChunkFactory.makeRenderChunk(this.world, this.renderGlobal, BlockPos.ORIGIN, n2++);
                    renderChunk.setPosition(j * 16, i * 16, k * 16);
                    this.renderChunks[n3] = renderChunk;
                }
            }
        }
    }

    public void deleteGlResources() {
        for (RenderChunk renderChunk : this.renderChunks) {
            renderChunk.deleteGlResources();
        }
    }

    protected void setCountChunksXYZ(int n) {
        int n2;
        this.countChunksX = n2 = n * 2 + 1;
        this.countChunksY = 16;
        this.countChunksZ = n2;
    }

    public void updateChunkPositions(double d2, double d3) {
        int n = MathHelper.floor_double(d2) - 8;
        int n2 = MathHelper.floor_double(d3) - 8;
        int n3 = this.countChunksX * 16;
        for (int i = 0; i < this.countChunksX; ++i) {
            int n4 = this.func_178157_a(n, n3, i);
            for (int j = 0; j < this.countChunksZ; ++j) {
                int n5 = this.func_178157_a(n2, n3, j);
                for (int k = 0; k < this.countChunksY; ++k) {
                    int n6 = k * 16;
                    RenderChunk renderChunk = this.renderChunks[(j * this.countChunksY + k) * this.countChunksX + i];
                    BlockPos blockPos = renderChunk.getPosition();
                    if (n4 == blockPos.getX() && n6 == blockPos.getY() && n5 == blockPos.getZ()) continue;
                    renderChunk.setPosition(n4, n6, n5);
                }
            }
        }
    }

    private int func_178157_a(int n, int n2, int n3) {
        int n4 = n3 * 16;
        int n5 = n4 - n + n2 / 2;
        if (n5 < 0) {
            n5 -= n2 - 1;
        }
        return n4 - n5 / n2 * n2;
    }

    public void markBlocksForUpdate(int n, int n2, int n3, int n4, int n5, int n6) {
        int n7 = MathHelper.bucketInt(n, 16);
        int n8 = MathHelper.bucketInt(n2, 16);
        int n9 = MathHelper.bucketInt(n3, 16);
        int n10 = MathHelper.bucketInt(n4, 16);
        int n11 = MathHelper.bucketInt(n5, 16);
        int n12 = MathHelper.bucketInt(n6, 16);
        for (int i = n7; i <= n10; ++i) {
            int n13 = i % this.countChunksX;
            if (n13 < 0) {
                n13 += this.countChunksX;
            }
            for (int j = n8; j <= n11; ++j) {
                int n14 = j % this.countChunksY;
                if (n14 < 0) {
                    n14 += this.countChunksY;
                }
                for (int k = n9; k <= n12; ++k) {
                    int n15 = k % this.countChunksZ;
                    if (n15 < 0) {
                        n15 += this.countChunksZ;
                    }
                    int n16 = (n15 * this.countChunksY + n14) * this.countChunksX + n13;
                    RenderChunk renderChunk = this.renderChunks[n16];
                    renderChunk.setNeedsUpdate(true);
                }
            }
        }
    }

    public RenderChunk getRenderChunk(int n, int n2, int n3) {
        int n4 = MathHelper.bucketInt(n, 16);
        int n5 = MathHelper.bucketInt(n2, 16);
        int n6 = MathHelper.bucketInt(n3, 16);
        if (n5 >= 0 && n5 < this.countChunksY) {
            if ((n4 %= this.countChunksX) < 0) {
                n4 += this.countChunksX;
            }
            if ((n6 %= this.countChunksZ) < 0) {
                n6 += this.countChunksZ;
            }
            int n7 = (n6 * this.countChunksY + n5) * this.countChunksX + n4;
            return this.renderChunks[n7];
        }
        return null;
    }

    public RenderChunk getRenderChunk(BlockPos blockPos) {
        return this.getRenderChunk(blockPos.getX(), blockPos.getY(), blockPos.getZ());
    }
}

