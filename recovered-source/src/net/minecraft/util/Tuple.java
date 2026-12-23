/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

public class Tuple<A, B> {
    private A a;
    private B b;

    public Tuple(A a2, B b2) {
        this.a = a2;
        this.b = b2;
    }

    public A getFirst() {
        return this.a;
    }

    public B getSecond() {
        return this.b;
    }
}

