/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.NoSuchElementException;

public class C04077_ain<T> {
    public T value;

    public static <T> C04077_ain<T> aCn() {
        return new C04077_ain<Object>(null);
    }

    public static <T> C04077_ain<T> F(T t) {
        if (t == null) {
            throw new NoSuchElementException("Value is null");
        }
        return new C04077_ain<T>(t);
    }

    public C04077_ain(T t) {
        this.value = t;
    }

    public boolean isPresent() {
        return this.value != null;
    }

    public T get() {
        if (this.value == null) {
            throw new NoSuchElementException("Value is null");
        }
        return this.value;
    }

    public T orElse(T t) {
        return this.value != null ? this.value : t;
    }
}

