/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix3f
 *  org.joml.Matrix4f
 *  org.joml.Vector2f
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 */
package net.badlion.a;

import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class C02524_XH {
    public static final double aPy;
    private static final double[] aPz;
    private static final double[] aPA;

    public static double sin(double d2) {
        return aPz[(int)(d2 * 10430.3779296875) & 0xFFFF];
    }

    public static double cos(double d2) {
        return aPz[(int)(d2 * 10430.3779296875 + 16384.0) & 0xFFFF];
    }

    public static double dU(int n) {
        return aPA[(n %= 360) < 0 ? 360 + n : n];
    }

    public static double dV(int n) {
        n += 90;
        return aPA[(n %= 360) < 0 ? 360 + n : n];
    }

    public static int O(int n, int n2, int n3) {
        return n < n2 ? n2 : (n > n3 ? n3 : n);
    }

    public static long a(long l, long l2, long l3) {
        return l < l2 ? l2 : (l > l3 ? l3 : l);
    }

    public static float v(float f2, float f3, float f4) {
        return f2 < f3 ? f3 : (f2 > f4 ? f4 : f2);
    }

    public static double E(double d2, double d3, double d4) {
        return d2 < d3 ? d3 : (d2 > d4 ? d4 : d2);
    }

    public static int w(double d2) {
        int n = (int)d2;
        return d2 < (double)n ? n - 1 : n;
    }

    public static int cx(float f2) {
        int n = (int)f2;
        return f2 < (float)n ? n - 1 : n;
    }

    public static int cy(float f2) {
        int n = (int)f2;
        return f2 == (float)n ? n : n + 1;
    }

    public static double x(double d2) {
        return d2 - Math.floor(d2);
    }

    public static int ceil(double d2) {
        int n = (int)d2;
        return d2 > (double)n ? n + 1 : n;
    }

    public static double abs(double d2) {
        return d2 >= 0.0 ? d2 : -d2;
    }

    public static float cz(float f2) {
        if ((f2 %= 360.0f) >= 180.0f) {
            f2 -= 360.0f;
        }
        if (f2 < -180.0f) {
            f2 += 360.0f;
        }
        return f2;
    }

    public static double d(double d2, double d3, double d4, double d5, double d6, double d7) {
        double d8 = d2 - d5;
        double d9 = d3 - d6;
        double d10 = d4 - d7;
        return d8 * d8 + d9 * d9 + d10 * d10;
    }

    public static double distance(double d2, double d3, double d4, double d5, double d6, double d7) {
        return Math.sqrt(C02524_XH.d(d2, d3, d4, d5, d6, d7));
    }

    public static Vector3dc M(float f2, float f3) {
        double d2 = C02524_XH.cos(Math.toRadians(f2));
        return new Vector3d(-d2 * C02524_XH.sin(Math.toRadians(f3)), -C02524_XH.sin(Math.toRadians(f2)), d2 * C02524_XH.cos(Math.toRadians(f3)));
    }

    public static float e(float f2, float f3, float f4) {
        return f3 + f2 * (f4 - f3);
    }

    public static float c(float f2, int n) {
        int n2 = (int)Math.pow(10.0, n);
        return (float)Math.round(f2 * (float)n2) / (float)n2;
    }

    public static float w(float f2, float f3, float f4) {
        f4 = C02524_XH.v((f4 - f2) / (f3 - f2), 0.0f, 1.0f);
        return f4 * f4 * (3.0f - 2.0f * f4);
    }

    public static double atan(double d2) {
        if (d2 < -1.0 || d2 > 1.0) {
            return Math.atan(d2);
        }
        double d3 = Math.abs(d2);
        return 0.7853981633974483 * d2 - d2 * (d3 - 1.0) * (0.2447 + 0.0663 * d3);
    }

    public static float x(float f2, float f3, float f4) {
        float f5 = (f3 - f2) % ((float)Math.PI * 2);
        if ((double)f5 < -Math.PI) {
            f5 = (float)((double)f5 + Math.PI * 2);
        }
        if ((double)f5 >= Math.PI) {
            f5 = (float)((double)f5 - Math.PI * 2);
        }
        return f2 + f4 * f5;
    }

    public static float cA(float f2) {
        return -65.0f * f2 + f2 * f2;
    }

    public static float N(float f2, float f3) {
        return (float)((double)f2 - (double)f3 * Math.floor(f2 / f3));
    }

    public static boolean a(Vector4f vector4f, float f2, float f3, float f4, float f5) {
        return vector4f.x == f2 && vector4f.y == f3 && vector4f.z == f4 && vector4f.w == f5;
    }

    public static boolean a(Vector2f vector2f, float f2, float f3) {
        return vector2f.x == f2 && vector2f.y == f3;
    }

    public static float lengthSquared(float f2, float f3, float f4) {
        return f2 * f2 + f3 * f3 + f4 * f4;
    }

    public static double lengthSquared(double d2, double d3, double d4) {
        return d2 * d2 + d3 * d3 + d4 * d4;
    }

    public static float length(float f2, float f3, float f4) {
        return (float)Math.sqrt(C02524_XH.lengthSquared(f2, f3, f4));
    }

    public static double length(double d2, double d3, double d4) {
        return Math.sqrt(C02524_XH.lengthSquared(d2, d3, d4));
    }

    public static float lengthSquared(float f2, float f3) {
        return f2 * f2 + f3 * f3;
    }

    public static double lengthSquared(double d2, double d3) {
        return d2 * d2 + d3 * d3;
    }

    public static float length(float f2, float f3) {
        return (float)Math.sqrt(C02524_XH.lengthSquared(f2, f3));
    }

    public static double length(double d2, double d3) {
        return Math.sqrt(C02524_XH.lengthSquared(d2, d3));
    }

    public static float y(float f2, float f3, float f4) {
        return f3 + f2 * C02524_XH.cz(f4 - f3);
    }

    public static double signum(double d2) {
        return d2 == 0.0 || Double.isNaN(d2) ? d2 : Math.copySign(1.0, d2);
    }

    public static boolean F(double d2, double d3, double d4) {
        return Math.abs(d2 - d3) < d4;
    }

    public static float a(Matrix3f matrix3f, float f2, float f3, float f4) {
        return matrix3f.m00 * f2 + matrix3f.m10 * f3 + matrix3f.m20 * f4;
    }

    public static float b(Matrix3f matrix3f, float f2, float f3, float f4) {
        return matrix3f.m01 * f2 + matrix3f.m11 * f3 + matrix3f.m21 * f4;
    }

    public static float c(Matrix3f matrix3f, float f2, float f3, float f4) {
        return matrix3f.m02 * f2 + matrix3f.m12 * f3 + matrix3f.m22 * f4;
    }

    public static float a(Matrix4f matrix4f, float f2, float f3, float f4, float f5) {
        return matrix4f.m00() * f2 + matrix4f.m10() * f3 + matrix4f.m20() * f4 + matrix4f.m30() * f5;
    }

    public static float b(Matrix4f matrix4f, float f2, float f3, float f4, float f5) {
        return matrix4f.m01() * f2 + matrix4f.m11() * f3 + matrix4f.m21() * f4 + matrix4f.m31() * f5;
    }

    public static float c(Matrix4f matrix4f, float f2, float f3, float f4, float f5) {
        return matrix4f.m02() * f2 + matrix4f.m12() * f3 + matrix4f.m22() * f4 + matrix4f.m32() * f5;
    }

    public static float d(Matrix4f matrix4f, float f2, float f3, float f4, float f5) {
        return matrix4f.m03() * f2 + matrix4f.m13() * f3 + matrix4f.m23() * f4 + matrix4f.m33() * f5;
    }

    public static float a(Matrix4f matrix4f, float f2, float f3, float f4) {
        return matrix4f.m00() * f2 + matrix4f.m10() * f3 + matrix4f.m20() * f4 + matrix4f.m30();
    }

    public static float b(Matrix4f matrix4f, float f2, float f3, float f4) {
        return matrix4f.m01() * f2 + matrix4f.m11() * f3 + matrix4f.m21() * f4 + matrix4f.m31();
    }

    public static float c(Matrix4f matrix4f, float f2, float f3, float f4) {
        return matrix4f.m02() * f2 + matrix4f.m12() * f3 + matrix4f.m22() * f4 + matrix4f.m32();
    }

    public static void a(Matrix4f matrix4f, Vector3f vector3f, Vector3f vector3f2) {
        float f2 = vector3f.x;
        float f3 = vector3f.y;
        float f4 = vector3f.z;
        vector3f2.x = matrix4f.m00() * f2 + matrix4f.m10() * f3 + matrix4f.m20() * f4 + matrix4f.m30();
        vector3f2.y = matrix4f.m01() * f2 + matrix4f.m11() * f3 + matrix4f.m21() * f4 + matrix4f.m31();
        vector3f2.z = matrix4f.m02() * f2 + matrix4f.m12() * f3 + matrix4f.m22() * f4 + matrix4f.m32();
    }

    public static double log2(double d2) {
        return Math.log(d2) / Math.log(2.0);
    }

    public static boolean isPowerOfTwo(int n) {
        return n != 0 && (n & n - 1) == 0;
    }

    static {
        int n;
        aPy = Math.log10(10.0);
        aPz = new double[65536];
        aPA = new double[360];
        for (n = 0; n < 65536; ++n) {
            C02524_XH.aPz[n] = Math.sin((double)n * Math.PI * 2.0 / 65536.0);
        }
        for (n = 0; n < 360; ++n) {
            C02524_XH.aPA[n] = Math.sin(Math.toRadians(n));
        }
    }
}

