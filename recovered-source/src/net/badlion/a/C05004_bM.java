/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05003_bL;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.EnumWorldBlockLayer;

class C05004_bM
implements Runnable {
    final /* synthetic */ EnumWorldBlockLayer gy;
    final /* synthetic */ WorldRenderer gz;
    final /* synthetic */ RenderChunk gA;
    final /* synthetic */ CompiledChunk gB;
    final /* synthetic */ C05003_bL gC;

    C05004_bM(C05003_bL c05003_bL, EnumWorldBlockLayer enumWorldBlockLayer, WorldRenderer worldRenderer, RenderChunk renderChunk, CompiledChunk compiledChunk) {
        this.gC = c05003_bL;
        this.gy = enumWorldBlockLayer;
        this.gz = worldRenderer;
        this.gA = renderChunk;
        this.gB = compiledChunk;
    }

    @Override
    public void run() {
        this.gC.uploadChunk(this.gy, this.gz, this.gA, this.gB);
    }
}

