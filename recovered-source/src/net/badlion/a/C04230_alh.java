/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C04229_alg;
import net.badlion.a.C05125_db;

public class C04230_alh {
    public static void a(double d2, double d3, List<String> list) {
        int n = 0;
        for (String string : list) {
            int n2 = C05125_db.minecraft.UP().cq(string);
            if (n2 <= n) continue;
            n = n2;
        }
        double d4 = d2 + 12.0;
        double d5 = d3 - 12.0;
        int n3 = 8;
        if (list.size() > 1) {
            n3 = list.size() * 10;
        }
        C04230_alh.u((int)d4, (int)d5, n, n3);
        double d6 = d5;
        boolean bl = true;
        for (String string : list) {
            C04229_alg.c(string, d4, d6, 1.0, C04229_alg.N05380_a.SHADOW);
            if (bl) {
                d6 += 2.0;
                bl = false;
            }
            d6 += 10.0;
        }
    }

    private static void u(int n, int n2, int n3, int n4) {
        int n5 = -267386864;
        C05125_db.iY.h(n - 3, n2 - 4, n + n3 + 3, n2 - 3, n5, n5);
        C05125_db.iY.h(n - 3, n2 + n4 + 3, n + n3 + 3, n2 + n4 + 4, n5, n5);
        C05125_db.iY.h(n - 3, n2 - 3, n + n3 + 3, n2 + n4 + 3, n5, n5);
        C05125_db.iY.h(n - 4, n2 - 3, n - 3, n2 + n4 + 3, n5, n5);
        C05125_db.iY.h(n + n3 + 3, n2 - 3, n + n3 + 4, n2 + n4 + 3, n5, n5);
        int n6 = 0x505000FF;
        int n7 = (n6 & 0xFEFEFE) >> 1 | n6 & 0xFF000000;
        C05125_db.iY.h(n - 3, n2 - 3 + 1, n - 3 + 1, n2 + n4 + 3 - 1, n6, n7);
        C05125_db.iY.h(n + n3 + 2, n2 - 3 + 1, n + n3 + 3, n2 + n4 + 3 - 1, n6, n7);
        C05125_db.iY.h(n - 3, n2 - 3, n + n3 + 3, n2 - 3 + 1, n6, n6);
        C05125_db.iY.h(n - 3, n2 + n4 + 2, n + n3 + 3, n2 + n4 + 3, n7, n7);
    }
}

