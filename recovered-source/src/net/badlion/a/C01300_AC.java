/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01301_AD;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05270_gN;
import net.badlion.clientcommon.util.C07040_co;

public class C01300_AC<T extends C01300_AC<?>>
extends C01348_Ay<T> {
    protected final C01328_Ae<?> CF;
    protected C07040_co<C05270_gN> YB;

    public C01300_AC(String string) {
        this("", string);
    }

    public C01300_AC(String string, String string2) {
        this(string, string2, new String[0]);
    }

    public C01300_AC(C05270_gN c05270_gN) {
        this(c05270_gN != null ? c05270_gN.nz() : null);
    }

    public C01300_AC(String string, C05270_gN c05270_gN) {
        this(string, c05270_gN != null ? c05270_gN.nz() : null);
    }

    public C01300_AC(String string, String string2, String ... stringArray) {
        this.bT("transparent-icon-button-btn");
        this.c(C01856_Kc.TICK);
        if (stringArray != null && stringArray.length > 0) {
            for (String string3 : stringArray) {
                this.bT(string3 + "-btn");
            }
        }
        this.CF = (C01328_Ae)new C01328_Ae(string2).bT("transparent-icon-button-btn-icon");
        ((C01300_AC)this.bT(string + "-btn")).y(this.CF);
        if (stringArray != null && stringArray.length > 0) {
            for (String string3 : stringArray) {
                this.CF.bT(string3 + "-btn-icon");
            }
        }
        ((C01328_Ae)((C01328_Ae)((C01328_Ae)this.CF.bT(string + "-btn-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH)).d(new C01301_AD(this));
    }

    public C01300_AC(String string, C05270_gN c05270_gN, String ... stringArray) {
        this(string, c05270_gN.nz(), stringArray);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.YB != null) {
            this.CF.a(this.YB.get());
        }
    }

    public C01328_Ae<?> Ca() {
        return this.CF;
    }

    public T b(C01328_Ae.N02077_a n02077_a) {
        ((C01328_Ae)this.CF.bx(true)).a(n02077_a);
        return (T)this;
    }

    public T h(C07040_co<C02797_aCO> c07040_co) {
        this.CF.d(c07040_co);
        return (T)this;
    }

    public T i(C07040_co<C05270_gN> c07040_co) {
        this.YB = c07040_co;
        return (T)this;
    }

    public T S(int n, int n2) {
        this.Ca().p(n, n2);
        return (T)this;
    }

    public T aJ(int n) {
        this.Ca().M(n);
        return (T)this;
    }

    public T aK(int n) {
        this.Ca().N(n);
        return (T)this;
    }

    public T as(float f2) {
        this.Ca().K(f2);
        return (T)this;
    }

    public T at(float f2) {
        this.Ca().L(f2);
        return (T)this;
    }
}

