/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02463_W;
import net.badlion.a.C05005_bN;
import net.badlion.a.C05010_bS;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.util.EnumWorldBlockLayer;
import org.lwjgl.opengl.GL11;

public class C05007_bP
extends C05005_bN {
    @Override
    public void renderChunkLayer(EnumWorldBlockLayer enumWorldBlockLayer) {
        Object object;
        Object object22;
        GL11.glEnableClientState((int)32884);
        OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit);
        GL11.glEnableClientState((int)32888);
        OpenGlHelper.setClientActiveTexture(OpenGlHelper.lightmapTexUnit);
        GL11.glEnableClientState((int)32888);
        OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit);
        GL11.glEnableClientState((int)32886);
        if (this.initialized) {
            if (Minecraft.getMinecraft().gameSettings.ofRenderRegions) {
                this.renderChunkLayer(this.renderChunks, this, (Object)enumWorldBlockLayer);
            } else {
                for (Object object22 : this.renderChunks) {
                    object = ((RenderChunk)object22).getVertexBufferByLayer(enumWorldBlockLayer.ordinal());
                    GlStateManager.pushMatrix();
                    this.preRenderChunk((RenderChunk)object22);
                    ((RenderChunk)object22).multModelviewMatrix();
                    ((VertexBuffer)object).bindBuffer();
                    C02463_W.cX();
                    ((VertexBuffer)object).drawArrays(7);
                    GlStateManager.popMatrix();
                }
            }
            OpenGlHelper.glBindBuffer(OpenGlHelper.GL_ARRAY_BUFFER, 0);
            GlStateManager.resetColor();
            this.renderChunks.clear();
        }
        List<VertexFormatElement> list = DefaultVertexFormats.BLOCK.getElements();
        object22 = list.iterator();
        while (object22.hasNext()) {
            object = object22.next();
            VertexFormatElement.EnumUsage enumUsage = ((VertexFormatElement)object).getUsage();
            int n = ((VertexFormatElement)object).getIndex();
            switch (enumUsage) {
                case POSITION: {
                    GL11.glDisableClientState((int)32884);
                    break;
                }
                case UV: {
                    OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit + n);
                    GL11.glDisableClientState((int)32888);
                    OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit);
                    break;
                }
                case COLOR: {
                    GL11.glDisableClientState((int)32886);
                    GlStateManager.resetColor();
                }
            }
        }
    }

    @Override
    public void ee() {
        if (this.initialized) {
            GL11.glEnableClientState((int)32884);
            GL11.glEnableClientState((int)32886);
            for (C05010_bS c05010_bS : this.gD) {
                VertexBuffer vertexBuffer = c05010_bS.getVertexBufferByLayer(EnumWorldBlockLayer.TRANSLUCENT.ordinal());
                GlStateManager.pushMatrix();
                this.preRenderChunk(c05010_bS);
                c05010_bS.multModelviewMatrix();
                vertexBuffer.bindBuffer();
                this.ef();
                vertexBuffer.drawArrays(7);
                GlStateManager.popMatrix();
            }
            OpenGlHelper.glBindBuffer(OpenGlHelper.GL_ARRAY_BUFFER, 0);
            GlStateManager.resetColor();
            this.gD.clear();
            GL11.glDisableClientState((int)32886);
            GL11.glDisableClientState((int)32884);
        }
    }

    private void ef() {
        GL11.glVertexPointer((int)3, (int)5126, (int)16, (long)0L);
        GL11.glColorPointer((int)4, (int)5121, (int)16, (long)12L);
    }
}

