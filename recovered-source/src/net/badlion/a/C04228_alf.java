/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02496_Wg;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;

public class C04228_alf {
    public static void b(double d2, double d3, double d4, double d5, C02797_aCO c02797_aCO) {
        double d6;
        if (d2 < d4) {
            d6 = d2;
            d2 = d4;
            d4 = d6;
        }
        if (d3 < d5) {
            d6 = d3;
            d3 = d5;
            d5 = d6;
        }
        int n = c02797_aCO.Z((float)d2, (float)d3);
        int n2 = c02797_aCO.Z((float)d4, (float)d3);
        int n3 = c02797_aCO.Z((float)d4, (float)d5);
        int n4 = c02797_aCO.Z((float)d2, (float)d5);
        float f2 = (float)(n >> 24 & 0xFF) / 255.0f;
        float f3 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f4 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f5 = (float)(n & 0xFF) / 255.0f;
        float f6 = (float)(n2 >> 24 & 0xFF) / 255.0f;
        float f7 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        float f8 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        float f9 = (float)(n2 & 0xFF) / 255.0f;
        float f10 = (float)(n3 >> 24 & 0xFF) / 255.0f;
        float f11 = (float)(n3 >> 16 & 0xFF) / 255.0f;
        float f12 = (float)(n3 >> 8 & 0xFF) / 255.0f;
        float f13 = (float)(n3 & 0xFF) / 255.0f;
        float f14 = (float)(n4 >> 24 & 0xFF) / 255.0f;
        float f15 = (float)(n4 >> 16 & 0xFF) / 255.0f;
        float f16 = (float)(n4 >> 8 & 0xFF) / 255.0f;
        float f17 = (float)(n4 & 0xFF) / 255.0f;
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.A(d4, d3, 0.0).B(f7, f8, f9, f6).endVertex();
        c02496_Wg.A(d2, d3, 0.0).B(f3, f4, f5, f2).endVertex();
        c02496_Wg.A(d2, d5, 0.0).B(f15, f16, f17, f14).endVertex();
        c02496_Wg.A(d4, d5, 0.0).B(f11, f12, f13, f10).endVertex();
    }

    public static void aKv() {
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        C05125_db.iW.n(770, 771, 1, 0);
        C05125_db.iW.dg(7425);
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
    }

    public static void aKw() {
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.RI();
        C05125_db.iW.dg(7424);
        C05125_db.iW.aeb();
        C05125_db.iW.aen();
    }
}

