/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 */
package net.badlion.clientcommon.util;

import java.nio.ByteBuffer;
import org.lwjgl.BufferUtils;

public final class C06924_aJ {
    private ByteBuffer byteBuffer;
    private int capacity;

    public C06924_aJ() {
        this(1024);
    }

    public C06924_aJ(int n) {
        this.capacity = n;
        this.byteBuffer = BufferUtils.createByteBuffer((int)this.capacity);
    }

    public void ca(int n, int n2) {
        int n3 = n + n2;
        if (n3 > this.capacity) {
            while (n3 > this.capacity) {
                this.capacity *= 2;
            }
            ByteBuffer byteBuffer = BufferUtils.createByteBuffer((int)this.capacity);
            this.byteBuffer.flip();
            byteBuffer.put(this.byteBuffer);
            this.byteBuffer = byteBuffer;
        }
    }

    public void ensureCapacity(int n) {
        int n2 = this.byteBuffer.position() + n;
        if (n2 > this.capacity) {
            while (n2 > this.capacity) {
                this.capacity *= 2;
            }
            ByteBuffer byteBuffer = BufferUtils.createByteBuffer((int)this.capacity);
            this.byteBuffer.flip();
            byteBuffer.put(this.byteBuffer);
            this.byteBuffer = byteBuffer;
        }
    }

    public void k(byte by) {
        this.ensureCapacity(1);
        this.byteBuffer.put(by);
    }

    public void h(byte[] byArray) {
        this.ensureCapacity(byArray.length);
        this.byteBuffer.put(byArray);
    }

    public void a(byte[] byArray, int n, int n2) {
        this.ensureCapacity(n2);
        this.byteBuffer.put(byArray, n, n2);
    }

    public void g(ByteBuffer byteBuffer) {
        this.ensureCapacity(byteBuffer.remaining());
        this.byteBuffer.put(byteBuffer);
    }

    public void ec(float f2) {
        this.ensureCapacity(4);
        this.byteBuffer.putFloat(f2);
    }

    public void putInt(int n) {
        this.ensureCapacity(4);
        this.byteBuffer.putInt(n);
    }

    public void g(int[] nArray, int n, int n2) {
        this.ensureCapacity(n2 * 4);
        this.byteBuffer.asIntBuffer().put(nArray, n, n2);
    }

    public void aG(long l) {
        this.ensureCapacity(8);
        this.byteBuffer.putLong(l);
    }

    public void flip() {
        this.byteBuffer.flip();
    }

    public void clear() {
        this.byteBuffer.clear();
    }

    public ByteBuffer getByteBuffer() {
        return this.byteBuffer;
    }

    public void reverse() {
        int n = this.byteBuffer.position();
        for (int i = 0; i < n / 2; ++i) {
            byte by = this.byteBuffer.get(i);
            this.byteBuffer.put(i, this.byteBuffer.get(n - i - 1));
            this.byteBuffer.put(n - i - 1, by);
        }
    }
}

