/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.UUID;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02932_aEr;
import net.badlion.a.C02933_aEs;
import net.badlion.a.C02935_aEu;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;

public class C02937_aEw {
    public C02804_aCV K(UUID uUID) {
        List<C02804_aCV> list;
        if (uUID == null) {
            return null;
        }
        boolean bl = uUID.equals(C05125_db.minecraft.UQ().WM());
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        List<C02804_aCV> list2 = list = bl ? c02807_aCY.a(C03374_aNI.BOW) : C05125_db.getInstance().eY().a(uUID, C03374_aNI.BOW);
        if (list != null && !list.isEmpty()) {
            return list.get(0);
        }
        return null;
    }

    public void aq(C02804_aCV c02804_aCV) {
        C02933_aEs c02933_aEs = C02932_aEr.cxH.get(c02804_aCV.brL());
        if (c02933_aEs instanceof C02935_aEu) {
            C02935_aEu c02935_aEu = (C02935_aEu)c02933_aEs;
            c02935_aEu.bvP();
        }
    }
}

