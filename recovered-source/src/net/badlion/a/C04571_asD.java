/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;

public class C04571_asD<T> {
    private final Deque<Collection<T>> bXn = new ArrayDeque<Collection<T>>();
    private Collection<T> bXo = new ArrayList<T>();

    public C04571_asD(int n) {
        for (int i = 0; i < n + 1; ++i) {
            this.bXn.add(new ArrayList());
        }
    }

    public void add(T t) {
        this.bXn.getLast().add(t);
    }

    public Collection<T> bbg() {
        this.bXo.clear();
        this.bXn.addLast(this.bXo);
        this.bXo = this.bXn.pollFirst();
        return this.bXo;
    }

    public void clear() {
        this.bXn.forEach(Collection::clear);
        this.bXo.clear();
    }
}

