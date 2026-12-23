/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public final class C02105_PM
implements Comparable<C02105_PM> {
    private final int x;
    private final int y;
    private final int width;
    private final int height;

    public C02105_PM(int n, int n2, int n3, int n4) {
        this.x = n;
        this.y = n2;
        this.width = n3;
        this.height = n4;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public float cs(int n) {
        return this.e(n, 0.0f);
    }

    public float ct(int n) {
        return this.f(n, 0.0f);
    }

    public float cu(int n) {
        return this.g(n, 0.0f);
    }

    public float cv(int n) {
        return this.h(n, 0.0f);
    }

    public float e(int n, float f2) {
        float f3 = 1.0f / (float)n;
        return ((float)this.x + f2) * f3;
    }

    public float f(int n, float f2) {
        float f3 = 1.0f / (float)n;
        return ((float)this.y + f2) * f3;
    }

    public float g(int n, float f2) {
        float f3 = 1.0f / (float)n;
        return ((float)(this.x + this.width) - f2) * f3;
    }

    public float h(int n, float f2) {
        float f3 = 1.0f / (float)n;
        return ((float)(this.y + this.height) - f2) * f3;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C02105_PM c02105_PM = (C02105_PM)object;
        return this.x == c02105_PM.x && this.y == c02105_PM.y && this.width == c02105_PM.width && this.height == c02105_PM.height;
    }

    public int b(C02105_PM c02105_PM) {
        int n = Math.min(this.width, this.height) - Math.min(c02105_PM.width, c02105_PM.height);
        if (n != 0) {
            return n;
        }
        return Math.max(this.width, this.height) - Math.max(c02105_PM.width, c02105_PM.height);
    }

    public String toString() {
        return "SpriteRegion{x=" + this.x + ", y=" + this.y + ", width=" + this.width + ", height=" + this.height + '}';
    }

    @Override
    public /* synthetic */ int compareTo(Object object) {
        return this.b((C02105_PM)object);
    }
}

