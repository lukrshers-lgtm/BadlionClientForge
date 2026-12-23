/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Queues
 *  com.google.common.util.concurrent.Futures
 *  com.google.common.util.concurrent.ListenableFuture
 *  com.google.common.util.concurrent.ListenableFutureTask
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer.chunk;

import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C05125_db;
import net.badlion.a.FaceGroupedWorldRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiMemoryErrorScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;
import net.minecraft.client.renderer.VertexBufferUploader;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.WorldVertexBufferUploader;
import net.minecraft.client.renderer.chunk.ChunkCompileTaskGenerator;
import net.minecraft.client.renderer.chunk.ChunkRenderWorker;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.ListedRenderChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.util.EnumWorldBlockLayer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class ChunkRenderDispatcher {
    private static final Logger logger = LogManager.getLogger();
    private static final ThreadFactory threadFactory = new ThreadFactoryBuilder().setNameFormat("Chunk Batcher %d").setDaemon(true).build();
    private final List<ChunkRenderWorker> listThreadedWorkers;
    private final BlockingQueue<ChunkCompileTaskGenerator> queueChunkUpdates;
    private final BlockingQueue<RegionRenderCacheBuilder> queueFreeRenderBuilders;
    private final WorldVertexBufferUploader worldVertexUploader;
    private final VertexBufferUploader vertexUploader;
    protected final Queue<ListenableFutureTask<?>> queueChunkUploads;
    private ChunkRenderWorker renderWorker;
    private final List<RegionRenderCacheBuilder> listPausedBuilders;

    public ChunkRenderDispatcher() {
        block4: {
            int n;
            this.listThreadedWorkers = Lists.newArrayList();
            this.queueChunkUpdates = Queues.newArrayBlockingQueue((int)100);
            this.queueFreeRenderBuilders = Queues.newArrayBlockingQueue((int)5);
            this.worldVertexUploader = new WorldVertexBufferUploader();
            this.vertexUploader = new VertexBufferUploader();
            this.queueChunkUploads = Queues.newArrayDeque();
            this.listPausedBuilders = Lists.newArrayList();
            for (n = 0; n < 2; ++n) {
                ChunkRenderWorker chunkRenderWorker = new ChunkRenderWorker(this);
                Thread thread = threadFactory.newThread(chunkRenderWorker);
                thread.start();
                this.listThreadedWorkers.add(chunkRenderWorker);
            }
            try {
                for (n = 0; n < 5; ++n) {
                    this.queueFreeRenderBuilders.add(new RegionRenderCacheBuilder());
                }
                this.renderWorker = new ChunkRenderWorker(this, new RegionRenderCacheBuilder());
            }
            catch (OutOfMemoryError outOfMemoryError) {
                if (!C05125_db.getInstance().fC().ayw()) break block4;
                C05125_db.getInstance().fC().ayq();
                Minecraft.getMinecraft().displayGuiScreen(new GuiMemoryErrorScreen());
            }
        }
    }

    public String getDebugInfo() {
        return String.format("pC: %03d, pU: %1d, aB: %1d", this.queueChunkUpdates.size(), this.queueChunkUploads.size(), this.queueFreeRenderBuilders.size());
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean runChunkUploads(long l) {
        long l2;
        boolean bl;
        boolean bl2 = false;
        do {
            bl = false;
            Queue<ListenableFutureTask<?>> queue = this.queueChunkUploads;
            synchronized (queue) {
                if (!this.queueChunkUploads.isEmpty()) {
                    this.queueChunkUploads.poll().run();
                    bl = true;
                    bl2 = true;
                }
            }
        } while (l != 0L && bl && (l2 = l - System.nanoTime()) >= 0L);
        return bl2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean updateChunkLater(RenderChunk renderChunk) {
        boolean bl;
        renderChunk.getLockCompileTask().lock();
        try {
            final ChunkCompileTaskGenerator chunkCompileTaskGenerator = renderChunk.makeCompileTaskChunk();
            chunkCompileTaskGenerator.addFinishRunnable(new Runnable(){

                @Override
                public void run() {
                    ChunkRenderDispatcher.this.queueChunkUpdates.remove(chunkCompileTaskGenerator);
                }
            });
            boolean bl2 = this.queueChunkUpdates.offer(chunkCompileTaskGenerator);
            if (!bl2) {
                chunkCompileTaskGenerator.finish();
            }
            bl = bl2;
        }
        finally {
            renderChunk.getLockCompileTask().unlock();
        }
        return bl;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean updateChunkNow(RenderChunk renderChunk) {
        boolean bl;
        renderChunk.getLockCompileTask().lock();
        try {
            ChunkCompileTaskGenerator chunkCompileTaskGenerator = renderChunk.makeCompileTaskChunk();
            try {
                this.renderWorker.processTask(chunkCompileTaskGenerator);
            }
            catch (InterruptedException interruptedException) {
                // empty catch block
            }
            bl = true;
        }
        finally {
            renderChunk.getLockCompileTask().unlock();
        }
        return bl;
    }

    public void stopChunkUpdates() {
        this.clearChunkUpdates();
        while (this.runChunkUploads(0L)) {
        }
        ArrayList arrayList = Lists.newArrayList();
        while (arrayList.size() != 5) {
            try {
                arrayList.add(this.allocateRenderBuilder());
            }
            catch (InterruptedException interruptedException) {}
        }
        this.queueFreeRenderBuilders.addAll(arrayList);
    }

    public void freeRenderBuilder(RegionRenderCacheBuilder regionRenderCacheBuilder) {
        this.queueFreeRenderBuilders.add(regionRenderCacheBuilder);
    }

    public RegionRenderCacheBuilder allocateRenderBuilder() {
        return this.queueFreeRenderBuilders.take();
    }

    public ChunkCompileTaskGenerator getNextChunkUpdate() {
        return this.queueChunkUpdates.take();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean updateTransparencyLater(RenderChunk renderChunk) {
        boolean bl;
        renderChunk.getLockCompileTask().lock();
        try {
            final ChunkCompileTaskGenerator chunkCompileTaskGenerator = renderChunk.makeCompileTaskTransparency();
            if (chunkCompileTaskGenerator == null) {
                boolean bl2;
                boolean bl3 = bl2 = true;
                return bl3;
            }
            chunkCompileTaskGenerator.addFinishRunnable(new Runnable(){

                @Override
                public void run() {
                    ChunkRenderDispatcher.this.queueChunkUpdates.remove(chunkCompileTaskGenerator);
                }
            });
            bl = this.queueChunkUpdates.offer(chunkCompileTaskGenerator);
        }
        finally {
            renderChunk.getLockCompileTask().unlock();
        }
        return bl;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public ListenableFuture<Object> uploadChunk(final EnumWorldBlockLayer enumWorldBlockLayer, final WorldRenderer worldRenderer, final RenderChunk renderChunk, final CompiledChunk compiledChunk) {
        if (Minecraft.getMinecraft().isCallingFromMinecraftThread()) {
            if (OpenGlHelper.useVbo()) {
                this.uploadVertexBuffer(worldRenderer, renderChunk.getVertexBufferByLayer(enumWorldBlockLayer.ordinal()));
            } else {
                this.uploadDisplayList(worldRenderer, ((ListedRenderChunk)renderChunk).getDisplayList(enumWorldBlockLayer, compiledChunk), renderChunk);
            }
            worldRenderer.setTranslation(0.0, 0.0, 0.0);
            return Futures.immediateFuture(null);
        }
        ListenableFutureTask listenableFutureTask = ListenableFutureTask.create((Runnable)new Runnable(){

            @Override
            public void run() {
                ChunkRenderDispatcher.this.uploadChunk(enumWorldBlockLayer, worldRenderer, renderChunk, compiledChunk);
            }
        }, null);
        Queue<ListenableFutureTask<?>> queue = this.queueChunkUploads;
        synchronized (queue) {
            this.queueChunkUploads.add(listenableFutureTask);
            return listenableFutureTask;
        }
    }

    protected void uploadDisplayList(WorldRenderer worldRenderer, int n, RenderChunk renderChunk) {
        GL11.glNewList((int)n, (int)4864);
        GlStateManager.pushMatrix();
        renderChunk.multModelviewMatrix();
        this.worldVertexUploader.draw(worldRenderer);
        GlStateManager.popMatrix();
        GL11.glEndList();
    }

    protected void uploadVertexBuffer(WorldRenderer worldRenderer, VertexBuffer vertexBuffer) {
        if (worldRenderer instanceof FaceGroupedWorldRenderer && !FaceGroupedWorldRenderer.eQ()) {
            int[] nArray = ((FaceGroupedWorldRenderer)worldRenderer).faceVertexCount;
            vertexBuffer.faceVertexCount = Arrays.copyOf(nArray, nArray.length);
        }
        this.vertexUploader.setVertexBuffer(vertexBuffer);
        this.vertexUploader.draw(worldRenderer);
    }

    public void clearChunkUpdates() {
        while (!this.queueChunkUpdates.isEmpty()) {
            ChunkCompileTaskGenerator chunkCompileTaskGenerator = (ChunkCompileTaskGenerator)this.queueChunkUpdates.poll();
            if (chunkCompileTaskGenerator == null) continue;
            chunkCompileTaskGenerator.finish();
        }
    }

    public boolean hasChunkUpdates() {
        return this.queueChunkUpdates.isEmpty() && this.queueChunkUploads.isEmpty();
    }

    public void pauseChunkUpdates() {
        while (this.listPausedBuilders.size() != 5) {
            try {
                this.runChunkUploads(Long.MAX_VALUE);
                RegionRenderCacheBuilder regionRenderCacheBuilder = this.queueFreeRenderBuilders.poll(100L, TimeUnit.MILLISECONDS);
                if (regionRenderCacheBuilder == null) continue;
                this.listPausedBuilders.add(regionRenderCacheBuilder);
            }
            catch (InterruptedException interruptedException) {}
        }
    }

    public void resumeChunkUpdates() {
        this.queueFreeRenderBuilders.addAll(this.listPausedBuilders);
        this.listPausedBuilders.clear();
    }
}

