/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.Arrays;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C03964_agg;
import net.badlion.a.C05125_db;

public class C06938_aX {
    private static long[] cGy = new long[10];
    private static int cAu;

    public static int ix(int n) {
        int n2;
        if (C03964_agg.aAb()) {
            return n;
        }
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        if (c02608_Ym == null || c02608_Ym.getBetterframesConfig().getChunkLoadingSpeed() == BetterFramesConfig.N06436_b.OFF) {
            cAu = 0;
            return n;
        }
        long l = (long)c02608_Ym.getBetterframesConfig().getChunkLoadingSpeed().getSpeed() * 25L;
        long l2 = System.currentTimeMillis();
        int n3 = cAu;
        long[] lArray = cGy;
        for (n2 = n3 - 1; n2 > -1 && l2 - lArray[n2] > l; --n2) {
            --n3;
        }
        if (n3 > 10) {
            cAu = n3;
            return 0;
        }
        n2 = n3 + n;
        if (n2 >= lArray.length) {
            cGy = lArray = Arrays.copyOf(lArray, n2);
        }
        while (n3 < n2) {
            lArray[n3] = l2;
            ++n3;
        }
        cAu = n2;
        return n * 4;
    }
}

