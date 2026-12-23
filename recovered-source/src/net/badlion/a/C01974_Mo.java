/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;

public class C01974_Mo {
    private int[] data;
    private int size;
    private int capacity;

    public C01974_Mo(int n) {
        this.data = new int[n];
        this.capacity = n;
    }

    public void add(int n) {
        if (this.size == this.capacity) {
            this.grow();
        }
        this.data[this.size++] = n;
    }

    public void E(int n, int n2, int n3) {
        int n4 = this.size;
        if (this.capacity - n4 < 3) {
            this.grow();
        }
        int[] nArray = this.data;
        nArray[n4] = n;
        nArray[n4 + 1] = n2;
        nArray[n4 + 2] = n3;
        this.size = n4 + 3;
    }

    public void l(int n, int n2, int n3, int n4) {
        int n5 = this.size;
        if (this.capacity - n5 < 4) {
            this.grow();
        }
        int[] nArray = this.data;
        nArray[n5] = n;
        nArray[n5 + 1] = n2;
        nArray[n5 + 2] = n3;
        nArray[n5 + 3] = n4;
        this.size = n5 + 4;
    }

    private void grow() {
        int n = this.capacity *= 2;
        this.data = Arrays.copyOf(this.data, n);
    }

    public void clear() {
        this.size = 0;
    }

    public int size() {
        return this.size;
    }

    public int[] data() {
        return this.data;
    }
}

