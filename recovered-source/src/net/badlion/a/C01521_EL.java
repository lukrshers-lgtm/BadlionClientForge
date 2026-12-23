/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01307_AJ;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01343_At;
import net.badlion.a.C01512_EC;
import net.badlion.a.C01522_EM;
import net.badlion.a.C01531_EV;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C01521_EL<T extends C01521_EL<?>>
extends C01325_Ab<T> {
    private final C01512_EC afc;

    public C01521_EL() {
        this("");
    }

    public C01521_EL(String string) {
        this(string, "", null, null);
    }

    public C01521_EL(String string, String string2) {
        this(string, string2, null, null);
    }

    public C01521_EL(C07049_cx<String> c07049_cx) {
        this("", c07049_cx);
    }

    public C01521_EL(C07049_cx<String> c07049_cx, C07049_cx<String> c07049_cx2) {
        this("", "", c07049_cx, c07049_cx2);
    }

    public C01521_EL(String string, C07049_cx<String> c07049_cx) {
        this(string, "", c07049_cx);
    }

    public C01521_EL(String string, String string2, C07049_cx<String> c07049_cx) {
        this(string, string2, c07049_cx, null);
    }

    public C01521_EL(String string, String string2, C07049_cx<String> c07049_cx, C07049_cx<String> c07049_cx2) {
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        this.afc = (C01512_EC)new C01512_EC.N02272_a().cj(string).v(c07049_cx).w(c07049_cx2).b(C01531_EV.aff).DX().cf(string2).ce(true).bT("transparent-input-field-input");
        c06310_zuArray[0] = this.afc;
        c06310_zuArray[1] = ((C01307_AJ)((C01307_AJ)new C01307_AJ(C05272_gP.vP, C05272_gP.vQ, (C01343_At.N02094_a)new C01522_EM(this)).bT("transparent-password-field-menu-eye")).bx(true)).a(C01328_Ae.N02077_a.BOTH);
        ((C01521_EL)this.bT("transparent-input-field")).d(c06310_zuArray);
    }

    public C01521_EL<T> cm(String string) {
        this.afc.a(string, true, false);
        return this;
    }

    public C01512_EC Ej() {
        return this.afc;
    }

    static /* synthetic */ C01512_EC a(C01521_EL c01521_EL) {
        return c01521_EL.afc;
    }
}

