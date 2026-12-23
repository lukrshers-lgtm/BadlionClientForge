/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01300_AC;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01461_DE;
import net.badlion.a.C01484_Db;
import net.badlion.a.C01496_Dn;
import net.badlion.a.C01497_Do;
import net.badlion.a.C01499_Dq;
import net.badlion.a.C01501_Ds;
import net.badlion.a.C01503_Du;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01740_IS;
import net.badlion.a.C01863_Kj;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06178_xU;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C01495_Dm
extends C01484_Db<C01739_IR, C01495_Dm> {
    private final C01740_IS acB;
    private final C06178_xU acC;

    public C01495_Dm(C06178_xU c06178_xU, C01740_IS c01740_IS, C07049_cx<C01739_IR> c07049_cx) {
        super(c01740_IS.HX(), c01740_IS.HX().getName(), c07049_cx);
        this.acB = c01740_IS;
        this.acC = c06178_xU;
        this.aco.bT("menu-style-dropdown-text");
    }

    @Override
    public void init() {
        this.Dv();
        this.nk().a(this.Bd(), this.Bg(), this, C01863_Kj.N02659_a.WIDTH);
        this.nl().a(this.Bd(), this.Bh(), this, C01863_Kj.N02659_a.HEIGHT);
        boolean bl = true;
        C06310_zu c06310_zu = null;
        for (C01739_IR c01739_IR : this.acB.HY()) {
            if (c01739_IR.Hx() && !C06178_xU.Sp) continue;
            boolean bl2 = C05125_db.eX() == c01739_IR.Hz() || !c01739_IR.Hx();
            c06310_zu = (C01461_DE)new C01461_DE<C01739_IR>(c01739_IR, new C01496_Dn(this, bl2)).s(this.nk().Ky(), this.nl().Ky());
            if (bl2 && c01739_IR.Hx()) {
                c06310_zu.d(new C06310_zu[]{new C01331_Ah(c01739_IR.getName()).bT("theme-manager-style-dropdown-text"), ((C01300_AC)((C06310_zu)((C01300_AC)((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vm).f(new C01497_Do(this, c01739_IR))).bT("theme-manager-style-dropdown-button")).ob()).b(C01328_Ae.N02077_a.HORIZONTAL)).aH(6)).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Rename", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.MOUSE_LEFT)), ((C01300_AC)((C06310_zu)((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vL).f(new C01499_Dq(this, c01739_IR))).bT("theme-manager-style-dropdown-button")).b(C01328_Ae.N02077_a.HORIZONTAL)).aH(6)).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Reset to Defaults", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.MOUSE_TOP)), ((C01300_AC)((C06310_zu)((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vk).f(new C01501_Ds(this, c01739_IR))).bT("theme-manager-style-dropdown-button")).b(C01328_Ae.N02077_a.HORIZONTAL)).aH(6)).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Delete", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.MOUSE_RIGHT))});
            } else {
                C02797_aCO c02797_aCO;
                C02797_aCO c02797_aCO2 = c02797_aCO = bl2 ? null : C02797_aCO.afV.brl();
                if (c02797_aCO != null) {
                    c02797_aCO.dL(0.45f);
                }
                c06310_zu.y(((C01331_Ah)new C01331_Ah(c01739_IR.getName()).bT("theme-manager-style-dropdown-text")).e(c02797_aCO == null ? null : new C01503_Du(this, c02797_aCO)));
                if (!bl2) {
                    String string = C05125_db.eX() ? C01883_LC.b("This style was created on a non-lite BLC version and is not supported in this version.", new Object[0]) : C01883_LC.b("This style was created on BLC Lite and is not supported in this version.", new Object[0]);
                    c06310_zu.y((C06310_zu<?>)new C01730_II(string, new String[0]).aH(6));
                }
            }
            if (bl) {
                c06310_zu.bT("dropdown-segment-top");
                bl = false;
            }
            this.a(c06310_zu);
        }
        if (c06310_zu != null) {
            c06310_zu.bT("dropdown-segment-bottom");
        }
        super.init();
    }

    static /* synthetic */ C06178_xU a(C01495_Dm c01495_Dm) {
        return c01495_Dm.acC;
    }

    static /* synthetic */ C01740_IS b(C01495_Dm c01495_Dm) {
        return c01495_Dm.acB;
    }
}

