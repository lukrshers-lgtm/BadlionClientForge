/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class C04394_aom {
    private final int capacity;
    private final long[] bDW;
    private final int[] data;

    public C04394_aom(int n) {
        this.capacity = n;
        this.bDW = new long[n];
        this.data = new int[n];
    }

    public void d(long l, int n) {
        int n2 = (Long.hashCode(l) % this.capacity + this.capacity) % this.capacity;
        this.bDW[n2] = l;
        this.data[n2] = n;
    }

    public int get(long l) {
        int n = (Long.hashCode(l) % this.capacity + this.capacity) % this.capacity;
        if (this.bDW[n] == l) {
            return this.data[n];
        }
        return Integer.MIN_VALUE;
    }
}

