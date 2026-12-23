/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02271_ST;
import net.badlion.a.C02396_Um;
import org.jetbrains.annotations.Nullable;

class C02275_SX
implements C02396_Um<V> {
    final /* synthetic */ C02396_Um aJG;
    final /* synthetic */ String aJF;
    final /* synthetic */ C02271_ST aJD;

    C02275_SX(C02271_ST c02271_ST, C02396_Um c02396_Um, String string) {
        this.aJD = c02271_ST;
        this.aJG = c02396_Um;
        this.aJF = string;
    }

    @Override
    public String format(@Nullable V v) {
        if (this.aJG != null) {
            return this.aJG.format(v);
        }
        return this.aJF.toString() + ": " + v;
    }
}

