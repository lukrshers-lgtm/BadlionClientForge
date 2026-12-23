/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02194_Qw;
import net.badlion.a.C02391_Uh;
import net.badlion.a.C02396_Um;

class C02163_QR
implements C02396_Um<Integer> {
    final /* synthetic */ C02391_Uh aHH;
    final /* synthetic */ String aHZ;
    final /* synthetic */ String[] aIa;
    final /* synthetic */ C02194_Qw aHN;

    C02163_QR(C02194_Qw c02194_Qw, C02391_Uh c02391_Uh, String string, String[] stringArray) {
        this.aHN = c02194_Qw;
        this.aHH = c02391_Uh;
        this.aHZ = string;
        this.aIa = stringArray;
    }

    public String i(Integer n) {
        return this.aHH.c(this.aHZ, this.aIa[n]);
    }

    @Override
    public /* synthetic */ String format(Object object) {
        return this.i((Integer)object);
    }
}

