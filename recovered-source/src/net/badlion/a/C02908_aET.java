/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01994_NH;
import net.badlion.a.C02089_Ox;
import net.badlion.a.C02090_Oy;
import net.badlion.a.C02091_Oz;
import net.badlion.a.C02899_aEK;
import net.badlion.a.C02978_aFk;

final class C02908_aET
extends C02899_aEK.N03840_a<C02090_Oy> {
    C02908_aET(Class clazz) {
        super(clazz);
    }

    public C02090_Oy f(C02978_aFk c02978_aFk) {
        return ThreadLocalRandom.current().nextFloat() > 0.6f ? new C02089_Ox() : new C02091_Oz();
    }

    @Override
    public /* synthetic */ C01994_NH b(C02978_aFk c02978_aFk) {
        return this.f(c02978_aFk);
    }
}

