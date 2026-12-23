/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01994_NH;
import net.badlion.a.C02000_NN;
import net.badlion.a.C02070_Oe;
import net.badlion.a.C02071_Of;
import net.badlion.a.C02072_Og;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02899_aEK;
import net.badlion.a.C02978_aFk;
import net.badlion.clientcommon.util.C07002_bi;

final class C02904_aEP
extends C02899_aEK.N03840_a<C02000_NN> {
    C02904_aEP(Class clazz) {
        super(clazz);
    }

    public C02000_NN d(C02978_aFk c02978_aFk) {
        boolean bl;
        C02366_UI c02366_UI = c02978_aFk.cyc.Rc();
        float f = ThreadLocalRandom.current().nextFloat();
        boolean bl2 = f > 0.3f;
        boolean bl3 = bl = f > 0.6f;
        return bl2 ? (bl ? new C02071_Of(c02366_UI, c02978_aFk.Cf, C07002_bi.G(0.007843138f, 0.9843137f, 0.98039216f, 1.0f)) : new C02070_Oe(c02366_UI, c02978_aFk.Cf, C07002_bi.G(0.003921569f, 0.32941177f, 0.9843137f, 1.0f))) : new C02072_Og(c02366_UI, c02978_aFk.Cf, C07002_bi.G(0.9843137f, 0.023529412f, 0.45882353f, 1.0f));
    }

    @Override
    public /* synthetic */ C01994_NH b(C02978_aFk c02978_aFk) {
        return this.d(c02978_aFk);
    }
}

