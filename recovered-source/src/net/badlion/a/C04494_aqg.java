/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02374_UQ;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02606_Yk;
import net.badlion.a.C04490_aqc;
import net.badlion.a.C05125_db;

public class C04494_aqg
extends C04490_aqc {
    private static boolean bNA = false;
    private static long bNB = 0L;
    private long aes = 0L;
    private long bNC = 0L;

    public static void aqR() {
        bNA = true;
        bNB = System.currentTimeMillis() + 1000L;
        C05125_db.minecraft.UQ().dP("/warp");
    }

    public static boolean aWc() {
        if (!bNA) {
            return false;
        }
        if (System.currentTimeMillis() - bNB > 500L) {
            bNA = false;
        }
        return bNA;
    }

    @Override
    public boolean p(C02508_Ws c02508_Ws) {
        if (!C04494_aqg.aWc()) {
            return false;
        }
        String string = this.aWd();
        return "Hub Warps".equals(string) || "Fast Travel".equals(string);
    }

    private String aWd() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return null;
        }
        C02438_Vb c02438_Vb = c02374_UQ.Zi();
        if (!(c02438_Vb instanceof C02437_Va)) {
            return null;
        }
        C02437_Va c02437_Va = (C02437_Va)c02438_Vb;
        return C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR());
    }

    @Override
    public void a(C02508_Ws c02508_Ws, int n, int n2, float f2) {
        bNB = System.currentTimeMillis();
        C05125_db.iW.aet();
        C05125_db.iW.s(0.0f, 0.0f, 500.0f);
        C05125_db.jP.a("diana-warp-helper-overlay", c02508_Ws, n, n2);
        double d2 = C05125_db.minecraft.UK();
        double d3 = C05125_db.minecraft.UL();
        C05125_db.jP.z((int)(d2 / 2.0 - 100.0), (int)(d3 / 2.0 - 50.0), 200, 100);
        long l = System.currentTimeMillis();
        String string = "Wait...";
        String string2 = "";
        String string3 = this.aWd();
        if ("Fast Travel".equals(string3) && l - this.aes > 700L) {
            string = "CLICK!";
            this.bNC = 0L;
        } else if ("Hub Warps".equals(string3)) {
            if (this.bNC == 0L) {
                this.bNC = l;
            }
            if (l - this.bNC > 1000L) {
                string = "DONE!";
                string2 = "You can close the menu now!";
            }
        }
        C05125_db.jP.a(string, (int)(d2 / 2.0), (int)(d3 / 2.0 - 16.0), true, 3.0f);
        C05125_db.jP.a(string2, (int)(d2 / 2.0), (int)(d3 / 2.0 + 16.0), true, 1.0f);
        C05125_db.jP.end("diana-warp-helper-overlay");
        C05125_db.iW.aeu();
    }

    @Override
    public void a(C02508_Ws c02508_Ws, int n, int n2, int n3) {
        String string = this.aWd();
        if ("Fast Travel".equals(string)) {
            c02508_Ws.L(11, 0, C02606_Yk.PICKUP.ordinal());
            this.aes = System.currentTimeMillis();
        }
    }

    @Override
    public boolean C(Class<?> clazz) {
        return false;
    }

    @Override
    public boolean aVQ() {
        return false;
    }

    @Override
    public boolean aVR() {
        return false;
    }

    @Override
    public boolean aVS() {
        return true;
    }
}

