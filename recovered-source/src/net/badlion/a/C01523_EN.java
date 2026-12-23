/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01328_Ae;
import net.badlion.a.C01512_EC;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03370_aNE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C01523_EN<T extends C01523_EN<?>>
extends C06310_zu<T> {
    private final C01512_EC aeP;
    private float afe;
    private final C03370_aNE Yv = new C03370_aNE(0.0f, 10.0f);

    public C01523_EN() {
        this(C01883_LC.b("Search...", new Object[0]));
    }

    public C01523_EN(String string) {
        this(string, null);
    }

    public C01523_EN(C07049_cx<String> c07049_cx) {
        this(C01883_LC.b("Search...", new Object[0]), c07049_cx);
    }

    public C01523_EN(C07049_cx<String> c07049_cx, C07049_cx<String> c07049_cx2) {
        this(C01883_LC.b("Search...", new Object[0]), c07049_cx, c07049_cx2);
    }

    public C01523_EN(String string, C07049_cx<String> c07049_cx) {
        this(string, c07049_cx, null);
    }

    public C01523_EN(String string, C07049_cx<String> c07049_cx, boolean bl) {
        this(string, c07049_cx, null, null, bl);
    }

    public C01523_EN(String string, C07049_cx<String> c07049_cx, C07049_cx<String> c07049_cx2) {
        this(string, c07049_cx, c07049_cx2, null);
    }

    public C01523_EN(String string, C07049_cx<String> c07049_cx, C07049_cx<String> c07049_cx2, C07049_cx<String> c07049_cx3) {
        this(string, c07049_cx, c07049_cx2, c07049_cx3, false);
    }

    public C01523_EN(String string, C07049_cx<String> c07049_cx, C07049_cx<String> c07049_cx2, C07049_cx<String> c07049_cx3, boolean bl) {
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = !bl ? null : new C01328_Ae(C05272_gP.vr).bT("transparent-search-field-icon");
        this.aeP = (C01512_EC)new C01512_EC.N02272_a().cj(string).v(c07049_cx).w(c07049_cx2).x(c07049_cx3).DX().bT((C05125_db.eX() ? "lite-" : "") + "transparent-search-field-input");
        c06310_zuArray[1] = this.aeP;
        ((C01523_EN)this.bT("transparent-search-field")).d(c06310_zuArray);
        this.c(C01856_Kc.RENDER);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        this.Yv.update();
        C05269_gM<?> c05269_gM = this.nv();
        C01809_Ji c01809_Ji = c05269_gM.oe();
        C02797_aCO c02797_aCO = this.d(c05269_gM);
        if (c01809_Ji != null && c01809_Ji.IA()) {
            C05265_gI.b(this.x, this.y, this.width - this.afe, this.height, c01809_Ji.IB(), c02797_aCO);
        } else {
            C05265_gI.a(this.x, this.y, this.width - this.afe, this.height, c02797_aCO);
        }
        this.a(c05269_gM.op(), c01809_Ji);
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        boolean bl2 = bl ? false : this.H(n, n2);
        this.Yv.g(Float.valueOf(bl2 ? 1.0f : 0.0f));
        return bl2;
    }

    private C02797_aCO d(C05269_gM<?> c05269_gM) {
        C02797_aCO c02797_aCO;
        if (c05269_gM.oh() != null) {
            c02797_aCO = c05269_gM.getColor().c(c05269_gM.oh(), this.Yv.bHp().floatValue());
            c02797_aCO.dL(c02797_aCO.getAlpha());
        } else {
            c02797_aCO = c05269_gM.getColor();
        }
        return c02797_aCO;
    }

    public void Ek() {
        this.c(C01856_Kc.MOUSE_HOVER);
    }

    public C01512_EC Eg() {
        return this.aeP;
    }

    public C01523_EN<?> B(C07049_cx<String> c07049_cx) {
        this.aeP.q(c07049_cx);
        return this;
    }
}

