/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01959_MZ;

class C01952_MS {
    protected final int x;
    protected final int y;
    private final int width;
    private final int height;
    protected C01952_MS azu;
    protected C01952_MS azv;
    private boolean azw;

    protected C01952_MS(int n, int n2, int n3, int n4) {
        this.x = n;
        this.y = n2;
        this.width = n3;
        this.height = n4;
        this.azu = null;
        this.azv = null;
        this.azw = false;
    }

    protected C01952_MS a(C01959_MZ c01959_MZ) {
        if (this.azu != null && this.azv != null) {
            C01952_MS c01952_MS = this.azu.a(c01959_MZ);
            if (c01952_MS == null) {
                c01952_MS = this.azv.a(c01959_MZ);
            }
            return c01952_MS;
        }
        if (this.azw) {
            return null;
        }
        int n = c01959_MZ.PU();
        int n2 = c01959_MZ.PV();
        if (n <= this.width && n2 <= this.height) {
            if (n == this.width && n2 == this.height) {
                this.azw = true;
                return this;
            }
            int n3 = this.width - n;
            int n4 = this.height - n2;
            if (n3 > n4) {
                this.azu = new C01952_MS(this.x, this.y, n, this.height);
                this.azv = new C01952_MS(this.x + n + 1, this.y, this.width - n - 1, this.height);
            } else {
                this.azu = new C01952_MS(this.x, this.y, this.width, n2);
                this.azv = new C01952_MS(this.x, this.y + n2 + 1, this.width, this.height - n2 - 1);
            }
            return this.azu.a(c01959_MZ);
        }
        return null;
    }
}

