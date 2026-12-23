/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class C02484_WU {
    public final int aNr;
    public final int aNs;

    public C02484_WU(int n, int n2) {
        this.aNr = n;
        this.aNs = n2;
    }

    public static long bc(int n, int n2) {
        return (long)n & 0xFFFFFFFFL | ((long)n2 & 0xFFFFFFFFL) << 32;
    }

    public int hashCode() {
        int n = 1664525 * this.aNr + 1013904223;
        int n2 = 1664525 * (this.aNs ^ 0xDEADBEEF) + 1013904223;
        return n ^ n2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof C02484_WU)) {
            return false;
        }
        C02484_WU c02484_WU = (C02484_WU)object;
        return this.aNr == c02484_WU.aNr && this.aNs == c02484_WU.aNs;
    }

    public int aiI() {
        return (this.aNr << 4) + 8;
    }

    public int aiJ() {
        return (this.aNs << 4) + 8;
    }

    public int aiK() {
        return this.aNr << 4;
    }

    public int aiL() {
        return this.aNs << 4;
    }

    public int aiM() {
        return (this.aNr << 4) + 15;
    }

    public int aiN() {
        return (this.aNs << 4) + 15;
    }
}

