/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayDeque;
import java.util.Queue;

public class C02486_WW {
    private static final Queue<C02486_WW> aNv = new ArrayDeque<C02486_WW>();
    public final N03361_a<Boolean> aNw = new N03361_a();
    public final N03361_a<Integer> aNx = new N03361_a();
    private boolean aNy = false;

    private void aja() {
        if (!this.aNy) {
            aNv.add(this);
            this.aNy = true;
        }
    }

    private void reset() {
        ((N03361_a)this.aNw).reset();
        this.aNy = false;
    }

    public static void ajb() {
        C02486_WW c02486_WW;
        while ((c02486_WW = aNv.poll()) != null) {
            c02486_WW.reset();
        }
    }

    public class N03361_a<T> {
        private T value;

        public boolean isSet() {
            return this.value != null;
        }

        public T A(T t) {
            this.value = t;
            C02486_WW.this.aja();
            return t;
        }

        public T get() {
            return this.value;
        }

        private void reset() {
            this.value = null;
        }
    }
}

