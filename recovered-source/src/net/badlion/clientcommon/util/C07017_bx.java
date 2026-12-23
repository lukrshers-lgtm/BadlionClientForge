/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

public final class C07017_bx {
    private static final boolean cHk = true;

    private C07017_bx() {
    }

    public static int parseInt(String string, int n, int n2) {
        if (n > n2) {
            throw new StringIndexOutOfBoundsException();
        }
        int n3 = 0;
        boolean bl = false;
        if (n2 != n) {
            int n4 = n;
            int n5 = -2147483647;
            char c2 = string.charAt(n);
            if (c2 < '0') {
                if (c2 == '-') {
                    bl = true;
                    n5 = Integer.MIN_VALUE;
                } else if (c2 != '+') {
                    C07017_bx.j(string, n, n2);
                } else if (n2 == 1) {
                    C07017_bx.j(string, n, n2);
                }
                ++n4;
            }
            int n6 = n5 / 10;
            while (n4 < n2) {
                int n7;
                if ((n7 = string.charAt(n4++) - 48) < 0 || n3 < n6 || (n3 *= 10) < n5 + n7) {
                    C07017_bx.j(string, n, n2);
                }
                n3 -= n7;
            }
        } else {
            C07017_bx.j(string, n, n2);
        }
        return bl ? n3 : -n3;
    }

    public static float i(String string, int n, int n2) {
        return Float.parseFloat(string.substring(n, n2));
    }

    private static float h(float f2, boolean bl) {
        return bl ? -f2 : f2;
    }

    private static double iy(int n) {
        switch (n) {
            case 1: {
                return 10.0;
            }
            case 2: {
                return 100.0;
            }
            case 3: {
                return 1000.0;
            }
            case 4: {
                return 10000.0;
            }
            case 5: {
                return 100000.0;
            }
            case 6: {
                return 1.0E7;
            }
            case 7: {
                return 1.0E8;
            }
            case 8: {
                return 1.0E9;
            }
            case 9: {
                return 1.0E10;
            }
            case 10: {
                return 1.0E11;
            }
        }
        return Math.pow(10.0, n);
    }

    private static void j(String string, int n, int n2) {
        throw new NumberFormatException(string.substring(n, n2));
    }
}

