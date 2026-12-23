/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C06036_ul;

class C06037_um
implements Comparator<C03989_ahE> {
    final /* synthetic */ C06036_ul OY;

    C06037_um(C06036_ul c06036_ul) {
        this.OY = c06036_ul;
    }

    public int a(C03989_ahE c03989_ahE, C03989_ahE c03989_ahE2) {
        return Long.compare(c03989_ahE.getTime(), c03989_ahE2.getTime());
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C03989_ahE)object, (C03989_ahE)object2);
    }
}

