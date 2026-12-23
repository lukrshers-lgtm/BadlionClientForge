/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.WorldVertexBufferUploader;

public class Tessellator {
    private WorldRenderer worldRenderer;
    private WorldVertexBufferUploader vboUploader = new WorldVertexBufferUploader();
    private static final Tessellator instance = new Tessellator(0x200000);

    public static Tessellator getInstance() {
        return instance;
    }

    public Tessellator(int n) {
        this.worldRenderer = new WorldRenderer(n);
    }

    public void draw() {
        boolean bl;
        boolean bl2 = bl = Minecraft.getMinecraft().renderGlobal != null && Minecraft.getMinecraft().renderGlobal.renderingTileEntities && this == Tessellator.getInstance();
        if (bl) {
            Minecraft.getMinecraft().renderGlobal.finishTileEntities();
        }
        this.worldRenderer.finishDrawing();
        this.vboUploader.draw(this.worldRenderer);
        if (bl) {
            Minecraft.getMinecraft().renderGlobal.startTileEntities();
        }
    }

    public WorldRenderer getWorldRenderer() {
        return this.worldRenderer;
    }
}

