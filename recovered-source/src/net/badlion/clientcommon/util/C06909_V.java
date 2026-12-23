/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.C03202_aJw;

public enum C06909_V {
    RGBA(N08472_a.FOURTH, N08472_a.FIRST, N08472_a.SECOND, N08472_a.THIRD),
    ABGR(N08472_a.FIRST, N08472_a.FOURTH, N08472_a.THIRD, N08472_a.SECOND),
    ARGB(N08472_a.FIRST, N08472_a.SECOND, N08472_a.THIRD, N08472_a.FOURTH);

    private final N08472_a alphaIndex;
    private final N08472_a redIndex;
    private final N08472_a greenIndex;
    private final N08472_a blueIndex;

    private C06909_V(N08472_a n08472_a, N08472_a n08472_a2, N08472_a n08472_a3, N08472_a n08472_a4) {
        this.alphaIndex = n08472_a;
        this.redIndex = n08472_a2;
        this.greenIndex = n08472_a3;
        this.blueIndex = n08472_a4;
    }

    public int getAlpha(int n) {
        return this.alphaIndex.get(n);
    }

    public float getAlphaF(int n) {
        return (float)this.getAlpha(n) / 255.0f;
    }

    public int getRed(int n) {
        return this.redIndex.get(n);
    }

    public float getRedF(int n) {
        return (float)this.getRed(n) / 255.0f;
    }

    public int getGreen(int n) {
        return this.greenIndex.get(n);
    }

    public float getGreenF(int n) {
        return (float)this.getGreen(n) / 255.0f;
    }

    public int getBlue(int n) {
        return this.blueIndex.get(n);
    }

    public float getBlueF(int n) {
        return (float)this.getBlue(n) / 255.0f;
    }

    public int replaceAlpha(int n, int n2) {
        return this.asFormat(n2, this.getRed(n), this.getGreen(n), this.getBlue(n));
    }

    public int asFormat(int n, int n2, int n3, int n4) {
        return this.alphaIndex.store(n) | this.redIndex.store(n2) | this.greenIndex.store(n3) | this.blueIndex.store(n4);
    }

    public int asFormat(float f2, float f3, float f4, float f5) {
        return this.alphaIndex.store((int)(f2 * 255.0f) & 0xFF) | this.redIndex.store((int)(f3 * 255.0f) & 0xFF) | this.greenIndex.store((int)(f4 * 255.0f) & 0xFF) | this.blueIndex.store((int)(f5 * 255.0f) & 0xFF);
    }

    public int to(C06909_V c06909_V, int n) {
        return C06909_V.convert(this, c06909_V, n);
    }

    public int from(C06909_V c06909_V, int n) {
        return C06909_V.convert(c06909_V, this, n);
    }

    public static int convert(C06909_V c06909_V, C06909_V c06909_V2, int n) {
        return c06909_V2.asFormat(c06909_V.getAlpha(n), c06909_V.getRed(n), c06909_V.getGreen(n), c06909_V.getBlue(n));
    }

    public static int aligned(int n) {
        return C03202_aJw.cJH ? Integer.reverseBytes(n) : n;
    }

    static enum N08472_a {
        FIRST(24),
        SECOND(16),
        THIRD(8),
        FOURTH(0);

        private final int shift;

        private N08472_a(int n2) {
            this.shift = n2;
        }

        public int get(int n) {
            return n >>> this.shift & 0xFF;
        }

        public int store(int n) {
            return n << this.shift;
        }
    }
}

