/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C02049_OJ;

final class C06099_vv
implements Comparator<C02049_OJ> {
    C06099_vv() {
    }

    public int a(C02049_OJ c02049_OJ, C02049_OJ c02049_OJ2) {
        return -c02049_OJ.getFile().getName().compareToIgnoreCase(c02049_OJ2.getFile().getName());
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C02049_OJ)object, (C02049_OJ)object2);
    }
}

