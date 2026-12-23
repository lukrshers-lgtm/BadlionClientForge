/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01994_NH;
import net.badlion.a.C02083_Or;
import net.badlion.a.C02085_Ot;
import net.badlion.a.C02086_Ou;
import net.badlion.a.C02899_aEK;
import net.badlion.a.C02978_aFk;
import net.badlion.a.C03374_aNI;

final class C02907_aES
extends C02899_aEK.N03840_a<C02083_Or> {
    C02907_aES(Class clazz) {
        super(clazz);
    }

    public C02083_Or e(C02978_aFk c02978_aFk) {
        C03374_aNI c03374_aNI = c02978_aFk.Cf.brw();
        return ThreadLocalRandom.current().nextFloat() > 0.5f ? new C02086_Ou(c03374_aNI) : new C02085_Ot(c03374_aNI);
    }

    @Override
    public /* synthetic */ C01994_NH b(C02978_aFk c02978_aFk) {
        return this.e(c02978_aFk);
    }
}

