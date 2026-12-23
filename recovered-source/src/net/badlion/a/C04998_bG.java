/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04997_bF;
import net.badlion.a.C05009_bR;
import net.badlion.a.C05010_bS;
import net.badlion.a.C05013_bV;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

class C04998_bG
implements C05009_bR {
    final /* synthetic */ C04997_bF gs;

    C04998_bG(C04997_bF c04997_bF) {
        this.gs = c04997_bF;
    }

    @Override
    public RenderChunk makeRenderChunk(World world, RenderGlobal renderGlobal, BlockPos blockPos, int n) {
        return new C05013_bV(world, renderGlobal, blockPos, n);
    }

    @Override
    public C05010_bS b(World world, RenderGlobal renderGlobal, BlockPos blockPos, int n) {
        return new C05010_bS(world, renderGlobal, blockPos, n);
    }
}

