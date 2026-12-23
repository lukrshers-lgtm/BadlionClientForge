/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02837_aDB;
import net.badlion.a.C02839_aDD;
import net.badlion.a.C02857_aDV;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02874_aDm;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03446_aOb;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class C02836_aDA
implements C02837_aDB {
    private static final Logger LOGGER = LogManager.getLogger(C02857_aDV.class);
    private static final float cvc = 0.0625f;
    protected final C02807_aCY kd;
    protected boolean cvd = false;

    public C02836_aDA(C02807_aCY c02807_aCY) {
        this.kd = c02807_aCY;
    }

    @Override
    public boolean a(C02862_aDa c02862_aDa, C02491_Wb c02491_Wb, C02804_aCV c02804_aCV) {
        C03379_aNN c03379_aNN = this.kd.a(c02804_aCV.brv(), c02804_aCV.brw());
        if (c03379_aNN == null) {
            return false;
        }
        Map<String, C02874_aDm> map = this.kd.bsC().btU().get((Object)c02804_aCV.brw());
        if (map == null && !this.cvd) {
            return false;
        }
        C02874_aDm c02874_aDm = null;
        if (map != null) {
            c02874_aDm = map.get(c03379_aNN.bHJ());
            if (c02874_aDm == null && !this.cvd) {
                LOGGER.info("Boots Missing Model: " + (Object)((Object)c02804_aCV.brw()) + " id: " + c02804_aCV.brv());
                return false;
            }
            if (c02874_aDm != null && !c02874_aDm.bun()) {
                return false;
            }
        }
        C05125_db.iW.aer();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.aep();
        boolean bl = C05125_db.iW.adV();
        C05125_db.iW.adX();
        C05125_db.iW.aet();
        this.b(c02862_aDa, c02491_Wb, c02804_aCV);
        C03446_aOb c03446_aOb = c03379_aNN.bHz();
        if (c03446_aOb != null) {
            C05125_db.iW.s(c03446_aOb.bpp(), c03446_aOb.bpq(), c03446_aOb.bpr());
            C05125_db.iW.r(c03446_aOb.getScale(), c03446_aOb.getScale(), c03446_aOb.getScale());
        }
        if (c02874_aDm != null && this.kd.Q(c02804_aCV)) {
            C02491_Wb.N03367_a[] n03367_aArray;
            float f2 = 0.0625f;
            for (C02491_Wb.N03367_a n03367_a : n03367_aArray = new C02491_Wb.N03367_a[]{C02491_Wb.N03367_a.BIPED_LEFT_LEG, C02491_Wb.N03367_a.BIPED_RIGHT_LEG}) {
                C05125_db.iW.aet();
                if (c02862_aDa.lL()) {
                    C05125_db.iW.s(0.0f, 0.2f, 0.0f);
                }
                c02491_Wb.a(n03367_a, f2);
                C02839_aDD.cvz = c02874_aDm.buq().bIA() || c03379_aNN.bHN();
                C05125_db.iW.r(1.0f, -1.0f, 1.0f);
                C05125_db.iW.r(f2, f2, f2);
                C05125_db.iW.s(0.0f, -12.0f, 0.0f);
                if (c02862_aDa.bsY()) {
                    C05125_db.iW.r(1.5f, 1.0f, 1.5f);
                    C05125_db.iW.s(0.0f, -1.0f, 0.0f);
                }
                c02874_aDm.a(0, false, c02804_aCV);
                C02839_aDD.cvz = false;
                C05125_db.iW.aeu();
            }
        }
        if (bl) {
            C05125_db.iW.adW();
        }
        C05125_db.iW.aeu();
        return true;
    }

    protected abstract void b(C02862_aDa var1, C02491_Wb var2, C02804_aCV var3);
}

