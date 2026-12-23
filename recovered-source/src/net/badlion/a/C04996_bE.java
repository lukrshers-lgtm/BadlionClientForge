/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.BlockPos;

public class C04996_bE
extends Tessellator {
    private static C04996_bE fR = null;
    private static double fS = 0.0;
    private double fT = 0.0;

    public C04996_bE() {
        this(0x200000);
    }

    public C04996_bE(int n) {
        super(n);
    }

    public static C04996_bE dX() {
        if (fR == null) {
            fR = new C04996_bE();
        }
        return fR;
    }

    public void o(double d2, double d3, double d4) {
        this.getWorldRenderer().setTranslation(d2, d3, d4);
    }

    public void dY() {
        this.begin(7);
    }

    public void dZ() {
        this.begin(1);
    }

    public void begin(int n) {
        this.getWorldRenderer().begin(n, DefaultVertexFormats.POSITION_COLOR);
    }

    @Override
    public void draw() {
        super.draw();
    }

    public void c(double d2) {
        this.fT = d2;
    }

    public static void d(double d2) {
        fS = d2;
    }

    public void a(BlockPos blockPos, int n, int n2) {
        this.a(blockPos, blockPos, n, n2);
    }

    public void a(BlockPos blockPos, BlockPos blockPos2, int n, int n2) {
        C04996_bE.a(this.getWorldRenderer(), blockPos, blockPos2, n, n2, this.fT);
    }

    public static void a(WorldRenderer worldRenderer, BlockPos blockPos, int n, int n2) {
        C04996_bE.a(worldRenderer, blockPos, blockPos, n, n2);
    }

    public static void a(WorldRenderer worldRenderer, BlockPos blockPos, BlockPos blockPos2, int n, int n2) {
        C04996_bE.a(worldRenderer, blockPos, blockPos2, n, n2, fS);
    }

    private static void a(WorldRenderer worldRenderer, BlockPos blockPos, BlockPos blockPos2, int n, int n2, double d2) {
        if (worldRenderer.getDrawMode() == -1 || n == 0) {
            return;
        }
        double d3 = (double)blockPos.getX() - d2;
        double d4 = (double)blockPos.getY() - d2;
        double d5 = (double)blockPos.getZ() - d2;
        double d6 = (double)(blockPos2.getX() + 1) + d2;
        double d7 = (double)(blockPos2.getY() + 1) + d2;
        double d8 = (double)(blockPos2.getZ() + 1) + d2;
        switch (worldRenderer.getDrawMode()) {
            case 7: {
                C04996_bE.a(worldRenderer, d3, d4, d5, d6, d7, d8, n, n2);
                break;
            }
            case 1: {
                C04996_bE.b(worldRenderer, d3, d4, d5, d6, d7, d8, n, n2);
                break;
            }
            default: {
                throw new IllegalStateException("Unsupported mode!");
            }
        }
    }

    public static void a(WorldRenderer worldRenderer, double d2, double d3, double d4, double d5, double d6, double d7, int n, int n2) {
        int n3 = n2 >>> 24 & 0xFF;
        int n4 = n2 >>> 16 & 0xFF;
        int n5 = n2 >>> 8 & 0xFF;
        int n6 = n2 & 0xFF;
        C04996_bE.a(worldRenderer, d2, d3, d4, d5, d6, d7, n, n3, n4, n5, n6);
    }

    public static void a(WorldRenderer worldRenderer, double d2, double d3, double d4, double d5, double d6, double d7, int n, int n2, int n3, int n4, int n5) {
        if ((n & 1) != 0) {
            worldRenderer.pos(d5, d3, d4).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d5, d3, d7).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d2, d3, d7).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d2, d3, d4).color(n3, n4, n5, n2).endVertex();
        }
        if ((n & 2) != 0) {
            worldRenderer.pos(d5, d6, d4).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d2, d6, d4).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d2, d6, d7).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d5, d6, d7).color(n3, n4, n5, n2).endVertex();
        }
        if ((n & 4) != 0) {
            worldRenderer.pos(d5, d3, d4).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d2, d3, d4).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d2, d6, d4).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d5, d6, d4).color(n3, n4, n5, n2).endVertex();
        }
        if ((n & 8) != 0) {
            worldRenderer.pos(d2, d3, d7).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d5, d3, d7).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d5, d6, d7).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d2, d6, d7).color(n3, n4, n5, n2).endVertex();
        }
        if ((n & 0x10) != 0) {
            worldRenderer.pos(d2, d3, d4).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d2, d3, d7).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d2, d6, d7).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d2, d6, d4).color(n3, n4, n5, n2).endVertex();
        }
        if ((n & 0x20) != 0) {
            worldRenderer.pos(d5, d3, d7).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d5, d3, d4).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d5, d6, d4).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d5, d6, d7).color(n3, n4, n5, n2).endVertex();
        }
    }

    public static void b(WorldRenderer worldRenderer, double d2, double d3, double d4, double d5, double d6, double d7, int n, int n2) {
        int n3 = n2 >>> 24 & 0xFF;
        int n4 = n2 >>> 16 & 0xFF;
        int n5 = n2 >>> 8 & 0xFF;
        int n6 = n2 & 0xFF;
        C04996_bE.b(worldRenderer, d2, d3, d4, d5, d6, d7, n, n3, n4, n5, n6);
    }

    public static void b(WorldRenderer worldRenderer, double d2, double d3, double d4, double d5, double d6, double d7, int n, int n2, int n3, int n4, int n5) {
        if ((n & 0x11) != 0) {
            worldRenderer.pos(d2, d3, d4).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d2, d3, d7).color(n3, n4, n5, n2).endVertex();
        }
        if ((n & 0x12) != 0) {
            worldRenderer.pos(d2, d6, d4).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d2, d6, d7).color(n3, n4, n5, n2).endVertex();
        }
        if ((n & 0x21) != 0) {
            worldRenderer.pos(d5, d3, d4).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d5, d3, d7).color(n3, n4, n5, n2).endVertex();
        }
        if ((n & 0x22) != 0) {
            worldRenderer.pos(d5, d6, d4).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d5, d6, d7).color(n3, n4, n5, n2).endVertex();
        }
        if ((n & 5) != 0) {
            worldRenderer.pos(d2, d3, d4).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d5, d3, d4).color(n3, n4, n5, n2).endVertex();
        }
        if ((n & 6) != 0) {
            worldRenderer.pos(d2, d6, d4).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d5, d6, d4).color(n3, n4, n5, n2).endVertex();
        }
        if ((n & 9) != 0) {
            worldRenderer.pos(d2, d3, d7).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d5, d3, d7).color(n3, n4, n5, n2).endVertex();
        }
        if ((n & 0xA) != 0) {
            worldRenderer.pos(d2, d6, d7).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d5, d6, d7).color(n3, n4, n5, n2).endVertex();
        }
        if ((n & 0x14) != 0) {
            worldRenderer.pos(d2, d3, d4).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d2, d6, d4).color(n3, n4, n5, n2).endVertex();
        }
        if ((n & 0x24) != 0) {
            worldRenderer.pos(d5, d3, d4).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d5, d6, d4).color(n3, n4, n5, n2).endVertex();
        }
        if ((n & 0x18) != 0) {
            worldRenderer.pos(d2, d3, d7).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d2, d6, d7).color(n3, n4, n5, n2).endVertex();
        }
        if ((n & 0x28) != 0) {
            worldRenderer.pos(d5, d3, d7).color(n3, n4, n5, n2).endVertex();
            worldRenderer.pos(d5, d6, d7).color(n3, n4, n5, n2).endVertex();
        }
    }
}

