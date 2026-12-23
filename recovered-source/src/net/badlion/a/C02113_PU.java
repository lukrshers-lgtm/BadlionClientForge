/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02108_PP;
import net.badlion.a.C02396_Um;
import org.jetbrains.annotations.Nullable;

class C02113_PU
implements C02396_Um<V> {
    final /* synthetic */ C02108_PP aGE;

    C02113_PU(C02108_PP c02108_PP) {
        this.aGE = c02108_PP;
    }

    @Override
    public String format(@Nullable V v) {
        if (v == null) {
            return "";
        }
        return v.toString();
    }
}

