/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02491_Wb;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02837_aDB;
import net.badlion.a.C02839_aDD;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02874_aDm;
import net.badlion.a.C02987_aFt;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03384_aNS;
import net.badlion.a.C03446_aOb;
import net.badlion.a.C04080_aiq;
import net.badlion.a.C05125_db;
import net.badlion.a.C06203_xt;

public class C02959_aFR
implements C02837_aDB {
    private final int id;
    private final C02987_aFt czh;
    private final C02839_aDD czo;
    private final C02839_aDD czp;
    private double czm;
    private double czn;

    public C02959_aFR(int n, C02874_aDm c02874_aDm) {
        this.id = n;
        this.czh = new C02987_aFt();
        this.czo = c02874_aDm != null ? (c02874_aDm.but().size() > 0 ? c02874_aDm.but().get(0) : null) : null;
        this.czp = c02874_aDm != null && c02874_aDm.bur() != null && c02874_aDm.bur().size() > 0 ? c02874_aDm.bur().get(0).but().get(0) : null;
        this.czm = -1.0;
        this.czn = 0.0;
    }

    public C02839_aDD bwO() {
        return this.czo;
    }

    @Override
    public boolean a(C02862_aDa c02862_aDa, C02491_Wb c02491_Wb, C02804_aCV c02804_aCV) {
        if (this.czo == null || !this.czo.buP()) {
            return false;
        }
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        C03379_aNN c03379_aNN = c02807_aCY.a(this.id, C03374_aNI.WINGS);
        C03446_aOb c03446_aOb = c03379_aNN.bHz();
        C03384_aNS c03384_aNS = c03379_aNN.bHA();
        C05125_db.iW.aet();
        C05125_db.iW.aer();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.aep();
        C05125_db.iW.adX();
        if (c02862_aDa.cB()) {
            c02491_Wb.a(C02491_Wb.N03367_a.BIPED_BODY, 0.0625f);
        }
        float f2 = 1.0f;
        long l = System.currentTimeMillis();
        if (C06203_xt.Sb) {
            switch (this.id) {
                case 15: 
                case 17: 
                case 20: 
                case 21: 
                case 22: 
                case 23: 
                case 24: 
                case 25: 
                case 27: 
                case 29: 
                case 30: {
                    this.czn = 1000.0;
                    break;
                }
                case 16: 
                case 26: 
                case 32: {
                    this.czn = 500.0;
                    break;
                }
                case 53: 
                case 54: 
                case 55: {
                    this.czn = 250.0;
                    break;
                }
                default: {
                    this.czn = 1000.0;
                    break;
                }
            }
        } else if (!C05125_db.minecraft.Vt()) {
            this.czn = ((double)l - this.czm + this.czn) % 10000.0;
        }
        this.czm = l;
        f2 = (float)((double)f2 + this.czn / 2000.0);
        f2 = C04080_aiq.cW(f2);
        float f3 = f2 * (float)Math.PI * 2.0f;
        float f4 = 0.1f;
        if (c03446_aOb.getScale() != 1.0f) {
            f4 = c03446_aOb.getScale();
        }
        C05125_db.iW.r(f4, f4, f4);
        float f5 = c02862_aDa.lL() ? c03384_aNS.bIg() : 0.0f;
        float f6 = c02862_aDa.lL() ? c03384_aNS.bIh() : 0.0f;
        float f7 = c02862_aDa.bta() ? c03384_aNS.bIi() : 0.0f;
        C05125_db.iW.s(-1.0f + c03446_aOb.bpp(), 2.0f + c03446_aOb.bpq() + f5, 2.0f + c03446_aOb.bpr() + f7 + f6);
        if (c02862_aDa.lL()) {
            C05125_db.iW.A(30.0f, 1.0f, 0.0f, 0.0f);
        }
        C05125_db.iW.A(180.0f, 1.0f, 0.0f, 0.0f);
        float f8 = C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getActualWingsScale();
        C05125_db.iW.r(f8, f8, f8);
        C05125_db.iW.aej();
        float f9 = c03384_aNS.bIm();
        int n = 30;
        C02839_aDD.cvf.set((float)c02862_aDa.btc(), (float)c02862_aDa.btd(), (float)c02862_aDa.bte());
        for (int i = 0; i < 2; ++i) {
            C05125_db.iW.aet();
            C05125_db.iW.s(c03384_aNS.bIj(), c03384_aNS.bIk(), c03384_aNS.bIj());
            float f10 = f9 - (float)C02524_XH.cos(f3) * (float)n;
            C05125_db.iW.A(f10, 0.0f, 1.0f, 0.0f);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            if (this.czp != null) {
                if (i == 1) {
                    c02807_aCY.Q(c02804_aCV);
                }
                C05125_db.iW.q(1.0f, 1.0f, 1.0f);
                this.czo.aj(c02804_aCV);
            }
            C05125_db.getInstance().eY().W(c02804_aCV);
            C02839_aDD.cvz = true;
            if (this.czp != null) {
                String string = "";
                if (c03379_aNN.bHI() != null) {
                    int n2 = c02807_aCY.a(c03379_aNN, c02804_aCV.brw(), c02804_aCV.brv());
                    if (n2 != -1) {
                        string = c02807_aCY.a(c03379_aNN, n2);
                    }
                } else {
                    string = c02807_aCY.a(c03379_aNN);
                }
                string = string + "-overlay";
                if (C05125_db.jl.lZ(string)) {
                    this.czp.aj(c02804_aCV);
                }
            } else {
                this.czo.aj(c02804_aCV);
            }
            C02839_aDD.cvz = false;
            C05125_db.iW.aeu();
            if (c03384_aNS.bIn()) {
                C05125_db.iW.s(2.0f, 0.0f, 0.0f);
            }
            C05125_db.iW.r(-1.0f, 1.0f, 1.0f);
            if (i == 0) {
                C05125_db.iW.de(1028);
            }
            this.czh.o(new C02987_aFt.N03939_a(c02804_aCV, c02862_aDa, f10, 0.0f, i == 0));
        }
        C02839_aDD.cvf.set(0.0f, 0.0f, 0.0f);
        C05125_db.iW.adW();
        C05125_db.iW.de(1029);
        C05125_db.iW.aeq();
        C05125_db.iW.aeu();
        return true;
    }
}

