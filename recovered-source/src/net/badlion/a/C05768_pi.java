/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01299_AB;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01531_EV;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05769_pj;
import net.badlion.a.C05770_pk;
import net.badlion.a.C05771_pl;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.C06793_dh;

public class C05768_pi
extends C05794_qH {
    private final C01518_EI<?> JN;
    private final C01518_EI<?> JO;
    private final C01518_EI<?> Cw;

    public C05768_pi() {
        String string = "";
        String string2 = "";
        String string3 = "";
        C06793_dh.N08332_a n08332_a = C05125_db.getInstance().getActiveModProfile().getTeamSpeak().bgw();
        if (n08332_a != null) {
            string = n08332_a.getAddress();
            string2 = n08332_a.getPassword();
            string3 = n08332_a.bgx();
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[5];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("popup-menu-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Connect", new Object[0])).bT("popup-menu-header-title"), new C01299_AB("popup-menu").f(new C05769_pj(this))});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        c06310_zuArray2[0] = new C01331_Ah(C01883_LC.b("Server Nickname or Address:", new Object[0])).bT("popup-menu-vertical-label");
        this.JN = (C01518_EI)((C01518_EI)((C06310_zu)new C01518_EI().ck(string)).bT("popup-menu-input-field")).bT("popup-account-input-field");
        c06310_zuArray2[1] = this.JN;
        c06310_zuArray[1] = ((C06309_zt)((C06309_zt)new C06309_zt().bT("popup-menu-anchor")).bT("popup-account-anchor")).d(c06310_zuArray2);
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        c06310_zuArray3[0] = new C01331_Ah(C01883_LC.b("Server password:", new Object[0])).bT("popup-menu-vertical-label");
        this.JO = (C01518_EI)((C01518_EI)((C06310_zu)new C01518_EI("", C01531_EV.aff).ck(string2)).bT("popup-menu-input-field")).bT("popup-account-input-field");
        c06310_zuArray3[1] = this.JO;
        c06310_zuArray[2] = ((C06309_zt)((C06309_zt)new C06309_zt().bT("popup-menu-anchor")).bT("popup-account-anchor")).d(c06310_zuArray3);
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        c06310_zuArray4[0] = new C01331_Ah(C01883_LC.b("Nickname:", new Object[0])).bT("popup-menu-vertical-label");
        this.Cw = (C01518_EI)((C01518_EI)((C06310_zu)new C01518_EI().ck(string3)).bT("popup-menu-input-field")).bT("popup-account-input-field");
        c06310_zuArray4[1] = this.Cw;
        c06310_zuArray[3] = ((C06309_zt)((C06309_zt)new C06309_zt().bT("popup-menu-anchor")).bT("popup-account-anchor")).d(c06310_zuArray4);
        c06310_zuArray[4] = ((C01325_Ab)new C01325_Ab().bT("popup-menu-footer")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Cancel", new Object[0])).f(new C05770_pk(this))).bT("popup-menu-btn"), ((C01312_AO)new C01312_AO(C01883_LC.b("Connect", new Object[0])).f(new C05771_pl(this))).bT("popup-menu-btn popup-confirm")});
        Object t = ((C01325_Ab)new C01325_Ab().bT("popup-menu")).d(c06310_zuArray);
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    static /* synthetic */ C01518_EI a(C05768_pi c05768_pi) {
        return c05768_pi.JN;
    }

    static /* synthetic */ C01518_EI b(C05768_pi c05768_pi) {
        return c05768_pi.JO;
    }

    static /* synthetic */ C01518_EI c(C05768_pi c05768_pi) {
        return c05768_pi.Cw;
    }
}

