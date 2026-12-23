/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.util.vector.Matrix4f
 */
package net.badlion.clientcommon.util;

import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02521_XE;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06932_aR;
import net.badlion.clientcommon.util.C06956_ap;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07056_h;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Matrix4f;

public class C06930_aP {
    public static final int cGq = 318;
    public static final int cGr = 58;

    public static void a(int n, int n2, float f2, float f3, float f4, float f5, float f6, MutableBoolean mutableBoolean) {
        boolean bl = mutableBoolean instanceof C06966_az && ((C06966_az)mutableBoolean).bBv();
        C06930_aP.a(n, n2, f2, f3, f4, f5, f6, mutableBoolean.booleanValue(), bl, null);
    }

    public static void a(int n, int n2, float f2, float f3, float f4, float f5, float f6, MutableBoolean mutableBoolean, List<String> list) {
        boolean bl = mutableBoolean instanceof C06966_az && ((C06966_az)mutableBoolean).bBv();
        C06930_aP.a(n, n2, f2, f3, f4, f5, f6, mutableBoolean.booleanValue(), bl, list);
    }

    public static void a(int n, int n2, float f2, float f3, float f4, float f5, float f6, boolean bl, boolean bl2) {
        C06930_aP.a(n, n2, f2, f3, f4, f5, f6, bl, bl2, null);
    }

    public static void a(int n, int n2, float f2, float f3, float f4, float f5, float f6, boolean bl, boolean bl2, List<String> list) {
        int n3 = 2;
        int n4 = 22;
        float f7 = f2;
        float f8 = f3;
        boolean bl3 = C06956_ap.b(n, n2, (double)f7, f8, (double)f4, f5);
        int n5 = bl2 ? -48060 : (bl ? -9648411 : -5195326);
        C05125_db.iW.aen();
        C05125_db.iW.aea();
        C06910_W.bindHexColorRGBA(n5);
        C05125_db.jl.a(C06932_aR.switchTexture);
        C05265_gI.a(f7, f8, 0.0f, 0.0f, f4, f5, f4, f5);
        f7 = bl && !bl2 ? (f7 += f4 - f6 - 2.0f) : (f7 += 2.0f);
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.jl.a(C06932_aR.cGv);
        C05265_gI.a(f7, f8 += (float)((int)((f5 - f6) / 2.0f)), 0.0f, 0.0f, f6, f6, f6, f6);
        if (bl3) {
            if (bl2) {
                if (!(list = list == null ? new ArrayList<String>() : new ArrayList<String>(list)).isEmpty()) {
                    list.add("");
                }
                list.add("Force Disabled");
            }
            if (list != null) {
                C06930_aP.a(f2 + (float)((int)(f4 / 2.0f)), f3, list, 22, C07056_h.N08647_a.TITLE, 0, true);
            }
        }
    }

    public static void a(float f2, float f3, List<String> list, int n, C07056_h.N08647_a n08647_a, int n2, boolean bl) {
        C06930_aP.a(f2, f3, list.toArray(new String[0]), n, n08647_a, n2, bl);
    }

