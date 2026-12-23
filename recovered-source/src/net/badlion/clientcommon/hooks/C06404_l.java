/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.hooks;

import java.util.List;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02985_aFr;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;

public final class C06404_l {
    public static void a(C02374_UQ c02374_UQ, float f2, float f3, float f4) {
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        List<C02804_aCV> list = c02807_aCY.a(c02374_UQ.WM(), C03374_aNI.PROJECTILE);
        if (list == null || list.isEmpty()) {
            return;
        }
        C02804_aCV c02804_aCV = list.get(0);
        C02985_aFr c02985_aFr = C05125_db.getInstance().eY().bsO();
        c02985_aFr.o(new C02985_aFr.N03935_a(c02804_aCV, c02374_UQ.WB(), f2, f3, f4));
    }
}

