/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C01328_Ae;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02475_WL;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06018_uT;
import net.badlion.clientcommon.util.C06956_ap;
import net.badlion.clientcommon.util.C07040_co;
import org.apache.commons.lang3.mutable.MutableInt;

public class C01677_HI
extends C01328_Ae<C01677_HI> {
    private final boolean ajE;
    private final int index;
    private final MutableInt ajF;
    private final C02475_WL ajv;
    private boolean Hx = false;

    public C01677_HI(C07040_co<C02474_WK> c07040_co, int n, MutableInt mutableInt, C02475_WL c02475_WL) {
        super(c07040_co);
        this.ajE = n == -1;
        this.index = n;
        this.ajF = mutableInt;
        this.ajv = c02475_WL;
        this.a(C01856_Kc.MOUSE_HOVER, C01856_Kc.MOUSE_CLICK);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        C02797_aCO c02797_aCO = c01739_IR.HN();
        C02797_aCO c02797_aCO2 = new C02797_aCO();
        if (this.Hx) {
            C05265_gI.a(this.x, this.y, this.width, this.height, new C02797_aCO(Integer.MIN_VALUE));
            if (this.ajE) {
                C05265_gI.a(this.x, this.y, this.width, this.height, c02797_aCO, C05272_gP.vh);
            } else {
                C05265_gI.a(this.x - this.width / 4.0f, this.y, this.width, this.height, this.ad(this.Bm(), this.Bn()) ? c02797_aCO : c02797_aCO2, C05272_gP.vg);
                if (this.index > 0) {
                    C05265_gI.a(this.x + this.width / 2.0f, this.y, this.width / 2.0f, this.height / 2.0f, this.ae(this.Bm(), this.Bn()) ? c02797_aCO : c02797_aCO2, C05272_gP.vi);
                }
                if (this.index < this.ajF.intValue() - 1) {
                    C05265_gI.a(this.x + this.width / 2.0f, this.y + this.height / 2.0f, this.width / 2.0f, this.height / 2.0f, this.af(this.Bm(), this.Bn()) ? c02797_aCO : c02797_aCO2, C05272_gP.vj);
                }
            }
        }
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        if (bl) {
            this.Hx = false;
            return false;
        }
        this.Hx = this.H(n, n2);
        return this.Hx;
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (this.Hx && n3 == 0) {
            C06018_uT c06018_uT = (C06018_uT)this.Hv;
            if (this.ajE) {
                c06018_uT.a(this.ajv, 0);
            } else if (this.ad(n, n2)) {
                c06018_uT.a(this.ajv, -1);
            } else if (this.index != 0 && this.ae(n, n2)) {
                c06018_uT.b(this.ajv, this.index - 1);
            } else if (this.index < this.ajF.intValue() - 1 && this.af(n, n2)) {
                c06018_uT.b(this.ajv, this.index + 1);
            }
            return true;
        }
        return false;
    }

    private boolean ad(int n, int n2) {
        return C06956_ap.b(n, n2, (double)this.x, this.y, (double)(this.width / 2.0f), this.height);
    }

    private boolean ae(int n, int n2) {
        return C06956_ap.b(n, n2, (double)(this.x + this.width / 2.0f), this.y, (double)(this.width / 2.0f), this.height / 2.0f);
    }

    private boolean af(int n, int n2) {
        return C06956_ap.b(n, n2, (double)(this.x + this.width / 2.0f), this.y + this.height / 2.0f, (double)(this.width / 2.0f), this.height / 2.0f);
    }
}