    public static void a(float f2, float f3, String[] stringArray, int n, C07056_h.N08647_a n08647_a, int n2, boolean bl) {
        boolean bl2 = true;
        GL11.glTranslatef((float)0.0f, (float)0.0f, (float)1.0f);
        boolean bl3 = GL11.glIsEnabled((int)3089);
        if (bl3) {
            GL11.glDisable((int)3089);
        }
        int n3 = 10;
        int n4 = 2;
        int n5 = 7;
        int n6 = (int)Math.ceil(7.0 / Math.tan(0.7853981633974483));
        int n7 = 0;
        for (String string : stringArray) {
            int n8 = C05125_db.badlionFontRenderer.a(string, (float)n, n08647_a);
            if (n8 <= n7) continue;
            n7 = n8;
        }
        int n9 = n * stringArray.length + 2 * (stringArray.length - 1) + 20;
        int n10 = n7 + 20;
        float f4 = f3 - 7.0f - (float)n9;
        float f5 = bl ? f2 - (float)((int)((float)n10 / 2.0f)) : f2 - (float)n6 - 6.0f;
        C06930_aP.a(f5, f4, f5 + (float)n10, f4 + (float)n9, 6.0f, -871823095);
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        C05125_db.iW.adU();
        C06910_W.bindHexColorRGBA(-871823095);
        C05125_db.ja.a(4, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f2 - (float)n6, f3 - 7.0f, 0.0).endVertex();
        C05125_db.ja.A(f2, f3, 0.0).endVertex();
        C05125_db.ja.A(f2 + (float)n6, f3 - 7.0f, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        float f6 = f4 + 10.0f - 2.0f;
        for (String string : stringArray) {
            float f7 = f5 + 10.0f;
            if (bl) {
                int n11 = C05125_db.badlionFontRenderer.a(string, (float)n, n08647_a);
                f7 += (float)((int)Math.ceil((float)(n10 - 20 - n11) / 2.0f));
            }
            C05125_db.badlionFontRenderer.a(f7, f6, string, (float)n, n08647_a);
            f6 += (float)(n + 2);
        }
        C05125_db.iW.aen();
        C05125_db.iW.aea();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (bl3) {
            GL11.glEnable((int)3089);
        }
        GL11.glTranslatef((float)0.0f, (float)0.0f, (float)-1.0f);
    }

    public static void a(int n, int n2, String string, int n3, C07056_h.N08647_a n08647_a) {
        int n4 = C05125_db.badlionFontRenderer.a(string, (float)n3, n08647_a);
        C05125_db.badlionFontRenderer.a((float)(n - n4 / 2), n2, string, (float)n3, n08647_a);
    }

    public static void b(int n, int n2, String string, int n3, C07056_h.N08647_a n08647_a) {
        int n4 = C05125_db.badlionFontRenderer.a(string, (float)n3, n08647_a);
        C05125_db.badlionFontRenderer.a((float)(n - n4), n2, string, (float)n3, n08647_a);
    }

    public static void a(int n, int n2, int n3, int n4, float f2, int n5, float f3) {
        float f4;
        int n6;
        int n7 = 18;
        float f5 = 90.0f / (float)n7;
        float f6 = (float)(n5 >> 24 & 0xFF) / 255.0f;
        float f7 = (float)(n5 >> 16 & 0xFF) / 255.0f;
        float f8 = (float)(n5 >> 8 & 0xFF) / 255.0f;
        float f9 = (float)(n5 & 0xFF) / 255.0f;
        C05125_db.iW.aek();
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.o(770, 771, 1, 0);
        C05125_db.iW.color(f7, f8, f9, f6);
        C05125_db.ja.a(5, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A((float)n + f2, n2, f3).endVertex();
        C05125_db.ja.A((float)n + f2, n4, f3).endVertex();
        C05125_db.ja.A((float)n3 - f2, n2, f3).endVertex();
        C05125_db.ja.A((float)n3 - f2, n4, f3).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(5, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(n, (float)n2 + f2, f3).endVertex();
        C05125_db.ja.A((float)n + f2, (float)n2 + f2, f3).endVertex();
        C05125_db.ja.A(n, (float)n4 - f2, f3).endVertex();
        C05125_db.ja.A((float)n + f2, (float)n4 - f2, f3).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(5, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(n3, (float)n2 + f2, f3).endVertex();
        C05125_db.ja.A((float)n3 - f2, (float)n2 + f2, f3).endVertex();
        C05125_db.ja.A(n3, (float)n4 - f2, f3).endVertex();
        C05125_db.ja.A((float)n3 - f2, (float)n4 - f2, f3).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION);
        float f10 = (float)n3 - f2;
        float f11 = (float)n2 + f2;
        C05125_db.ja.A(f10, f11, f3).endVertex();
        for (n6 = 0; n6 <= n7; ++n6) {
            f4 = (float)n6 * f5;
            C05125_db.ja.A((float)((double)f10 + (double)f2 * C02524_XH.cos(Math.toRadians(f4))), (float)((double)f11 - (double)f2 * C02524_XH.sin(Math.toRadians(f4))), f3).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION);
        f10 = (float)n + f2;
        f11 = (float)n2 + f2;
        C05125_db.ja.A(f10, f11, f3).endVertex();
        for (n6 = 0; n6 <= n7; ++n6) {
            f4 = (float)n6 * f5;
            C05125_db.ja.A((float)((double)f10 - (double)f2 * C02524_XH.cos(Math.toRadians(f4))), (float)((double)f11 - (double)f2 * C02524_XH.sin(Math.toRadians(f4))), f3).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION);
        f10 = (float)n + f2;
        f11 = (float)n4 - f2;
        C05125_db.ja.A(f10, f11, f3).endVertex();
        for (n6 = 0; n6 <= n7; ++n6) {
            f4 = (float)n6 * f5;
            C05125_db.ja.A((float)((double)f10 - (double)f2 * C02524_XH.cos(Math.toRadians(f4))), (float)((double)f11 + (double)f2 * C02524_XH.sin(Math.toRadians(f4))), f3).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION);
        f10 = (float)n3 - f2;
        f11 = (float)n4 - f2;
        C05125_db.ja.A(f10, f11, f3).endVertex();
        for (n6 = 0; n6 <= n7; ++n6) {
            f4 = (float)n6 * f5;
            C05125_db.ja.A((float)((double)f10 + (double)f2 * C02524_XH.cos(Math.toRadians(f4))), (float)((double)f11 + (double)f2 * C02524_XH.sin(Math.toRadians(f4))), f3).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.iW.aen();
        C05125_db.iW.aej();
        C05125_db.iW.aeb();
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, int n) {
        float f7 = (float)(n >> 24 & 0xFF) / 255.0f;
        float f8 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f9 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f10 = (float)(n & 0xFF) / 255.0f;
        C05125_db.iW.color(f8, f9, f10, f7);
        C06930_aP.g(f2, f3, f4, f5, f6);
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public static void g(float f2, float f3, float f4, float f5, float f6) {
        float f7;
        int n;
        int n2 = 18;
        float f8 = 90.0f / (float)n2;
        C05125_db.iW.aek();
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.o(770, 771, 1, 0);
        C05125_db.ja.a(5, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f2 + f6, f3, 0.0).endVertex();
        C05125_db.ja.A(f2 + f6, f5, 0.0).endVertex();
        C05125_db.ja.A(f4 - f6, f3, 0.0).endVertex();
        C05125_db.ja.A(f4 - f6, f5, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(5, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f2, f3 + f6, 0.0).endVertex();
        C05125_db.ja.A(f2 + f6, f3 + f6, 0.0).endVertex();
        C05125_db.ja.A(f2, f5 - f6, 0.0).endVertex();
        C05125_db.ja.A(f2 + f6, f5 - f6, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(5, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f4, f3 + f6, 0.0).endVertex();
        C05125_db.ja.A(f4 - f6, f3 + f6, 0.0).endVertex();
        C05125_db.ja.A(f4, f5 - f6, 0.0).endVertex();
        C05125_db.ja.A(f4 - f6, f5 - f6, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION);
        float f9 = f4 - f6;
        float f10 = f3 + f6;
        C05125_db.ja.A(f9, f10, 0.0).endVertex();
        for (n = 0; n <= n2; ++n) {
            f7 = (float)n * f8;
            C05125_db.ja.A((float)((double)f9 + (double)f6 * C02524_XH.cos(Math.toRadians(f7))), (float)((double)f10 - (double)f6 * C02524_XH.sin(Math.toRadians(f7))), 0.0).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION);
        f9 = f2 + f6;
        f10 = f3 + f6;
        C05125_db.ja.A(f9, f10, 0.0).endVertex();
        for (n = 0; n <= n2; ++n) {
            f7 = (float)n * f8;
            C05125_db.ja.A((float)((double)f9 - (double)f6 * C02524_XH.cos(Math.toRadians(f7))), (float)((double)f10 - (double)f6 * C02524_XH.sin(Math.toRadians(f7))), 0.0).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION);
        f9 = f2 + f6;
        f10 = f5 - f6;
        C05125_db.ja.A(f9, f10, 0.0).endVertex();
        for (n = 0; n <= n2; ++n) {
            f7 = (float)n * f8;
            C05125_db.ja.A((float)((double)f9 - (double)f6 * C02524_XH.cos(Math.toRadians(f7))), (float)((double)f10 + (double)f6 * C02524_XH.sin(Math.toRadians(f7))), 0.0).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION);
        f9 = f4 - f6;
        f10 = f5 - f6;
        C05125_db.ja.A(f9, f10, 0.0).endVertex();
        for (n = 0; n <= n2; ++n) {
            f7 = (float)n * f8;
            C05125_db.ja.A((float)((double)f9 + (double)f6 * C02524_XH.cos(Math.toRadians(f7))), (float)((double)f10 + (double)f6 * C02524_XH.sin(Math.toRadians(f7))), 0.0).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.iW.aen();
        C05125_db.iW.aej();
        C05125_db.iW.aeb();
    }

    public static void e(float f2, float f3, float f4, float f5, float f6, float f7) {
        int n;
        int n2;
        int n3 = 18;
        int n4 = 90 / n3;
        C05125_db.iW.aek();
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.o(770, 771, 1, 0);
        if (f7 != 1.0f) {
            GL11.glLineWidth((float)f7);
        }
        C05125_db.ja.a(3, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f2 + f6, f3, 0.0).endVertex();
        C05125_db.ja.A(f4 - f6 - 1.0f, f3, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(3, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f4, f3 + f6 + 1.0f, 0.0).endVertex();
        C05125_db.ja.A(f4, f5 - f6, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(3, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f4 - f6 - 1.0f, f5, 0.0).endVertex();
        C05125_db.ja.A(f2 + f6, f5, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(3, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f2, f5 - f6, 0.0).endVertex();
        C05125_db.ja.A(f2, f3 + f6 + 1.0f, 0.0).endVertex();
        C05125_db.ja.RI();
        float f8 = f4 - f6 - 1.0f;
        float f9 = f3 + f6 + 1.0f;
        C05125_db.ja.a(3, C02496_Wg.N03373_a.POSITION);
        for (n2 = 0; n2 <= n3; ++n2) {
            n = 90 - n2 * n4;
            C05125_db.ja.A((float)((double)f8 + (double)f6 * C02524_XH.dV(n)), (float)((double)f9 - (double)f6 * C02524_XH.dU(n)), 0.0).endVertex();
        }
        C05125_db.ja.RI();
        f8 = f4 - f6 - 1.0f;
        f9 = f5 - f6;
        C05125_db.ja.a(3, C02496_Wg.N03373_a.POSITION);
        for (n2 = 0; n2 <= n3; ++n2) {
            n = n2 * n4 + 270;
            C05125_db.ja.A((float)((double)f8 + (double)f6 * C02524_XH.dV(n)), (float)((double)f9 - (double)f6 * C02524_XH.dU(n)), 0.0).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.ja.a(3, C02496_Wg.N03373_a.POSITION);
        f8 = f2 + f6;
        f9 = f5 - f6;
        for (n2 = 0; n2 <= n3; ++n2) {
            n = n2 * n4 + 90;
            C05125_db.ja.A((float)((double)f8 + (double)f6 * C02524_XH.dV(n)), (float)((double)f9 + (double)f6 * C02524_XH.dU(n)), 0.0).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.ja.a(3, C02496_Wg.N03373_a.POSITION);
        f8 = f2 + f6;
        f9 = f3 + f6 + 1.0f;
        for (n2 = 0; n2 <= n3; ++n2) {
            n = 270 - n2 * n4;
            C05125_db.ja.A((float)((double)f8 + (double)f6 * C02524_XH.dV(n)), (float)((double)f9 + (double)f6 * C02524_XH.dU(n)), 0.0).endVertex();
        }
        C05125_db.ja.RI();
        if (f7 != 1.0f) {
            GL11.glLineWidth((float)1.0f);
        }
        C05125_db.iW.aen();
        C05125_db.iW.aej();
        C05125_db.iW.aeb();
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int n) {
        float f10;
        int n2;
        int n3 = 18;
        float f11 = 90.0f / (float)n3;
        float f12 = (float)(n >> 24 & 0xFF) / 255.0f;
        float f13 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f14 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f15 = (float)(n & 0xFF) / 255.0f;
        C05125_db.iW.aek();
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.o(770, 771, 1, 0);
        C05125_db.iW.color(f13, f14, f15, f12);
        C05125_db.ja.a(5, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f2 + f6, f3, 0.0).endVertex();
        C05125_db.ja.A(f2 + f8, f5, 0.0).endVertex();
        C05125_db.ja.A(f4 - f7, f3, 0.0).endVertex();
        C05125_db.ja.A(f4 - f9, f5, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(5, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f2, f3 + f6, 0.0).endVertex();
        C05125_db.ja.A(f2 + f6, f3 + f6, 0.0).endVertex();
        C05125_db.ja.A(f2, f5 - f8, 0.0).endVertex();
        C05125_db.ja.A(f2 + f8, f5 - f8, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(5, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f4, f3 + f7, 0.0).endVertex();
        C05125_db.ja.A(f4 - f7, f3 + f7, 0.0).endVertex();
        C05125_db.ja.A(f4, f5 - f9, 0.0).endVertex();
        C05125_db.ja.A(f4 - f9, f5 - f9, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION);
        float f16 = f4 - f7;
        float f17 = f3 + f7;
        C05125_db.ja.A(f16, f17, 0.0).endVertex();
        for (n2 = 0; n2 <= n3; ++n2) {
            f10 = (float)n2 * f11;
            C05125_db.ja.A((float)((double)f16 + (double)f7 * C02524_XH.cos(Math.toRadians(f10))), (float)((double)f17 - (double)f7 * C02524_XH.sin(Math.toRadians(f10))), 0.0).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION);
        f16 = f2 + f6;
        f17 = f3 + f6;
        C05125_db.ja.A(f16, f17, 0.0).endVertex();
        for (n2 = 0; n2 <= n3; ++n2) {
            f10 = (float)n2 * f11;
            C05125_db.ja.A((float)((double)f16 - (double)f6 * C02524_XH.cos(Math.toRadians(f10))), (float)((double)f17 - (double)f6 * C02524_XH.sin(Math.toRadians(f10))), 0.0).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION);
        f16 = f2 + f8;
        f17 = f5 - f8;
        C05125_db.ja.A(f16, f17, 0.0).endVertex();
        for (n2 = 0; n2 <= n3; ++n2) {
            f10 = (float)n2 * f11;
            C05125_db.ja.A((float)((double)f16 - (double)f8 * C02524_XH.cos(Math.toRadians(f10))), (float)((double)f17 + (double)f8 * C02524_XH.sin(Math.toRadians(f10))), 0.0).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION);
        f16 = f4 - f9;
        f17 = f5 - f9;
        C05125_db.ja.A(f16, f17, 0.0).endVertex();
        for (n2 = 0; n2 <= n3; ++n2) {
            f10 = (float)n2 * f11;
            C05125_db.ja.A((float)((double)f16 + (double)f9 * C02524_XH.cos(Math.toRadians(f10))), (float)((double)f17 + (double)f9 * C02524_XH.sin(Math.toRadians(f10))), 0.0).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.iW.aen();
        C05125_db.iW.aej();
        C05125_db.iW.aeb();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public static void T(int n, int n2, int n3, int n4) {
        C06930_aP.b(n, n2, n3, n4, 0.75f);
    }

    public static void b(int n, int n2, int n3, int n4, float f2) {
        if (f2 < 0.0f || f2 > 1.0f) {
            throw new IllegalArgumentException("Opacity must be between 0.0 and 1.0 inclusive: " + f2);
        }
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        C05125_db.iW.color(0.0f, 0.0f, 0.0f, f2);
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A((n += n3) - n3, n2, 0.0).endVertex();
        C05125_db.ja.A(n - n3, n2 + n4, 0.0).endVertex();
        C05125_db.ja.A(n, n2 + n4, 0.0).endVertex();
        C05125_db.ja.A(n, n2, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.iW.aeb();
        C05125_db.iW.color(0.65f, 0.65f, 0.65f, 0.75f);
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(n - n3, n2, 0.0).endVertex();
        C05125_db.ja.A(n - n3 - 1, n2, 0.0).endVertex();
        C05125_db.ja.A(n - n3 - 1, n2 + n4, 0.0).endVertex();
        C05125_db.ja.A(n - n3, n2 + n4, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(n + 1, n2, 0.0).endVertex();
        C05125_db.ja.A(n, n2, 0.0).endVertex();
        C05125_db.ja.A(n, n2 + n4, 0.0).endVertex();
        C05125_db.ja.A(n + 1, n2 + n4, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(n - n3, n2 + n4, 0.0).endVertex();
        C05125_db.ja.A(n - n3, n2 + n4 + 1, 0.0).endVertex();
        C05125_db.ja.A(n, n2 + n4 + 1, 0.0).endVertex();
        C05125_db.ja.A(n, n2 + n4, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(n - n3, n2 - 1, 0.0).endVertex();
        C05125_db.ja.A(n - n3, n2, 0.0).endVertex();
        C05125_db.ja.A(n, n2, 0.0).endVertex();
        C05125_db.ja.A(n, n2 - 1, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(4, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(n - n3 - 1, n2, 0.0).endVertex();
        C05125_db.ja.A(n - n3, n2, 0.0).endVertex();
        C05125_db.ja.A(n - n3, n2 - 1, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(4, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(n, n2 - 1, 0.0).endVertex();
        C05125_db.ja.A(n, n2, 0.0).endVertex();
        C05125_db.ja.A(n + 1, n2, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(4, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(n - n3 - 1, n2 + n4, 0.0).endVertex();
        C05125_db.ja.A(n - n3, n2 + n4 + 1, 0.0).endVertex();
        C05125_db.ja.A(n - n3, n2 + n4, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.ja.a(4, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(n, n2 + n4, 0.0).endVertex();
        C05125_db.ja.A(n, n2 + n4 + 1, 0.0).endVertex();
        C05125_db.ja.A(n + 1, n2 + n4, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public static void a(int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        float f2 = 0.00390625f;
        float f3 = 0.00390625f;
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX);
        c02496_Wg.A(n, n2 + n6, n7).b((float)n3 * f2, (float)(n4 + n6) * f3).endVertex();
        c02496_Wg.A(n + n5, n2 + n6, n7).b((float)(n3 + n5) * f2, (float)(n4 + n6) * f3).endVertex();
        c02496_Wg.A(n + n5, n2, n7).b((float)(n3 + n5) * f2, (float)n4 * f3).endVertex();
        c02496_Wg.A(n, n2, n7).b((float)n3 * f2, (float)n4 * f3).endVertex();
        c02496_Wg.RI();
    }

    public static void b(int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        float f2 = 0.00390625f;
        float f3 = 0.01f;
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX);
        c02496_Wg.A(n, n2 + n6, n7).b(((float)n3 + f3) * f2, ((float)(n4 + n6) - f3) * f2).endVertex();
        c02496_Wg.A(n + n5, n2 + n6, n7).b(((float)(n3 + n5) - f3) * f2, ((float)(n4 + n6) - f3) * f2).endVertex();
        c02496_Wg.A(n + n5, n2, n7).b(((float)(n3 + n5) - f3) * f2, ((float)n4 + f3) * f2).endVertex();
        c02496_Wg.A(n, n2, n7).b(((float)n3 + f3) * f2, ((float)n4 + f3) * f2).endVertex();
        c02496_Wg.RI();
    }

    public static void a(int n, int n2, int n3, int n4, boolean bl, String string, int n5) {
        C06930_aP.a(n, n2, n3, n4, bl, string, n5, -1);
    }

    public static void a(int n, int n2, int n3, int n4, boolean bl, String string, int n5, int n6) {
        int n7 = n4 * 5;
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (bl) {
            C05125_db.minecraft.UN().q(C06932_aR.cGu);
        } else {
            C05125_db.minecraft.UN().q(C06932_aR.cGt);
        }
        C05125_db.iW.aea();
        C05125_db.iW.o(770, 771, 1, 0);
        C05125_db.iW.aW(770, 771);
        C05125_db.iY.b(n, n2, 0.0f, 0.0f, 5, n4, n7, n4);
        C05125_db.iY.b(n + 5, n2, 5.0f, n4, n3 - 10, n4, 1.0f, 1.0f);
        C05125_db.iY.b(n + n3 - 5, n2, n7 - 5, 0.0f, 5, n4, n7, n4);
        C05125_db.iW.aeb();
        C06910_W.bindHexColorRGBA(n6);
        int n8 = C05125_db.badlionFontRenderer.a(string, (float)n5, C07056_h.N08647_a.TITLE);
        C05125_db.badlionFontRenderer.a((float)(n + n3 / 2 - n8 / 2), (float)(n2 + Math.abs(n4 - n5) / 2), string, (float)n5, C07056_h.N08647_a.TITLE, true, false);
        C06910_W.aer();
    }

    public static void c(double d2, double d3, double d4, double d5, int n) {
        C05125_db.iY.f((int)d2, (int)d3, (int)d4, (int)d5, n);
    }

    public static void a(double d2, double d3, float f2, float f3, double d4, double d5, float f4, float f5) {
        float f6 = 1.0f / f4;
        float f7 = 1.0f / f5;
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX);
        c02496_Wg.A(d2, d3 + d5, 0.0).b(f2 * f6, (f3 + (float)d5) * f7).endVertex();
        c02496_Wg.A(d2 + d4, d3 + d5, 0.0).b((f2 + (float)d4) * f6, (f3 + (float)d5) * f7).endVertex();
        c02496_Wg.A(d2 + d4, d3, 0.0).b((f2 + (float)d4) * f6, f3 * f7).endVertex();
        c02496_Wg.A(d2, d3, 0.0).b(f2 * f6, f3 * f7).endVertex();
        c02496_Wg.RI();
    }

    public static void a(double d2, double d3, float f2, float f3, double d4, double d5, float f4, float f5, C02797_aCO c02797_aCO) {
        float f6 = 1.0f / f4;
        float f7 = 1.0f / f5;
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
        C06930_aP.a(d2, d3 + d5, 0.0, (double)(f2 * f6), (double)((f3 + (float)d5) * f7), c02797_aCO);
        C06930_aP.a(d2 + d4, d3 + d5, 0.0, (double)((f2 + (float)d4) * f6), (double)((f3 + (float)d5) * f7), c02797_aCO);
        C06930_aP.a(d2 + d4, d3, 0.0, (double)((f2 + (float)d4) * f6), (double)(f3 * f7), c02797_aCO);
        C06930_aP.a(d2, d3, 0.0, (double)(f2 * f6), (double)(f3 * f7), c02797_aCO);
        c02496_Wg.RI();
    }

    private static void a(double d2, double d3, double d4, double d5, double d6, C02797_aCO c02797_aCO) {
        int n = C06910_W.getChromaColor(c02797_aCO.bre(), d2, d3, d4, C06910_W.O(c02797_aCO));
        C05125_db.ja.A(d2, d3, d4).b(d5, d6).p(C06910_W.getRed(n), C06910_W.getGreen(n), C06910_W.getBlue(n), C06910_W.getAlpha(n)).endVertex();
    }

    public static void a(C02474_WK c02474_WK, int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        C06930_aP.a(c02474_WK, n, n2, n3, n4, n5, n6, n7, n3);
    }

    public static void a(C02474_WK c02474_WK, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        if (n8 <= 0) {
            return;
        }
        if (n8 >= n3) {
            n8 = n3;
        }
        int n9 = n3 - (n3 - n8);
        C05125_db.iW.aea();
        C05125_db.jl.a(c02474_WK);
        if (n8 > 0) {
            C05125_db.iY.c(n, n2, 0.0f, 0.0f, C02524_XH.O(n8, 0, n7), n4, n5, n6);
        }
        if (n8 > n3 - n7) {
            C05125_db.iY.c(n + n3 - n7, n2, n5 - n7, 0.0f, n8 - (n3 - n7), n4, n5, n6);
        }
        if (n8 > n7) {
            int n10;
            n += n7;
            int n11 = n10 = n8 > n3 - n7 ? n3 - n7 * 2 : n9 - n7;
            while (n10 > 0) {
                int n12 = C02524_XH.O(n10, 0, n5 - n7 * 2);
                C05125_db.iY.c(n, n2, n7, 0.0f, n12, n4, n5, n6);
                n += n12;
                n10 -= n12;
            }
        }
    }

    public static void h(String string, int n, int n2) {
        int n3 = 20;
        int n4 = C05125_db.badlionFontRenderer.a(string, (float)n3, C07056_h.N08647_a.TEXT);
        C06930_aP.a(C06932_aR.cGx, n - n4 / 2 - 20, n2, n4 + 40, 58, 318, 58, 20);
        C05125_db.badlionFontRenderer.a((float)(n - n4 / 2), n2 + 29 - n3 / 2 - 4, string, (float)n3, C07056_h.N08647_a.TEXT);
    }

    public static void U(int n, int n2, int n3, int n4) {
        int n5 = C05125_db.minecraft.UI();
        int n6 = C05125_db.minecraft.UJ();
        if (n < 0) {
            n3 += n;
            n = 0;
        }
        if (n2 < 0) {
            n4 += n2;
            n2 = 0;
        }
        if (n >= n5) {
            n = n5;
            n3 = 0;
        }
        if (n2 >= n6) {
            n2 = n6;
            n4 = 0;
        }
        if (n + n3 > n5) {
            n3 -= n5 - (n + n3);
        }
        if (n2 + n4 > n6) {
            n4 -= n6 - (n2 + n4);
        }
        GL11.glScissor((int)n, (int)(n6 - (n2 + n4)), (int)n3, (int)n4);
        GL11.glEnable((int)3089);
    }

    public static void g(int n, int n2, int n3, int n4, int n5) {
        int n6 = 10;
        C05125_db.iY.f(n + 10, n2, n + n3 - 10, n2 + 10, n5);
        C05125_db.iY.f(n + 10, n2 + n4 - 10, n + n3 - 10, n2 + n4, n5);
        C05125_db.iY.f(n, n2 + 10, n + n3, n2 + n4 - 10, n5);
        C05125_db.iW.aea();
        C05125_db.jl.a(C06932_aR.cGw);
        C06910_W.v(n5, true);
        C05125_db.iY.c(n, n2, 0.0f, 0.0f, 10, 10, 20.0f, 20.0f);
        C05125_db.iY.c(n + n3 - 10, n2, 10.0f, 0.0f, 10, 10, 20.0f, 20.0f);
        C05125_db.iY.c(n, n2 + n4 - 10, 0.0f, 10.0f, 10, 10, 20.0f, 20.0f);
        C05125_db.iY.c(n + n3 - 10, n2 + n4 - 10, 10.0f, 10.0f, 10, 10, 20.0f, 20.0f);
        C06910_W.aer();
    }

    public static void bBE() {
        GL11.glDisable((int)3089);
    }

    public static boolean bBF() {
        if (C05125_db.jG.k(C02565_Xw.N03455_a.KEY_LCONTROL)) {
            return true;
        }
        return C05125_db.jG.k(C02565_Xw.N03455_a.KEY_RCONTROL);
    }

    public static boolean bBG() {
        if (C05125_db.jG.k(C02565_Xw.N03455_a.KEY_LSHIFT)) {
            return true;
        }
        return C05125_db.jG.k(C02565_Xw.N03455_a.KEY_RSHIFT);
    }

    public static boolean bBH() {
        if (C05125_db.getInstance().fr().is1_14AndUp()) {
            return C05125_db.jG.k(C02565_Xw.N03455_a.KEY_LMENU) || C05125_db.jG.k(C02565_Xw.N03455_a.KEY_RMENU);
        }
        if (C05125_db.jG.k(C02565_Xw.N03455_a.KEY_LWIN)) {
            return true;
        }
        return C05125_db.jG.k(C02565_Xw.N03455_a.KEY_RWIN);
    }

    public static boolean bBI() {
        boolean bl = C05125_db.jG instanceof C02521_XE;
        if (C05125_db.jG.k(bl ? C02565_Xw.N03455_a.KEY_LMENU : C02565_Xw.N03455_a.KEY_LALT)) {
            return true;
        }
        return C05125_db.jG.k(bl ? C02565_Xw.N03455_a.KEY_RMENU : C02565_Xw.N03455_a.KEY_RALT);
    }

    public static boolean bBJ() {
        return C05125_db.jG.k(C02565_Xw.N03455_a.KEY_F3);
    }

    public static boolean it(int n) {
        return n == 45 && C06930_aP.bBF() && !C06930_aP.bBG() && !C06930_aP.bBI();
    }

    public static boolean iu(int n) {
        return n == 47 && C06930_aP.bBF() && !C06930_aP.bBG() && !C06930_aP.bBI();
    }

    public static boolean iv(int n) {
        return n == 46 && C06930_aP.bBF() && !C06930_aP.bBG() && !C06930_aP.bBI();
    }

    public static boolean iw(int n) {
        return n == 30 && C06930_aP.bBF() && !C06930_aP.bBG() && !C06930_aP.bBI();
    }

    public static void bBK() {
        FloatBuffer floatBuffer = BufferUtils.createFloatBuffer((int)16);
        GL11.glGetFloat((int)2982, (FloatBuffer)floatBuffer);
        floatBuffer.rewind();
        Matrix4f matrix4f = new Matrix4f();
        matrix4f.load(floatBuffer);
        float f2 = matrix4f.m30;
        float f3 = matrix4f.m31;
        float f4 = matrix4f.m32;
        float f5 = (float)Math.sqrt(matrix4f.m00 * matrix4f.m00 + matrix4f.m01 * matrix4f.m01 + matrix4f.m02 * matrix4f.m02);
        System.out.println("x: " + f2);
        System.out.println("y: " + f3);
        System.out.println("z: " + f4);
        System.out.println("scale: " + f5);
    }
}

