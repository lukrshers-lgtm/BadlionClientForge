/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C02475_WL;

final class C06052_vA
implements Comparator<C02475_WL> {
    C06052_vA() {
    }

    public int a(C02475_WL c02475_WL, C02475_WL c02475_WL2) {
        long l = 0L;
        long l2 = 0L;
        if (c02475_WL.getResourcePackFile() != null) {
            l = c02475_WL.getResourcePackFile().lastModified();
        }
        if (c02475_WL2.getResourcePackFile() != null) {
            l2 = c02475_WL2.getResourcePackFile().lastModified();
        }
        return -Long.compare(l, l2);
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C02475_WL)object, (C02475_WL)object2);
    }
}

