/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class C04503_aqp {
    public final int x;
    public final int y;
    public final int button;

    public C04503_aqp(int n, int n2, int n3) {
        this.x = n;
        this.y = n2;
        this.button = n3;
    }

    public boolean E(int n, int n2, int n3, int n4) {
        return this.x >= n && this.x <= n + n3 && this.y >= n2 && this.y <= n2 + n4;
    }

    public int getButton() {
        return this.button;
    }
}

