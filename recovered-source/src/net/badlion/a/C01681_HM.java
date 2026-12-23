/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01340_Aq;
import net.badlion.a.C01343_At;
import net.badlion.a.C01678_HJ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01810_Jj;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05268_gL;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06312_zw;
import net.badlion.clientcommon.util.C06956_ap;

public class C01681_HM
extends C01340_Aq<C01681_HM> {
    protected final C01678_HJ Dw;
    protected C01343_At.N02094_a VK;
    protected boolean Hx = false;

    public C01681_HM(C01678_HJ c01678_HJ) {
        this.Dw = c01678_HJ;
        this.a(C01856_Kc.MOUSE_HOVER, C01856_Kc.CURSOR_TYPE, C01856_Kc.LOSE_FOCUS);
    }

    public void l(C01343_At.N02094_a n02094_a) {
        this.VK = n02094_a;
    }

    @Override
    public boolean H(int n, int n2) {
        return C06956_ap.b(n, n2, (double)this.x, this.y, (double)this.VV.width, this.height);
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        if (this.H(n, n2)) {
            return C05263_gG.N06624_a.HAND;
        }
        return null;
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        C05269_gM<?> c05269_gM = this.nv();
        C01809_Ji c01809_Ji = c05269_gM.oe();
        if (this.Hx) {
            float f2 = this.Dw.Gc().width;
            C06312_zw c06312_zw = this.Dw.Gc().Bj();
            if (c06312_zw != null && c06312_zw.Bz() != null) {
                C05268_gL c05268_gL = c06312_zw.Bz();
                C01810_Jj c01810_Jj = this.Dw.Gc().nv().nV();
                if (c05268_gL.nI() > c05268_gL.nH() || c01810_Jj.IP()) {
                    f2 -= c01810_Jj.nm().Kg() + c01810_Jj.nm().Kh() + 9.0f;
                }
            }
            if (c01809_Ji.IA()) {
                C05265_gI.c(this.x, this.y, f2, this.height, c01809_Ji.IC() ? c01809_Ji.IG() : 0.0f, c01809_Ji.IE() ? c01809_Ji.II() : 0.0f, c01809_Ji.ID() ? c01809_Ji.IH() : 0.0f, c01809_Ji.IF() ? c01809_Ji.IJ() : 0.0f, c05269_gM.oh());
            } else {
                C05265_gI.a(this.x, this.y, f2, this.height, c05269_gM.oh());
            }
        }
        this.a(c05269_gM.op(), c01809_Ji);
        super.a(c01739_IR);
    }

    @Override
    public void onClick() {
        if (this.VK != null) {
            this.VK.onClick();
        }
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        this.Hx = this.H(n, n2);
        return this.Hx;
    }

    @Override
    public void o(int n, int n2, int n3) {
        super.o(n, n2, n3);
        this.Hx = false;
    }
}

