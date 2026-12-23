/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02108_PP;
import net.badlion.a.C02277_SZ;
import net.badlion.a.C02391_Uh;
import net.badlion.a.C02396_Um;
import net.badlion.a.C03331_aMS;
import org.jetbrains.annotations.Nullable;

class C02347_Tq
implements C02396_Um<String> {
    final /* synthetic */ C03331_aMS aJM;
    final /* synthetic */ C02391_Uh aHH;
    final /* synthetic */ C02108_PP.N02956_a aJZ;
    final /* synthetic */ C02277_SZ aJL;

    C02347_Tq(C02277_SZ c02277_SZ, C03331_aMS c03331_aMS, C02391_Uh c02391_Uh, C02108_PP.N02956_a n02956_a) {
        this.aJL = c02277_SZ;
        this.aJM = c03331_aMS;
        this.aHH = c02391_Uh;
        this.aJZ = n02956_a;
    }

    @Override
    public String format(@Nullable String string) {
        return C02277_SZ.a(this.aJL, this.aJM.fieldName, string, this.aHH, this.aJZ, true);
    }
}

