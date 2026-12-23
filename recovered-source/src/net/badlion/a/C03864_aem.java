/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;

public class C03864_aem {
    private short[] data;
    private int len;

    public C03864_aem() {
        this(8);
    }

    public C03864_aem(int n) {
        this.data = new short[n];
    }

    public void a(int n, short s) {
        if (n >= this.data.length) {
            this.resize(Math.max(Math.max(n, this.data.length << 1), 8));
        }
        this.data[n] = s;
        if (n + 1 > this.len) {
            this.len = n + 1;
        }
    }

    public void c(short s) {
        this.a(this.len, s);
    }

    public int size() {
        return this.len;
    }

    private void resize(int n) {
        this.data = Arrays.copyOf(this.data, n);
    }

    public short get(int n) {
        return this.data[n];
    }
}

