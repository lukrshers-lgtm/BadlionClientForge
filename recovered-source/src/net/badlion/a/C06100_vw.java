/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C02475_WL;

final class C06100_vw
implements Comparator<C02475_WL> {
    C06100_vw() {
    }

    public int a(C02475_WL c02475_WL, C02475_WL c02475_WL2) {
        return -c02475_WL.aiy().compareToIgnoreCase(c02475_WL2.aiy());
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C02475_WL)object, (C02475_WL)object2);
    }
}

