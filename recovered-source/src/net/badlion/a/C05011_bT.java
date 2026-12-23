/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05010_bS;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.World;

public class C05011_bT
extends C05010_bS {
    private final int gF = GLAllocation.generateDisplayLists(1);

    public C05011_bT(World world, RenderGlobal renderGlobal, BlockPos blockPos, int n) {
        super(world, renderGlobal, blockPos, n);
    }

    public int a(EnumWorldBlockLayer enumWorldBlockLayer, CompiledChunk compiledChunk) {
        return !compiledChunk.isLayerEmpty(enumWorldBlockLayer) ? this.gF : -1;
    }

    @Override
    public void deleteGlResources() {
        super.deleteGlResources();
        GLAllocation.deleteDisplayLists(this.gF);
    }
}

