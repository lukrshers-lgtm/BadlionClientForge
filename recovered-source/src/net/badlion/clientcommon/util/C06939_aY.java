/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.clientcommon.util.C06940_aZ;
import net.badlion.clientcommon.util.C07040_co;

public abstract class C06939_aY<V> {
    private volatile V value = null;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final V get() {
        V v = this.value;
        if (v == null) {
            C06939_aY c06939_aY = this;
            synchronized (c06939_aY) {
                v = this.value;
                if (v == null) {
                    this.value = v = this.run();
                }
            }
        }
        return v;
    }

    protected abstract V run();

    public static <T> C06939_aY<T> v(C07040_co<T> c07040_co) {
        return new C06940_aZ(c07040_co);
    }
}

