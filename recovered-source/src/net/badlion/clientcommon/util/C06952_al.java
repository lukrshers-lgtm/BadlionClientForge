/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.C02746_aBQ;

public class C06952_al<T> {
    private transient C06952_al<T> cER;
    @C02746_aBQ
    private boolean set;
    @C02746_aBQ
    private T value;

    public C06952_al(T t) {
        this.value = t;
        this.set = false;
    }

    public void a(C06952_al<T> c06952_al) {
        this.cER = c06952_al;
    }

    public T getValue() {
        return !this.set && this.cER != null ? this.cER.getValue() : this.value;
    }

    public void setValue(T t) {
        this.value = t;
        this.set = true;
    }
}

