/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04495_aqh;
import net.badlion.a.C04496_aqi;

public class C04504_aqq
extends C04496_aqi {
    public C04504_aqq(C04495_aqh c04495_aqh) {
        super(c04495_aqh);
    }

    public int b(String string, int n, int n2, int n3, int n4) {
        boolean bl = this.bNT.D(n - 2, n2 - 2, n3 + 4, n4 + 4);
        int n5 = 0;
        if (this.aWs().mT() && bl) {
            if (this.aWe().bNZ) {
                this.bNT.f(n - 2, n2 - 2, n3 + 4, n4 + 4, this.aWu().panelBorderOut);
                this.bNT.f(n + n3, n2 - 1, 1, n4 + 1, this.aWu().panelBorderLeft);
                this.bNT.f(n - 1, n2 + n4, n3 + 2, 1, this.aWu().panelBorderLeft);
                this.bNT.f(n - 1, n2 - 1, n3 + 2, 1, this.aWu().panelBorderRight);
                this.bNT.f(n - 1, n2 - 1, 1, n4 + 2, this.aWu().panelBorderRight);
                this.bNT.f(n, n2, n3, n4, this.aWu().insetBackground);
            }
            n5 = 1;
        } else {
            this.bNT.z(n, n2, n3, n4);
        }
        if (string != null) {
            this.bNT.a(string, n + n3 / 2 + n5 - 1, n2 + n4 / 2 + n5 - 1, false, this.bNT.f(string, n3, n4));
        }
        return this.bNT.C(n - 2, n2 - 2, n3 + 4, n4 + 4);
    }

    public int a(String string, int n, int n2, int n3, int n4, int n5) {
        boolean bl = this.bNT.D(n - 2, n2 - 2, n3 + 4, n4 + 4);
        int n6 = 0;
        if (this.aWs().mT() && bl) {
            if (this.aWe().bNZ) {
                this.bNT.f(n - 2, n2 - 2, n3 + 4, n4 + 4, this.aWu().panelBorderOut);
                this.bNT.f(n + n3, n2 - 1, 1, n4 + 1, this.aWu().panelBorderLeft);
                this.bNT.f(n - 1, n2 + n4, n3 + 2, 1, this.aWu().panelBorderLeft);
                this.bNT.f(n - 1, n2 - 1, n3 + 2, 1, this.aWu().panelBorderRight);
                this.bNT.f(n - 1, n2 - 1, 1, n4 + 2, this.aWu().panelBorderRight);
                this.bNT.f(n, n2, n3, n4, this.aWu().insetBackground);
            }
            n6 = 1;
        } else {
            this.bNT.z(n, n2, n3, n4);
        }
        if (string != null) {
            float f2 = this.bNT.f(string, n3 - 2, n4);
            if (n5 < 2) {
                n5 = 2;
            }
            this.bNT.b(string, n + n5 + n6 - 1, (int)((float)(n2 + n4 / 2 + n6 - 2) - 2.0f * f2), false, f2);
        }
        return this.bNT.C(n - 2, n2 - 2, n3 + 4, n4 + 4);
    }
}

