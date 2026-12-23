/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Set;
import net.badlion.a.C02108_PP;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02277_SZ;
import net.badlion.a.C02391_Uh;
import net.badlion.a.C03331_aMS;

class C02346_Tp
implements C02277_SZ.N03132_a<C03331_aMS> {
    final /* synthetic */ Set aJY;
    final /* synthetic */ C02391_Uh aHH;
    final /* synthetic */ C02277_SZ aJL;

    C02346_Tp(C02277_SZ c02277_SZ, Set set, C02391_Uh c02391_Uh) {
        this.aJL = c02277_SZ;
        this.aJY = set;
        this.aHH = c02391_Uh;
    }

    @Override
    public boolean a(C02172_Qa c02172_Qa, C02108_PP.N02956_a n02956_a, C03331_aMS c03331_aMS) {
        C02277_SZ.a(this.aJL, c02172_Qa, n02956_a, c03331_aMS, this.aJY != null && this.aJY.contains(c03331_aMS.fieldName), this.aHH);
        return true;
    }
}

