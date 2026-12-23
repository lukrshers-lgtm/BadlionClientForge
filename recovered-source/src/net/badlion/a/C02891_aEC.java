/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02892_aED;

public class C02891_aEC {
    private final int[] cxP = new int[]{-1, -1, -1, -1};
    private final int[] cxQ = new int[]{-1, -1, -1, -1};
    private final int[] cxR = new int[]{-1, -1, -1, -1};
    private C02892_aED cxS;

    public C02892_aED bvT() {
        return this.cxS;
    }

    public boolean bvU() {
        return this.cxQ[0] != -1;
    }

    public boolean bvV() {
        return this.cxR[0] != -1;
    }

    public int[] bvW() {
        return this.cxP;
    }

    public int[] bvX() {
        return this.cxR;
    }

    public int[] bvY() {
        return this.cxQ;
    }

    public C02891_aEC(int[] nArray) {
        this.cxP[0] = nArray[0];
        this.cxP[1] = nArray[1];
        this.cxP[2] = nArray[2];
    }

    public C02891_aEC(int[] nArray, int[] nArray2) {
        this.cxP[0] = nArray[0];
        this.cxP[1] = nArray[1];
        this.cxP[2] = nArray[2];
        this.cxQ[0] = nArray2[0];
        this.cxQ[1] = nArray2[1];
        this.cxQ[2] = nArray2[2];
    }

    public C02891_aEC(int[] nArray, int[] nArray2, int[] nArray3, C02892_aED c02892_aED) {
        this.cxP[0] = nArray[0];
        this.cxP[1] = nArray[1];
        this.cxP[2] = nArray[2];
        this.cxR[0] = nArray3[0];
        this.cxR[1] = nArray3[1];
        this.cxR[2] = nArray3[2];
        this.cxQ[0] = nArray2[0];
        this.cxQ[1] = nArray2[1];
        this.cxQ[2] = nArray2[2];
        this.cxS = c02892_aED;
    }
}

