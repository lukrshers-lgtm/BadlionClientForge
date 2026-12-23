/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.Futures
 *  com.google.common.util.concurrent.ListenableFuture
 *  com.google.common.util.concurrent.ListenableFutureTask
 */
package net.badlion.a;

import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import java.util.Queue;
import net.badlion.a.C05004_bM;
import net.badlion.a.C05011_bT;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.chunk.ChunkRenderDispatcher;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.EnumWorldBlockLayer;

public class C05003_bL
extends ChunkRenderDispatcher {
    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public ListenableFuture<Object> uploadChunk(EnumWorldBlockLayer enumWorldBlockLayer, WorldRenderer worldRenderer, RenderChunk renderChunk, CompiledChunk compiledChunk) {
        if (Minecraft.getMinecraft().isCallingFromMinecraftThread()) {
            if (OpenGlHelper.useVbo()) {
                this.uploadVertexBuffer(worldRenderer, renderChunk.getVertexBufferByLayer(enumWorldBlockLayer.ordinal()));
            } else {
                this.uploadDisplayList(worldRenderer, ((C05011_bT)renderChunk).a(enumWorldBlockLayer, compiledChunk), renderChunk);
            }
            worldRenderer.setTranslation(0.0, 0.0, 0.0);
            return Futures.immediateFuture(null);
        }
        ListenableFutureTask listenableFutureTask = ListenableFutureTask.create((Runnable)new C05004_bM(this, enumWorldBlockLayer, worldRenderer, renderChunk, compiledChunk), null);
        Queue queue = this.queueChunkUploads;
        synchronized (queue) {
            this.queueChunkUploads.add(listenableFutureTask);
            return listenableFutureTask;
        }
    }
}

