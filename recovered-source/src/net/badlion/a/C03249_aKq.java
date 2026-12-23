/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Iterator;
import net.badlion.a.C03254_aKv;
import net.badlion.a.C03784_adL;

public class C03249_aKq<T>
implements C03254_aKv<T> {
    private final Iterator<T> cKw;
    private final C03784_adL<T, T> cKx;

    public C03249_aKq(Iterator<T> iterator, C03784_adL<T, T> c03784_adL) {
        this.cKw = iterator;
        this.cKx = c03784_adL;
    }

    @Override
    public void V(T t) {
        this.cKx.accept(t, this.cKw.next());
    }

    @Override
    public boolean hasNext() {
        return this.cKw.hasNext();
    }
}

