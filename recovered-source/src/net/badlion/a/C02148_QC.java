/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02194_Qw;
import net.badlion.a.C02391_Uh;
import net.badlion.a.C02396_Um;

class C02148_QC
implements C02396_Um<Double> {
    final /* synthetic */ C02391_Uh aHH;
    final /* synthetic */ String aHS;
    final /* synthetic */ C02194_Qw aHN;

    C02148_QC(C02194_Qw c02194_Qw, C02391_Uh c02391_Uh, String string) {
        this.aHN = c02194_Qw;
        this.aHH = c02391_Uh;
        this.aHS = string;
    }

    public String a(Double d) {
        return this.aHH.c(this.aHS, d);
    }

    @Override
    public /* synthetic */ String format(Object object) {
        return this.a((Double)object);
    }
}

