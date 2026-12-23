/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02406_Uw;

public class C02408_Uy {
    private final C02406_Uw aLe;
    public double x;
    public double y;
    public double z;

    public C02408_Uy(C02406_Uw c02406_Uw, double d2, double d3, double d4) {
        this.aLe = c02406_Uw;
        this.x = d2;
        this.y = d3;
        this.z = d4;
    }

    public void c(C02406_Uw c02406_Uw) {
        C02406_Uw c02406_Uw2 = this.aLe;
        this.x = c02406_Uw.a(c02406_Uw2, this.x);
        this.y = c02406_Uw.b(c02406_Uw2, this.y);
        this.z = c02406_Uw.c(c02406_Uw2, this.z);
    }
}

