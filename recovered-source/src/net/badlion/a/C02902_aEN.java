/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01994_NH;
import net.badlion.a.C02076_Ok;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02899_aEK;
import net.badlion.a.C02978_aFk;
import net.badlion.a.C05125_db;

final class C02902_aEN
extends C02899_aEK.N03840_a<C01994_NH> {
    C02902_aEN(Class clazz) {
        super(clazz);
    }

    @Override
    public C01994_NH b(C02978_aFk c02978_aFk) {
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        C02797_aCO c02797_aCO = c02807_aCY.X(c02978_aFk.Cf);
        return new C02076_Ok(c02797_aCO);
    }
}

