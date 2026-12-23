/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03708_abp;
import net.badlion.a.C03883_afE;
import net.badlion.a.C03886_afH;

public class C03885_afG
extends C03883_afE {
    private transient float bbT;

    public C03885_afG() {
        super(null);
    }

    public C03885_afG(C03886_afH c03886_afH) {
        super(c03886_afH);
    }

    @Override
    public void l(int n, float f2) {
        for (int i = 0; i < n; ++i) {
            if (f2 < 0.0f) {
                this.bbT -= f2;
                continue;
            }
            this.bbT += f2;
        }
    }

    @Override
    public void axJ() {
        this.bbT = 0.0f;
    }

    @Override
    public float axK() {
        return this.bbT;
    }

    @Override
    public String a(C03708_abp.N04798_b n04798_b, boolean bl) {
        return n04798_b.cL(this.bbT);
    }
}

