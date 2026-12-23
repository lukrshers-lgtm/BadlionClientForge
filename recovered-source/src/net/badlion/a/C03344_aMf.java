/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.google.common.base.Predicate;
import net.badlion.a.C03341_aMc;
import net.badlion.a.C03354_aMp;
import net.badlion.clientcommon.util.C07040_co;
import org.jetbrains.annotations.Nullable;

public class C03344_aMf<T> {
    private T value;
    private T cQh;
    private C07040_co<T> cQi;
    private Predicate<T> predicate;
    C03354_aMp<T> cQj;

    public C03344_aMf(C07040_co<T> c07040_co, Predicate<T> predicate) {
        this.w(c07040_co);
        this.predicate = predicate;
    }

    public C03344_aMf(C07040_co<T> c07040_co) {
        this(c07040_co, (Predicate<C07040_co<T>>)null);
    }

    public C03344_aMf(T t, Predicate<T> predicate) {
        this.Y(t);
        this.predicate = predicate;
    }

    public C03344_aMf(T t) {
        this(t, null);
    }

    public C03344_aMf() {
        this((C07040_co)null);
    }

    @Nullable
    public T get() {
        T t = this.value;
        if (t != null) {
            return t;
        }
        t = this.cQh;
        if (t != null) {
            return t;
        }
        C07040_co<T> c07040_co = this.cQi;
        if (c07040_co != null) {
            this.cQh = c07040_co.get();
            return this.cQh;
        }
        return null;
    }

    @Nullable
    public T bGt() {
        T t = this.value;
        if (t != null) {
            return t;
        }
        return this.cQh;
    }

    public void b(Predicate<T> predicate) {
        this.predicate = predicate;
    }

    public void w(C07040_co<T> c07040_co) {
        this.cQi = c07040_co;
    }

    public <R> C03344_aMf<R> Y(T t) {
        this.cQh = t;
        return this;
    }

    void j(String string, C03341_aMc.N04384_a n04384_a) {
        this.value = this.cQj.parse(string, n04384_a);
        if (this.predicate != null && !this.predicate.apply(this.value)) {
            throw new Exception("Invalid property value '" + string + "' (" + n04384_a.toString() + ")");
        }
    }
}

