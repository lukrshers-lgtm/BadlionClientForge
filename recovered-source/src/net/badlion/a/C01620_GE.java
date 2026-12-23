/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01617_GB;
import net.badlion.a.C01621_GF;
import net.badlion.a.C01622_GG;
import net.badlion.a.C01623_GH;
import net.badlion.a.C01624_GI;
import net.badlion.a.C01625_GJ;
import net.badlion.a.C01666_Gy;
import net.badlion.a.C02524_XH;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C01620_GE
extends C01325_Ab<C01620_GE> {
    private final List<C01666_Gy> buttons = new ArrayList<C01666_Gy>();
    private final boolean aiq;
    private final int air;
    private int ais = 1;
    private int ait = 1;
    private C07049_cx<Integer> aiu;

    public C01620_GE(int n) {
        this(true, n);
    }

    public C01620_GE(boolean bl, int n) {
        this.aiq = bl;
        this.air = n;
        ((C01620_GE)((C01620_GE)((C01620_GE)this.bT("page-navigation")).d(new C06310_zu[]{new C01617_GB(C01617_GB.N02386_a.BACKWARDS).k(new C01624_GI(this)).o(new C01623_GH(this))})).l(this.bp(n))).d(new C06310_zu[]{new C01617_GB(C01617_GB.N02386_a.FORWARDS).k(new C01622_GG(this)).o(new C01621_GF(this))});
    }

    private List<C01666_Gy> bp(int n) {
        for (int i = 1; i <= n; ++i) {
            this.buttons.add(new C01666_Gy(i).G(new C01625_GJ(this)).cq(i == this.ais).cr(i > this.ait));
        }
        return this.buttons;
    }

    public void bq(int n) {
        int n2;
        boolean bl;
        this.ais = n = C02524_XH.O(n, 1, this.ait);
        int n3 = (int)Math.floor((float)this.air / 2.0f);
        boolean bl2 = this.aiq && this.air >= 5;
        boolean bl3 = bl = this.aiq && this.air >= 5;
        if (n <= n3 + 1) {
            n2 = 1;
            bl2 = false;
        } else if (n + this.air - n3 > this.ait) {
            n2 = this.ait - this.air + 1;
            bl = false;
        } else {
            n2 = n - n3;
        }
        int n4 = 1;
        for (C01666_Gy c01666_Gy : this.buttons) {
            int n5 = n2;
            if (bl2) {
                if (n4 == 2) {
                    n5 = -1;
                } else if (n4 == 1) {
                    n5 = 1;
                }
            }
            if (bl) {
                if (n4 == this.air - 1) {
                    n5 = -1;
                } else if (n4 == this.air) {
                    n5 = this.ait;
                }
            }
            c01666_Gy.bo(n5).cq(n5 == n).cr(n5 > this.ait);
            ++n2;
            ++n4;
        }
        if (this.aiu != null) {
            this.aiu.update(n);
        }
    }

    public C01620_GE br(int n) {
        this.ait = n;
        this.bq(this.ais);
        return this;
    }

    public C01620_GE H(C07049_cx<Integer> c07049_cx) {
        this.aiu = c07049_cx;
        return this;
    }

    public int Fk() {
        return this.ais;
    }

    public int Fl() {
        return this.ait;
    }

    static /* synthetic */ int a(C01620_GE c01620_GE) {
        return c01620_GE.ais;
    }

    static /* synthetic */ int b(C01620_GE c01620_GE) {
        return c01620_GE.ait;
    }
}

