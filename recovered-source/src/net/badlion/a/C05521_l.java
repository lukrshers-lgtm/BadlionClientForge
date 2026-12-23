/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public enum C05521_l {
    TOP_LEFT(0, 0),
    TOP_CENTER(1, 0),
    TOP_RIGHT(2, 0),
    MIDDLE_LEFT(0, 1),
    MIDDLE_CENTER(1, 1),
    MIDDLE_RIGHT(2, 1),
    BOTTOM_LEFT(0, 2),
    BOTTOM_CENTER(1, 2),
    BOTTOM_RIGHT(2, 2);

    public static int DIMENSIONS;
    private final int xMultiplier;
    private final int yMultiplier;
    private int width;
    private int height;
    private int quadrantX;
    private int quadrantY;

    private C05521_l(int n2, int n3) {
        this.xMultiplier = n2;
        this.yMultiplier = n3;
    }

    public void handleResize(int n, int n2) {
        this.width = n;
        this.height = n2;
        this.quadrantX = this.xMultiplier * n;
        this.quadrantY = this.yMultiplier * n2;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public int getQuadrantX() {
        return this.quadrantX;
    }

    public int getQuadrantY() {
        return this.quadrantY;
    }

    public int getXMultiplier() {
        return this.xMultiplier;
    }

    public int getYMultiplier() {
        return this.yMultiplier;
    }

    public float getRelativeX(double d2, double d3) {
        double d4 = d2 - (double)this.getQuadrantX();
        return (float)Math.floor(d4 += (double)this.getXMultiplier() * d3 / 2.0) / (float)this.getWidth();
    }

    public float getRelativeY(double d2, double d3) {
        double d4 = d2 - (double)this.getQuadrantY();
        return (float)Math.floor(d4 += (double)this.getYMultiplier() * d3 / 2.0) / (float)this.getHeight();
    }

    public static C05521_l fromDisplay(double d2, double d3) {
        for (C05521_l c05521_l : C05521_l.values()) {
            float f2 = c05521_l.getQuadrantX();
            float f3 = c05521_l.getQuadrantY();
            float f4 = c05521_l.getQuadrantX() + c05521_l.getWidth();
            float f5 = c05521_l.getQuadrantY() + c05521_l.getHeight();
            if (!(d2 >= (double)f2) || !(d2 <= (double)f4) || !(d3 >= (double)f3) || !(d3 <= (double)f5)) continue;
            return c05521_l;
        }
        return MIDDLE_CENTER;
    }

    public boolean isLeftSide() {
        return this == TOP_LEFT || this == MIDDLE_LEFT || this == BOTTOM_LEFT;
    }

    public boolean isCenter() {
        return this == TOP_CENTER || this == MIDDLE_CENTER || this == BOTTOM_CENTER;
    }

    public boolean isMiddle() {
        return this == MIDDLE_LEFT || this == MIDDLE_CENTER || this == MIDDLE_RIGHT;
    }

    public boolean isRightSide() {
        return this == TOP_RIGHT || this == MIDDLE_RIGHT || this == BOTTOM_RIGHT;
    }

    public boolean isTopSide() {
        return this == TOP_RIGHT || this == TOP_CENTER || this == TOP_LEFT;
    }

    public boolean isBottomSide() {
        return this == BOTTOM_RIGHT || this == BOTTOM_CENTER || this == BOTTOM_LEFT;
    }

    static {
        DIMENSIONS = 3;
    }
}

