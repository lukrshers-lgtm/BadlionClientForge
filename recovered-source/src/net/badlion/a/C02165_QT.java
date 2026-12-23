/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02194_Qw;
import net.badlion.a.C02391_Uh;
import net.badlion.a.C02396_Um;

class C02165_QT
implements C02396_Um<Integer> {
    final /* synthetic */ C02391_Uh aHH;
    final /* synthetic */ String aIb;
    final /* synthetic */ String[] aIc;
    final /* synthetic */ C02194_Qw aHN;

    C02165_QT(C02194_Qw c02194_Qw, C02391_Uh c02391_Uh, String string, String[] stringArray) {
        this.aHN = c02194_Qw;
        this.aHH = c02391_Uh;
        this.aIb = string;
        this.aIc = stringArray;
    }

    public String i(Integer n) {
        return this.aHH.c(this.aIb, this.aIc[n]);
    }

    @Override
    public /* synthetic */ String format(Object object) {
        return this.i((Integer)object);
    }
}

