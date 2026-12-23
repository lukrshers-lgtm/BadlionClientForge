/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C03785_adM;
import net.badlion.a.C05263_gG;
import net.badlion.a.C06310_zu;

public class C06304_zo<T extends C06304_zo<?>>
extends C01331_Ah<T> {
    private C01343_At.N02094_a VK;
    private C03785_adM<Integer, Integer, C06310_zu<?>> VL;
    private C06310_zu<?> VM = null;
    private boolean Hx = false;
    private int hn = 0;
    private int ho = 0;

    public C06304_zo(String string) {
        super(string);
        this.a(C01856_Kc.MOUSE_HOVER, C01856_Kc.MOUSE_CLICK, C01856_Kc.CURSOR_TYPE);
    }

    public C06304_zo<T> b(C01343_At.N02094_a n02094_a) {
        this.VK = n02094_a;
        return this;
    }

    public C06304_zo<T> a(C03785_adM<Integer, Integer, C06310_zu<?>> c03785_adM) {
        this.VL = c03785_adM;
        return this;
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (n3 == 0 && this.H(n, n2)) {
            if (this.VK != null) {
                this.VK.onClick();
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        if (bl) {
            this.Hx = false;
            this.sU();
            return false;
        }
        if (this.H(n, n2)) {
            this.Hx = true;
            this.hn = n;
            this.ho = n2;
        } else {
            this.Hx = false;
        }
        this.sU();
        return this.Hx;
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        return this.H(n, n2) ? C05263_gG.N06624_a.HAND : null;
    }

    private void sU() {
        if (this.VL == null) {
            return;
        }
        if (this.Hx) {
            if (this.VM == null) {
                this.VM = this.VL.apply(this.hn, this.ho);
                if (this.VM.getLayer() == 0) {
                    this.VM.aH(2);
                }
                this.y(this.VM);
                this.VM.k(this.Hv);
                this.Bl();
            }
            return;
        }
        if (this.VM != null) {
            this.VM.rE();
            this.x(this.VM);
            this.VM = null;
            this.Bl();
        }
    }
}

