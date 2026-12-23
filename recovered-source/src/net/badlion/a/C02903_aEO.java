/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01994_NH;
import net.badlion.a.C02066_Oa;
import net.badlion.a.C02067_Ob;
import net.badlion.a.C02068_Oc;
import net.badlion.a.C02069_Od;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02899_aEK;
import net.badlion.a.C02978_aFk;

final class C02903_aEO
extends C02899_aEK.N03840_a<C02066_Oa> {
    C02903_aEO(Class clazz) {
        super(clazz);
    }

    public C02066_Oa c(C02978_aFk c02978_aFk) {
        boolean bl;
        C02366_UI c02366_UI = c02978_aFk.cyc.Rc();
        float f = ThreadLocalRandom.current().nextFloat();
        boolean bl2 = f > 0.3f;
        boolean bl3 = bl = f > 0.6f;
        return bl2 ? (bl ? new C02067_Ob(c02366_UI, c02978_aFk.Cf) : new C02069_Od(c02366_UI, c02978_aFk.Cf)) : new C02068_Oc(c02366_UI, c02978_aFk.Cf);
    }

    @Override
    public /* synthetic */ C01994_NH b(C02978_aFk c02978_aFk) {
        return this.c(c02978_aFk);
    }
}

