/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02491_Wb;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02836_aDA;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02981_aFn;

public class C02857_aDV
extends C02836_aDA {
    private final C02981_aFn cwy = new C02981_aFn();

    public C02857_aDV(C02807_aCY c02807_aCY) {
        super(c02807_aCY);
        this.cvd = true;
    }

    @Override
    public boolean a(C02862_aDa c02862_aDa, C02491_Wb c02491_Wb, C02804_aCV c02804_aCV) {
        if (super.a(c02862_aDa, c02491_Wb, c02804_aCV)) {
            this.cwy.o(new C02981_aFn.N03927_a(c02804_aCV, c02862_aDa, true));
            this.cwy.o(new C02981_aFn.N03927_a(c02804_aCV, c02862_aDa, false));
            return true;
        }
        return false;
    }

    @Override
    protected void b(C02862_aDa c02862_aDa, C02491_Wb c02491_Wb, C02804_aCV c02804_aCV) {
    }
}

