/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;

public class C03861_aej {
    private int[] data;
    private int len;

    public C03861_aej() {
        this(8);
    }

    public C03861_aej(int n) {
        this.data = new int[n];
    }

    public void put(int n, int n2) {
        if (n >= this.data.length) {
            this.resize(Math.max(Math.max(n, this.data.length << 1), 8));
        }
        this.data[n] = n2;
        if (n + 1 > this.len) {
            this.len = n + 1;
        }
    }

    public void push(int n) {
        this.put(this.len, n);
    }

    public int size() {
        return this.len;
    }

    private void resize(int n) {
        this.data = Arrays.copyOf(this.data, n);
    }

    public int get(int n) {
        return this.data[n];
    }
}

