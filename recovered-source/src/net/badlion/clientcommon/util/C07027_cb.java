/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.C02402_Us;
import net.badlion.a.C05125_db;
import net.badlion.a.C06227_yQ;

public class C07027_cb {
    private int scaleFactor;
    private double cDF;
    private double cDG;

    public C07027_cb() {
        C02402_Us c02402_Us = C05125_db.minecraft;
        this.scaleFactor = C07027_cb.b(c02402_Us);
        this.cDF = (double)c02402_Us.UI() / (double)this.scaleFactor;
        this.cDG = (double)c02402_Us.UJ() / (double)this.scaleFactor;
    }

    public int getScaleFactor() {
        return this.scaleFactor;
    }

    public int bCP() {
        return (int)Math.ceil(this.cDF);
    }

    public int bCQ() {
        return (int)Math.ceil(this.cDG);
    }

    public float bCR() {
        return (float)Math.ceil(this.cDF);
    }

    public float bCS() {
        return (float)Math.ceil(this.cDG);
    }

    public static int bCT() {
        C02402_Us c02402_Us = C05125_db.minecraft;
        return C07027_cb.b(c02402_Us);
    }

    public static int bCU() {
        C02402_Us c02402_Us = C05125_db.minecraft;
        return C07027_cb.b(c02402_Us);
    }

    public static int bCV() {
        return (int)Math.ceil(C07027_cb.bCW());
    }

    public static double bCW() {
        C02402_Us c02402_Us = C05125_db.minecraft;
        int n = C07027_cb.b(c02402_Us);
        return (double)c02402_Us.UI() / (double)n;
    }

    public static int bCX() {
        return (int)Math.ceil(C07027_cb.bCY());
    }

    public static double bCY() {
        C02402_Us c02402_Us = C05125_db.minecraft;
        int n = C07027_cb.b(c02402_Us);
        return (double)c02402_Us.UJ() / (double)n;
    }

    private static int b(C02402_Us c02402_Us) {
        int n;
        int n2 = c02402_Us.UI();
        int n3 = c02402_Us.UJ();
        boolean bl = c02402_Us.isUnicode();
        int n4 = c02402_Us.getGameSettings().ahp();
        if (C05125_db.getInstance().fr().is1_16AndUp()) {
            for (n = 1; n != n4 && n < n2 && n < n3 && n2 / (n + 1) >= 320 && n3 / (n + 1) >= 240; ++n) {
            }
            if (bl && n % 2 != 0) {
                ++n;
            }
            return n;
        }
        if (n4 == 0) {
            n4 = 1000;
        }
        while (n < n4 && n2 / (n + 1) >= 320 && n3 / (n + 1) >= 240) {
            ++n;
        }
        if (bl && n % 2 != 0 && n != 1) {
            --n;
        }
        return n;
    }

    public static int kY() {
        int n = C05125_db.minecraft.kY();
        n = C06227_yQ.aD(n);
        n = (double)C07027_cb.bCU() <= 2.0 ? (int)((double)n / 2.0) : (n /= C07027_cb.bCU());
        return n;
    }

    public static int kZ() {
        int n = C05125_db.minecraft.UH() - C05125_db.minecraft.kZ();
        n = C06227_yQ.aE(n);
        n = (double)C07027_cb.bCU() <= 2.0 ? (int)((double)n / 2.0) : (n /= C07027_cb.bCU());
        return n;
    }
}

