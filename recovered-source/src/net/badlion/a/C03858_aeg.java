/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;

public class C03858_aeg {
    private byte[] data;
    private int len;

    public C03858_aeg() {
        this(8);
    }

    public C03858_aeg(int n) {
        this.data = new byte[n];
    }

    public void put(int n, byte by) {
        if (n >= this.data.length) {
            this.resize(Math.max(Math.max(n, this.data.length << 1), 8));
        }
        this.data[n] = by;
        if (n + 1 > this.len) {
            this.len = n + 1;
        }
    }

    public void c(byte by) {
        this.put(this.len, by);
    }

    public int size() {
        return this.len;
    }

    private void resize(int n) {
        this.data = Arrays.copyOf(this.data, n);
    }

    public byte get(int n) {
        return this.data[n];
    }
}

