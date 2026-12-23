/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.util;

import java.awt.Color;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06908_U;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class C06910_W {
    private static final C06908_U cEh = new C06908_U(-1);

    public static int c(C06908_U c06908_U) {
        return C06910_W.S(c06908_U.getAlpha(), c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue());
    }

    public static int S(int n, int n2, int n3, int n4) {
        n = n << 24 & 0xFF000000;
        n2 = n2 << 16 & 0xFF0000;
        n3 = n3 << 8 & 0xFF00;
        return n | n2 | n3 | (n4 &= 0xFF);
    }

    public static Color mo(String string) {
        long l = Long.valueOf(string, 16);
        float f2 = (float)(l >> 16 & 0xFFL) / 255.0f;
        float f3 = (float)(l >> 8 & 0xFFL) / 255.0f;
        float f4 = (float)(l & 0xFFL) / 255.0f;
        float f5 = (float)(l >> 24 & 0xFFL) / 255.0f;
        return new Color(f2, f3, f4, f5);
    }

    public static C06908_U ij(int n) {
        int n2 = n >> 16 & 0xFF;
        int n3 = n >> 8 & 0xFF;
        int n4 = n & 0xFF;
        int n5 = n >> 24 & 0xFF;
        return new C06908_U(n2, n3, n4, n5);
    }

    public static void a(C06908_U c06908_U) {
        C05125_db.iW.aer();
        C05125_db.iW.color((float)c06908_U.getRed() / 255.0f, (float)c06908_U.getGreen() / 255.0f, (float)c06908_U.getBlue() / 255.0f, (float)c06908_U.getAlpha() / 255.0f);
    }

    public static void f(Vector4f vector4f) {
        C05125_db.iW.color(vector4f.x(), vector4f.y(), vector4f.z(), vector4f.w());
    }

    public static void aer() {
        C06910_W.a(cEh);
    }

    @C02746_aBQ
    public static void bindHexColorRGBA(int n) {
        C06910_W.v(n, false);
    }

    public static void v(int n, boolean bl) {
        float f2 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f3 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f4 = (float)(n & 0xFF) / 255.0f;
        float f5 = (float)(n >> 24 & 0xFF) / 255.0f;
        if (!bl) {
            f5 = (float)((double)f5 * 0.9);
        }
        C05125_db.iW.aer();
        C05125_db.iW.color(f2, f3, f4, f5);
    }

    public static int getRed(int n) {
        return n >> 16 & 0xFF;
    }

    public static int getGreen(int n) {
        return n >> 8 & 0xFF;
    }

    public static int getBlue(int n) {
        return n & 0xFF;
    }

    public static int getAlpha(int n) {
        return n >> 24 & 0xFF;
    }

    public static int o(int n, float f2) {
        return n & 0xFFFFFF | (int)(f2 * 255.0f) << 24;
    }

    public static Color J(float f2, float f3, float f4) {
        int n = (int)(f2 * 6.0f);
        float f5 = f2 * 6.0f - (float)n;
        float f6 = f4 * (1.0f - f3);
        float f7 = f4 * (1.0f - f5 * f3);
        float f8 = f4 * (1.0f - (1.0f - f5) * f3);
        switch (n) {
            case 0: {
                return new Color(f4, f8, f6);
            }
            case 1: {
                return new Color(f7, f4, f6);
            }
            case 2: {
                return new Color(f6, f4, f8);
            }
            case 3: {
                return new Color(f6, f7, f4);
            }
            case 4: {
                return new Color(f8, f6, f4);
            }
            case 5: {
                return new Color(f4, f6, f7);
            }
        }
        throw new RuntimeException("Something went wrong when converting from HSV to RGB. Input was " + f2 + ", " + f3 + ", " + f4);
    }

    public static C06908_U a(C06908_U c06908_U, C06908_U c06908_U2, double d2) {
        if (Double.isNaN(d2) || d2 < 0.0) {
            d2 = 0.0;
        }
        if (d2 > 1.0) {
            d2 = 1.0;
        }
        int n = (int)((double)c06908_U.getAlpha() * d2 + (double)c06908_U2.getAlpha() * (1.0 - d2));
        int n2 = (int)((double)c06908_U.getRed() * d2 + (double)c06908_U2.getRed() * (1.0 - d2));
        int n3 = (int)((double)c06908_U.getGreen() * d2 + (double)c06908_U2.getGreen() * (1.0 - d2));
        int n4 = (int)((double)c06908_U.getBlue() * d2 + (double)c06908_U2.getBlue() * (1.0 - d2));
        return new C06908_U(n2, n3, n4, n);
    }

    @C02746_aBQ
    public static int getChromaColor(int n, int n2) {
        return Color.HSBtoRGB((float)((System.currentTimeMillis() - (long)(n * 10) - (long)(n2 * 10)) % 2000L) / 2000.0f, 0.8f, 0.8f);
    }

    @C02746_aBQ
    public static int getChromaColor(float f2, int n, int n2) {
        return Color.HSBtoRGB((float)(((double)System.currentTimeMillis() * ((double)Math.round(10.0f * f2) / 5.0) - (double)(n * 10) - (double)(n2 * 10)) % 2000.0) / 2000.0f, 0.8f, 0.8f);
    }

    public static int a(float f2, double d2, double d3) {
        return Color.HSBtoRGB((float)(((double)System.currentTimeMillis() * ((double)Math.round(10.0f * f2) / 5.0) - d2 * 10.0 - d3 * 10.0) % 2000.0) / 2000.0f, 0.8f, 0.8f);
    }

    public static int j(double d2, double d3) {
        return Color.HSBtoRGB((float)(((double)System.currentTimeMillis() - d2 * 10.0 - d3 * 10.0) % 2000.0) / 2000.0f, 0.8f, 0.8f);
    }

    @C02746_aBQ
    public static int getChromaColor(float f2, double d2, double d3, double d4, float f3) {
        return Color.HSBtoRGB((float)(((double)System.currentTimeMillis() * ((double)Math.round(10.0f * f2) / 5.0) - d2 * 20.0 - d3 * 20.0 - d4 * 20.0) % 2000.0) / 2000.0f, f3, 0.8f);
    }

    @C02746_aBQ
    public static int getChromaColor(float f2, double d2, double d3, double d4) {
        return C06910_W.getChromaColor(f2, d2, d3, d4, 0.8f);
    }

    public static int ik(int n) {
        int n2 = n >> 16 & 0xFF;
        int n3 = n >> 8 & 0xFF;
        int n4 = n & 0xFF;
        int n5 = n >> 24 & 0xFF;
        return n5 << 24 | n4 << 16 | n3 << 8 | n2;
    }

    public static int il(int n) {
        int n2 = n >> 16 & 0xFF;
        int n3 = n >> 8 & 0xFF;
        int n4 = n & 0xFF;
        int n5 = n >> 24 & 0xFF;
        return n5 << 24 | n4 << 16 | n3 << 8 | n2;
    }

    public static int im(int n) {
        int n2 = n >> 24 & 0xFF;
        int n3 = n >> 16 & 0xFF;
        int n4 = n >> 8 & 0xFF;
        int n5 = n & 0xFF;
        return n4 << 24 | n3 << 16 | n2 << 8 | n5;
    }

    public static int E(float f2, float f3, float f4, float f5) {
        int n = (int)(f2 * 255.0f);
        int n2 = (int)(f3 * 255.0f);
        int n3 = (int)(f4 * 255.0f);
        int n4 = (int)(f5 * 255.0f);
        return n << 24 | n2 << 16 | n3 << 8 | n4;
    }

    public static float aq(int n, int n2, int n3) {
        int n4 = Math.max(Math.max(n, n2), n3);
        if (n4 != 0) {
            int n5 = Math.min(Math.min(n, n2), n3);
            return (float)(n4 - n5) / (float)n4;
        }
        return 0.0f;
    }

    public static float d(C06908_U c06908_U) {
        return C06910_W.aq(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue());
    }

    public static float O(C02797_aCO c02797_aCO) {
        return C06910_W.d(c02797_aCO.Ay());
    }

    public static void g(Vector3f vector3f) {
        float f2 = 1.0f;
        float f3 = 0.6666667f;
        float f4 = 0.33333334f;
        float f5 = 3.0f;
        float f6 = vector3f.x + f2;
        float f7 = vector3f.x + f3;
        float f8 = vector3f.x + f4;
        f6 -= (float)C02524_XH.cx(f6);
        f7 -= (float)C02524_XH.cx(f7);
        f8 -= (float)C02524_XH.cx(f8);
        f6 *= 6.0f;
        f7 *= 6.0f;
        f8 *= 6.0f;
        float f9 = Math.abs(f6 -= f5);
        float f10 = Math.abs(f7 -= f5);
        float f11 = Math.abs(f8 -= f5);
        float f12 = f9 - f2;
        float f13 = f10 - f2;
        float f14 = f11 - f2;
        f12 = C02524_XH.v(f12, 0.0f, 1.0f);
        f13 = C02524_XH.v(f13, 0.0f, 1.0f);
        f14 = C02524_XH.v(f14, 0.0f, 1.0f);
        float f15 = C06910_W.K(f2, f12, vector3f.y);
        float f16 = C06910_W.K(f2, f13, vector3f.y);
        float f17 = C06910_W.K(f2, f14, vector3f.y);
        vector3f.x = f15 * vector3f.z;
        vector3f.y = f16 * vector3f.z;
        vector3f.z = f17 * vector3f.z;
    }

    public static void h(Vector3f vector3f) {
        float f2 = 0.0f;
        float f3 = -0.33333334f;
        float f4 = 0.6666667f;
        float f5 = -1.0f;
        float f6 = vector3f.y < vector3f.z ? 0.0f : 1.0f;
        float f7 = C06910_W.K(vector3f.z, vector3f.y, f6);
        float f8 = C06910_W.K(vector3f.y, vector3f.z, f6);
        float f9 = C06910_W.K(f5, f2, f6);
        float f10 = C06910_W.K(f4, f3, f6);
        float f11 = vector3f.x < f7 ? 0.0f : 1.0f;
        float f12 = C06910_W.K(f7, vector3f.x, f11);
        float f13 = C06910_W.K(f8, f8, f11);
        float f14 = C06910_W.K(f10, f9, f11);
        float f15 = C06910_W.K(vector3f.x, f7, f11);
        float f16 = f12 - Math.min(f15, f13);
        float f17 = 1.0E-10f;
        vector3f.x = Math.abs(f14 + (f15 - f13) / (6.0f * f16 + f17));
        vector3f.y = f16 / (f12 + f17);
        vector3f.z = f12;
    }

    public static void a(Vector3f vector3f, float f2, float f3) {
        float f4 = 0.125f * -Math.abs(vector3f.x % 16.0f - 8.0f) + 1.0f;
        float f5 = 0.125f * -Math.abs(vector3f.y % 16.0f - 8.0f) + 1.0f;
        float f6 = 0.125f * -Math.abs(vector3f.z % 16.0f - 8.0f) + 1.0f;
        C06910_W.h(vector3f.set(f4, f5, f6));
        vector3f.x = (vector3f.x + f2) % 1.0f;
        vector3f.y = f3;
        vector3f.z = 1.0f;
        C06910_W.g(vector3f);
    }

    private static float K(float f2, float f3, float f4) {
        return f2 * (1.0f - f4) + f3 * f4;
    }

    public static int bW(int n, int n2) {
        return n & 0xFFFFFF | n2 << 24;
    }

    public static int bX(int n, int n2) {
        return n & 0xFF00FFFF | n2 << 16;
    }

    public static int bY(int n, int n2) {
        return n & 0xFFFF00FF | n2 << 8;
    }

    public static int bZ(int n, int n2) {
        return n & 0xFFFFFF00 | n2;
    }

    public static int in(int n) {
        int n2 = n >> 16 & 0xFF;
        int n3 = n >> 8 & 0xFF;
        int n4 = n & 0xFF;
        int n5 = n >> 24 & 0xFF;
        return n2 << 24 | n3 << 16 | n4 << 8 | n5;
    }

    public static int io(int n) {
        int n2 = n >> 24 & 0xFF;
        int n3 = n >> 16 & 0xFF;
        int n4 = n >> 8 & 0xFF;
        int n5 = n & 0xFF;
        return n5 << 24 | n4 << 16 | n3 << 8 | n2;
    }

    public static float ip(int n) {
        boolean bl = n == -1;
        float f2 = Float.intBitsToFloat(n);
        if (bl || !Float.isNaN(f2)) {
            return f2;
        }
        return Float.intBitsToFloat(n & 0xFEFFFFFF);
    }

    public static int iq(int n) {
        int n2 = n >> 24 & 0xFF;
        int n3 = n >> 16 & 0xFF;
        int n4 = n >> 8 & 0xFF;
        int n5 = n & 0xFF;
        return n5 << 24 | n2 << 16 | n3 << 8 | n4;
    }

    public static int ir(int n) {
        int n2 = n >> 24 & 0xFF;
        int n3 = n >> 16 & 0xFF;
        int n4 = n >> 8 & 0xFF;
        int n5 = n & 0xFF;
        return n4 << 24 | n2 << 16 | n3 << 8 | n5;
    }
}

