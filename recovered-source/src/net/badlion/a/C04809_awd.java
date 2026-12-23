/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;

public class C04809_awd {
    private static final int[] cjx = new int[2304];
    public static final C04809_awd cjy;
    private final int[] cjz;

    public C04809_awd(int[] nArray) {
        this.cjz = nArray;
    }

    public int[] bjO() {
        return this.cjz;
    }

    static {
        Arrays.fill(cjx, 0);
        cjy = new C04809_awd(cjx);
    }
}

