/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

import java.nio.ByteBuffer;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.realms.RealmsVertexFormat;

public class RealmsBufferBuilder {
    private WorldRenderer b;

    public RealmsBufferBuilder(WorldRenderer worldRenderer) {
        this.b = worldRenderer;
    }

    public RealmsBufferBuilder from(WorldRenderer worldRenderer) {
        this.b = worldRenderer;
        return this;
    }

    public void sortQuads(float f2, float f3, float f4) {
        this.b.sortVertexData(f2, f3, f4);
    }

    public void fixupQuadColor(int n) {
        this.b.putColor4(n);
    }

    public ByteBuffer getBuffer() {
        return this.b.getByteBuffer();
    }

    public void postNormal(float f2, float f3, float f4) {
        this.b.putNormal(f2, f3, f4);
    }

    public int getDrawMode() {
        return this.b.getDrawMode();
    }

    public void offset(double d2, double d3, double d4) {
        this.b.setTranslation(d2, d3, d4);
    }

    public void restoreState(WorldRenderer.State state) {
        this.b.setVertexState(state);
    }

    public void endVertex() {
        this.b.endVertex();
    }

    public RealmsBufferBuilder normal(float f2, float f3, float f4) {
        return this.from(this.b.normal(f2, f3, f4));
    }

    public void end() {
        this.b.finishDrawing();
    }

    public void begin(int n, VertexFormat vertexFormat) {
        this.b.begin(n, vertexFormat);
    }

    public RealmsBufferBuilder color(int n, int n2, int n3, int n4) {
        return this.from(this.b.color(n, n2, n3, n4));
    }

    public void faceTex2(int n, int n2, int n3, int n4) {
        this.b.putBrightness4(n, n2, n3, n4);
    }

    public void postProcessFacePosition(double d2, double d3, double d4) {
        this.b.putPosition(d2, d3, d4);
    }

    public void fixupVertexColor(float f2, float f3, float f4, int n) {
        this.b.putColorRGB_F(f2, f3, f4, n);
    }

    public RealmsBufferBuilder color(float f2, float f3, float f4, float f5) {
        return this.from(this.b.color(f2, f3, f4, f5));
    }

    public RealmsVertexFormat getVertexFormat() {
        return new RealmsVertexFormat(this.b.getVertexFormat());
    }

    public void faceTint(float f2, float f3, float f4, int n) {
        this.b.putColorMultiplier(f2, f3, f4, n);
    }

    public RealmsBufferBuilder tex2(int n, int n2) {
        return this.from(this.b.lightmap(n, n2));
    }

    public void putBulkData(int[] nArray) {
        this.b.addVertexData(nArray);
    }

    public RealmsBufferBuilder tex(double d2, double d3) {
        return this.from(this.b.tex(d2, d3));
    }

    public int getVertexCount() {
        return this.b.getVertexCount();
    }

    public void clear() {
        this.b.reset();
    }

    public RealmsBufferBuilder vertex(double d2, double d3, double d4) {
        return this.from(this.b.pos(d2, d3, d4));
    }

    public void fixupQuadColor(float f2, float f3, float f4) {
        this.b.putColorRGB_F4(f2, f3, f4);
    }

    public void noColor() {
        this.b.noColor();
    }
}

