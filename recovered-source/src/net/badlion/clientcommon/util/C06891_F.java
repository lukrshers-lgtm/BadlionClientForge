/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.C02402_Us;
import net.badlion.a.C05125_db;

public class C06891_F {
    private final double cDF;
    private final double cDG;
    private final double dc;

    public C06891_F(double d2, int n) {
        this.dc = d2;
        int n2 = C06891_F.ig(n);
        this.cDF = (double)C05125_db.minecraft.UI() / (double)n2;
        this.cDG = (double)C05125_db.minecraft.UJ() / (double)n2;
    }

    public static int ig(int n) {
        C02402_Us c02402_Us = C05125_db.minecraft;
        int n2 = c02402_Us.UI();
        int n3 = c02402_Us.UJ();
        int n4 = 1;
        boolean bl = c02402_Us.isUnicode();
        int n5 = n;
        if (n5 == 0) {
            n5 = 1000;
        }
        while (n4 < n5 && n2 / (n4 + 1) >= 320 && n3 / (n4 + 1) >= 240) {
            ++n4;
        }
        if (bl && n4 % 2 != 0 && n4 != 1) {
            --n4;
        }
        return n4;
    }

    public double bAG() {
        return this.cDG - this.cDG * this.dc;
    }

    public double bAH() {
        return this.cDF - this.cDF * this.dc;
    }
}

