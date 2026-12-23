/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02169_QX;
import net.badlion.a.C02396_Um;

class C02236_Rl
implements C02396_Um<Integer> {
    final /* synthetic */ C02169_QX.N03018_a aIh;
    final /* synthetic */ C02169_QX aIi;

    C02236_Rl(C02169_QX c02169_QX, C02169_QX.N03018_a n03018_a) {
        this.aIi = c02169_QX;
        this.aIh = n03018_a;
    }

    public String i(Integer n) {
        return (Object)((Object)this.aIh) + ": " + this.aIh.getSettings()[n];
    }

    @Override
    public /* synthetic */ String format(Object object) {
        return this.i((Integer)object);
    }
}

