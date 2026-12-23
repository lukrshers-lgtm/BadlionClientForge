/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class C02944_aFC {
    private final int aaS;
    private final int width;
    private final int height;
    private float saturation;
    private volatile boolean Sb;
    private volatile boolean cyF;

    C02944_aFC(int n, int n2, int n3) {
        this.aaS = n;
        this.width = n2;
        this.height = n3;
        this.saturation = -1.0f;
    }

    public void av(float f2) {
        this.saturation = f2;
    }

    public float Cv() {
        return this.saturation;
    }

    public int Da() {
        return this.aaS;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public boolean ei() {
        return this.Sb;
    }

    public boolean isComplete() {
        return this.cyF;
    }

    public void bwh() {
        this.Sb = true;
    }

    public void complete() {
        this.Sb = false;
        this.cyF = true;
    }
}

