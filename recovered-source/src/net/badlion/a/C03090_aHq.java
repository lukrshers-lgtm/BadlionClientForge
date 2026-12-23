/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02848_aDM;
import net.badlion.a.C03087_aHn;
import net.badlion.a.C03088_aHo;
import net.badlion.a.C03089_aHp;
import net.badlion.a.C05125_db;

public class C03090_aHq
implements C03087_aHn {
    private final List<C03089_aHp> cAx = new ArrayList<C03089_aHp>();
    private final C03088_aHo cAy;
    private int cwe;
    private boolean cAz;
    private float cAA;
    private float cAB;
    private int cwf;
    private int cwg;
    private int cwh;
    private boolean cwi;
    private final C02848_aDM.N03782_b cAC;

    public C03090_aHq(C03088_aHo c03088_aHo, C02848_aDM.N03782_b n03782_b) {
        this.cAy = c03088_aHo;
        this.cAC = n03782_b;
    }

    public void init(boolean bl) {
        C03088_aHo c03088_aHo = this.cAy;
        int n = c03088_aHo.byh();
        int n2 = c03088_aHo.byg();
        this.cwe = n;
        this.cAB = (float)(n + this.cwe) / (float)n2;
        this.cAA = this.cAB - 0.001f;
        this.cwg = n;
        this.cwf = this.cwe;
        this.cwi = bl;
        this.byk();
    }

    public void ap(int n, int n2, int n3) {
        C03088_aHo c03088_aHo = this.cAy;
        int n4 = c03088_aHo.byh();
        int n5 = c03088_aHo.byg();
        this.cAB = (float)n4 / (float)n5;
        this.cAA = 0.0f;
        this.cwg = n2;
        this.cwf = n;
        this.cwh = n3;
        this.cwi = true;
        this.byk();
    }

    public void u(int n, boolean bl) {
        C03088_aHo c03088_aHo = this.cAy;
        int n2 = c03088_aHo.byh();
        int n3 = c03088_aHo.byg();
        this.cwe = n;
        this.cAB = (float)(n2 + this.cwe) / (float)n3;
        this.cAA = this.cAB - 0.001f;
        this.cwg = n2;
        this.cwf = this.cwe;
        this.cwi = bl;
        this.byk();
    }

    public void byk() {
        List<C03089_aHp> list = this.cAx;
        list.clear();
        C03088_aHo c03088_aHo = this.cAy;
        int n = c03088_aHo.byi();
        List<List<C03089_aHp>> list2 = c03088_aHo.byj();
        List<C03089_aHp> list3 = list2.get(0);
        for (int i = 0; i < n; ++i) {
            list.add(new C03089_aHp().a(list3.get(i)));
        }
    }

    public void dX(float f2) {
        float f3 = 20.0f;
        float f4 = this.cAA * (float)this.cAy.byg();
        float f5 = f4 < (float)this.cwf ? (float)this.cwf - f4 : (f4 > (float)this.cwg ? (float)this.cwg - f4 : 0.0f);
        f5 = Math.min(f3, Math.abs(f5));
        C05125_db.iW.A(f2 * (f3 - f5) / f3, 1.0f, 0.0f, 0.0f);
    }

    public boolean dY(float f2) {
        C03088_aHo c03088_aHo = this.cAy;
        int n = c03088_aHo.byh();
        int n2 = c03088_aHo.byg();
        float f3 = this.cAA;
        int n3 = this.cwh;
        int n4 = this.cwg + 1;
        float f4 = (float)this.cwg / (float)n2;
        if ((f2 = (float)((double)f2 / 1.5)) > 0.0f || !this.cAz && this.cAA > (float)n3 / (float)n2 && this.cAA < (float)(this.cwg + 2) / (float)n2) {
            if (!this.cAz && this.cAA > f4 && this.cAA < (float)(this.cwg + 2) / (float)n2) {
                this.cAA -= (float)(this.cwg - this.cwf + 1) / (float)n2;
            } else if (this.cAz && this.cAA > f4) {
                this.cAA -= f2 * 2.0f;
                if (this.cAA < 0.0f) {
                    this.cAA = 0.0f;
                }
                if (this.cAA < f4) {
                    this.cAz = false;
                }
            }
            this.cAA += Math.abs(f2);
            this.cAA %= this.cAB;
        } else if (f2 <= 0.0f) {
            if (this.cAA < (float)(n3 / 2) / (float)n2) {
                if (this.cAA + f2 > 0.0f) {
                    this.cAA += f2;
                    this.cAz = true;
                } else {
                    this.cAz = false;
                }
            } else if (this.cAA + -f2 < this.cAB) {
                if (this.cAA + -f2 > (float)(n3 + 1) / (float)n2 && this.cAA < (float)(n3 + 1) / (float)n2) {
                    this.cAA += (float)(n4 - n3 - 1) / (float)n2;
                }
                this.cAA -= f2;
                if (this.cAA >= this.cAB) {
                    this.cAA = this.cAB - 0.001f;
                }
                this.cAz = true;
            } else {
                this.cAz = false;
            }
        }
        int n5 = (int)(this.cAA * (float)n2);
        float f5 = this.cAA % (1.0f / (float)n2) * (float)n2;
        if (this.cAz && n5 == n3) {
            this.i(n3, n4, f5);
        } else {
            this.i(n5 % n, (n5 + 1) % n, f5);
        }
        return f3 != this.cAA;
    }

    @Override
    public boolean dW(float f2) {
        if (this.cwe == 0) {
            return this.dY(f2);
        }
        C03088_aHo c03088_aHo = this.cAy;
        int n = c03088_aHo.byh();
        if (n < 1) {
            return false;
        }
        int n2 = c03088_aHo.byg();
        float f3 = this.cAA;
        if (f2 < 0.0f) {
            if (this.cAA > this.cAB / 2.0f) {
                if (this.cAA + -f2 < this.cAB) {
                    this.cAA += -f2;
                }
                this.cAz = this.cAA + -f2 < this.cAB;
            } else {
                if (this.cAA + f2 > 0.0f) {
                    this.cAA += f2;
                }
                this.cAz = this.cAA + f2 > 0.0f;
            }
        } else if (f2 > 0.0f) {
            if (!this.cAz && this.cAA > (float)n / (float)n2) {
                if (this.cwi) {
                    if (this.cAA < (float)(n + this.cwe - 2) / (float)n2) {
                        this.cAA -= (float)(n - this.cwe) / (float)n2;
                    }
                } else {
                    this.cAA -= (float)n / (float)n2;
                }
            } else if (this.cAz && this.cAA > this.cAB / 2.0f) {
                this.cAA = this.cAB - this.cAA;
            }
            this.cAz = false;
            this.cAA += f2;
            this.cAA %= this.cAB;
        }
        int n3 = (int)Math.floor(this.cAA * (float)n2);
        float f4 = this.cAA * (float)n2 % 1.0f;
        int n4 = this.hX(n3) % n;
        int n5 = this.hX(n3 + 1) % n;
        this.i(n4, n5, f4);
        return f3 != this.cAA;
    }

    public void dZ(float f2) {
        int n = this.cAy.byh();
        if (n < 1) {
            return;
        }
        this.i(this.hX((int)f2), this.hX((int)f2 + 1) % n, f2 % 1.0f);
    }

    private void i(int n, int n2, float f2) {
        C03088_aHo c03088_aHo = this.cAy;
        List<C03089_aHp> list = this.cAx;
        int n3 = c03088_aHo.byi();
        List<List<C03089_aHp>> list2 = c03088_aHo.byj();
        for (int i = 0; i < n3; ++i) {
            C03089_aHp c03089_aHp = list2.get(n).get(i);
            C03089_aHp c03089_aHp2 = list2.get(n2).get(i);
            C03089_aHp.a(c03089_aHp, c03089_aHp2, f2, list.get(i));
        }
    }

    private int hX(int n) {
        int n2 = this.cAy.byh();
        if ((n %= n2 + this.cwe) >= n2) {
            n = this.cwi ? n2 + this.cwe - n : (n -= n2);
        }
        return n;
    }

    @Override
    public void byc() {
        this.cAA = 0.0f;
    }

    @Override
    public float bye() {
        return this.cAA;
    }

    public float byl() {
        return this.cAB;
    }

    @Override
    public List<C03089_aHp> byd() {
        return this.cAx;
    }

    public void hY(int n) {
        this.cwe = n;
    }

    public C02848_aDM.N03782_b bym() {
        return this.cAC;
    }

    public C03088_aHo byn() {
        return this.cAy;
    }
}

