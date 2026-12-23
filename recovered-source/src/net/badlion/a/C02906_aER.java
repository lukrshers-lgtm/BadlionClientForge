/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01994_NH;
import net.badlion.a.C02000_NN;
import net.badlion.a.C02081_Op;
import net.badlion.a.C02082_Oq;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02899_aEK;
import net.badlion.a.C02978_aFk;

final class C02906_aER
extends C02899_aEK.N03840_a<C02000_NN> {
    C02906_aER(Class clazz) {
        super(clazz);
    }

    public C02000_NN d(C02978_aFk c02978_aFk) {
        C02366_UI c02366_UI = c02978_aFk.cyc.Rc();
        return ThreadLocalRandom.current().nextFloat() > 0.5f ? new C02081_Op(c02366_UI, c02978_aFk.Cf) : new C02082_Oq(c02366_UI, c02978_aFk.Cf);
    }

    @Override
    public /* synthetic */ C01994_NH b(C02978_aFk c02978_aFk) {
        return this.d(c02978_aFk);
    }
}

