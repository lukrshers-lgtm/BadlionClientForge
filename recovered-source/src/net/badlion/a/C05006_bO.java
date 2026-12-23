/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import net.badlion.a.C05005_bN;
import net.badlion.a.C05010_bS;
import net.badlion.a.C05011_bT;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.chunk.ListedRenderChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.EnumWorldBlockLayer;
import org.lwjgl.opengl.GL11;

public class C05006_bO
extends C05005_bN {
    @Override
    public void renderChunkLayer(EnumWorldBlockLayer enumWorldBlockLayer) {
        if (this.initialized) {
            for (RenderChunk renderChunk : this.renderChunks) {
                ListedRenderChunk listedRenderChunk = (ListedRenderChunk)renderChunk;
                GlStateManager.pushMatrix();
                this.preRenderChunk(renderChunk);
                GL11.glCallList((int)listedRenderChunk.getDisplayList(enumWorldBlockLayer, listedRenderChunk.getCompiledChunk()));
                GlStateManager.popMatrix();
            }
            GlStateManager.resetColor();
            this.renderChunks.clear();
        }
    }

    @Override
    public void ee() {
        if (this.initialized) {
            for (C05010_bS c05010_bS : this.gD) {
                C05011_bT c05011_bT = (C05011_bT)c05010_bS;
                GlStateManager.pushMatrix();
                this.preRenderChunk(c05010_bS);
                GL11.glCallList((int)c05011_bT.a(EnumWorldBlockLayer.TRANSLUCENT, c05011_bT.getCompiledChunk()));
                GlStateManager.popMatrix();
            }
        }
        GlStateManager.resetColor();
        this.gD.clear();
    }
}

