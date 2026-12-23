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

class C02114_PV
implements C02396_Um<V> {
    final /* synthetic */ Object[] aGG;
    final /* synthetic */ String aGF;
    final /* synthetic */ C02108_PP aGE;

    C02114_PV(C02108_PP c02108_PP, Object[] objectArray, String string) {
        this.aGE = c02108_PP;
        this.aGG = objectArray;
        this.aGF = string;
    }

    @Override
    public String format(@Nullable V v) {
        return this.aGG == null || this.aGG.length == 0 || v == null ? this.aGF : this.aGF + v;
    }
}

