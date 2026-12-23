/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 */
package net.badlion.a;

import com.google.common.collect.ImmutableList;
import java.util.Collection;

public enum C02682_aAF {
    SOLID,
    TRANSPARENT;

    private static final Collection<C02682_aAF> TYPES;

    public static Collection<C02682_aAF> types() {
        return TYPES;
    }

    static {
        TYPES = ImmutableList.copyOf((Object[])C02682_aAF.values());
    }
}

