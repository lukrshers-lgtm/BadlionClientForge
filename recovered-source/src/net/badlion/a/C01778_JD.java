/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class C01778_JD {
    private int x;
    private int y;
    private int dx;
    private int dy;

    public void setPosition(int n, int n2) {
        this.dx = n - this.x;
        this.dy = n2 - this.y;
        this.x = n;
        this.y = n2;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public int getDX() {
        return this.dx;
    }

    public int getDY() {
        return this.dy;
    }
}

