/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02517_XA;

public enum C03339_aMa {
    NONE(false, 0),
    ROT_90(false, 90),
    ROT_180(false, 180),
    FLIP(true, 0),
    ROT_90_FLIP(true, 90),
    ROT_180_FLIP(true, 180);

    private final boolean flip;
    private final int rotate;

    private C03339_aMa(boolean bl, int n2) {
        this.flip = bl;
        this.rotate = n2;
    }

    public static C03339_aMa fromOption(String string) {
        if (string == null) {
            return NONE;
        }
        switch (string) {
            case "4": {
                return ROT_90;
            }
            case "2": {
                return ROT_180;
            }
            case "F": {
                return FLIP;
            }
            case "4F": {
                return ROT_90_FLIP;
            }
            case "2F": {
                return ROT_180_FLIP;
            }
        }
        return NONE;
    }

    public void processBakedQuadVertices(int[] nArray, int n) {
        int n2;
        if (this == NONE) {
            return;
        }
        boolean bl = n > 3;
        int n3 = n2 = bl ? n - 4 : n;
        if (bl) {
            this.swapU(0, 3, nArray);
            this.swapU(1, 2, nArray);
        }
        for (int i = 0; i < n2; ++i) {
            this.swapV(0, 1, nArray);
            this.swapV(2, 3, nArray);
            this.swapUV(1, 3, nArray);
        }
    }

    public int getQuadCacheIndex(C02517_XA c02517_XA) {
        int n;
        int n2 = 0;
        if (this.flip && c02517_XA.nextBoolean()) {
            n2 += 4;
        }
        if ((n = this.rotate) == 180) {
            n2 += c02517_XA.nextBoolean() ? 0 : 2;
        } else if (n == 90) {
            n2 += c02517_XA.nextInt(4);
        }
        return n2;
    }

    private void swapU(int n, int n2, int[] nArray) {
        int n3 = nArray[n * 8 + 4];
        nArray[n * 8 + 4] = nArray[n2 * 8 + 4];
        nArray[n2 * 8 + 4] = n3;
    }

    private void swapV(int n, int n2, int[] nArray) {
        int n3 = nArray[n * 8 + 5];
        nArray[n * 8 + 5] = nArray[n2 * 8 + 5];
        nArray[n2 * 8 + 5] = n3;
    }

    private void swapUV(int n, int n2, int[] nArray) {
        int n3 = nArray[n * 8 + 4];
        int n4 = nArray[n * 8 + 5];
        nArray[n * 8 + 4] = nArray[n2 * 8 + 4];
        nArray[n * 8 + 5] = nArray[n2 * 8 + 5];
        nArray[n2 * 8 + 4] = n3;
        nArray[n2 * 8 + 5] = n4;
    }
}

