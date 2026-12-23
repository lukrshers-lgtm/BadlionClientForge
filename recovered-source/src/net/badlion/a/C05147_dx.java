/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.util.C07058_j;

public final class C05147_dx {
    private final int[] mQ;
    private final C07058_j.N08650_a hL;

    public C05147_dx(int[] nArray, C07058_j.N08650_a n08650_a) {
        this.mQ = nArray;
        this.hL = n08650_a;
    }

    public int P(int n) {
        int[] nArray;
        block3: {
            block2: {
                if (n < 0) break block2;
                nArray = this.mQ;
                if (n < this.mQ.length) break block3;
            }
            return -1;
        }
        return nArray[n];
    }

    public int[] gx() {
        return this.mQ;
    }

    public C07058_j.N08650_a eK() {
        return this.hL;
    }
}

