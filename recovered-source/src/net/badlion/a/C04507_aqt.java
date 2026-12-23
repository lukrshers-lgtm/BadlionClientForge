/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04495_aqh;
import net.badlion.a.C04496_aqi;

public class C04507_aqt
extends C04496_aqi {
    public C04507_aqt(C04495_aqh c04495_aqh) {
        super(c04495_aqh);
    }

    public void z(int n, int n2, int n3, int n4) {
        if (this.aWe().bNZ) {
            this.bNT.f(n - 2, n2 - 2, n3 + 4, n4 + 4, this.aWu().panelBorderOut);
            this.bNT.f(n - 1, n2 - 1, n3 + 1, 1, this.aWu().panelBorderLeft);
            this.bNT.f(n - 1, n2 - 1, 1, n4 + 1, this.aWu().panelBorderLeft);
            this.bNT.f(n + n3, n2 - 1, 1, n4 + 1, this.aWu().panelBorderRight);
            this.bNT.f(n - 1, n2 + n4, n3 + 2, 1, this.aWu().panelBorderRight);
            this.bNT.f(n, n2, n3, n4, this.aWu().panelBackground);
        }
    }

    public void A(int n, int n2, int n3, int n4) {
        if (this.aWe().bNZ) {
            this.bNT.f(n - 1, n2 - 1, n3 + 2, n4 + 2, this.aWu().insetBackground);
            this.bNT.f(n - 1, n2 - 1, n3 + 2, 1, this.aWu().insetBorderLeft);
            this.bNT.f(n - 1, n2 - 1, 1, n4 + 2, this.aWu().insetBorderLeft);
            this.bNT.f(n + n3, n2 - 1, 1, n4 + 2, this.aWu().insetBorderRight);
            this.bNT.f(n - 1, n2 + n4, n3 + 2, 1, this.aWu().insetBorderRight);
        }
    }

    public void aj(int n, int n2, int n3) {
        if (this.aWe().bNZ) {
            this.bNT.f(n, n2, n3, 1, this.aWu().insetBorderLeft);
        }
    }
}

