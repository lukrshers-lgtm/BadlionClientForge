/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C06312_zw;

public class C01796_JV
implements Cloneable {
    private C06312_zw.N07716_b anT;
    private C06312_zw.N07717_c anU;
    private C06312_zw.N07718_d anV;
    private C06312_zw.N07718_d anW;
    private boolean anX;

    public C01796_JV(C06312_zw.N07716_b n07716_b, C06312_zw.N07717_c n07717_c) {
        this(n07716_b, n07717_c, C06312_zw.N07718_d.HIDDEN);
    }

    public C01796_JV(C06312_zw.N07716_b n07716_b, C06312_zw.N07717_c n07717_c, C06312_zw.N07718_d n07718_d) {
        this(n07716_b, n07717_c, n07718_d, n07718_d);
    }

    public C01796_JV(C06312_zw.N07716_b n07716_b, C06312_zw.N07717_c n07717_c, C06312_zw.N07718_d n07718_d, C06312_zw.N07718_d n07718_d2) {
        this(n07716_b, n07717_c, n07718_d, n07718_d2, false);
    }

    public C01796_JV(C06312_zw.N07716_b n07716_b, C06312_zw.N07717_c n07717_c, C06312_zw.N07718_d n07718_d, C06312_zw.N07718_d n07718_d2, boolean bl) {
        this.anT = n07716_b;
        this.anU = n07717_c;
        this.anV = n07718_d;
        this.anW = n07718_d2;
        this.anX = bl;
    }

    public C06312_zw.N07716_b Ka() {
        return this.anT;
    }

    public C06312_zw.N07717_c Kb() {
        return this.anU;
    }

    public C06312_zw.N07718_d Bw() {
        return this.anV;
    }

    public C06312_zw.N07718_d Bx() {
        return this.anW;
    }

    public boolean Kc() {
        return this.anX;
    }

    public C01796_JV Kd() {
        return new C01796_JV(this.anT, this.anU, this.anV, this.anW, this.anX);
    }

    public /* synthetic */ Object clone() {
        return this.Kd();
    }
}

