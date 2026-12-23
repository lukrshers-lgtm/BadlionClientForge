/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02489_WZ;
import net.badlion.a.C05125_db;

public class C04229_alg {
    public static void c(String string, double d2, double d3, double d4, N05380_a n05380_a) {
        C05125_db.iW.aet();
        C05125_db.iW.y(d4, d4, 1.0);
        if (n05380_a == N05380_a.BORDER) {
            String string2 = C02489_WZ.getTextWithoutFormattingCodes(string);
            C05125_db.minecraft.UP().c(string2, (float)(d2 / d4) - 1.0f, (float)(d3 / d4), -16777216, false);
            C05125_db.minecraft.UP().c(string2, (float)(d2 / d4) + 1.0f, (float)(d3 / d4), -16777216, false);
            C05125_db.minecraft.UP().c(string2, (float)(d2 / d4), (float)(d3 / d4) - 1.0f, -16777216, false);
            C05125_db.minecraft.UP().c(string2, (float)(d2 / d4), (float)(d3 / d4) + 1.0f, -16777216, false);
        }
        C05125_db.minecraft.UP().c(string, (float)(d2 / d4), (float)(d3 / d4), -1, n05380_a == N05380_a.SHADOW);
        C05125_db.iW.aeu();
        C05125_db.iW.q(1.0f, 1.0f, 1.0f);
    }

    public static enum N05380_a {
        NORMAL,
        SHADOW,
        BORDER;

    }
}

