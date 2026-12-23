/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02643_ZU;
import net.badlion.a.C03645_aaf;
import net.badlion.a.C03646_aag;

public enum C02645_ZW {
    COLOR_MODCOLOR(new C03645_aaf()),
    MCCOLOR_TO_ENUMCHAT(new C03646_aag());

    private final C02643_ZU<?> migration;

    private C02645_ZW(C02643_ZU<?> c02643_ZU) {
        this.migration = c02643_ZU;
    }

    public C02643_ZU<?> migration() {
        return this.migration;
    }
}

