/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.function.Supplier;

public class C01828_KA<T> {
    private final boolean aph;
    private final boolean api;
    private boolean apj = false;
    private T apk = null;
    private Supplier<T> apl = null;

    public C01828_KA(T t, boolean bl) {
        this(t, bl, false);
    }

    public C01828_KA(T t, boolean bl, boolean bl2) {
        this.aph = bl;
        this.apk = t;
        this.api = bl2;
    }

    public C01828_KA<T> l(T t) {
        if (!this.aph && t == null) {
            throw new NullPointerException();
        }
        this.apl = null;
        this.apk = t;
        return this;
    }

    public C01828_KA<T> a(Supplier<T> supplier) {
        if (!this.aph && supplier == null) {
            throw new NullPointerException();
        }
        this.apl = supplier;
        return this;
    }

    public T get() {
        if (this.apl != null) {
            if (this.api && this.apj) {
                return this.apk;
            }
            T t = this.apl.get();
            if (t == null && !this.aph) {
                throw new NullPointerException();
            }
            if (this.api) {
                this.apk = t;
                this.apj = true;
            }
            return t;
        }
        return this.apk;
    }

    public void clearCache() {
        if (!this.api) {
            throw new IllegalStateException("Not a caching MaybeShared!");
        }
        if (this.apl == null) {
            return;
        }
        this.apj = false;
        this.apk = null;
    }
}

