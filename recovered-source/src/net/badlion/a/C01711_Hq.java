/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01710_Hp;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01857_Kd;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03947_agP;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06027_uc;
import net.badlion.a.C06223_yM;

public class C01711_Hq
extends C01710_Hp<C01711_Hq> {
    private List<C03947_agP> ajg = new ArrayList<C03947_agP>();
    private boolean ajh = false;
    private int aji = -1;

    public C01711_Hq() {
        super(null, true);
        this.a(C01856_Kc.KEY_PRESS, C01856_Kc.MOUSE_CLICK, C01856_Kc.MOUSE_DOUBLE_CLICK);
    }

    @Override
    public void f(C01739_IR c01739_IR) {
        float f2;
        float f3 = this.width / this.aeR;
        float f4 = 10.0f;
        float f5 = this.y + this.height - f4 - 1.0f;
        C05125_db.iW.aea();
        C05125_db.iW.adU();
        for (Long object : C05125_db.getInstance().fC().ayl().aCj()) {
            float c03947_agP = (float)object.longValue() / 1000.0f;
            float c02797_aCO = this.x + c03947_agP * f3 - this.height / 2.0f;
            C05265_gI.a(c02797_aCO, this.y, this.height, this.height, C02797_aCO.afV, C05272_gP.xk);
        }
        int n = 0;
        for (C03947_agP c03947_agP : this.ajg) {
            C02797_aCO f10 = this.aji == n ? new C02797_aCO().dL(0.5f) : new C02797_aCO();
            f2 = (float)c03947_agP.getTime() / 1000.0f;
            if (f2 < this.aeR) {
                float f6 = this.x + f2 * f3 - f4 / 2.0f;
                C05265_gI.a(f6, f5, f4, f4, f10, C05272_gP.xj);
            }
            ++n;
        }
        if (this.aji >= 0 && this.aji < this.ajg.size() && this.ajh) {
            if (C05125_db.minecraft.cG(0)) {
                float f7 = C05125_db.minecraft.kY();
                C03947_agP c03947_agP = this.ajg.get(this.aji);
                float f8 = C02524_XH.v((f7 - this.x) / this.width, 0.0f, 1.0f);
                f2 = this.aeQ + (this.aeR - this.aeQ) * f8;
                c03947_agP.eW((int)(f2 * 1000.0f));
            } else {
                this.ajh = false;
            }
        }
    }

    @Override
    public boolean a(int n, int n2, int n3, C01857_Kd.N02652_a n02652_a) {
        if (n02652_a == C01857_Kd.N02652_a.PRESS || n02652_a == C01857_Kd.N02652_a.DRAG) {
            float f2 = 10.0f;
            int n4 = 0;
            for (C03947_agP c03947_agP : this.ajg) {
                float f3 = this.x + (float)c03947_agP.getTime() / 1000.0f / (this.aeR - this.aeQ) * this.width;
                float f4 = this.y + this.height - f2 - 1.0f;
                if (Math.abs(f3 - (float)n) < f2 && Math.abs(f4 - (float)n2) < f2) {
                    this.aji = n4;
                    this.ajh = n02652_a == C01857_Kd.N02652_a.DRAG;
                    return true;
                }
                ++n4;
            }
            this.aji = -1;
            this.ajh = false;
        }
        return super.a(n, n2, n3, n02652_a);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        return this.H(n, n2);
    }

    @Override
    public boolean n(int n, int n2, int n3) {
        float f2 = 10.0f;
        int n4 = 0;
        for (C03947_agP c03947_agP : this.ajg) {
            float f3 = this.x + (float)c03947_agP.getTime() / 1000.0f / (this.aeR - this.aeQ) * this.width;
            float f4 = this.y + this.height - f2 - 1.0f;
            if (Math.abs(f3 - (float)n) < f2 && Math.abs(f4 - (float)n2) < f2) {
                this.aji = n4;
                C05125_db.getInstance().fI().a((C06223_yM)new C06027_uc(this.ajg.get(this.aji)), true);
                return true;
            }
            ++n4;
        }
        return super.n(n, n2, n3);
    }

    @Override
    public boolean d(char c2, int n) {
        if (this.aji >= 0 && this.aji < this.ajg.size() && n == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_DELETE)) {
            this.ajg.remove(this.aji);
            this.aji = -1;
            this.ajh = false;
        }
        return super.d(c2, n);
    }

    public void q(List<C03947_agP> list) {
        this.ajg = list;
    }
}

