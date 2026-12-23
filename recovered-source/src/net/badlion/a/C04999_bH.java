/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04997_bF;
import net.badlion.a.C05009_bR;
import net.badlion.a.C05010_bS;
import net.badlion.a.C05011_bT;
import net.badlion.a.C05012_bU;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

class C04999_bH
implements C05009_bR {
    final /* synthetic */ C04997_bF gs;

    C04999_bH(C04997_bF c04997_bF) {
        this.gs = c04997_bF;
    }

    @Override
    public RenderChunk makeRenderChunk(World world, RenderGlobal renderGlobal, BlockPos blockPos, int n) {
        return new C05012_bU(world, renderGlobal, blockPos, n);
    }

    @Override
    public C05010_bS b(World world, RenderGlobal renderGlobal, BlockPos blockPos, int n) {
        return new C05011_bT(world, renderGlobal, blockPos, n);
    }
}

