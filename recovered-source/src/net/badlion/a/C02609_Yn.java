/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02613_Yr;

class C02609_Yn
implements Comparator<C02613_Yr> {
    final /* synthetic */ C02608_Ym aRe;

    C02609_Yn(C02608_Ym c02608_Ym) {
        this.aRe = c02608_Ym;
    }

    public int a(C02613_Yr c02613_Yr, C02613_Yr c02613_Yr2) {
        if (c02613_Yr.isFavorite() && c02613_Yr2.isFavorite()) {
            return c02613_Yr.getDisplayName().compareTo(c02613_Yr2.getDisplayName());
        }
        if (c02613_Yr.isFavorite()) {
            return -1;
        }
        if (c02613_Yr2.isFavorite()) {
            return 1;
        }
        if (c02613_Yr.getDisplayName() != null && c02613_Yr2.getDisplayName() != null) {
            return c02613_Yr.getDisplayName().compareTo(c02613_Yr2.getDisplayName());
        }
        return 0;
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C02613_Yr)object, (C02613_Yr)object2);
    }
}

