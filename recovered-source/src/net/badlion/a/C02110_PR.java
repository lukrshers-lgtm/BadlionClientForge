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

class C02110_PR
implements C02396_Um<V> {
    final /* synthetic */ String aGF;
    final /* synthetic */ C02108_PP aGE;

    C02110_PR(C02108_PP c02108_PP, String string) {
        this.aGE = c02108_PP;
        this.aGF = string;
    }

    @Override
    public String format(@Nullable V v) {
        return v == null ? this.aGF : this.aGF + v;
    }
}

