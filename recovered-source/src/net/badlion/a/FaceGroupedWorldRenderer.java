/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.lwjgl.BufferUtils
 */
package net.badlion.a;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.util.C06907_T;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.util.EnumFacing;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.BufferUtils;

public class FaceGroupedWorldRenderer
extends WorldRenderer {
    ByteBuffer[] it;
    IntBuffer[] iu;
    public int[] faceVertexCount;
    private int iv;
    private int iw;

    public FaceGroupedWorldRenderer(int n) {
        super(n);
        int n2 = EnumFacing.values().length;
        this.it = new ByteBuffer[n2 + 1];
        this.iu = new IntBuffer[n2 + 1];
        this.faceVertexCount = new int[n2 + 1];
        for (int i = 0; i < n2; ++i) {
            ByteBuffer byteBuffer;
            this.it[i] = byteBuffer = BufferUtils.createByteBuffer((int)(this.byteBuffer.capacity() / 6));
            this.iu[i] = byteBuffer.asIntBuffer();
        }
        this.it[n2] = this.byteBuffer;
        this.iu[n2] = this.rawIntBuffer;
    }

    public void c(EnumFacing enumFacing) {
        if (!FaceGroupedWorldRenderer.eQ()) {
            return;
        }
        int n = C06907_T.cEd.length;
        if (enumFacing != null) {
            n = C06907_T.f(RenderDirection.values()[enumFacing.ordinal()]);
        }
        this.faceVertexCount[this.iv] = this.vertexCount;
        this.byteBuffer = this.it[n];
        this.rawIntBuffer = this.iu[n];
        this.vertexCount = this.faceVertexCount[n];
        this.iw = this.iv;
        this.iv = n;
    }

    @Override
    public void growBuffer(int n) {
        boolean bl = n > this.rawIntBuffer.remaining();
        super.growBuffer(n);
        if (bl) {
            this.it[this.iv] = this.byteBuffer;
            this.iu[this.iv] = this.rawIntBuffer;
        }
    }

    @Override
    public void finishDrawing() {
        if (!FaceGroupedWorldRenderer.eQ()) {
            super.finishDrawing();
            return;
        }
        this.faceVertexCount[this.iv] = this.vertexCount;
        int n = 0;
        for (int n2 : this.faceVertexCount) {
            n += n2;
        }
        this.c(null);
        this.rawIntBuffer.limit(this.rawIntBuffer.capacity());
        this.rawIntBuffer.position(this.faceVertexCount[this.faceVertexCount.length - 1] * this.getVertexFormat().getIntegerSize());
        if (this.rawIntBuffer.capacity() < n * this.getVertexFormat().getIntegerSize()) {
            Object object = this.byteBuffer;
            this.byteBuffer = BufferUtils.createByteBuffer((int)(n * this.getVertexFormat().getIntegerSize() * 4));
            this.rawIntBuffer = this.byteBuffer.asIntBuffer();
            ((Buffer)object).position(0);
            ((Buffer)object).limit(this.faceVertexCount[this.faceVertexCount.length - 1] * this.getVertexFormat().getIntegerSize());
            this.byteBuffer.put((ByteBuffer)object);
            this.it[6] = this.byteBuffer;
            this.iu[6] = this.rawIntBuffer;
            LogManager.getLogger().warn("BLC: Increasing size of chunk culling global buffer");
        }
        for (int i = 0; i < EnumFacing.values().length; ++i) {
            IntBuffer intBuffer = this.iu[i];
            intBuffer.flip();
            this.rawIntBuffer.put(intBuffer);
        }
        this.vertexCount = n;
        super.finishDrawing();
    }

    @Override
    public void begin(int n, VertexFormat vertexFormat) {
        if (!FaceGroupedWorldRenderer.eQ()) {
            super.begin(n, vertexFormat);
            return;
        }
        for (int i = 0; i < EnumFacing.values().length + 1; ++i) {
            this.it[i].clear();
            this.iu[i].clear();
            this.faceVertexCount[i] = 0;
        }
        super.begin(n, vertexFormat);
    }

    public static boolean eQ() {
        return !FaceGroupedWorldRenderer.modifiesChunkRendering();
    }
}

