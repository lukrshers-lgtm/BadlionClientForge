/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01299_AB;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05794_qH;
import net.badlion.a.C05999_uA;
import net.badlion.a.C06018_uT;
import net.badlion.a.C06048_ux;
import net.badlion.a.C06049_uy;
import net.badlion.a.C06050_uz;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C06047_uw
extends C05794_qH {
    private final String Pn;
    private final C06018_uT Po;
    private final C01518_EI<?> Bp;

    public C06047_uw(C06018_uT c06018_uT, String string) {
        this.Pn = string;
        this.Po = c06018_uT;
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("popup-menu-header")).d(new C06310_zu[]{new C01331_Ah(this.Pn).bT("popup-menu-header-title"), new C01299_AB("popup-menu").f(new C06048_ux(this))});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        c06310_zuArray2[0] = new C01331_Ah(C01883_LC.b("Profile Name:", new Object[0])).bT("popup-menu-label");
        this.Bp = (C01518_EI)new C01518_EI(C01883_LC.b("Name", new Object[0]), this.Pn).bT("popup-menu-input-field");
        c06310_zuArray2[1] = this.Bp;
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor")).d(c06310_zuArray2);
        c06310_zuArray[2] = ((C01325_Ab)new C01325_Ab().bT("popup-menu-footer")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.translate("Delete", new Object[0])).f(new C06049_uy(this))).c("popup-menu-btn", "popup-delete"), ((C01312_AO)new C01312_AO(C01883_LC.b("Close", new Object[0])).f(new C06050_uz(this))).bT("popup-menu-btn"), ((C01312_AO)new C01312_AO(C01883_LC.b("Update", new Object[0])).f(new C05999_uA(this))).c("popup-menu-btn", "popup-confirm")});
        Object t = ((C01325_Ab)new C01325_Ab().bT("popup-menu")).d(c06310_zuArray);
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    static /* synthetic */ String a(C06047_uw c06047_uw) {
        return c06047_uw.Pn;
    }

    static /* synthetic */ C06018_uT b(C06047_uw c06047_uw) {
        return c06047_uw.Po;
    }

    static /* synthetic */ C01518_EI c(C06047_uw c06047_uw) {
        return c06047_uw.Bp;
    }
}

