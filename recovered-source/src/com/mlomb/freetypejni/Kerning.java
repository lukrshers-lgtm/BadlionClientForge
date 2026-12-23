/*
 * Decompiled with CFR 0.152.
 */
package com.mlomb.freetypejni;

public class Kerning {
    private final int x;
    private final int y;

    public Kerning(int n, int n2) {
        this.x = n;
        this.y = n2;
    }

    public int getHorizontalKerning() {
        return this.x;
    }

    public int getVerticalKerning() {
        return this.y;
    }

    public String toString() {
        return "Kerning(" + this.x + ", " + this.y + ")";
    }
}

