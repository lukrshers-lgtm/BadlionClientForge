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

final class C02905_aEQ
extends C02899_aEK.N03840_a<C02000_NN> {
    C02905_aEQ(Class clazz) {
        super(clazz);
    }

    public C02000_NN d(C02978_aFk c02978_aFk) {
        boolean bl;
        C02366_UI c02366_UI = c02978_aFk.cyc.Rc();
        float f = ThreadLocalRandom.current().nextFloat();
        boolean bl2 = f > 0.3f;
        boolean bl3 = bl = f > 0.6f;
        return bl2 ? (bl ? new C02071_Of(c02366_UI, c02978_aFk.Cf, C07002_bi.G(0.10980392f, 0.69803923f, 1.0f, 1.0f)) : new C02070_Oe(c02366_UI, c02978_aFk.Cf, C07002_bi.G(1.0f, 0.84313726f, 0.011764706f, 1.0f))) : new C02072_Og(c02366_UI, c02978_aFk.Cf, C07002_bi.G(1.0f, 0.13725491f, 0.5529412f, 1.0f));
    }

    @Override
    public /* synthetic */ C01994_NH b(C02978_aFk c02978_aFk) {
        return this.d(c02978_aFk);
    }
}

