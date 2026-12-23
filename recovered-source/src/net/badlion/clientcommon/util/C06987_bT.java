/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.a.C05125_db;

public class C06987_bT {
    private static final AtomicInteger cII = new AtomicInteger(0);
    private static long tL = -1L;
    private static long cIJ = Integer.MIN_VALUE;
    private static int cIK = 0;
    private static long cIL = -1L;
    private static int cIM = 0;

    public static void bCL() {
        long l = System.currentTimeMillis();
        if (cIL != -1L) {
            long l2 = l - cIL;
            cIJ = Math.max(l2, cIJ);
        }
        cIL = l;
        if (tL == -1L || l - tL >= 1000L) {
            tL = l;
            cIM = cII.getAndSet(0);
            cIK = (int)(1000L / cIJ);
            cIJ = Integer.MIN_VALUE;
        }
    }

    public static void bCM() {
        cII.incrementAndGet();
    }

    public static String at(int n, int n2, int n3) {
        return String.format("%d/%d, C: %d, E: %d+%d, U: %d", C05125_db.minecraft.UM(), cIK, n, n2, n3, cIM);
    }
}

