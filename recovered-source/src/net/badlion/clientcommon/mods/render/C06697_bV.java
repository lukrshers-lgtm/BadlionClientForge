/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C01837_KJ;
import net.badlion.a.C01878_Ky;
import net.badlion.a.C04048_aiK;
import net.badlion.a.C05097_d;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07027_cb;

public final class C06697_bV {
    public static float a(float f2, C04048_aiK c04048_aiK) {
        if (c04048_aiK instanceof C06681_bF && ((C06681_bF)c04048_aiK).horizontalAlignment != null) {
            switch (((C06681_bF)c04048_aiK).horizontalAlignment) {
                default: {
                    return c04048_aiK.mz().getActualXPos(c04048_aiK.mz().getWidth());
                }
                case CENTER: {
                    return c04048_aiK.mz().getActualXPos(c04048_aiK.mz().getWidth()) + (c04048_aiK.mz().getWidth() - f2) / 2.0f;
                }
                case RIGHT: 
            }
            return c04048_aiK.mz().getActualXPos(c04048_aiK.mz().getWidth()) + c04048_aiK.mz().getWidth() - f2;
        }
        return c04048_aiK.mz().getActualXPos(f2);
    }

    public static float b(float f2, C04048_aiK c04048_aiK) {
        if (c04048_aiK instanceof C06681_bF && ((C06681_bF)c04048_aiK).verticalAlignment != null) {
            switch (((C06681_bF)c04048_aiK).verticalAlignment) {
                default: {
                    return c04048_aiK.mz().getActualYPos(c04048_aiK.mz().getHeight());
                }
                case MIDDLE: {
                    return c04048_aiK.mz().getActualYPos(c04048_aiK.mz().getHeight()) + (c04048_aiK.mz().getHeight() - f2) / 2.0f;
                }
                case BOTTOM: 
            }
            return c04048_aiK.mz().getActualYPos(c04048_aiK.mz().getHeight()) + c04048_aiK.mz().getHeight() - f2;
        }
        return c04048_aiK.mz().getActualYPos(f2);
    }

    public static double a(C04048_aiK c04048_aiK) {
        if (c04048_aiK.mz() instanceof C05097_d) {
            return ((C05097_d)c04048_aiK.mz()).getScale();
        }
        if (c04048_aiK.aDT() != null && c04048_aiK.mz() != null) {
            return (double)c04048_aiK.mz().getWidth() / (double)c04048_aiK.aDT().getWidth();
        }
        return 1.0;
    }

    public static double b(C04048_aiK c04048_aiK) {
        if (c04048_aiK.mz() instanceof C05097_d) {
            return ((C05097_d)c04048_aiK.mz()).getScale();
        }
        if (c04048_aiK.aDT() != null && c04048_aiK.mz() != null) {
            return (double)c04048_aiK.mz().getHeight() / (double)c04048_aiK.aDT().getHeight();
        }
        return 1.0;
    }

    public static void a(int n, int n2, C04048_aiK c04048_aiK) {
        C06697_bV.a(n, n2, true, c04048_aiK);
    }

