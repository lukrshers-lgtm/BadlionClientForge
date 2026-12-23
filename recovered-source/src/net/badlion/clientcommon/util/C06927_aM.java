/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 */
package net.badlion.clientcommon.util;

import java.nio.IntBuffer;
import org.lwjgl.BufferUtils;

public class C06927_aM {
    private IntBuffer cCH;
    private int capacity;

    public C06927_aM(int n) {
        this.capacity = n;
        this.cCH = BufferUtils.createIntBuffer((int)this.capacity);
    }

    public void ensureCapacity(int n) {
        int n2 = this.cCH.position() + n;
        if (n2 > this.capacity) {
            while (n2 > this.capacity) {
                this.capacity *= 2;
            }
            IntBuffer intBuffer = BufferUtils.createIntBuffer((int)this.capacity);
            this.cCH.flip();
            intBuffer.put(this.cCH);
            this.cCH = intBuffer;
        }
    }

    public void addInt(int n) {
        this.ensureCapacity(1);
        this.cCH.put(n);
    }

    public void flip() {
        this.cCH.flip();
    }

    public void clear() {
        this.cCH.clear();
    }

    public IntBuffer bBB() {
        return this.cCH;
    }

    public void h(int[] nArray, int n, int n2) {
        this.ensureCapacity(n2);
        this.cCH.put(nArray, n, n2);
    }

    public void reverse() {
        int n = this.cCH.position();
        for (int i = 0; i < n / 2; ++i) {
            int n2 = this.cCH.get(i);
            this.cCH.put(i, this.cCH.get(n - i - 1));
            this.cCH.put(n - i - 1, n2);
        }
    }
}

