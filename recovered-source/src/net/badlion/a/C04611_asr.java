/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import net.badlion.a.C02566_Xx;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.Pair;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C04611_asr {
    public static Pair<N05861_a, N05861_a> i(Vector3d vector3d) {
        double d2;
        double d3 = C04611_asr.j(vector3d);
        int n = 0;
        int n2 = 0;
        Vector3d vector3d2 = null;
        Vector3d vector3d3 = null;
        double d4 = 0.0;
        double d5 = Double.MAX_VALUE;
        for (int i = 150; i < 250; ++i) {
            double d6 = Math.PI * (double)i / 200.0;
            Pair<Vector3d, Integer> pair = C04611_asr.U(d3, d6, vector3d.y);
            double d7 = vector3d.distanceSquared((Vector3dc)pair.getA());
            if (!(d7 < d5)) continue;
            d5 = d7;
            d4 = d6;
            n = pair.getB();
            vector3d2 = pair.getA();
        }
        double d8 = 0.0;
        double d9 = Double.MAX_VALUE;
        for (int i = 250; i < 300; ++i) {
            double d10 = Math.PI * (double)i / 200.0;
            Pair<Vector3d, Integer> pair = C04611_asr.U(d3, d10, vector3d.y);
            d2 = vector3d.distanceSquared((Vector3dc)pair.getA());
            if (!(d2 < d9)) continue;
            d9 = d2;
            d8 = d10;
            n2 = pair.getB();
            vector3d3 = pair.getA();
        }
        double d11 = -Math.sin(d3) * Math.cos(d4);
        double d12 = -Math.sin(d4);
        d2 = Math.cos(d3) * Math.cos(d4);
        double d13 = -Math.sin(d3) * Math.cos(d8);
        double d14 = -Math.sin(d8);
        double d15 = Math.cos(d3) * Math.cos(d8);
        return Pair.of(new N05861_a(new Vector3d(d11 * 10.0, d12 * 10.0, d2 * 10.0), n, vector3d2), new N05861_a(new Vector3d(d13 * 10.0, d14 * 10.0, d15 * 10.0), n2, vector3d3));
    }

    public static Pair<Vector3d, Integer> U(double d2, double d3, double d4) {
        float f2 = C05125_db.minecraft.US().akf();
        double d5 = 1.5;
        double d6 = -Math.sin(d2) * Math.cos(d3);
        double d7 = -Math.sin(d3);
        double d8 = Math.cos(d2) * Math.cos(d3);
        Vector3d vector3d = new Vector3d(d6, d7, d8).normalize().add((double)0.00375f, (double)0.00375f, (double)0.00375f).mul(d5);
        double d9 = C05125_db.minecraft.UQ().bV(f2);
        double d10 = C05125_db.minecraft.UQ().bW(f2) + 1.7;
        double d11 = C05125_db.minecraft.UQ().bX(f2);
        double d12 = vector3d.x;
        double d13 = vector3d.z;
        int n = 0;
        for (double d14 = vector3d.y; d10 > d4 || d14 > 0.0; d14 -= 0.03) {
            ++n;
            d9 += d12;
            d10 += d14;
            d11 += d13;
            d12 *= 0.99;
            d14 *= 0.99;
            d13 *= 0.99;
        }
        return Pair.of(new Vector3d(d9, d10, d11), n);
    }

    public static N05861_a a(Vector3d vector3d, boolean bl) {
        double d2;
        double d3;
        double d4;
        double d5 = C04611_asr.j(vector3d);
        int n = 0;
        Vector3d vector3d2 = null;
        double d6 = 0.0;
        double d7 = Double.MAX_VALUE;
        for (int i = 100; i < 300; i += 10) {
            double d8 = Math.PI * (double)i / 200.0;
            Pair<Vector3d, Integer> pair = C04611_asr.a(d5, d8, bl);
            double d9 = vector3d.distanceSquared((Vector3dc)pair.getA());
            if (!(d9 < d7)) continue;
            d7 = d9;
            d6 = i;
            vector3d2 = pair.getA();
            n = pair.getB();
        }
        for (d4 = d6 - 5.0; d4 <= d6 + 5.0; d4 += 1.0) {
            d3 = Math.PI * d4 / 200.0;
            Pair<Vector3d, Integer> pair = C04611_asr.a(d5, d3, bl);
            d2 = vector3d.distanceSquared((Vector3dc)pair.getA());
            if (!(d2 < d7)) continue;
            d7 = d2;
            d6 = d4;
            vector3d2 = pair.getA();
            n = pair.getB();
        }
        for (d4 = d6 - 0.5; d4 <= d6 + 0.5; d4 += 0.2) {
            d3 = Math.PI * d4 / 200.0;
            Pair<Vector3d, Integer> pair = C04611_asr.a(d5, d3, bl);
            d2 = vector3d.distanceSquared((Vector3dc)pair.getA());
            if (!(d2 < d7)) continue;
            d7 = d2;
            d6 = d4;
            vector3d2 = pair.getA();
            n = pair.getB();
        }
        d4 = Math.PI * d6 / 200.0;
        d3 = -Math.sin(d5) * Math.cos(d4);
        double d10 = -Math.sin(d4);
        double d11 = Math.cos(d5) * Math.cos(d4);
        return new N05861_a(new Vector3d(d3 * 10.0, d10 * 10.0, d11 * 10.0), n, vector3d2);
    }

    public static Pair<Vector3d, Integer> a(double d2, double d3, boolean bl) {
        float f2 = C05125_db.minecraft.US().akf();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        double d4 = 1.5;
        double d5 = -Math.sin(d2) * Math.cos(d3);
        double d6 = -Math.sin(d3);
        double d7 = Math.cos(d2) * Math.cos(d3);
        Vector3d vector3d = new Vector3d(d5, d6, d7).normalize().add((double)0.00375f, (double)0.00375f, (double)0.00375f).mul(d4);
        double d8 = C05125_db.minecraft.UQ().bV(f2);
        double d9 = C05125_db.minecraft.UQ().bW(f2) + 1.7;
        double d10 = C05125_db.minecraft.UQ().bX(f2);
        double d11 = vector3d.x;
        double d12 = vector3d.y;
        double d13 = vector3d.z;
        int n = 0;
        Vector3d vector3d2 = new Vector3d(d8, d9, d10);
        while (d9 > 0.0) {
            if (!bl || ++n % 3 == 0) {
                Vector3d vector3d3 = new Vector3d(d8 + d11, d9 + d12, d10 + d13);
                C02566_Xx c02566_Xx = c02599_Yd.a((Vector3dc)vector3d2, (Vector3dc)vector3d3);
                vector3d2 = vector3d3;
                if (c02566_Xx != null && c02566_Xx.ajV() == C02566_Xx.N03457_a.BLOCK) {
                    d8 = c02566_Xx.ajX().x();
                    d9 = c02566_Xx.ajX().y();
                    d10 = c02566_Xx.ajX().z();
                    break;
                }
            }
            d8 += d11;
            d9 += d12;
            d10 += d13;
            d11 *= 0.99;
            d12 *= 0.99;
            d13 *= 0.99;
            d12 -= 0.03;
        }
        return Pair.of(new Vector3d(d8, d9, d10), n);
    }

    public static double j(Vector3d vector3d) {
        float f2 = C05125_db.minecraft.US().akf();
        double d2 = Math.atan((vector3d.x - C05125_db.minecraft.UQ().bV(f2)) / (vector3d.z - C05125_db.minecraft.UQ().bX(f2)));
        d2 = Math.PI - d2;
        if (C05125_db.minecraft.UQ().bX(f2) > vector3d.z) {
            d2 += Math.PI;
        }
        return d2;
    }

    public static class N05861_a {
        private final Vector3d bWR;
        private final int bWS;
        private final Vector3d bWT;

        public N05861_a(Vector3d vector3d, int n, Vector3d vector3d2) {
            this.bWR = vector3d;
            this.bWS = n;
            this.bWT = vector3d2;
        }

        public Vector3d baI() {
            return this.bWR;
        }

        public int baJ() {
            return this.bWS;
        }

        public Vector3d baK() {
            return this.bWT;
        }
    }
}

