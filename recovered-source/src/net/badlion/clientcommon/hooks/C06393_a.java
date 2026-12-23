/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.hooks;

import java.util.List;
import java.util.Optional;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02870_aDi;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;

public final class C06393_a {
    private C06393_a() {
    }

    public static void a(C02374_UQ c02374_UQ, C02870_aDi.N03807_a n03807_a) {
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        List<C02804_aCV> list = c02807_aCY.bse();
        if (list == null) {
            return;
        }
        Optional<C02804_aCV> optional = list.stream().filter(c02804_aCV -> c02804_aCV.brw().equals((Object)C03374_aNI.ARM_BAND)).findFirst();
        if (!optional.isPresent()) {
            return;
        }
        C02804_aCV c02804_aCV2 = optional.get();
        if (c02804_aCV2.brI().bub() != n03807_a) {
            return;
        }
        c02807_aCY.bsr().a(c02374_UQ, c02804_aCV2, n03807_a);
        C05125_db.minecraft.UN().q(c02374_UQ.WA());
    }
}

