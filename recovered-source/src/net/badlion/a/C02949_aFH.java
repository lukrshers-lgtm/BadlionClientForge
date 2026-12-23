/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.Map;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02806_aCX;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02837_aDB;
import net.badlion.a.C02839_aDD;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02869_aDh;
import net.badlion.a.C02874_aDm;
import net.badlion.a.C02986_aFs;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03446_aOb;
import net.badlion.a.C03452_aOh;
import net.badlion.a.C05125_db;
import net.badlion.a.C05434_jS;
import net.badlion.a.C05439_jX;
import net.badlion.a.C05455_jn;
import net.badlion.clientcommon.util.C06936_aV;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02949_aFH
implements C02837_aDB {
    private static final Logger LOGGER = LogManager.getLogger(C02949_aFH.class);
    private final C02807_aCY kd;
    private final C02986_aFs cyK;

    public C02949_aFH(C02807_aCY c02807_aCY) {
        this.kd = c02807_aCY;
        this.cyK = new C02986_aFs();
    }

    @Override
    public boolean a(C02862_aDa c02862_aDa, C02491_Wb c02491_Wb, C02804_aCV c02804_aCV) {
        C03379_aNN c03379_aNN = this.kd.a(c02804_aCV.brv(), c02804_aCV.brw());
        Map<String, C02874_aDm> map = this.kd.bsC().btU().get((Object)c02804_aCV.brw());
        C02874_aDm c02874_aDm = map.get(c03379_aNN.bHJ());
        JsonObject jsonObject = c02804_aCV.brz();
        C02869_aDh c02869_aDh = C02869_aDh.fromGlobalData(jsonObject);
        C05125_db.iW.aet();
        C05125_db.iW.aer();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C02749_aBT c02749_aBT = C05125_db.getInstance().fr();
        if (c02749_aBT.is1_14AndUp() && c02804_aCV.brv() == 38) {
            C05125_db.iW.aeb();
        } else {
            C05125_db.iW.aea();
            C05125_db.iW.aW(770, 771);
        }
        C05125_db.iW.aep();
        C05125_db.iW.adX();
        C05125_db.iW.aet();
        if (c02869_aDh.equals((Object)C02869_aDh.ARM)) {
            c02491_Wb.a(C02491_Wb.N03367_a.BIPED_LEFT_ARM, 0.0625f);
            this.f(c02862_aDa.lL(), c02862_aDa.bpy(), c02862_aDa.bta());
        } else {
            c02491_Wb.a(C02491_Wb.N03367_a.BIPED_BODY, 0.0625f);
            this.s(c02862_aDa.lL(), c02862_aDa.bta());
        }
        this.c(c02874_aDm);
        if (c02869_aDh.equals((Object)C02869_aDh.ARM) && !c02749_aBT.is1_12AndUp() && jsonObject != null && jsonObject.has("shield_height")) {
            C05125_db.iW.z(0.0, jsonObject.get("shield_height").getAsDouble(), 0.0);
        }
        C05125_db.iW.aej();
        boolean bl = c03379_aNN.bHP();
        int n = c03379_aNN.bHQ();
        if (bl && n != 0) {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        C02839_aDD.cvz = true;
        this.a(c02874_aDm, c02804_aCV);
        if (bl) {
            C02949_aFH.c(c02804_aCV, n);
            this.a(c02874_aDm, c02804_aCV);
            C02949_aFH.bvg();
        }
        C02839_aDD.cvz = false;
        this.cyK.o(new C02986_aFs.N03937_a(c02804_aCV, c02862_aDa, c03379_aNN.bHz(), c02869_aDh, C06936_aV.THIRD_PERSON_LEFT_HAND, false));
        C05125_db.iW.adW();
        C05125_db.iW.aeu();
        C05125_db.iW.de(1029);
        C05125_db.iW.aeq();
        C05125_db.iW.aeu();
        return true;
    }

    public boolean at(C02804_aCV c02804_aCV) {
        C03379_aNN c03379_aNN = this.kd.a(c02804_aCV.brv(), c02804_aCV.brw());
        if (c03379_aNN == null) {
            return false;
        }
        Map<String, C02874_aDm> map = this.kd.bsC().btU().get((Object)c02804_aCV.brw());
        if (map == null) {
            return false;
        }
        C02874_aDm c02874_aDm = map.get(c03379_aNN.bHJ());
        if (c02874_aDm == null) {
            LOGGER.info("Shield Missing Model: " + (Object)((Object)c02804_aCV.brw()) + " id: " + c02804_aCV.brv());
            return false;
        }
        if (!c02874_aDm.bun()) {
            return false;
        }
        boolean bl = C05125_db.getInstance().fI().p(C05439_jX.class) || C05125_db.getInstance().fI().p(C05455_jn.class) || C05125_db.getInstance().fI().p(C05434_jS.class);
        C02869_aDh c02869_aDh = C02869_aDh.fromGlobalData(c02804_aCV.brz());
        return !c02869_aDh.equals((Object)C02869_aDh.ARM) || !C05125_db.getInstance().fr().is1_12AndUp() || bl;
    }

    private void a(C02874_aDm c02874_aDm, C02804_aCV c02804_aCV) {
        if (c02874_aDm.buq().bHJ().equalsIgnoreCase("fire_shield")) {
            int n;
            long l = System.currentTimeMillis();
            int n2 = (int)(l / 166L) % (n = 7);
            if (n2 >= 4) {
                n2 = 3 - (n2 - 3);
            }
            c02874_aDm.a(n2, true, c02804_aCV);
        } else {
            c02874_aDm.a(0, true, c02804_aCV);
        }
    }

    public void c(C02874_aDm c02874_aDm) {
        C03446_aOb c03446_aOb = c02874_aDm.buq().bHz();
        C03452_aOh c03452_aOh = c02874_aDm.buq().bIx();
        C05125_db.iW.s(c03446_aOb.bpp(), c03446_aOb.bpq(), c03446_aOb.bpr());
        if (c03452_aOh.bIR()) {
            C05125_db.iW.A(180.0f, 0.0f, 1.0f, 0.0f);
        }
        C05125_db.iW.y((double)c03446_aOb.getScale() * 0.1, (double)c03446_aOb.getScale() * 0.1, (double)c03446_aOb.getScale() * 0.1);
    }

    private void f(boolean bl, boolean bl2, boolean bl3) {
        C05125_db.iW.s(bl3 ? 0.1f : 0.015f, 0.0f, bl3 ? -0.05f : 0.0f);
        C05125_db.iW.A(-90.0f, bl3 ? -0.15f : 0.0f, 1.0f, 0.0f);
        C05125_db.iW.z(bl ? (double)-0.1f : 0.0, bl ? 1.05 : 0.85, bl2 && !bl3 ? (double)-0.14f : (double)-0.225f);
        C05125_db.iW.A(180.0f, 1.0f, 0.0f, 0.0f);
    }

    private void s(boolean bl, boolean bl2) {
        C05125_db.iW.A(180.0f, 0.0f, 0.0f, 1.0f);
        C05125_db.iW.A(bl ? -3.0f : 0.0f, 1.0f, 0.0f, 0.0f);
        C05125_db.iW.s(0.0f, bl ? -1.1f : -0.9f, bl ? 0.03f : 0.17f);
        if (bl2) {
            C05125_db.iW.s(0.0f, 0.0f, 0.06f);
        }
    }

    public static void c(C02804_aCV c02804_aCV, int n) {
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        C02806_aCX c02806_aCX = new C02806_aCX(c02804_aCV.brv(), c02804_aCV.brw());
        C03379_aNN c03379_aNN = c02807_aCY.bsE().get(c02806_aCX);
        int n2 = c02807_aCY.a(c03379_aNN, c02804_aCV.brw(), c02804_aCV.brv());
        String string = c02807_aCY.a(c03379_aNN, !C02807_aCY.csC ? n2 : -1) + "-1";
        if (n == 1) {
            c02807_aCY.W(c02804_aCV);
        } else {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        C05125_db.jl.lZ(string);
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.aet();
    }

    public static void bvg() {
        C05125_db.iW.aeu();
        C05125_db.iW.aW(770, 771);
    }

    public void a(C02862_aDa c02862_aDa, C02804_aCV c02804_aCV, C03446_aOb c03446_aOb, C02869_aDh c02869_aDh, C06936_aV c06936_aV, boolean bl) {
        this.cyK.o(new C02986_aFs.N03937_a(c02804_aCV, c02862_aDa, c03446_aOb, c02869_aDh, c06936_aV, bl));
    }
}

