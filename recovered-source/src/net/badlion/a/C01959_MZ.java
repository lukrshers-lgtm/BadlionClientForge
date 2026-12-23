/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class C01959_MZ {
    private final int width;
    private final int height;
    private final int aAa;
    private final int aAb;
    private final int aAc;
    private final int aAd;
    private final float advance;
    private final boolean aAe;
    private byte[] aAf;

    public C01959_MZ(byte[] byArray, int n, int n2, int n3, int n4, int n5, int n6, float f2, boolean bl) {
        this.aAf = byArray;
        this.width = n;
        this.height = n2;
        this.aAa = n3;
        this.aAb = n4;
        this.aAc = n5;
        this.aAd = n6;
        this.advance = f2;
        this.aAe = bl;
    }

    public byte[] PS() {
        return this.aAf;
    }

    public void PT() {
        this.aAf = null;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public int PU() {
        return this.aAa;
    }

    public int PV() {
        return this.aAb;
    }

    public int PW() {
        return this.aAc;
    }

    public int PX() {
        return this.aAd;
    }

    public float getAdvance() {
        return this.advance;
    }

    public boolean PY() {
        return this.aAe;
    }
}

