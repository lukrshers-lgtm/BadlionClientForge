/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class C04513_aqz {
    public final int x;
    public final int y;
    public final int w;
    public final int h;

    public C04513_aqz(int n, int n2, int n3, int n4) {
        this.x = n;
        this.y = n2;
        this.w = n3;
        this.h = n4;
    }

    public C04513_aqz a(C04513_aqz c04513_aqz) {
        int n = Math.max(this.x, c04513_aqz.x);
        int n2 = Math.max(this.y, c04513_aqz.y);
        int n3 = Math.min(this.x + this.w, c04513_aqz.x + c04513_aqz.w);
        int n4 = Math.min(this.y + this.h, c04513_aqz.y + c04513_aqz.h);
        return new C04513_aqz(n, n2, n3 - n, n4 - n2);
    }

    public boolean contains(int n, int n2) {
        return n >= this.x && n2 >= this.y && n <= this.x + this.w && n2 <= this.y + this.h;
    }
}

