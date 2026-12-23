/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05009_bR;
import net.badlion.a.C05010_bS;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.ViewFrustum;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class C05001_bJ
extends ViewFrustum {
    public C05010_bS[] gx;

    public C05001_bJ(World world, int n, RenderGlobal renderGlobal, C05009_bR c05009_bR) {
        super(world, n, renderGlobal, c05009_bR);
        this.a(c05009_bR);
    }

    protected void a(C05009_bR c05009_bR) {
        int n = this.countChunksX * this.countChunksY * this.countChunksZ;
        this.gx = new C05010_bS[n];
        int n2 = 0;
        for (int i = 0; i < this.countChunksX; ++i) {
            for (int j = 0; j < this.countChunksY; ++j) {
                for (int k = 0; k < this.countChunksZ; ++k) {
                    int n3 = (k * this.countChunksY + j) * this.countChunksX + i;
                    BlockPos blockPos = new BlockPos(i * 16, j * 16, k * 16);
                    this.gx[n3] = c05009_bR.b(this.world, this.renderGlobal, blockPos, n2++);
                }
            }
        }
    }

    @Override
    public void deleteGlResources() {
        super.deleteGlResources();
        for (C05010_bS c05010_bS : this.gx) {
            c05010_bS.deleteGlResources();
        }
    }

    @Override
    public void updateChunkPositions(double d2, double d3) {
        super.updateChunkPositions(d2, d3);
        int n = MathHelper.floor_double(d2) - 8;
        int n2 = MathHelper.floor_double(d3) - 8;
        int n3 = this.countChunksX * 16;
        for (int i = 0; i < this.countChunksX; ++i) {
            int n4 = this.h(n, n3, i);
            for (int j = 0; j < this.countChunksZ; ++j) {
                int n5 = this.h(n2, n3, j);
                for (int k = 0; k < this.countChunksY; ++k) {
                    int n6 = k * 16;
                    BlockPos blockPos = new BlockPos(n4, n6, n5);
                    C05010_bS c05010_bS = this.gx[(j * this.countChunksY + k) * this.countChunksX + i];
                    if (blockPos.equals(c05010_bS.getPosition())) continue;
                    c05010_bS.setPosition(blockPos);
                }
            }
        }
    }

    private int h(int n, int n2, int n3) {
        int n4 = n3 * 16;
        int n5 = n4 - n + n2 / 2;
        if (n5 < 0) {
            n5 -= n2 - 1;
        }
        return n4 - n5 / n2 * n2;
    }

    @Override
    public void markBlocksForUpdate(int n, int n2, int n3, int n4, int n5, int n6) {
        super.markBlocksForUpdate(n, n2, n3, n4, n5, n6);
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
                    C05010_bS c05010_bS = this.gx[n16];
                    c05010_bS.setNeedsUpdate(true);
                }
            }
        }
    }

    public C05010_bS H(BlockPos blockPos) {
        int n = MathHelper.bucketInt(blockPos.getX(), 16);
        int n2 = MathHelper.bucketInt(blockPos.getY(), 16);
        int n3 = MathHelper.bucketInt(blockPos.getZ(), 16);
        if (n2 >= 0 && n2 < this.countChunksY) {
            if ((n %= this.countChunksX) < 0) {
                n += this.countChunksX;
            }
            if ((n3 %= this.countChunksZ) < 0) {
                n3 += this.countChunksZ;
            }
            int n4 = (n3 * this.countChunksY + n2) * this.countChunksX + n;
            return this.gx[n4];
        }
        return null;
    }
}

