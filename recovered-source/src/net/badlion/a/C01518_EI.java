/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01512_EC;
import net.badlion.a.C01529_ET;
import net.badlion.a.C01531_EV;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07040_co;
import net.badlion.clientcommon.util.C07049_cx;

public class C01518_EI<T extends C01518_EI<?>>
extends C01325_Ab<T> {
    private final C01512_EC aeP;

    public C01518_EI() {
        this("");
    }

    public C01518_EI(String string) {
        this(string, "", null, null, null);
    }

    public C01518_EI(String string, C01529_ET c01529_ET) {
        this(string, "", null, null, c01529_ET);
    }

    public C01518_EI(String string, String string2) {
        this(string, string2, null, null, null);
    }

    public C01518_EI(C07049_cx<String> c07049_cx) {
        this("", c07049_cx);
    }

    public C01518_EI(C07049_cx<String> c07049_cx, C07049_cx<String> c07049_cx2) {
        this("", "", c07049_cx, c07049_cx2, null);
    }

    public C01518_EI(String string, C07049_cx<String> c07049_cx) {
        this(string, "", c07049_cx);
    }

    public C01518_EI(String string, String string2, C07049_cx<String> c07049_cx) {
        this(string, string2, c07049_cx, null, null);
    }

    public C01518_EI(String string, String string2, C07049_cx<String> c07049_cx, C07049_cx<String> c07049_cx2, C01529_ET c01529_ET) {
        this(string, string2, c07049_cx, c07049_cx2, null, c01529_ET);
    }

    public C01518_EI(String string, String string2, C07049_cx<String> c07049_cx, C07049_cx<String> c07049_cx2, C07049_cx<String> c07049_cx3, C01529_ET c01529_ET) {
        C01512_EC.N02272_a n02272_a = new C01512_EC.N02272_a().cj(string).v(c07049_cx).w(c07049_cx2).x(c07049_cx3);
        if (c01529_ET != null) {
            n02272_a.b(c01529_ET);
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.aeP = ((C01512_EC)n02272_a.DX().cf(string2).bT("transparent-input-field-input")).ce(C01531_EV.aff.equals(c01529_ET));
        c06310_zuArray[0] = this.aeP;
        ((C01518_EI)this.bT("transparent-input-field")).d(c06310_zuArray);
    }

    public C01512_EC Eg() {
        return this.aeP;
    }

    public T f(String ... stringArray) {
        this.aeP.c(stringArray);
        return (T)this;
    }

    public T n(C07040_co<Boolean> c07040_co) {
        this.aeP.m(c07040_co);
        return (T)this;
    }

    public T z(C07049_cx<String> c07049_cx) {
        this.aeP.q(c07049_cx);
        return (T)this;
    }

    public T A(C07049_cx<String> c07049_cx) {
        this.aeP.r(c07049_cx);
        return (T)this;
    }

    public T c(C01529_ET c01529_ET) {
        this.aeP.a(c01529_ET);
        return (T)this;
    }

    public T ck(String string) {
        this.aeP.cf(string);
        return (T)this;
    }

    public T bk(int n) {
        this.aeP.bf(n);
        return (T)this;
    }

    public T ch(boolean bl) {
        this.aeP.cf(bl);
        return (T)this;
    }

    public T ci(boolean bl) {
        this.aeP.cd(bl);
        return (T)this;
    }
}

