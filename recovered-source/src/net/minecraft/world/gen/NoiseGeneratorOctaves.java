/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen;

import java.util.Random;
import net.minecraft.util.MathHelper;
import net.minecraft.world.gen.NoiseGenerator;
import net.minecraft.world.gen.NoiseGeneratorImproved;

public class NoiseGeneratorOctaves
extends NoiseGenerator {
    private NoiseGeneratorImproved[] generatorCollection;
    private int octaves;

    public NoiseGeneratorOctaves(Random random, int n) {
        this.octaves = n;
        this.generatorCollection = new NoiseGeneratorImproved[n];
        for (\u2603 = 0; \u2603 < n; ++\u2603) {
            this.generatorCollection[\u2603] = new NoiseGeneratorImproved(random);
        }
    }

    public double[] generateNoiseOctaves(double[] dArray2, int n, int n2, int n3, int n4, int n5, int n6, double d2, double d3, double d4) {
        if (dArray2 == null) {
            double[] dArray2 = new double[n4 * n5 * n6];
        } else {
            for (int i = 0; i < dArray2.length; ++i) {
                dArray2[i] = 0.0;
            }
        }
        double d5 = 1.0;
        for (int i = 0; i < this.octaves; ++i) {
            double d6 = (double)n * d5 * d2;
            \u2603 = (double)n2 * d5 * d3;
            \u2603 = (double)n3 * d5 * d4;
            long \u26032 = MathHelper.floor_double_long(d6);
            long \u26033 = MathHelper.floor_double_long(\u2603);
            d6 -= (double)\u26032;
            \u2603 -= (double)\u26033;
            this.generatorCollection[i].populateNoiseArray(dArray2, d6 += (double)(\u26032 %= 0x1000000L), \u2603, \u2603 += (double)(\u26033 %= 0x1000000L), n4, n5, n6, d2 * d5, d3 * d5, d4 * d5, d5);
            d5 /= 2.0;
        }
        return dArray2;
    }

    public double[] generateNoiseOctaves(double[] dArray, int n, int n2, int n3, int n4, double d2, double d3, double d4) {
        return this.generateNoiseOctaves(dArray, n, 10, n2, n3, 1, n4, d2, 1.0, d3);
    }
}

