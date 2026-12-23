/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Random;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C05125_db;

public class C04291_amp {
    private static final double bxr = 1.0;
    private static final double bxs = 0.02;
    private static final Random aqc = new Random();

    public static void a(int[] nArray, int[] nArray2, double[] dArray, C03456_aOl c03456_aOl) {
        double d2 = Math.sqrt(Math.pow(nArray[0] - nArray2[0], 2.0) + Math.pow(nArray[1] - nArray2[1], 2.0) + Math.pow(nArray[2] - nArray2[2], 2.0));
        int n = (int)Math.ceil(d2 * 1.0);
        double d3 = (double)(nArray2[0] - nArray[0]) / d2 * 0.02;
        double d4 = (double)(nArray2[1] - nArray[1]) / d2 * 0.02;
        double d5 = (double)(nArray2[2] - nArray[2]) / d2 * 0.02;
        for (int i = 0; i < n; ++i) {
            double d6 = (double)i + aqc.nextDouble();
            double d7 = d6 / (double)n;
            double d8 = (double)nArray[0] * (1.0 - d7) + (double)nArray2[0] * d7 + dArray[0];
            double d9 = (double)nArray[1] * (1.0 - d7) + (double)nArray2[1] * d7 + dArray[1];
            double d10 = (double)nArray[2] * (1.0 - d7) + (double)nArray2[2] * d7 + dArray[2];
            C04291_amp.a(d8, d9, d10, d3, d4, d5, c03456_aOl);
        }
    }

    private static void a(double d2, double d3, double d4, double d5, double d6, double d7, C03456_aOl c03456_aOl) {
        C05125_db.minecraft.kA().a(c03456_aOl, d2, d3, d4, d5, d6, d7, true);
    }
}

