/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03857_aef;

public class C03856_aee {
    protected C03857_aef aYj;
    protected C03857_aef aYk;
    protected C03857_aef aYl;
    protected C03857_aef aYm;
    protected C03856_aee aYn;
    protected C03856_aee aYo;
    protected C03856_aee aYp;
    protected C03856_aee aYq;
    protected boolean removed;
    protected boolean aYr;

    public C03856_aee(C03857_aef c03857_aef, C03857_aef c03857_aef2, C03857_aef c03857_aef3, C03857_aef c03857_aef4) {
        this.aYj = c03857_aef;
        this.aYk = c03857_aef2;
        this.aYl = c03857_aef3;
        this.aYm = c03857_aef4;
    }

    public boolean d(C03856_aee c03856_aee) {
        if (c03856_aee == null || c03856_aee.removed || c03856_aee.aYr) {
            return false;
        }
        return this.a(c03856_aee.aYl, c03856_aee.aYk, this.aYl, this.aYk) && this.a(c03856_aee.aYm, c03856_aee.aYj, this.aYm, this.aYj);
    }

    public boolean e(C03856_aee c03856_aee) {
        if (c03856_aee == null || c03856_aee.removed || c03856_aee.aYr) {
            return false;
        }
        return this.a(c03856_aee.aYl, c03856_aee.aYm, this.aYl, this.aYm) && this.a(c03856_aee.aYk, c03856_aee.aYj, this.aYk, this.aYj);
    }

    private boolean a(C03857_aef c03857_aef, C03857_aef c03857_aef2, C03857_aef c03857_aef3, C03857_aef c03857_aef4) {
        return c03857_aef.aYs == c03857_aef2.aYs && c03857_aef.aYs == c03857_aef3.aYs && c03857_aef.aYs == c03857_aef4.aYs && c03857_aef.g == c03857_aef2.g && c03857_aef.g == c03857_aef3.g && c03857_aef.g == c03857_aef4.g && c03857_aef.b == c03857_aef2.b && c03857_aef.b == c03857_aef3.b && c03857_aef.b == c03857_aef4.b && c03857_aef.aYu == c03857_aef2.aYu && c03857_aef.aYu == c03857_aef3.aYu && c03857_aef.aYu == c03857_aef4.aYu;
    }
}

