/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 */
package net.badlion.clientcommon.hooks;

import net.badlion.a.C02468_WE;
import net.badlion.a.C03690_abX;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public class C06396_d {
    public static boolean aoA = true;
    private static float aoB;
    private static float aoC;
    private static double aoD;
    private static double aoE;
    private static double aoF;
    private static long aoG;
    private static final Matrix4f aoH;
    private static int aoI;
    private static int aoJ;
    public static int SERVER_VIEW_DISTANCE;

    public static boolean a(double d2, double d3, double d4, float f2, float f3, boolean bl, boolean bl2) {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue()) {
            return false;
        }
        C03690_abX c03690_abX = C05125_db.getInstance().getWrapper().getActiveModProfile().getZoom();
        C02468_WE c02468_WE = C05125_db.minecraft.getGameSettings().et("of.key.zoom");
        if (c03690_abX != null && (c03690_abX.isPressed() || c03690_abX.asD() && c02468_WE != null && c02468_WE.aib() && C05125_db.minecraft.isKeyDown(c02468_WE.getKeyCode()))) {
            return false;
        }
        long l = System.currentTimeMillis();
        if (!aoA) {
            if (bl2 && (C06396_d.i(aoD) != C06396_d.i(d2) || C06396_d.i(aoE) != C06396_d.i(d3) || C06396_d.i(aoF) != C06396_d.i(d4))) {
                aoG = l;
                aoB = f3;
                aoC = f2;
                aoD = d2;
                aoE = d3;
                aoF = d4;
                return false;
            }
            if (!C06920_aF.getMatrix(5889).equals((Object)aoH)) {
                if (l - aoG < 10L) {
                    return true;
                }
                aoH.set((Matrix4fc)C06920_aF.getMatrix(5889));
                aoG = l;
                aoB = f3;
                aoC = f2;
                aoD = d2;
                aoE = d3;
                aoF = d4;
                aoA = false;
                return false;
            }
            aoH.set((Matrix4fc)C06920_aF.getMatrix(5889));
            float f4 = Math.abs(f3 - aoB);
            float f5 = Math.abs(f2 - aoC);
            double d5 = Math.abs(aoD - d2);
            double d6 = Math.abs(aoE - d3);
            double d7 = Math.abs(aoF - d4);
            if (f4 < 1.0f && f5 < 1.0f && d5 < 1.0 && d6 < 1.0 && d7 < 1.0) {
                if (bl) {
                    aoG = l;
                    aoB = f3;
                    aoC = f2;
                    aoD = d2;
                    aoE = d3;
                    aoF = d4;
                    return false;
                }
                return true;
            }
        }
        aoG = l;
        aoB = f3;
        aoC = f2;
        aoD = d2;
        aoE = d3;
        aoF = d4;
        aoA = false;
        return false;
    }

    private static int i(double d2) {
        int n = (int)d2;
        if (d2 < (double)n) {
            --n;
        }
        if (n < 0) {
            return -((-n - 1) / 16) - 1;
        }
        return n / 16;
    }

    public static boolean an(int n, int n2) {
        if (n == aoI && n2 == aoJ) {
            return true;
        }
        aoI = n;
        aoJ = n2;
        return false;
    }

    static {
        aoH = new Matrix4f();
        SERVER_VIEW_DISTANCE = -1;
    }
}

