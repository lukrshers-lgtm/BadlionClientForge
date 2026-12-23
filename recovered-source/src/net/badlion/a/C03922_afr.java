/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C03918_afn;
import net.badlion.a.C03920_afp;

class C03922_afr
implements Comparator<C03918_afn> {
    final /* synthetic */ C03920_afp bbu;

    C03922_afr(C03920_afp c03920_afp) {
        this.bbu = c03920_afp;
    }

    public int a(C03918_afn c03918_afn, C03918_afn c03918_afn2) {
        return Integer.compare(c03918_afn2.axm().length(), c03918_afn.axm().length());
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C03918_afn)object, (C03918_afn)object2);
    }
}

