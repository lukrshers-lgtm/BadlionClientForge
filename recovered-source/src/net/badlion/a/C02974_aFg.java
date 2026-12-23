/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01994_NH;
import net.badlion.a.C02078_Om;
import net.badlion.a.C02079_On;
import net.badlion.a.C02080_Oo;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02899_aEK;
import net.badlion.a.C02978_aFk;

final class C02974_aFg
extends C02899_aEK.N03840_a<C01994_NH> {
    C02974_aFg(Class clazz) {
        super(clazz);
    }

    @Override
    public C01994_NH b(C02978_aFk c02978_aFk) {
        float f = ThreadLocalRandom.current().nextFloat();
        return (double)f < 0.7 ? (f < 0.2f ? new C02079_On() : new C02080_Oo(C02797_aCO.afV)) : new C02078_Om(C02797_aCO.afV);
    }
}

