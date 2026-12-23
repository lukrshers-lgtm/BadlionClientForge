/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer;

import java.util.List;
import net.minecraft.client.renderer.ChunkRenderContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.chunk.ListedRenderChunk;
import net.minecraft.util.EnumWorldBlockLayer;
import org.lwjgl.opengl.GL11;

public class RenderList
extends ChunkRenderContainer {
    @Override
    public void renderChunkLayer(EnumWorldBlockLayer enumWorldBlockLayer) {
        if (this.initialized) {
            List list = this.renderChunks;
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                ListedRenderChunk listedRenderChunk;
                ListedRenderChunk listedRenderChunk2 = listedRenderChunk = (ListedRenderChunk)list.get(i);
                GlStateManager.pushMatrix();
                this.preRenderChunk(listedRenderChunk);
                GL11.glCallList((int)listedRenderChunk2.getDisplayList(enumWorldBlockLayer, listedRenderChunk2.getCompiledChunk()));
                GlStateManager.popMatrix();
            }
            GlStateManager.resetColor();
            this.renderChunks.clear();
        }
    }
}

