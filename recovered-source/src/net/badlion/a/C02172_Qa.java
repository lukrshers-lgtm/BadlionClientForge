/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02173_Qb;
import net.badlion.a.C02393_Uj;

public class C02172_Qa {
    private final N03023_b aHh;
    private boolean aHi = false;
    private boolean aHj = false;
    private boolean aHk = false;
    private boolean aHl = false;
    private boolean aHm = false;
    private boolean aHn = false;

    public C02172_Qa(int n, int n2) {
        this(new N03022_a(n, n2, null));
    }

    public C02172_Qa(C02393_Uj c02393_Uj) {
        this.aHh = c02393_Uj instanceof N03023_b ? (N03023_b)c02393_Uj : new N03023_b(c02393_Uj);
    }

    public C02172_Qa Tz() {
        C02172_Qa c02172_Qa = new C02172_Qa(this.aHh);
        c02172_Qa.aHi = this.aHi;
        c02172_Qa.aHj = this.aHj;
        c02172_Qa.aHk = this.aHk;
        c02172_Qa.aHl = this.aHl;
        c02172_Qa.aHm = this.aHm;
        c02172_Qa.aHn = this.aHn;
        return c02172_Qa;
    }

    public int aL(int n, int n2) {
        int n3 = this.aHh.aL(n, n2);
        if (this.aHk) {
            n3 -= n / 2;
        }
        if (this.aHi) {
            n3 += n2 / 2;
        } else if (this.aHm) {
            n3 += n2;
        }
        return n3;
    }

    public int aM(int n, int n2) {
        int n3 = this.aHh.aM(n, n2);
        if (this.aHl) {
            n3 -= n / 2;
        }
        if (this.aHj) {
            n3 += n2 / 2;
        } else if (this.aHn) {
            n3 += n2;
        }
        return n3;
    }

    public C02172_Qa TA() {
        this.aHk = true;
        return this;
    }

    public C02172_Qa TB() {
        this.aHl = true;
        return this;
    }

    public C02172_Qa TC() {
        this.TA();
        this.TB();
        return this;
    }

    public C02172_Qa TD() {
        this.aHi = true;
        this.aHm = false;
        return this;
    }

    public C02172_Qa TE() {
        this.aHj = true;
        this.aHn = false;
        return this;
    }

    public C02172_Qa TF() {
        this.TD();
        this.TE();
        return this;
    }

    public C02172_Qa TG() {
        this.aHm = true;
        this.aHi = false;
        return this;
    }

    public C02172_Qa TH() {
        this.aHn = true;
        this.aHj = false;
        return this;
    }

    public void TI() {
        this.aHh.cA(0);
    }

    public N03023_b TJ() {
        return this.aHh;
    }

    public static class N03023_b
    implements C02393_Uj {
        private final C02393_Uj aHo;
        private int aHp = 0;

        public N03023_b(C02393_Uj c02393_Uj) {
            this.aHo = c02393_Uj;
        }

        @Override
        public int aL(int n, int n2) {
            return this.aHo.aL(n, n2);
        }

        @Override
        public int aM(int n, int n2) {
            return this.aHo.aM(n, n2) + this.TK();
        }

        public int TK() {
            return this.aHp;
        }

        public void cA(int n) {
            this.aHp = n;
        }
    }

    private static class N03022_a
    implements C02393_Uj {
        private final int x;
        private final int y;

        private N03022_a(int n, int n2) {
            this.x = n;
            this.y = n2;
        }

        @Override
        public int aL(int n, int n2) {
            return this.x;
        }

        @Override
        public int aM(int n, int n2) {
            return this.y;
        }

        /* synthetic */ N03022_a(int n, int n2, C02173_Qb c02173_Qb) {
            this(n, n2);
        }
    }
}

