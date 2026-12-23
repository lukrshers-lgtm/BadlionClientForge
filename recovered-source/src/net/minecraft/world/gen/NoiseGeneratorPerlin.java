/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen;

import java.util.Random;
import net.minecraft.world.gen.NoiseGenerator;
import net.minecraft.world.gen.NoiseGeneratorSimplex;

public class NoiseGeneratorPerlin
extends NoiseGenerator {
    private NoiseGeneratorSimplex[] field_151603_a;
    private int field_151602_b;

    public NoiseGeneratorPerlin(Random random, int n) {
        this.field_151602_b = n;
        this.field_151603_a = new NoiseGeneratorSimplex[n];
        for (\u2603 = 0; \u2603 < n; ++\u2603) {
            this.field_151603_a[\u2603] = new NoiseGeneratorSimplex(random);
        }
    }

    public double func_151601_a(double d2, double d3) {
        double d4;
        d4 = 0.0;
        \u2603 = 1.0;
        for (int i = 0; i < this.field_151602_b; ++i) {
            d4 += this.field_151603_a[i].func_151605_a(d2 * \u2603, d3 * \u2603) / \u2603;
            \u2603 /= 2.0;
        }
        return d4;
    }

    public double[] func_151599_a(double[] dArray, double d2, double d3, int n, int n2, double d4, double d5, double d6) {
        return this.func_151600_a(dArray, d2, d3, n, n2, d4, d5, d6, 0.5);
    }

    public double[] func_151600_a(double[] dArray2, double d2, double d3, int n, int n2, double d4, double d5, double d6, double d7) {
        double[] dArray2;
        if (dArray2 == null || dArray2.length < n * n2) {
            dArray2 = new double[n * n2];
        } else {
            for (int i = 0; i < dArray2.length; ++i) {
                dArray2[i] = 0.0;
            }
        }
        double d8 = 1.0;
        \u2603 = 1.0;
        for (int i = 0; i < this.field_151602_b; ++i) {
            this.field_151603_a[i].func_151606_a(dArray2, d2, d3, n, n2, d4 * \u2603 * d8, d5 * \u2603 * d8, 0.55 / d8);
            \u2603 *= d6;
            d8 *= d7;
        }
        return dArray2;
    }
}

