/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.Arrays;

public final class C06926_aL {
    private static final int[] cGn = new int[0];
    private int[] cGo;
    private int position;

    public C06926_aL(int[] nArray, int n) {
        this.cGo = nArray;
        this.position = n;
    }

    public C06926_aL(int[] nArray) {
        this.cGo = nArray;
    }

    public C06926_aL(int n) {
        this.cGo = new int[n];
    }

    public C06926_aL() {
        this.cGo = cGn;
    }

    public void add(int n) {
        int n2 = this.position++;
        this.is((int)n2)[n2] = n;
    }

    public int[] s(int[] nArray) {
        int n = this.position;
        if (nArray.length < n) {
            nArray = Arrays.copyOf(nArray, n);
        }
        System.arraycopy(this.cGo, 0, nArray, 0, n);
        return nArray;
    }

    public int[] toArray() {
        return Arrays.copyOf(this.cGo, this.position);
    }

    public void setPosition(int n) {
        this.position = n;
    }

    private int[] is(int n) {
        int[] nArray = this.cGo;
        int n2 = 1;
        if (nArray == cGn) {
            n = 16;
            n2 = 0;
        }
        if (n >= nArray.length) {
            this.cGo = nArray = Arrays.copyOf(nArray, n + (n >> n2));
            return nArray;
        }
        return nArray;
    }
}

