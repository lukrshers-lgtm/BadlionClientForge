/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02406_Uw;
import net.badlion.a.C02407_Ux;
import net.badlion.a.C02408_Uy;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02525_XI;

public class C02409_Uz {
    public void a(double d2, double d3, double d4, C02407_Ux c02407_Ux) {
        double d5 = d2;
        double d6 = d3;
        double d7 = d4;
        C02406_Uw c02406_Uw = c02407_Ux.cz().t(d2, d3, d4);
        int n = C02524_XH.w(c02406_Uw.minX);
        int n2 = C02524_XH.w(c02406_Uw.maxX + 1.0);
        int n3 = C02524_XH.w(c02406_Uw.minY);
        int n4 = C02524_XH.w(c02406_Uw.maxY + 1.0);
        int n5 = C02524_XH.w(c02406_Uw.minZ);
        int n6 = C02524_XH.w(c02406_Uw.maxZ + 1.0);
        C02408_Uy c02408_Uy = new C02408_Uy(c02407_Ux.cz(), d2, d3, d4);
        C02525_XI c02525_XI = new C02525_XI();
        for (int i = n; i < n2; ++i) {
            for (int j = n5; j < n6; ++j) {
                for (int k = n3 - 1; k < n4; ++k) {
                    c02525_XI.Q(i, k, j);
                    c02407_Ux.a(c02406_Uw, c02525_XI, c02408_Uy);
                }
            }
        }
        d2 = c02408_Uy.x;
        d3 = c02408_Uy.y;
        d4 = c02408_Uy.z;
        c02407_Ux.m(d2, d3, d4);
        c02407_Ux.b(d5 != d2, d6 != d3, d7 != d4);
    }
}

