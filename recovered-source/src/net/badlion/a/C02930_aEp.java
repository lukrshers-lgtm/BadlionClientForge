/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02491_Wb;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02837_aDB;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02931_aEq;
import net.badlion.a.C02932_aEr;
import net.badlion.a.C02933_aEs;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06936_aV;

public class C02930_aEp
implements C02837_aDB {
    @Override
    public boolean a(C02862_aDa c02862_aDa, C02491_Wb c02491_Wb, C02804_aCV c02804_aCV) {
        C02933_aEs c02933_aEs = C02932_aEr.cxH.get(c02804_aCV.brL());
        if (c02933_aEs != null) {
            C06920_aF.glPushMatrix();
            c02491_Wb.a(C02491_Wb.N03367_a.BIPED_BODY, 0.0625f);
            this.s(c02862_aDa.lL(), c02862_aDa.bta());
            C06920_aF.glScaled(0.4, 0.4, 0.4);
            boolean bl = c02933_aEs.a(C05125_db.minecraft.UQ(), C02931_aEq.cxE, C06936_aV.NONE, false, c02804_aCV);
            C06920_aF.glPopMatrix();
            return bl;
        }
        return false;
    }

    private void s(boolean bl, boolean bl2) {
        C05125_db.iW.z(0.0, 0.16, 0.16);
        if (bl2) {
            C05125_db.iW.s(0.0f, 0.0f, 0.02f);
        }
        C05125_db.iW.A(90.0f, 0.0f, 1.0f, 0.0f);
        C05125_db.iW.A(45.0f, 1.0f, 0.0f, 0.0f);
        C05125_db.iW.A(bl ? -3.0f : 0.0f, 1.0f, 0.0f, 0.0f);
    }
}

