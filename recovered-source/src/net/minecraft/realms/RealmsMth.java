/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
package net.minecraft.realms;

import java.util.Random;
import net.minecraft.util.MathHelper;
import org.apache.commons.lang3.StringUtils;

public class RealmsMth {
    public static float sin(float f2) {
        return MathHelper.sin(f2);
    }

    public static double nextDouble(Random random, double d2, double d3) {
        return MathHelper.getRandomDoubleInRange(random, d2, d3);
    }

    public static int ceil(float f2) {
        return MathHelper.ceiling_float_int(f2);
    }

    public static int floor(double d2) {
        return MathHelper.floor_double(d2);
    }

    public static int intFloorDiv(int n, int n2) {
        return MathHelper.bucketInt(n, n2);
    }

    public static float abs(float f2) {
        return MathHelper.abs(f2);
    }

    public static int clamp(int n, int n2, int n3) {
        return MathHelper.clamp_int(n, n2, n3);
    }

    public static double clampedLerp(double d2, double d3, double d4) {
        return MathHelper.denormalizeClamp(d2, d3, d4);
    }

    public static int ceil(double d2) {
        return MathHelper.ceiling_double_int(d2);
    }

    public static boolean isEmpty(String string) {
        return StringUtils.isEmpty((CharSequence)string);
    }

    public static long lfloor(double d2) {
        return MathHelper.floor_double_long(d2);
    }

    public static float sqrt(double d2) {
        return MathHelper.sqrt_double(d2);
    }

    public static double clamp(double d2, double d3, double d4) {
        return MathHelper.clamp_double(d2, d3, d4);
    }

    public static int getInt(String string, int n) {
        return MathHelper.parseIntWithDefault(string, n);
    }

    public static double getDouble(String string, double d2) {
        return MathHelper.parseDoubleWithDefault(string, d2);
    }

    public static int log2(int n) {
        return MathHelper.calculateLogBaseTwo(n);
    }

    public static int absFloor(double d2) {
        return MathHelper.func_154353_e(d2);
    }

    public static int smallestEncompassingPowerOfTwo(int n) {
        return MathHelper.roundUpToPowerOfTwo(n);
    }

    public static float sqrt(float f2) {
        return MathHelper.sqrt_float(f2);
    }

    public static float cos(float f2) {
        return MathHelper.cos(f2);
    }

    public static int getInt(String string, int n, int n2) {
        return MathHelper.parseIntWithDefaultAndMax(string, n, n2);
    }

    public static int fastFloor(double d2) {
        return MathHelper.truncateDoubleToInt(d2);
    }

    public static double absMax(double d2, double d3) {
        return MathHelper.abs_max(d2, d3);
    }

    public static float nextFloat(Random random, float f2, float f3) {
        return MathHelper.randomFloatClamp(random, f2, f3);
    }

    public static double wrapDegrees(double d2) {
        return MathHelper.wrapAngleTo180_double(d2);
    }

    public static float wrapDegrees(float f2) {
        return MathHelper.wrapAngleTo180_float(f2);
    }

    public static float clamp(float f2, float f3, float f4) {
        return MathHelper.clamp_float(f2, f3, f4);
    }

    public static double getDouble(String string, double d2, double d3) {
        return MathHelper.parseDoubleWithDefaultAndMax(string, d2, d3);
    }

    public static int roundUp(int n, int n2) {
        return MathHelper.roundUp(n, n2);
    }

    public static double average(long[] lArray) {
        return MathHelper.average(lArray);
    }

    public static int floor(float f2) {
        return MathHelper.floor_float(f2);
    }

    public static int abs(int n) {
        return MathHelper.abs_int(n);
    }

    public static int nextInt(Random random, int n, int n2) {
        return MathHelper.getRandomIntegerInRange(random, n, n2);
    }
}

