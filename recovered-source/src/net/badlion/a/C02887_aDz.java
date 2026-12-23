/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02839_aDD;
import net.badlion.a.C02870_aDi;
import net.badlion.a.C02874_aDm;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C05125_db;

public class C02887_aDz {
    private final C02807_aCY kd;

    public C02887_aDz(C02807_aCY c02807_aCY) {
        this.kd = c02807_aCY;
    }

    public boolean a(C02374_UQ c02374_UQ, C02804_aCV c02804_aCV, C02870_aDi.N03807_a n03807_a) {
        C03379_aNN c03379_aNN = this.kd.a(c02804_aCV.brv(), c02804_aCV.brw());
        if (c03379_aNN == null) {
            return false;
        }
        Map<String, C02874_aDm> map = this.kd.bsC().btU().get((Object)c02804_aCV.brw());
        if (map == null) {
            return false;
        }
        C02874_aDm c02874_aDm = map.get(c03379_aNN.bHJ());
        if (c02874_aDm == null || !c02874_aDm.bun()) {
            return false;
        }
        if (!this.kd.Q(c02804_aCV)) {
            return false;
        }
        C05125_db.iW.aet();
        C02491_Wb c02491_Wb = c02374_UQ.Wz();
        boolean bl = c02374_UQ.Zx().equals("slim");
        if (c02804_aCV.brI().bub() == C02870_aDi.N03807_a.LEFT) {
            c02491_Wb.a(C02491_Wb.N03367_a.BIPED_LEFT_ARM, 0.0625f);
        } else {
            c02491_Wb.a(C02491_Wb.N03367_a.BIPED_RIGHT_ARM, 0.0625f);
        }
        if (n03807_a.equals((Object)C02870_aDi.N03807_a.LEFT)) {
            C05125_db.iW.s(bl ? 0.032f : 0.062f, 0.4f, 0.0f);
            C05125_db.iW.A(180.0f, 1.0f, 0.0f, 0.0f);
        } else {
            C05125_db.iW.s(bl ? -0.032f : -0.062f, 0.4f, 0.0f);
            C05125_db.iW.A(180.0f, 1.0f, 0.0f, 0.0f);
        }
        C05125_db.iW.y(bl ? 0.048 : 0.063, 0.06, 0.064);
        C05125_db.iW.r(bl ? 1.15f : 1.13f, 1.13f, 1.13f);
        c02874_aDm.t(0, false);
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        C03379_aNN c03379_aNN2 = c02807_aCY.M(c02804_aCV);
        if (c03379_aNN2 == null) {
            C05125_db.iW.aeu();
            return true;
        }
        boolean bl2 = c03379_aNN2.bHP();
        if (bl2) {
            if (!c02807_aCY.a(c02804_aCV, c03379_aNN2, true)) {
                C05125_db.iW.adW();
                C05125_db.iW.aeu();
                return false;
            }
            C02839_aDD.cvz = true;
            c02874_aDm.a(0, false, c02804_aCV);
            C02839_aDD.cvz = false;
        }
        C05125_db.iW.aeu();
        return true;
    }
}

