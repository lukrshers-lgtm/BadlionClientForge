/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class C03980_agw {
    public static float e(float f2, float f3, float f4) {
        return f2 + (f3 - f2) * f4;
    }

    public static double a(double d2, double d3, double d4, double d5, double d6) {
        double d7 = -0.5 * d2 + 1.5 * d3 - 1.5 * d4 + 0.5 * d5;
        double d8 = d2 - 2.5 * d3 + 2.0 * d4 - 0.5 * d5;
        double d9 = -0.5 * d2 + 0.5 * d4;
        return ((d7 * d6 + d8) * d6 + d9) * d6 + d3;
    }

    public static float d(float f2, float f3, float f4, float f5, float f6) {
        float f7 = f5 - f4 - f2 + f3;
        float f8 = f2 - f3 - f7;
        float f9 = f4 - f2;
        return ((f7 * f6 + f8) * f6 + f9) * f6 + f3;
    }

    public static float C(float f2, float f3, float f4, float f5) {
        float f6 = f4;
        float f7 = C03980_agw.e(0.0f, f2, f3, 1.0f, f4);
        float f8 = Math.copySign(0.1f, f4 - f7);
        while (Math.abs(f4 - f7) > f5) {
            float f9 = f8;
            f7 = C03980_agw.e(0.0f, f2, f3, 1.0f, f6 += f8);
            if (Math.copySign(f8, f4 - f7) == f9) continue;
            f8 *= -0.25f;
        }
        return f6;
    }

    public static float A(float f2, float f3, float f4) {
        return C03980_agw.C(f2, f3, f4, 5.0E-4f);
    }

    public static float e(float f2, float f3, float f4, float f5, float f6) {
        float f7 = C03980_agw.e(f2, f3, f6);
        float f8 = C03980_agw.e(f3, f4, f6);
        float f9 = C03980_agw.e(f4, f5, f6);
        float f10 = C03980_agw.e(f7, f8, f6);
        float f11 = C03980_agw.e(f8, f9, f6);
        return C03980_agw.e(f10, f11, f6);
    }

    public static float O(float f2, float f3) {
        float f4 = f2 - f3;
        if (f4 > 180.0f || f4 < -180.0f) {
            f4 = Math.copySign(360.0f - Math.abs(f4), f4);
            return f2 + f4;
        }
        return f3;
    }

    public static float B(float f2, float f3, float f4) {
        if ((f4 *= 2.0f) < 1.0f) {
            return f2 + (f3 - f2) / 2.0f * f4 * f4 * f4;
        }
        return f2 + (f3 - f2) / 2.0f * ((f4 -= 2.0f) * f4 * f4 + 2.0f);
    }

    public static double H(double d2, double d3, double d4) {
        return d2 + (d3 - d2) * d4;
    }

    public static double b(double d2, double d3, double d4, double d5, double d6) {
        double d7 = d5 - d4 - d2 + d3;
        double d8 = d2 - d3 - d7;
        double d9 = d4 - d2;
        return ((d7 * d6 + d8) * d6 + d9) * d6 + d3;
    }

    public static double d(double d2, double d3, double d4, double d5) {
        double d6 = d4;
        double d7 = C03980_agw.c(0.0, d2, d3, 1.0, d4);
        double d8 = Math.copySign((double)0.1f, d4 - d7);
        while (Math.abs(d4 - d7) > d5) {
            double d9 = d8;
            d7 = C03980_agw.c(0.0, d2, d3, 1.0, d6 += d8);
            if (Math.copySign(d8, d4 - d7) == d9) continue;
            d8 *= -0.25;
        }
        return d6;
    }

    public static double a(double d2, double d3, float f2) {
        return C03980_agw.d(d2, d3, f2, 5.0E-4f);
    }

    public static double c(double d2, double d3, double d4, double d5, double d6) {
        double d7 = C03980_agw.H(d2, d3, d6);
        double d8 = C03980_agw.H(d3, d4, d6);
        double d9 = C03980_agw.H(d4, d5, d6);
        double d10 = C03980_agw.H(d7, d8, d6);
        double d11 = C03980_agw.H(d8, d9, d6);
        return C03980_agw.H(d10, d11, d6);
    }

    public static double d(double d2, double d3) {
        double d4 = d2 - d3;
        if (d4 > 180.0 || d4 < -180.0) {
            d4 = Math.copySign(360.0 - Math.abs(d4), d4);
            return d2 + d4;
        }
        return d3;
    }

    public static float C(float f2, float f3, float f4) {
        return C03980_agw.f(f2, 0.0f, f4, f3 - f4, f3);
    }

    public static float f(float f2, float f3, float f4, float f5, float f6) {
        if (f2 < f3 || f2 > f6) {
            return 0.0f;
        }
        if (f2 < f4) {
            return (f2 - f3) / (f4 - f3);
        }
        if (f2 > f5) {
            return 1.0f - (f2 - f5) / (f6 - f5);
        }
        return 1.0f;
    }
}

