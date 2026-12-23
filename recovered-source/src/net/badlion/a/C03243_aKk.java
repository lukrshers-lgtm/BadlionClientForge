/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class C03243_aKk<V> {
    private final List<V[]> cKr = new ArrayList<V[]>();

    private C03243_aKk(V ... VArray) {
        this.cKr.add(VArray);
    }

    public static <V> C03243_aKk<V> o(V ... VArray) {
        return new C03243_aKk<V>(VArray);
    }

    public C03243_aKk<V> p(V ... VArray) {
        this.cKr.add(VArray);
        return this;
    }

    public int U(V v) {
        for (int i = 0; i < this.cKr.size(); ++i) {
            V[] VArray;
            for (V v2 : VArray = this.cKr.get(i)) {
                if (!Objects.equals(v2, v)) continue;
                return this.cKr.size() - i;
            }
        }
        return 0;
    }
}

