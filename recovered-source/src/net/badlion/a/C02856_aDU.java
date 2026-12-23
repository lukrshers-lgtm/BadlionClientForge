/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02491_Wb;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02836_aDA;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02980_aFm;

public class C02856_aDU
extends C02836_aDA {
    private final C02980_aFm cwx = new C02980_aFm();

    public C02856_aDU(C02807_aCY c02807_aCY) {
        super(c02807_aCY);
        this.cvd = true;
    }

    @Override
    public boolean a(C02862_aDa c02862_aDa, C02491_Wb c02491_Wb, C02804_aCV c02804_aCV) {
        if (super.a(c02862_aDa, c02491_Wb, c02804_aCV)) {
            this.cwx.o(new C02980_aFm.N03925_a(c02804_aCV, c02862_aDa));
            return true;
        }
        return false;
    }

    @Override
    protected void b(C02862_aDa c02862_aDa, C02491_Wb c02491_Wb, C02804_aCV c02804_aCV) {
    }
}

