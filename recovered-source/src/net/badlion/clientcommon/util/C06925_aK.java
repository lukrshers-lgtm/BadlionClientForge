/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.BufferUtils
 */
package net.badlion.clientcommon.util;

import java.nio.FloatBuffer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;

public final class C06925_aK {
    private static final Logger LOGGER = LogManager.getLogger(C06925_aK.class);
    private FloatBuffer cGm;
    private int capacity;

    public C06925_aK() {
        this(1024);
    }

    public C06925_aK(int n) {
        this.capacity = n;
        this.cGm = this.createFloatBuffer(this.capacity);
    }

    public int getCapacity() {
        return this.capacity;
    }

    public void ensureCapacity(int n) {
        int n2 = this.cGm.position() + n;
        if (n2 > this.capacity) {
            FloatBuffer floatBuffer;
            while (n2 > this.capacity) {
                this.capacity *= 2;
            }
            try {
                floatBuffer = this.createFloatBuffer(this.capacity);
            }
            catch (Throwable throwable) {
                LOGGER.error("Failed to allocate a buffer of size " + this.capacity);
                throw throwable;
            }
            this.cGm.flip();
            floatBuffer.put(this.cGm);
            this.cGm = floatBuffer;
        }
    }

    private FloatBuffer createFloatBuffer(int n) {
        if (n << 2 > 0x1FFFFFFF) {
            LOGGER.error("Tried to allocate a buffer with size {}, overflows {}", (Object)n, (Object)(n << 2));
        }
        return BufferUtils.createFloatBuffer((int)n);
    }

    public void ed(float f2) {
        this.ensureCapacity(1);
        this.cGm.put(f2);
    }

    public void d(float[] fArray) {
        this.ensureCapacity(fArray.length);
        this.cGm.put(fArray);
    }

    public void a(float[] fArray, int n, int n2) {
        this.ensureCapacity(n2);
        this.cGm.put(fArray, n, n2);
    }

    public void a(int n, float[] fArray) {
        int n2;
        FloatBuffer floatBuffer = this.cGm;
        if (n + fArray.length > floatBuffer.capacity()) {
            n2 = n + fArray.length - floatBuffer.capacity();
            this.ensureCapacity(floatBuffer.capacity() - floatBuffer.position() + n2);
            floatBuffer = this.cGm;
        }
        n2 = floatBuffer.position();
        floatBuffer.position(n);
        floatBuffer.put(fArray);
        floatBuffer.position(n2);
    }

    public void flip() {
        this.cGm.flip();
    }

    public void clear() {
        this.cGm.clear();
    }

    public FloatBuffer bBA() {
        return this.cGm;
    }
}

