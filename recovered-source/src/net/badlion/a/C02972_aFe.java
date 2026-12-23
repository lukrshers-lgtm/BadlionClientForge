/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01994_NH;
import net.badlion.a.C02000_NN;
import net.badlion.a.C02010_NX;
import net.badlion.a.C02011_NY;
import net.badlion.a.C02012_NZ;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02899_aEK;
import net.badlion.a.C02978_aFk;
import net.badlion.a.C05125_db;

final class C02972_aFe
extends C02899_aEK.N03840_a<C02000_NN> {
    C02972_aFe(Class clazz) {
        super(clazz);
    }

    public C02000_NN d(C02978_aFk c02978_aFk) {
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        C02366_UI c02366_UI = c02978_aFk.cyc.Rc();
        C02797_aCO c02797_aCO = c02807_aCY.X(c02978_aFk.Cf);
        float f = ThreadLocalRandom.current().nextFloat();
        return (double)f < 0.7 ? (f < 0.4f ? new C02011_NY(c02366_UI, c02978_aFk.Cf) : new C02012_NZ(c02366_UI, c02978_aFk.Cf, c02797_aCO)) : new C02010_NX(c02366_UI, c02978_aFk.Cf, c02797_aCO);
    }

    @Override
    public /* synthetic */ C01994_NH b(C02978_aFk c02978_aFk) {
        return this.d(c02978_aFk);
    }
}

