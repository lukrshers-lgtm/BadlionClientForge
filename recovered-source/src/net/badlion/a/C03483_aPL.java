/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector4f
 */
package net.badlion.a;

import net.badlion.a.C02496_Wg;
import net.badlion.clientcommon.util.C06920_aF;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexFormat;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector4f;

public class C03483_aPL
implements C02496_Wg {
    private static final Vector3d cVQ = new Vector3d();
    private static final Vector4f cVR = new Vector4f();
    private final WorldRenderer cVS = Tessellator.getInstance().getWorldRenderer();
    private C02496_Wg.N03373_a cVT;

    @Override
    public void RI() {
        Tessellator.getInstance().draw();
    }

    @Override
    public Vector3dc aff() {
        return cVQ.set(TileEntityRendererDispatcher.staticPlayerX, TileEntityRendererDispatcher.staticPlayerY, TileEntityRendererDispatcher.staticPlayerZ);
    }

    @Override
    public void a(int n, C02496_Wg.N03373_a n03373_a) {
        this.cVT = n03373_a;
        this.cVS.begin(n, this.a(this.cVT));
    }

    @Override
    public C02496_Wg A(double d2, double d3, double d4) {
        this.cVS.pos(d2, d3, d4);
        return this;
    }

    @Override
    public C02496_Wg b(double d2, double d3) {
        Matrix4f matrix4f = C06920_aF.getMatrix(5890);
        if ((matrix4f.properties() & 4) != 0) {
            this.cVS.tex(d2, d3);
        } else {
            matrix4f.transform((float)d2, (float)d3, 0.0f, 1.0f, cVR);
            this.cVS.tex(C03483_aPL.cVR.x, C03483_aPL.cVR.y);
        }
        return this;
    }

    @Override
    public C02496_Wg di(int n) {
        return this;
    }

    @Override
    public C02496_Wg u(float f2, float f3, float f4) {
        this.cVS.normal(f2, f3, f4);
        return this;
    }

    @Override
    public C02496_Wg B(float f2, float f3, float f4, float f5) {
        this.cVS.color(f2, f3, f4, f5);
        return this;
    }

    @Override
    public C02496_Wg p(int n, int n2, int n3, int n4) {
        this.cVS.color(n, n2, n3, n4);
        return this;
    }

    @Override
    public C02496_Wg dk(int n) {
        if (this.cVT == C02496_Wg.N03373_a.POSITION_COLOR_LIGHTMAP) {
            return this;
        }
        this.cVS.lightmap(n >> 16, n & 0xFFFF);
        return this;
    }

    @Override
    public void endVertex() {
        this.cVS.endVertex();
    }

    private VertexFormat a(C02496_Wg.N03373_a n03373_a) {
        switch (n03373_a) {
            case POSITION_TEX: {
                return DefaultVertexFormats.POSITION_TEX;
            }
            case POSITION_TEX_COLOR: {
                return DefaultVertexFormats.POSITION_TEX_COLOR;
            }
            case ENTITY: {
                return DefaultVertexFormats.POSITION_TEX_NORMAL;
            }
            case POSITION_COLOR: {
                return DefaultVertexFormats.POSITION_COLOR;
            }
            case POSITION_TEX_COLOR_LIGHTMAP: {
                return DefaultVertexFormats.PARTICLE_POSITION_TEX_COLOR_LMAP;
            }
            case POSITION_COLOR_LIGHTMAP: {
                return DefaultVertexFormats.POSITION_COLOR;
            }
        }
        return DefaultVertexFormats.POSITION;
    }
}

