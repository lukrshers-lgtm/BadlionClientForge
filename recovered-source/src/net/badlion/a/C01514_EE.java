/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01512_EC;
import net.badlion.a.C01515_EF;
import net.badlion.a.C01516_EG;
import net.badlion.a.C01517_EH;
import net.badlion.a.C01525_EP;
import net.badlion.a.C02524_XH;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C01514_EE<T extends C01514_EE<?>>
extends C01325_Ab<T> {
    private final C01512_EC aeP;
    private float aeQ = -3.4028235E38f;
    private float aeR = Float.MAX_VALUE;
    private float aeS = 1.0f;
    private int aeT = 2;

    public C01514_EE(double d2, C07049_cx<String> c07049_cx) {
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        this.aeP = (C01512_EC)new C01512_EC.N02272_a().b(C01525_EP.aff).v(new C01515_EF(this, c07049_cx)).DX().bT("transparent-input-field-input");
        c06310_zuArray[0] = this.aeP;
        c06310_zuArray[1] = ((C01312_AO)new C01312_AO("+").f(new C01516_EG(this))).bT("transparent-count-field-button");
        c06310_zuArray[2] = ((C01312_AO)new C01312_AO("-").f(new C01517_EH(this))).bT("transparent-count-field-button");
        ((C01514_EE)this.bT("transparent-input-field")).d(c06310_zuArray);
        this.aeP.cf(String.valueOf(d2));
    }

    private void aA(float f2) {
        try {
            float f3 = Float.parseFloat(this.aeP.DU());
            f3 = C02524_XH.c(f3 + f2, this.aeT);
            f3 = C02524_XH.v(f3, this.aeQ, this.aeR);
            this.aeP.cf(String.valueOf(f3));
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
    }

    public C01512_EC Eg() {
        return this.aeP;
    }

    public T aB(float f2) {
        this.aeR = f2;
        return (T)this;
    }

    public T aC(float f2) {
        this.aeQ = f2;
        return (T)this;
    }

    public T aD(float f2) {
        this.aeS = f2;
        return (T)this;
    }

    public T bj(int n) {
        this.aeT = n;
        return (T)this;
    }

    static /* synthetic */ float a(C01514_EE c01514_EE) {
        return c01514_EE.aeQ;
    }

    static /* synthetic */ C01512_EC b(C01514_EE c01514_EE) {
        return c01514_EE.aeP;
    }

    static /* synthetic */ float c(C01514_EE c01514_EE) {
        return c01514_EE.aeR;
    }

    static /* synthetic */ float d(C01514_EE c01514_EE) {
        return c01514_EE.aeS;
    }

    static /* synthetic */ void a(C01514_EE c01514_EE, float f2) {
        c01514_EE.aA(f2);
    }
}

