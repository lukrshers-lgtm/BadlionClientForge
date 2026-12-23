/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01810_Jj;
import net.badlion.a.C01854_Ka;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01857_Kd;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03786_adN;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;
import net.badlion.clientcommon.util.C07028_cc;

public class C05268_gL
implements C01857_Kd {
    private static final C02797_aCO tm = new C02797_aCO(0);
    private static final C02797_aCO tn = new C02797_aCO(0x30000000);
    public static final int tp = 9;
    protected float hs;
    private float tq;
    private boolean tr = false;
    protected int ts;
    protected int tt = -1;
    public float tu;
    protected int tv = 30;
    protected int tw = 20;
    protected int tx = 20;
    protected int ty = 50;
    protected float tz = 0.0f;
    protected float tA = 0.0f;
    protected float tB;
    protected float tC;
    protected float tD;
    protected float tE;
    protected C01854_Ka tF;
    protected boolean tG;
    protected boolean tH;
    protected N06630_a tI = N06630_a.NONE;
    protected boolean tJ = false;
    private C03786_adN<N06630_a> tK;
    private long tL;
    protected final C06312_zw tM;
    protected N06631_b tN;
    protected boolean hidden = false;
    private boolean tO = false;

    public C05268_gL(C06312_zw c06312_zw, N06631_b n06631_b) {
        this.tM = c06312_zw;
        this.tN = n06631_b;
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        if (this.tO) {
            return;
        }
        if (this.tN == N06631_b.VERTICAL) {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.s(0.0f, 0.0f, 1.0f);
            C05269_gM<?> c05269_gM = this.tM.Bd().nv();
            C01810_Jj c01810_Jj = c05269_gM.nV();
            float f2 = c01810_Jj.nm().Kg();
            float f3 = c01810_Jj.IS() != null ? (float)c01810_Jj.IS().intValue() : 9.0f;
            float f4 = this.tu - f2 - f3;
            float f5 = this.tA - this.tz - c01810_Jj.nm().Ke() - c01810_Jj.nm().Kf();
            int n = this.tt - this.ts;
            if (n > 0 || c01810_Jj.IP()) {
                C05125_db.iW.adU();
                C05265_gI.b(f4, this.tz + c01810_Jj.nm().Ke(), f3, f5, 4.5f, c01810_Jj.HO());
                if (n > 0) {
                    float f6 = f5 * f5 / (float)this.tt;
                    float f7 = this.hs * (f5 - (f6 = this.f(f6, 32.0f, f5))) / (float)n + this.tz + c01810_Jj.nm().Ke();
                    if (f7 < this.tz) {
                        f7 = this.tz;
                    }
                    C05265_gI.b(f4, f7, f3, f6, 4.5f, c01810_Jj.IL() != null ? c01810_Jj.IL() : c01739_IR.HO());
                    this.tB = f7;
                    this.tC = f7 + f6;
                }
                C05265_gI.a(f4, this.tz + c01810_Jj.nm().Ke(), f3, f5, c01810_Jj.IO());
            }
            C05125_db.iW.s(0.0f, 0.0f, -1.0f);
        } else if (this.tN == N06631_b.HORIZONTAL_BAR) {
            int n;
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.s(0.0f, 0.0f, 1.0f);
            C05269_gM<?> c05269_gM = this.tM.Bd().nv();
            C01810_Jj c01810_Jj = c05269_gM.nV();
            float f8 = c01810_Jj.nm().Kg();
            float f9 = this.tM.x + c01810_Jj.nm().Ke();
            float f10 = this.tu - 9.0f - f8;
            float f11 = this.tA - c01810_Jj.nm().Ke() - c01810_Jj.nm().Kf();
            if (c05269_gM.nT().Bw() == C06312_zw.N07718_d.SCROLL) {
                f11 -= 9.0f + f8 + c01810_Jj.nm().Kh();
            }
            if ((n = this.tt - this.ts) > 0 || c01810_Jj.IP()) {
                C05125_db.iW.adU();
                C05265_gI.b(f9, f10, f11, 9.0f, 4.5f, c01810_Jj.HO());
                if (n > 0) {
                    float f12 = f11 * f11 / (float)this.tt;
                    float f13 = this.tM.x + this.hs * (f11 - (f12 = this.f(f12, 32.0f, f11))) / (float)n + this.tz + c01810_Jj.nm().Ke();
                    if (f13 < this.tM.x) {
                        f13 = this.tM.x;
                    }
                    C05265_gI.b(f13, f10, f12, 9.0f, 4.5f, c01739_IR.HO());
                    this.tD = f13;
                    this.tE = f13 + f12;
                }
                C05265_gI.a(f9, f10, f11, 9.0f, c01810_Jj.IO());
            }
            C05125_db.iW.s(0.0f, 0.0f, -1.0f);
        } else if (this.ts < this.tt) {
            C05125_db.iW.adU();
            C05125_db.iW.i(516, 0.0f);
            C05125_db.iW.dM(false);
            int n = 80;
            if (this.hs + (float)this.ts != (float)this.tt) {
                C05265_gI.a(this.tM.x + this.tM.width - (float)n, this.tM.y, (float)n, this.tM.height, tm, tm, tn, tn);
            }
            if (this.hs != 0.0f) {
                C05265_gI.a(this.tM.x, this.tM.y, (float)n, this.tM.height, tn, tn, tm, tm);
            }
            C05125_db.iW.dM(true);
        }
    }

    public void a(N06631_b n06631_b) {
        this.tN = n06631_b;
    }

    public boolean af(int n) {
        if (this.tO) {
            return false;
        }
        float f2 = 0.0f;
        if (n == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_PAGE_UP)) {
            f2 = -1.0f;
        } else if (n == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_PAGE_DOWN)) {
            f2 = 1.0f;
        }
        if (f2 != 0.0f) {
            this.tq = (int)(f2 * 0.75f * (this.tA - this.tz));
            this.tv = this.ty;
            this.tJ = false;
            return true;
        }
        return false;
    }

    public boolean l(int n, int n2, int n3) {
        if (this.tO) {
            return false;
        }
        if (this.tt < this.ts) {
            this.tq = 0.0f;
            return false;
        }
        if (n3 == 0 && this.F(n, n2)) {
            this.tr = true;
            return true;
        }
        return false;
    }

    public void nA() {
        this.c(true, true);
    }

    public void c(boolean bl, boolean bl2) {
        this.a(bl, bl2, C05125_db.minecraft.Vp());
    }

    public void a(boolean bl, boolean bl2, double d2) {
        if (this.tO) {
            return;
        }
        if (this.tt <= this.ts) {
            this.tq = 0.0f;
            return;
        }
        if (bl && this.tr) {
            if (C05125_db.minecraft.cG(0)) {
                float f2;
                float f3;
                float f4;
                C05269_gM<?> c05269_gM = this.tM.Bd().nv();
                C01810_Jj c01810_Jj = c05269_gM.nV();
                int n = C06227_yQ.aD(C05125_db.minecraft.kY());
                int n2 = C06227_yQ.aE(C05125_db.minecraft.UH() - C05125_db.minecraft.kZ());
                if (this.tN == N06631_b.VERTICAL) {
                    f4 = this.tz + c01810_Jj.nm().Ke();
                    f3 = this.tA - c01810_Jj.nm().Kf();
                    float f5 = (float)n2 - f4;
                    f2 = f5 / (f3 - f4);
                } else {
                    f4 = this.tz + c01810_Jj.nm().Kh();
                    f3 = this.tA + c01810_Jj.nm().Kg();
                    float f6 = (float)n - f4;
                    f2 = f6 / (f3 - f4);
                }
                f4 = (float)this.ts / (float)this.tt;
                f3 = f4 / 2.0f;
                f2 -= f3;
                f2 = C02524_XH.v(f2, 0.0f, 1.0f);
                this.tq = f2 * (float)this.tt - this.hs;
                this.tv = this.tx;
                this.tJ = false;
            } else {
                this.tr = false;
            }
            this.nE();
            return;
        }
        if (bl2 && d2 != 0.0) {
            if (d2 > 0.0) {
                if (this.tq > 0.0f) {
                    this.tq = 0.0f;
                }
            } else if (this.tq < 0.0f) {
                this.tq = 0.0f;
            }
            this.tq = (float)((double)this.tq - d2);
            this.tv = this.tw;
            this.tJ = false;
        }
        if (this.tK != null) {
            if (this.hs == 0.0f && d2 > 0.0) {
                this.tK.accept(N06630_a.START);
            } else if (this.hs >= (float)(this.tt - this.ts) && d2 < 0.0) {
                this.tK.accept(N06630_a.END);
            }
        }
    }

    public void k(float f2, float f3) {
        this.nK();
        long l = System.nanoTime();
        float f4 = (float)(l - this.tL) / 1000000.0f;
        this.tL = l;
        float f5 = this.tq * Math.min(1.0f, f4 * (1.0f / (float)this.tv));
        this.hs += f5;
        this.tq -= f5;
        this.nE();
        this.tz = f2;
        this.tA = f3;
    }

    protected boolean E(int n, int n2) {
        if (this.tN == N06631_b.VERTICAL) {
            float f2;
            C05269_gM<?> c05269_gM = this.tM.Bd().nv();
            C01810_Jj c01810_Jj = c05269_gM.nV();
            float f3 = c01810_Jj.nm().Kg();
            float f4 = this.tu - f3 - (f2 = 9.0f);
            return (float)n >= f4 && (float)n < f4 + f2 && (float)n2 >= this.tB && (float)n2 < this.tC;
        }
        if (this.tN == N06631_b.HORIZONTAL_BAR) {
            C05269_gM<?> c05269_gM = this.tM.Bd().nv();
            C01810_Jj c01810_Jj = c05269_gM.nV();
            float f5 = c01810_Jj.nm().Kg();
            float f6 = this.tu - 9.0f - f5;
            return (float)n >= this.tD && (float)n < this.tE && (float)n2 >= f6 && (float)n2 < f6 + 9.0f;
        }
        return false;
    }

    protected boolean F(int n, int n2) {
        if (this.tN == N06631_b.VERTICAL) {
            float f2;
            C05269_gM<?> c05269_gM = this.tM.Bd().nv();
            C01810_Jj c01810_Jj = c05269_gM.nV();
            float f3 = c01810_Jj.nm().Kg();
            float f4 = this.tu - f3 - (f2 = 9.0f);
            return (float)n >= f4 && (float)n < f4 + f2 && (float)n2 >= this.tz + c01810_Jj.nm().Ke() && (float)n2 < this.tA - c01810_Jj.nm().Kf();
        }
        if (this.tN == N06631_b.HORIZONTAL_BAR) {
            C05269_gM<?> c05269_gM = this.tM.Bd().nv();
            C01810_Jj c01810_Jj = c05269_gM.nV();
            float f5 = c01810_Jj.nm().Kg();
            float f6 = this.tM.x + c01810_Jj.nm().Ke();
            float f7 = this.tu - 9.0f - f5;
            float f8 = this.tA - c01810_Jj.nm().Ke() - c01810_Jj.nm().Kf();
            if (c05269_gM.nT().Bw() == C06312_zw.N07718_d.SCROLL) {
                f8 -= 9.0f + f5 + c01810_Jj.nm().Kh();
            }
            return (float)n >= f6 && (float)n < f6 + f8 && (float)n2 >= f7 && (float)n2 < f7 + 9.0f;
        }
        return false;
    }

    public float nB() {
        return this.tq;
    }

    public float nC() {
        if (this.tt > this.ts) {
            return this.hs;
        }
        return 0.0f;
    }

    public float nD() {
        return this.hs;
    }

    private void nE() {
        if (this.hs < 0.0f || this.tt < this.ts) {
            this.hs = 0.0f;
            this.tq = 0.0f;
        }
        if (this.tt > this.ts && this.hs > (float)(this.tt - this.ts)) {
            this.hs = this.tt - this.ts;
            this.tq = 0.0f;
        }
    }

    public void nF() {
        this.hs = this.tI != N06630_a.END ? 0.0f : (float)(this.tt - this.ts);
        this.tq = 0.0f;
        if (this.tI != N06630_a.NONE) {
            this.tJ = true;
        }
    }

    protected float f(float f2, float f3, float f4) {
        return f2 < f3 ? f3 : Math.min(f2, f4);
    }

    public void ag(int n) {
        this.ts = n;
    }

    public void ah(int n) {
        this.tt = n;
    }

    public boolean nG() {
        return this.tr;
    }

    public void y(float f2) {
        this.c(f2, true);
    }

    public void c(float f2, boolean bl) {
        this.hs = f2;
        if (bl) {
            this.nE();
        }
    }

    public void z(float f2) {
        this.tJ = false;
        this.tq = f2;
    }

    public void ai(int n) {
        this.tv = n;
    }

    public int nH() {
        return this.ts;
    }

    public int nI() {
        return this.tt;
    }

    public void a(N06630_a n06630_a) {
        this.tI = n06630_a;
        if (n06630_a != N06630_a.NONE) {
            this.tJ = true;
        }
    }

    public N06630_a nJ() {
        return this.tI;
    }

    private void nK() {
        if (this.tJ) {
            if (this.tI == N06630_a.START) {
                this.hs = 0.0f;
                this.tq = 0.0f;
            } else if (this.tI == N06630_a.END) {
                this.hs = this.tt - this.ts;
                this.tq = 0.0f;
            }
        } else if ((this.tI == N06630_a.START && this.hs == 0.0f || this.tI == N06630_a.END && this.hs >= (float)(this.tt - this.ts)) && this.tq == 0.0f) {
            this.tJ = true;
        }
    }

    public void a(C03786_adN<N06630_a> c03786_adN) {
        this.tK = c03786_adN;
    }

    public void f(float f2, float f3, float f4, float f5) {
        this.tO = false;
        if (this.tF != null) {
            this.tF.x1 = f2;
            this.tF.x2 = f4;
            this.tF.y1 = f3;
            this.tF.y2 = f5;
        } else {
            this.tF = new C01854_Ka(f2, f3, f4, f5);
        }
        this.tG = true;
    }

    public void nL() {
        this.tG = false;
        this.tF = null;
        this.tO = false;
    }

    public void setHidden(boolean bl) {
        this.hidden = bl;
    }

    public boolean nM() {
        return this.tt > this.ts;
    }

    public N06631_b nN() {
        return this.tN;
    }

    @Override
    public boolean a(C01856_Kc c01856_Kc) {
        return !this.hidden;
    }

    @Override
    public void c(C01739_IR c01739_IR) {
        if (this.tG) {
            C07028_cc.V((int)this.tF.x1, (int)this.tF.y1, (int)(this.tF.x2 - this.tF.x1), (int)(this.tF.y2 - this.tF.y1));
            this.tH = true;
        }
    }

    @Override
    public void nO() {
        if (this.tH) {
            this.tH = false;
            this.tG = false;
            C07028_cc.bCZ();
        }
    }

    @Override
    public void tick() {
    }

    @Override
    public void J(boolean bl) {
    }

    @Override
    public boolean a(int n, int n2, int n3, C01857_Kd.N02652_a n02652_a) {
        return false;
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        return false;
    }

    @Override
    public boolean n(int n, int n2, int n3) {
        return false;
    }

    @Override
    public void G(int n, int n2) {
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        return false;
    }

    @Override
    public boolean aj(int n) {
        return false;
    }

    @Override
    public boolean d(char c2, int n) {
        return false;
    }

    @Override
    public boolean e(char c2, int n) {
        return false;
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        return null;
    }

    @Override
    public C06310_zu<?> nP() {
        return null;
    }

    @Override
    public void o(int n, int n2, int n3) {
    }

    @Override
    public boolean H(int n, int n2) {
        return false;
    }

    @Override
    public void nQ() {
    }

    public void nR() {
        this.tO = true;
    }

    public static enum N06631_b {
        HORIZONTAL,
        HORIZONTAL_BAR,
        VERTICAL;

    }

    public static enum N06630_a {
        NONE,
        START,
        END;

    }
}

