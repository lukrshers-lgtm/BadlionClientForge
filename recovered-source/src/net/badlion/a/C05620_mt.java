/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02537_XU;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05616_mp;
import net.badlion.clientcommon.util.C07040_co;

class C05620_mt
implements C07040_co<C02797_aCO> {
    final /* synthetic */ C02537_XU FG;
    final /* synthetic */ C05616_mp FF;

    C05620_mt(C05616_mp c05616_mp, C02537_XU c02537_XU) {
        this.FF = c05616_mp;
        this.FG = c02537_XU;
    }

    public C02797_aCO rH() {
        return C05616_mp.d(this.FF).bkb() == this.FG ? C05616_mp.rF() : C05616_mp.rG();
    }

    @Override
    public /* synthetic */ Object get() {
        return this.rH();
    }
}

