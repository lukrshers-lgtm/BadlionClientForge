/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01994_NH;
import net.badlion.a.C02008_NV;
import net.badlion.a.C02009_NW;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02899_aEK;
import net.badlion.a.C02978_aFk;
import net.badlion.a.C05125_db;

final class C02971_aFd
extends C02899_aEK.N03840_a<C02008_NV> {
    C02971_aFd(Class clazz) {
        super(clazz);
    }

    public C02008_NV n(C02978_aFk c02978_aFk) {
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        C02366_UI c02366_UI = c02978_aFk.cyc.Rc();
        C02797_aCO c02797_aCO = c02807_aCY.X(c02978_aFk.Cf);
        float f = ThreadLocalRandom.current().nextFloat();
        return (double)f < 0.9 ? new C02008_NV(c02366_UI, c02978_aFk.Cf, c02797_aCO) : new C02009_NW(c02366_UI, c02978_aFk.Cf, c02797_aCO);
    }

    @Override
    public /* synthetic */ C01994_NH b(C02978_aFk c02978_aFk) {
        return this.n(c02978_aFk);
    }
}

