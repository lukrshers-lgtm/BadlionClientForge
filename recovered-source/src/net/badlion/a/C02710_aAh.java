/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
package net.badlion.a;

import com.google.common.collect.Sets;
import java.util.EnumSet;
import java.util.Set;
import net.badlion.a.C02709_aAg;
import net.badlion.a.C02711_aAi;

public final class C02710_aAh {
    private final Set<? extends C02711_aAi> cpW;

    private C02710_aAh(Set<? extends C02711_aAi> set) {
        this.cpW = set;
    }

    public boolean a(C02711_aAi c02711_aAi) {
        return this.cpW.contains(c02711_aAi);
    }

    public static C02710_aAh a(C02711_aAi ... c02711_aAiArray) {
        return new C02710_aAh(Sets.newHashSet((Object[])c02711_aAiArray));
    }

    public static C02710_aAh a(C02709_aAg ... c02709_aAgArray) {
        return new C02710_aAh(EnumSet.of(c02709_aAgArray[0], c02709_aAgArray));
    }
}

