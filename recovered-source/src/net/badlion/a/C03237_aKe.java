/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03177_aJX;

public abstract class C03237_aKe<V, I> {
    public V a(C03177_aJX<I> c03177_aJX) {
        this.reset();
        int n = c03177_aJX.UA().size();
        for (int i = 0; i < n; ++i) {
            this.a(c03177_aJX, i);
        }
        return this.getResult();
    }

    protected abstract void reset();

    protected abstract void a(C03177_aJX<I> var1, int var2);

    protected abstract V getResult();
}

