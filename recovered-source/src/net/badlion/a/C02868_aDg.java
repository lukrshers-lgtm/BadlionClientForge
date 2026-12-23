/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02799_aCQ;
import net.badlion.a.C02800_aCR;
import net.badlion.a.C02801_aCS;
import net.badlion.a.C02802_aCT;
import net.badlion.a.C02848_aDM;
import net.badlion.a.C03090_aHq;
import net.badlion.a.C03093_aHt;

public final class C02868_aDg {
    private final C02848_aDM.N03783_c cuA;
    private final List<C03093_aHt<C03090_aHq>> cuB;
    public int cuC;
    private C02799_aCQ cuD;
    private C02801_aCS cuE;
    private C02800_aCR cuF;
    private C02802_aCT cuG;

    public C02868_aDg(C02848_aDM.N03783_c n03783_c) {
        this.cuA = n03783_c;
        this.cuB = new ArrayList<C03093_aHt<C03090_aHq>>(n03783_c.bve().size());
        for (int i = 0; i < n03783_c.bve().size(); ++i) {
            this.cuB.add(null);
        }
    }

    public void hS(int n) {
        this.cuC = C02524_XH.O(n, 0, this.cuA.bve().size() - 1);
    }

    public void free() {
        int n = this.cuB.size();
        for (int i = 0; i < n; ++i) {
            C03093_aHt<C03090_aHq> c03093_aHt = this.cuB.get(i);
            if (c03093_aHt == null) continue;
            this.cuB.set(i, null);
            c03093_aHt.free();
        }
    }

    public C03093_aHt<C03090_aHq> btV() {
        int n = this.cuC;
        C03093_aHt<C03090_aHq> c03093_aHt = this.cuB.get(n);
        if (c03093_aHt == null) {
            c03093_aHt = new C03093_aHt(this.cuA.hV(n));
            this.cuB.set(n, c03093_aHt);
            c03093_aHt.init(0);
        }
        return c03093_aHt;
    }

    public C03093_aHt<C03090_aHq> btW() {
        return this.cuB.get(this.cuC);
    }

    public C02799_aCQ btX() {
        C02799_aCQ c02799_aCQ = this.cuD;
        if (c02799_aCQ == null) {
            this.cuD = new C02799_aCQ();
            return this.cuD;
        }
        return c02799_aCQ;
    }

    public C02801_aCS btY() {
        C02801_aCS c02801_aCS = this.cuE;
        if (c02801_aCS == null) {
            this.cuE = new C02801_aCS();
            return this.cuE;
        }
        return c02801_aCS;
    }

    public C02800_aCR btZ() {
        C02800_aCR c02800_aCR = this.cuF;
        if (c02800_aCR == null) {
            this.cuF = new C02800_aCR();
            return this.cuF;
        }
        return c02800_aCR;
    }

    public C02802_aCT bua() {
        C02802_aCT c02802_aCT = this.cuG;
        if (c02802_aCT == null) {
            this.cuG = new C02802_aCT();
            return this.cuG;
        }
        return c02802_aCT;
    }
}