    public static void a(float f2, float f3, boolean bl, C04048_aiK c04048_aiK) {
        float f4;
        boolean bl2 = c04048_aiK.aDT() instanceof C05097_d;
        boolean bl3 = c04048_aiK.mz() instanceof C05097_d;
        if (bl2 && !bl3 && f2 != 0.0f) {
            C06697_bV.c(f2, c04048_aiK);
            bl3 = true;
        }
        if (bl3) {
            f4 = ((C05097_d)c04048_aiK.mz()).getScale();
            c04048_aiK.mz().setSize(f2 * f4, f3 * f4);
        }
        C06920_aF.glPushMatrix(bl);
        if (c04048_aiK instanceof C06681_bF && ((C06681_bF)c04048_aiK).ccO && !bl3) {
            double d2;
            double d3;
            C06681_bF c06681_bF = (C06681_bF)c04048_aiK;
            if (c06681_bF.ccR != -1.0f) {
                double d4 = (double)c06681_bF.ayh() / (double)c06681_bF.ayg();
                double d5 = (double)c06681_bF.ccR / d4;
                d3 = Math.max(0.1, (double)(c06681_bF.ccR / (float)c06681_bF.ayh()));
                d2 = Math.max(0.1, d5 / (double)c06681_bF.ayg());
            } else {
                double d6 = (double)c06681_bF.ayg() / (double)c06681_bF.ayh();
                double d7 = (double)c06681_bF.ccS / d6;
                double d8 = c06681_bF.ccS;
                if (d7 > (double)c06681_bF.ccT) {
                    double d9 = (double)c06681_bF.ccT / d7;
                    d7 = c06681_bF.ccT;
                    d8 *= d9;
                }
                d3 = Math.max(0.1, d7 / (double)c06681_bF.ayh());
                d2 = Math.max(0.1, d8 / (double)c06681_bF.ayg());
            }
            C06920_aF.glScaled(d3, d2, 1.0, bl);
            C06920_aF.glTranslatef((float)((double)c06681_bF.ccP / d3), (float)((double)c06681_bF.ccQ / d2), 0.0f, bl);
        } else {
            f4 = C07027_cb.bCU();
            C06920_aF.glScaled(1.0 / (double)f4, 1.0 / (double)f4, 1.0, bl);
            double d10 = C06697_bV.a(c04048_aiK);
            double d11 = C06697_bV.b(c04048_aiK);
            C06920_aF.glTranslatef(C06697_bV.a((float)((double)f2 * d10), c04048_aiK), C06697_bV.b((float)((double)f3 * d11), c04048_aiK), 0.0f, bl);
            C06920_aF.glScaled(d10, d11, 1.0, bl);
        }
    }

    private static void c(float f2, C04048_aiK c04048_aiK) {
        C05097_d c05097_d = new C05097_d(c04048_aiK.mz().getQuadrant(), c04048_aiK.mz().getXPercentage(), c04048_aiK.mz().getYPercentage(), f2 / c04048_aiK.mz().getWidth());
        c05097_d.setIdentifier(c04048_aiK.getBoxId());
        C05125_db.getInstance().getActiveModProfile().removeBox(c04048_aiK.mz());
        C05125_db.getInstance().getActiveModProfile().unregisterBox(c04048_aiK.mz());
        c04048_aiK.g(c05097_d);
        C05125_db.getInstance().getActiveModProfile().registerBox(c05097_d);
    }

    public static void aEa() {
        C06697_bV.fe(true);
    }

    public static void fe(boolean bl) {
        C06920_aF.glPopMatrix(bl);
    }

    public static void a(C01878_Ky c01878_Ky, C04048_aiK c04048_aiK) {
        C06697_bV.a(c01878_Ky, false, c04048_aiK);
    }

    public static void a(C01878_Ky c01878_Ky, boolean bl, C04048_aiK c04048_aiK) {
        C01837_KJ.apP = c04048_aiK.Lk();
        c01878_Ky.clearCache();
        float f2 = c01878_Ky.getWidth();
        float f3 = c01878_Ky.getHeight();
        float f4 = Float.NEGATIVE_INFINITY;
        float f5 = Float.NEGATIVE_INFINITY;
        if (C05125_db.minecraft.UT() != null && (C05125_db.minecraft.UT().afV() || bl && C05125_db.minecraft.UT().afS())) {
            f4 = (float)((double)((float)C05125_db.minecraft.kY() - c04048_aiK.mz().getActualXPos((float)((double)f2 * C06697_bV.a(c04048_aiK)))) / C06697_bV.a(c04048_aiK));
            f5 = (float)((double)((float)C05125_db.minecraft.UJ() - (float)C05125_db.minecraft.kZ() - c04048_aiK.mz().getActualYPos((float)((double)f3 * C06697_bV.b(c04048_aiK)))) / C06697_bV.b(c04048_aiK));
        }
        C06697_bV.a((int)f2, (int)f3, c04048_aiK);
        c01878_Ky.r(0.0f, 0.0f, f4, f5);
        C06697_bV.aEa();
    }

    public static boolean afz() {
        return C05125_db.minecraft.UT() != null && C05125_db.minecraft.UT().afV();
    }

    public static boolean bfH() {
        return !C06697_bV.afz();
    }
}

