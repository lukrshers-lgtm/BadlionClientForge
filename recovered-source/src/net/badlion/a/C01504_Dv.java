/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06310_zu;

public class C01504_Dv<T extends C01504_Dv<?>>
extends C01325_Ab<T> {
    private C06292_zc acI = C06292_zc.BOTTOM;

    public C01504_Dv() {
        this.Wg = false;
        this.a(C01856_Kc.MOUSE_HOVER, C01856_Kc.MOUSE_SCROLL);
    }

    @Override
    public void f(float f2, float f3, float f4, float f5) {
        if (this.Wj) {
            super.f(f2, f3, f4, f5);
        } else {
            this.tO = false;
            this.Wd = null;
            if (this.VZ != null) {
                this.VZ.tO = false;
                this.VZ.Wd = null;
            }
        }
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        if (bl) {
            return false;
        }
        return this.H(n, n2);
    }

    @Override
    public boolean aj(int n) {
        super.aj(n);
        int n2 = this.Bm();
        int n3 = this.Bn();
        return this.H(n2, n3);
    }

    public T ca(boolean bl) {
        if (!bl) {
            this.c(new C06234_yX(this.acI, 100L, 2));
            this.AY();
        }
        return (T)((C01504_Dv)super.bj(bl));
    }

    public void a(C06292_zc c06292_zc) {
        this.acI = c06292_zc;
    }

    @Override
    public /* synthetic */ C06310_zu bj(boolean bl) {
        return this.ca(bl);
    }
}

