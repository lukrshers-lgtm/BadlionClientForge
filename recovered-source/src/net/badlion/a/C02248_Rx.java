/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02241_Rq;
import net.badlion.a.C02396_Um;

class C02248_Rx
implements C02396_Um<Integer> {
    final /* synthetic */ C02241_Rq aIo;

    C02248_Rx(C02241_Rq c02241_Rq) {
        this.aIo = c02241_Rq;
    }

    public String i(Integer n) {
        return C02241_Rq.N03095_a.CHUNK_UPDATES.toString() + ": " + n;
    }

    @Override
    public /* synthetic */ String format(Object object) {
        return this.i((Integer)object);
    }
}

