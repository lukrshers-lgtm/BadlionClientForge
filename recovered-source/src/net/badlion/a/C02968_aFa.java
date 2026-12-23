/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01994_NH;
import net.badlion.a.C02000_NN;
import net.badlion.a.C02087_Ov;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02899_aEK;
import net.badlion.a.C02978_aFk;

final class C02968_aFa
extends C02899_aEK.N03840_a<C02000_NN> {
    C02968_aFa(Class clazz) {
        super(clazz);
    }

    public C02000_NN d(C02978_aFk c02978_aFk) {
        C02366_UI c02366_UI = c02978_aFk.cyc.Rc();
        return new C02087_Ov(c02366_UI, c02978_aFk.Cf);
    }

    @Override
    public /* synthetic */ C01994_NH b(C02978_aFk c02978_aFk) {
        return this.d(c02978_aFk);
    }
}

