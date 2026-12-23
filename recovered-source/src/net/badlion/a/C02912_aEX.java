/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01994_NH;
import net.badlion.a.C01998_NL;
import net.badlion.a.C02899_aEK;
import net.badlion.a.C02978_aFk;
import net.badlion.a.C03453_aOi;

final class C02912_aEX
extends C02899_aEK.N03840_a<C01998_NL> {
    final /* synthetic */ C03453_aOi cxY;

    C02912_aEX(Class clazz, C03453_aOi c03453_aOi) {
        this.cxY = c03453_aOi;
        super(clazz);
    }

    public C01998_NL j(C02978_aFk c02978_aFk) {
        return new C01998_NL(this.cxY).K(c02978_aFk.Cf);
    }

    @Override
    public /* synthetic */ C01994_NH b(C02978_aFk c02978_aFk) {
        return this.j(c02978_aFk);
    }
}

