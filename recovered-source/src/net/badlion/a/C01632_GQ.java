/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01300_AC;
import net.badlion.a.C01626_GK;
import net.badlion.a.C01633_GR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03071_aHX;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05745_pL;
import net.badlion.a.C06310_zu;

public class C01632_GQ
extends C01626_GK {
    private final C03071_aHX aiA;

    public C01632_GQ(C03071_aHX c03071_aHX, boolean bl) {
        super(c03071_aHX.getUuid(), c03071_aHX.getUsername(), new C02797_aCO(c03071_aHX.getColor()));
        this.aiA = c03071_aHX;
        this.a(new C01856_Kc[]{C01856_Kc.MOUSE_CLICK});
        if (bl) {
            this.adb.d(new C06310_zu[]{((C01300_AC)new C01300_AC(C05272_gP.vj).f(new C01633_GR(this))).bT("party-menu-invite-accept")});
        }
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (n3 == 1 && this.H(n, n2)) {
            ((C05745_pL)this.Hv).a(this.aiA, n, n2);
            return true;
        }
        return super.m(n, n2, n3);
    }

    static /* synthetic */ int a(C01632_GQ c01632_GQ) {
        return c01632_GQ.Bm();
    }

    static /* synthetic */ int b(C01632_GQ c01632_GQ) {
        return c01632_GQ.Bn();
    }
}

