/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.util.MathHelper;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class C05053_cI {
    private static final VertexBuffer il = new VertexBuffer(DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
    private static boolean im;
    private static Vector3d in;
    private static float io;
    private static float iq;
    private static float minY;
    private static float maxY;

    public static void a(WorldRenderer worldRenderer, float f2, float f3, float f4, float f5, float f6, float f7, boolean bl, int n) {
        float f8 = 1.0f / (float)n;
        Vector3d vector3d = new Vector3d((double)f5, (double)f6, (double)f7);
        int n2 = MathHelper.floor_float(f2 * f8 * 0.125f) * 8;
        int n3 = MathHelper.floor_float(f4 * f8 * 0.125f) * 8;
        boolean bl2 = false;
        if (im != bl) {
            im = bl;
            bl2 = true;
        }
        if (in == null || in.distance((Vector3dc)vector3d) > 2.0E-4) {
            in = vector3d;
            bl2 = true;
        }
        if (io != (float)n2) {
            io = n2;
            bl2 = true;
        }
        if (bl && (f3 < minY || f3 > maxY)) {
            if (f3 < -5.0f) {
                minY = Float.NEGATIVE_INFINITY;
                maxY = -5.0f;
            } else if (f3 > 5.0f) {
                minY = 5.0f;
                maxY = Float.POSITIVE_INFINITY;
            } else {
                minY = -5.0f;
                maxY = 5.0f;
            }
            bl2 = true;
        }
        if (iq != (float)n3) {
            iq = n3;
            bl2 = true;
        }
        if (bl2) {
            if (bl) {
                C05053_cI.a(worldRenderer, n2, f3, n3, f5, f6, f7, n);
            } else {
                C05053_cI.a(worldRenderer, n2, n3, f5, f6, f7, n);
            }
        }
        il.bindBuffer();
        GL11.glEnableClientState((int)32884);
        GL11.glEnableClientState((int)32888);
        GL11.glEnableClientState((int)32886);
        GL11.glEnableClientState((int)32885);
        GL11.glVertexPointer((int)3, (int)5126, (int)28, (long)0L);
        GL11.glTexCoordPointer((int)2, (int)5126, (int)28, (long)12L);
        GL11.glColorPointer((int)4, (int)5121, (int)28, (long)20L);
        GL11.glNormalPointer((int)5120, (int)28, (long)24L);
        GlStateManager.pushMatrix();
        GlStateManager.translate(-f2, f3, -f4);
        il.drawArrays(7);
        GlStateManager.popMatrix();
        GL11.glDisableClientState((int)32884);
        GL11.glDisableClientState((int)32888);
        GL11.glDisableClientState((int)32886);
        GL11.glDisableClientState((int)32885);
        il.unbindBuffer();
    }

    private static void a(WorldRenderer worldRenderer, int n, int n2, float f2, float f3, float f4, int n3) {
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        for (int i = -3; i <= 3; ++i) {
            for (int j = -3; j <= 3; ++j) {
                int n4 = i * 8 + n;
                int n5 = j * 8 + n2;
                worldRenderer.pos(n4 * n3, 0.0, (n5 + 8) * n3).tex((double)n4 * 0.00390625, (double)(n5 + 8) * 0.00390625).color(f2, f3, f4, 0.8f).normal(0.0f, -1.0f, 0.0f).endVertex();
                worldRenderer.pos((n4 + 8) * n3, 0.0, (n5 + 8) * n3).tex((double)(n4 + 8) * 0.00390625, (double)(n5 + 8) * 0.00390625).color(f2, f3, f4, 0.8f).normal(0.0f, -1.0f, 0.0f).endVertex();
                worldRenderer.pos((n4 + 8) * n3, 0.0, n5 * n3).tex((double)(n4 + 8) * 0.00390625, (double)n5 * 0.00390625).color(f2, f3, f4, 0.8f).normal(0.0f, -1.0f, 0.0f).endVertex();
                worldRenderer.pos(n4 * n3, 0.0, n5 * n3).tex((double)n4 * 0.00390625, (double)n5 * 0.00390625).color(f2, f3, f4, 0.8f).normal(0.0f, -1.0f, 0.0f).endVertex();
            }
        }
        worldRenderer.finishDrawing();
        worldRenderer.reset();
        il.bufferData(worldRenderer.getByteBuffer());
    }

    private static void a(WorldRenderer worldRenderer, int n, float f2, int n2, float f3, float f4, float f5, int n3) {
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        for (int i = -3; i <= 3; ++i) {
            for (int j = -3; j <= 3; ++j) {
                int n4;
                float f6;
                float f7;
                float f8;
                int n5 = i * 8 + n;
                int n6 = j * 8 + n2;
                if (f2 > -5.0f) {
                    f8 = f3 * 0.7f;
                    f7 = f4 * 0.7f;
                    f6 = f5 * 0.7f;
                    worldRenderer.pos(n5 * n3, 0.0, (n6 + 8) * n3).tex((double)n5 * 0.00390625, (double)(n6 + 8) * 0.00390625).color(f8, f7, f6, 0.8f).normal(0.0f, -1.0f, 0.0f).endVertex();
                    worldRenderer.pos((n5 + 8) * n3, 0.0, (n6 + 8) * n3).tex((double)(n5 + 8) * 0.00390625, (double)(n6 + 8) * 0.00390625).color(f8, f7, f6, 0.8f).normal(0.0f, -1.0f, 0.0f).endVertex();
                    worldRenderer.pos((n5 + 8) * n3, 0.0, n6 * n3).tex((double)(n5 + 8) * 0.00390625, (double)n6 * 0.00390625).color(f8, f7, f6, 0.8f).normal(0.0f, -1.0f, 0.0f).endVertex();
                    worldRenderer.pos(n5 * n3, 0.0, n6 * n3).tex((double)n5 * 0.00390625, (double)n6 * 0.00390625).color(f8, f7, f6, 0.8f).normal(0.0f, -1.0f, 0.0f).endVertex();
                }
                if (f2 <= 5.0f) {
                    worldRenderer.pos(n5 * n3, 4.0, (n6 + 8) * n3).tex((double)n5 * 0.00390625, (double)(n6 + 8) * 0.00390625).color(f3, f4, f5, 0.8f).normal(0.0f, -1.0f, 0.0f).endVertex();
                    worldRenderer.pos((n5 + 8) * n3, 4.0, (n6 + 8) * n3).tex((double)(n5 + 8) * 0.00390625, (double)(n6 + 8) * 0.00390625).color(f3, f4, f5, 0.8f).normal(0.0f, -1.0f, 0.0f).endVertex();
                    worldRenderer.pos((n5 + 8) * n3, 4.0, n6 * n3).tex((double)(n5 + 8) * 0.00390625, (double)n6 * 0.00390625).color(f3, f4, f5, 0.8f).normal(0.0f, -1.0f, 0.0f).endVertex();
                    worldRenderer.pos(n5 * n3, 4.0, n6 * n3).tex((double)n5 * 0.00390625, (double)n6 * 0.00390625).color(f3, f4, f5, 0.8f).normal(0.0f, -1.0f, 0.0f).endVertex();
                }
                if (i > -1) {
                    f8 = f3 * 0.9f;
                    f7 = f4 * 0.9f;
                    f6 = f5 * 0.9f;
                    for (n4 = 0; n4 < 8; ++n4) {
                        worldRenderer.pos((n5 + n4) * n3, 0.0, (n6 + 8) * n3).tex(((double)(n5 + n4) + 0.5) * 0.00390625, (double)(n6 + 8) * 0.00390625).color(f8, f7, f6, 0.8f).normal(-1.0f, 0.0f, 0.0f).endVertex();
                        worldRenderer.pos((n5 + n4) * n3, 4.0, (n6 + 8) * n3).tex(((double)(n5 + n4) + 0.5) * 0.00390625, (double)(n6 + 8) * 0.00390625).color(f8, f7, f6, 0.8f).normal(-1.0f, 0.0f, 0.0f).endVertex();
                        worldRenderer.pos((n5 + n4) * n3, 4.0, n6 * n3).tex(((double)(n5 + n4) + 0.5) * 0.00390625, (double)n6 * 0.00390625).color(f8, f7, f6, 0.8f).normal(-1.0f, 0.0f, 0.0f).endVertex();
                        worldRenderer.pos((n5 + n4) * n3, 0.0, n6 * n3).tex(((double)(n5 + n4) + 0.5) * 0.00390625, (double)n6 * 0.00390625).color(f8, f7, f6, 0.8f).normal(-1.0f, 0.0f, 0.0f).endVertex();
                    }
                }
                if (i <= 1) {
                    f8 = f3 * 0.9f;
                    f7 = f4 * 0.9f;
                    f6 = f5 * 0.9f;
                    for (n4 = 0; n4 < 8; ++n4) {
                        worldRenderer.pos((n5 + n4 + 1) * n3, 0.0, (n6 + 8) * n3).tex(((double)(n5 + n4) + 0.5) * 0.00390625, (double)(n6 + 8) * 0.00390625).color(f8, f7, f6, 0.8f).normal(1.0f, 0.0f, 0.0f).endVertex();
                        worldRenderer.pos((n5 + n4 + 1) * n3, 4.0, (n6 + 8) * n3).tex(((double)(n5 + n4) + 0.5) * 0.00390625, (double)(n6 + 8) * 0.00390625).color(f8, f7, f6, 0.8f).normal(1.0f, 0.0f, 0.0f).endVertex();
                        worldRenderer.pos((n5 + n4 + 1) * n3, 4.0, n6 * n3).tex(((double)(n5 + n4) + 0.5) * 0.00390625, (double)n6 * 0.00390625).color(f8, f7, f6, 0.8f).normal(1.0f, 0.0f, 0.0f).endVertex();
                        worldRenderer.pos((n5 + n4 + 1) * n3, 0.0, n6 * n3).tex(((double)(n5 + n4) + 0.5) * 0.00390625, (double)n6 * 0.00390625).color(f8, f7, f6, 0.8f).normal(1.0f, 0.0f, 0.0f).endVertex();
                    }
                }
                if (j > -1) {
                    f8 = f3 * 0.8f;
                    f7 = f4 * 0.8f;
                    f6 = f5 * 0.8f;
                    for (n4 = 0; n4 < 8; ++n4) {
                        worldRenderer.pos(n5 * n3, 4.0, (n6 + n4) * n3).tex((double)n5 * 0.00390625, ((double)(n6 + n4) + 0.5) * 0.00390625).color(f8, f7, f6, 0.8f).normal(0.0f, 0.0f, -1.0f).endVertex();
                        worldRenderer.pos((n5 + 8) * n3, 4.0, (n6 + n4) * n3).tex((double)(n5 + 8) * 0.00390625, ((double)(n6 + n4) + 0.5) * 0.00390625).color(f8, f7, f6, 0.8f).normal(0.0f, 0.0f, -1.0f).endVertex();
                        worldRenderer.pos((n5 + 8) * n3, 0.0, (n6 + n4) * n3).tex((double)(n5 + 8) * 0.00390625, ((double)(n6 + n4) + 0.5) * 0.00390625).color(f8, f7, f6, 0.8f).normal(0.0f, 0.0f, -1.0f).endVertex();
                        worldRenderer.pos(n5 * n3, 0.0, (n6 + n4) * n3).tex((double)n5 * 0.00390625, ((double)(n6 + n4) + 0.5) * 0.00390625).color(f8, f7, f6, 0.8f).normal(0.0f, 0.0f, -1.0f).endVertex();
                    }
                }
                if (j > 1) continue;
                f8 = f3 * 0.8f;
                f7 = f4 * 0.8f;
                f6 = f5 * 0.8f;
                for (n4 = 0; n4 < 8; ++n4) {
                    worldRenderer.pos(n5 * n3, 4.0, (n6 + n4 + 1) * n3).tex((double)n5 * 0.00390625, ((double)(n6 + n4) + 0.5) * 0.00390625).color(f8, f7, f6, 0.8f).normal(0.0f, 0.0f, 1.0f).endVertex();
                    worldRenderer.pos((n5 + 8) * n3, 4.0, (n6 + n4 + 1) * n3).tex((double)(n5 + 8) * 0.00390625, ((double)(n6 + n4) + 0.5) * 0.00390625).color(f8, f7, f6, 0.8f).normal(0.0f, 0.0f, 1.0f).endVertex();
                    worldRenderer.pos((n5 + 8) * n3, 0.0, (n6 + n4 + 1) * n3).tex((double)(n5 + 8) * 0.00390625, ((double)(n6 + n4) + 0.5) * 0.00390625).color(f8, f7, f6, 0.8f).normal(0.0f, 0.0f, 1.0f).endVertex();
                    worldRenderer.pos(n5 * n3, 0.0, (n6 + n4 + 1) * n3).tex((double)n5 * 0.00390625, ((double)(n6 + n4) + 0.5) * 0.00390625).color(f8, f7, f6, 0.8f).normal(0.0f, 0.0f, 1.0f).endVertex();
                }
            }
        }
        worldRenderer.finishDrawing();
        worldRenderer.reset();
        il.bufferData(worldRenderer.getByteBuffer());
    }
}

