/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;

public class C02500_Wk {
    public static final C02500_Wk aLK = new C02500_Wk().dP(true);
    public static final C02500_Wk aLL = new C02500_Wk().dP(false);
    public static final C02500_Wk aLM = new C02500_Wk().dN(true).q(770, 771, 1, 771);
    public static final C02500_Wk aLN = new C02500_Wk().dN(false);
    public static final C02500_Wk aLO = new C02500_Wk().dO(true);
    private boolean aLP;
    private int aLQ;
    private int aLR;
    private int aLS;
    private int aLT;
    private boolean aLU;
    private boolean aLV;
    private boolean aLW;
    private boolean aLX;
    private boolean aLY;
    private boolean aLZ;
    private int aMa;
    private boolean aMb;
    private boolean lighting;
    private boolean aMc = false;
    private boolean aMd = false;
    private boolean aMe = false;
    private boolean aMf = false;
    private boolean aMg = false;
    private boolean aMh = false;
    private boolean aMi = false;
    private boolean aMj = false;
    public boolean aMk;
    public int aMl;
    public int aMm;
    public int aMn;
    public int aMo;
    public boolean aMp;
    public boolean aMq;
    public boolean aMr;
    public boolean aMs;
    public boolean aMt;
    public boolean aMu;
    public int aMv;
    public boolean aMw;
    public boolean aMx;

    public C02500_Wk dN(boolean bl) {
        this.aLP = bl;
        this.aMc = true;
        return this;
    }

    public C02500_Wk q(int n, int n2, int n3, int n4) {
        this.aLQ = n;
        this.aLR = n2;
        this.aLS = n3;
        this.aLT = n4;
        this.aMd = true;
        return this;
    }

    public C02500_Wk dO(boolean bl) {
        this.aLU = bl;
        this.aMe = true;
        return this;
    }

    public C02500_Wk dP(boolean bl) {
        this.aLV = bl;
        this.aMf = true;
        return this;
    }

    public C02500_Wk c(boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        this.aLW = bl;
        this.aLX = bl2;
        this.aLY = bl3;
        this.aLZ = bl4;
        this.aMh = true;
        return this;
    }

    public C02500_Wk dl(int n) {
        this.aMa = n;
        this.aMg = true;
        return this;
    }

    public C02500_Wk dQ(boolean bl) {
        this.aMb = bl;
        this.aMi = true;
        return this;
    }

    public C02500_Wk dR(boolean bl) {
        this.lighting = bl;
        this.aMj = true;
        return this;
    }

    public boolean afh() {
        return this.aMc;
    }

    public boolean afi() {
        return this.aMd;
    }

    public boolean afj() {
        return this.aMe;
    }

    public boolean afk() {
        return this.aMf;
    }

    public boolean afl() {
        return this.aMh;
    }

    public boolean afm() {
        return this.aMg;
    }

    public boolean afn() {
        return this.aMi;
    }

    public boolean afo() {
        return this.aMj;
    }

    public void setup() {
        C05125_db.iW.a(this);
        if (this.aMc && this.aLP != this.aMk) {
            if (this.aLP) {
                C05125_db.iW.aea();
            } else {
                C05125_db.iW.aeb();
            }
        }
        if (this.aMd && (this.aLQ != this.aMl || this.aLR != this.aMm || this.aLS != this.aMn || this.aLT != this.aMo)) {
            C05125_db.iW.n(this.aLQ, this.aLR, this.aLS, this.aLT);
        }
        if (this.aMe && this.aLU != this.aMp) {
            C05125_db.iW.dM(this.aLU);
        }
        if (this.aMf && this.aLV != this.aMq) {
            if (this.aLV) {
                C05125_db.iW.adZ();
            } else {
                C05125_db.iW.adY();
            }
        }
        if (this.aMh && (this.aLW != this.aMr || this.aLX != this.aMs || this.aLY != this.aMt || this.aLZ != this.aMu)) {
            C05125_db.iW.b(this.aLW, this.aLX, this.aLY, this.aLZ);
        }
        if (this.aMg && this.aMa != this.aMv) {
            C05125_db.iW.dd(this.aMa);
        }
        if (this.aMi && this.aMb != this.aMw) {
            if (this.aMb) {
                C05125_db.iW.adU();
            } else {
                C05125_db.iW.adT();
            }
        }
        if (this.aMj && this.lighting != this.aMx) {
            if (this.lighting) {
                C05125_db.iW.adW();
            } else {
                C05125_db.iW.adX();
            }
        }
    }

    public void clear() {
        if (this.aMc && this.aLP != this.aMk) {
            if (this.aMk) {
                C05125_db.iW.aea();
            } else {
                C05125_db.iW.aeb();
            }
        }
        if (this.aMd && (this.aLQ != this.aMl || this.aLR != this.aMm || this.aLS != this.aMn || this.aLT != this.aMo)) {
            C05125_db.iW.n(this.aMl, this.aMm, this.aMn, this.aMo);
        }
        if (this.aMe && this.aLU != this.aMp) {
            C05125_db.iW.dM(this.aMp);
        }
        if (this.aMf && this.aLV != this.aMq) {
            if (this.aMq) {
                C05125_db.iW.adZ();
            } else {
                C05125_db.iW.adY();
            }
        }
        if (this.aMh && (this.aLW != this.aMr || this.aLX != this.aMs || this.aLY != this.aMt || this.aLZ != this.aMu)) {
            C05125_db.iW.b(this.aMr, this.aMs, this.aMt, this.aMu);
        }
        if (this.aMg && this.aMa != this.aMv) {
            C05125_db.iW.dd(this.aMv);
        }
        if (this.aMi && this.aMb != this.aMw) {
            if (this.aMw) {
                C05125_db.iW.adU();
            } else {
                C05125_db.iW.adT();
            }
        }
        if (this.aMj && this.lighting != this.aMx) {
            if (this.aMx) {
                C05125_db.iW.adW();
            } else {
                C05125_db.iW.adX();
            }
        }
    }
}

