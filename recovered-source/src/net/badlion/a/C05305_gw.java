/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public enum C05305_gw {
    CENTER(0),
    CENTER_TOP(2),
    CENTER_BOTTOM(1),
    CENTER_LEFT(4),
    CENTER_RIGHT(3),
    TOP_LEFT(6),
    BOTTOM_RIGHT(5),
    TOP_RIGHT(8),
    BOTTOM_LEFT(7);

    private C05305_gw oppositeCorner;
    private int opposite;

    private C05305_gw(int n2) {
        this.opposite = n2;
    }

    public C05305_gw getOpposite() {
        if (this.oppositeCorner == null) {
            this.oppositeCorner = C05305_gw.values()[this.opposite];
        }
        return this.oppositeCorner;
    }
}

