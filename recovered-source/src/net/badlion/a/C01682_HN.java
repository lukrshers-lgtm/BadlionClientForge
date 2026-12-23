/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01678_HJ;
import net.badlion.a.C01681_HM;
import net.badlion.a.C01874_Ku;
import net.badlion.clientcommon.util.C06956_ap;

public class C01682_HN
extends C01681_HM {
    private final C01678_HJ ajQ;
    private boolean ajR = false;

    public C01682_HN(C01678_HJ c01678_HJ, C01678_HJ c01678_HJ2) {
        super(c01678_HJ);
        this.ajQ = c01678_HJ2;
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        super.d(n, n2, bl);
        if (!this.Hx && this.ajR) {
            this.Hx = this.ajQ.H(n, n2);
        }
        if (!this.Hx && this.ajR) {
            this.Hx = C06956_ap.b(n, n2, (double)this.VV.x, this.ajQ.y, (double)(this.ajQ.x - this.VV.x + 5.0f), this.ajQ.height);
        }
        this.Ge();
        return this.Hx;
    }

    @Override
    public boolean H(int n, int n2) {
        return C06956_ap.b(n, n2, (double)this.x, this.y, (double)this.VV.width, this.height);
    }

    @Override
    public void o(int n, int n2, int n3) {
        super.o(n, n2, n3);
        this.Ge();
    }

    private void Ge() {
        if (this.Hx && !this.ajR) {
            this.ajQ.aH(this.Wf + 1);
            this.ajQ.a(new C01874_Ku(this.VV.x + this.VV.width + 3.0f), new C01874_Ku(this.y));
            this.Hv.p(this.ajQ);
            this.ajQ.k(this.Hv);
            this.ajQ.Bl();
            this.ajR = true;
        }
        if (!this.Hx && this.ajR) {
            this.Hv.getElements().remove(this.ajQ);
            this.ajQ.rE();
            this.ajR = false;
        }
    }
}

