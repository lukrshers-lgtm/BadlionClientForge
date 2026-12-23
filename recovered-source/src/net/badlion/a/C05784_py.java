/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01312_AO;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01656_Go;
import net.badlion.a.C01678_HJ;
import net.badlion.a.C01874_Ku;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02421_VK;
import net.badlion.a.C05125_db;
import net.badlion.a.C05734_pA;
import net.badlion.a.C05735_pB;
import net.badlion.a.C05736_pC;
import net.badlion.a.C05737_pD;
import net.badlion.a.C05738_pE;
import net.badlion.a.C05739_pF;
import net.badlion.a.C05740_pG;
import net.badlion.a.C05785_pz;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05784_py
extends C06223_yM
implements C05740_pG {
    private static final long Kk = 1000L;
    private C02421_VK Kl;
    private final C01656_Go<?> Km;
    private final C01518_EI<?> Kn;
    private C01325_Ab<?> JB;
    private C01678_HJ Ko;
    private long Kp;

    public C05784_py() {
        this.aN(true);
        this.aM(true);
        C06310_zu[] c06310_zuArray = new C06310_zu[4];
        c06310_zuArray[0] = new C01324_Aa(C01883_LC.b("Direct Connect", new Object[0]), new C06310_zu[0]).BU();
        c06310_zuArray[1] = ((C01325_Ab)new C01325_Ab().bT("direct-connect-menu-header-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Connect directly to a server", new Object[0])).bT("direct-connect-menu-header-text")});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        c06310_zuArray3[0] = new C01331_Ah(C01883_LC.b("Server Preview", new Object[0])).bT("direct-connect-menu-text-label");
        this.Km = new C01656_Go(null).b(this);
        c06310_zuArray3[1] = this.Km;
        c06310_zuArray2[0] = ((C06309_zt)new C06309_zt().bT("direct-connect-menu-preview-container")).d(c06310_zuArray3);
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        c06310_zuArray4[0] = new C01331_Ah(C01883_LC.b("Server Address", new Object[0])).bT("direct-connect-menu-text-label");
        this.Kn = (C01518_EI)new C01518_EI(new C05785_pz(this)).bT("direct-connect-menu-server-address-input-field");
        c06310_zuArray4[1] = this.Kn;
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("direct-connect-menu-server-address-container")).d(c06310_zuArray4);
        c06310_zuArray[2] = ((C01325_Ab)new C01325_Ab().bT("direct-connect-menu-main-container")).d(c06310_zuArray2);
        c06310_zuArray[3] = ((C01325_Ab)new C01325_Ab().bT("direct-connect-menu-footer-container")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Cancel", new Object[0])).bT("direct-connect-menu-footer-button")).f(new C05734_pA(this)), ((C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Join Server", new Object[0])).bT("direct-connect-menu-footer-button")).bT("direct-connect-menu-footer-join-button")).f(new C05735_pB(this))});
        this.JB = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("direct-connect-menu-container")).d(c06310_zuArray);
        this.Kn.Eg().cf(C05125_db.minecraft.getGameSettings().ahk());
        this.c(this.JB);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public void tick() {
        super.tick();
        this.Km.b(this.Kl);
        this.Km.ct(this.Kl.getServerName());
        this.Km.e(this.Kl.adg());
        this.Km.a(this.Kl.add(), this.Kl.ade());
        this.Km.cu(this.Kl.adh());
        this.Km.b(this.Kl.adj() ? -2L : this.Kl.adk(), this.Kl.getVersion());
        this.Km.d(this.Kl.adl(), this.Kl.adm());
        if (System.currentTimeMillis() - this.Kp >= 1000L) {
            C05125_db.jf.c(this.Kl);
        }
    }

    @Override
    public void a(C01656_Go<?> c01656_Go, boolean bl, int n, int n2) {
        if (this.Ko != null) {
            this.Ko.rE();
            this.getElements().remove(this.Ko);
            this.Ko = null;
        }
        if (c01656_Go != null) {
            this.Ko = (C01678_HJ)((C01678_HJ)new C01678_HJ(500, 800, new C05736_pC(this)).a(new C01874_Ku(n), new C01874_Ku(n2 + 10))).bT("right-click-right-margin");
            this.Ko.a(new C05737_pD(this, c01656_Go), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Connect", new Object[0])).bT("right-click-option-text")});
            boolean bl2 = false;
            for (C02421_VK c02421_VK : C05125_db.jf.adr()) {
                if (!c01656_Go.EX().Vz().equals(c02421_VK.Vz())) continue;
                bl2 = true;
                break;
            }
            if (bl2) {
                this.Ko.a(new C05738_pE(this, c01656_Go), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Edit", new Object[0])).bT("right-click-option-text")});
            } else {
                this.Ko.a(new C05739_pF(this, c01656_Go), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Add Server", new Object[0])).bT("right-click-option-text")});
            }
            this.p(this.Ko);
            this.Ko.k(this);
            this.Ko.Bl();
        }
    }

    static /* synthetic */ long a(C05784_py c05784_py, long l) {
        c05784_py.Kp = l;
        return c05784_py.Kp;
    }

    static /* synthetic */ C02421_VK a(C05784_py c05784_py, C02421_VK c02421_VK) {
        c05784_py.Kl = c02421_VK;
        return c05784_py.Kl;
    }

    static /* synthetic */ C01518_EI a(C05784_py c05784_py) {
        return c05784_py.Kn;
    }
}

