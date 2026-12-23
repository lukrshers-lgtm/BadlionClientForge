/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.Arrays;

public abstract class C06893_H<V> {
    private V[] values;
    private int position;

    public C06893_H(int n) {
        Object[] objectArray = new Object[n];
        while (n-- != 0) {
            objectArray[n] = this.bAJ();
        }
        this.values = objectArray;
    }

    public C06893_H() {
        this(256);
    }

    public final V bAI() {
        V v;
        int n;
        V[] VArray = this.values;
        if (VArray.length == (n = this.position++)) {
            this.values = VArray = Arrays.copyOf(VArray, n + 16);
        }
        if ((v = VArray[n]) == null) {
            VArray[n] = v = this.bAJ();
        }
        return v;
    }

    public final void reset() {
        this.position = 0;
    }

    protected abstract V bAJ();
}

