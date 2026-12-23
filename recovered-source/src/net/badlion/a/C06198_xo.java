/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02717_aAo;
import net.badlion.a.C06199_xp;
import net.badlion.a.C06200_xq;

enum C06198_xo {
    NAME_ASC(C01883_LC.cW("A-Z"), new C06199_xp()),
    NAME_DESC(C01883_LC.cW("Z-A"), new C06200_xq());

    private final String name;
    private final Comparator<C02717_aAo> skinComparator;

    private C06198_xo(String string2, Comparator<C02717_aAo> comparator) {
        this.name = string2;
        this.skinComparator = comparator;
    }

    public String toString() {
        return C01883_LC.translate(this.name, new Object[0]);
    }

    public Comparator<C02717_aAo> skinComparator() {
        return this.skinComparator;
    }
}

