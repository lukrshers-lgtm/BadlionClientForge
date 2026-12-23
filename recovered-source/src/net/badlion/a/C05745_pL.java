/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01299_AB;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01306_AI;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01627_GL;
import net.badlion.a.C01632_GQ;
import net.badlion.a.C01678_HJ;
import net.badlion.a.C01874_Ku;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02027_No;
import net.badlion.a.C02031_Ns;
import net.badlion.a.C02046_OG;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C03068_aHU;
import net.badlion.a.C03069_aHV;
import net.badlion.a.C03071_aHX;
import net.badlion.a.C03072_aHY;
import net.badlion.a.C03844_aeS;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05746_pM;
import net.badlion.a.C05747_pN;
import net.badlion.a.C05748_pO;
import net.badlion.a.C05749_pP;
import net.badlion.a.C05750_pQ;
import net.badlion.a.C05751_pR;
import net.badlion.a.C05753_pT;
import net.badlion.a.C05755_pV;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.main.Launch;

public class C05745_pL
extends C06223_yM {
    @C02752_aBW
    public static final String KJ = C01883_LC.b("Your Party", new Object[0]);
    private final C02046_OG kq = C05125_db.getInstance().fl();
    private final C06310_zu<?> AP;
    private final C01523_EN<?> BY;
    private final C06309_zt KK;
    private C01678_HJ KL;

    public C05745_pL() {
        this.aM(true);
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("party-menu-header")).d(new C06310_zu[]{new C01331_Ah(KJ).bT("party-menu-header-title"), new C01299_AB("party-menu").f(new C05746_pM(this))});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        this.BY = (C01523_EN)new C01523_EN(C01883_LC.b("Invite Player", new Object[0]), null).bT("party-menu-search-container-search");
        c06310_zuArray2[0] = this.BY;
        c06310_zuArray2[1] = new C01300_AC("party-menu-search-container-button", C05272_gP.wx).f(new C05747_pN(this));
        c06310_zuArray[1] = ((C01325_Ab)new C01325_Ab().bT("party-menu-search-container")).d(c06310_zuArray2);
        this.KK = (C06309_zt)new C06309_zt().bT("party-menu-parent-container");
        c06310_zuArray[2] = this.KK;
        this.AP = ((C01325_Ab)new C01325_Ab().bT("party-menu-container")).d(c06310_zuArray);
        this.vC();
        this.zy().v(this.AP);
        this.p(this.AP);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private void vC() {
        C03068_aHU c03068_aHU = this.kq.Rv();
        if (c03068_aHU == null) {
            this.vD();
            this.KK.y((C06310_zu<?>)new C01331_Ah(C01883_LC.b("You are currently not in a party!", new Object[0])).bT("party-menu-no-party"));
            return;
        }
        this.KK.d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Leader", new Object[0])).bT("party-menu-role-title"), new C01632_GQ(c03068_aHU.bzb(), false), new C01331_Ah(C01883_LC.b("Members", new Object[0])).bT("party-menu-role-title")});
        boolean bl = Launch.BADLION_UUID.equals(c03068_aHU.bzb().getUuid());
        for (C03071_aHX c03071_aHX : c03068_aHU.bzc().values()) {
            if (c03071_aHX.bzi() == C03072_aHY.LEADER) continue;
            this.KK.y(new C01632_GQ(c03071_aHX, bl));
        }
        this.vD();
        this.AP.y((C06310_zu<?>)((C01325_Ab)new C01325_Ab().bT("party-menu-footer-container")).d(new C06310_zu[]{new C01306_AI("party-menu-button", C05272_gP.wy, C01883_LC.b("Leave Party", new Object[0])).f(new C05748_pO(this))}));
        if (c03068_aHU.bzb().getUuid().equals(Launch.BADLION_UUID)) {
            this.AP.y((C06310_zu<?>)((C01325_Ab)new C01325_Ab().bT("party-menu-footer-container")).d(new C06310_zu[]{new C01306_AI("party-menu-button", C05272_gP.wB, C01883_LC.b("Disband Party", new Object[0])).f(new C05749_pP(this))}));
        }
    }

    private void vD() {
        if (this.kq.Ru().size() > 0) {
            this.KK.d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Pending Invites", new Object[0])).bT("party-menu-role-title")});
            for (C03069_aHV c03069_aHV : this.kq.Ru()) {
                this.KK.y(new C01627_GL(c03069_aHV, c03069_aHV.bzg().equals(Launch.BADLION_UUID)));
            }
        }
    }

    public void a(C03071_aHX c03071_aHX, int n, int n2) {
        if (this.KL != null) {
            this.KL.rE();
            this.getElements().remove(this.KL);
            this.KL = null;
        }
        if (c03071_aHX == null || c03071_aHX.getUuid().equals(Launch.BADLION_UUID)) {
            return;
        }
        C03068_aHU c03068_aHU = this.kq.Rv();
        if (c03068_aHU == null || !c03068_aHU.bzb().getUuid().equals(Launch.BADLION_UUID)) {
            return;
        }
        this.KL = (C01678_HJ)((C01678_HJ)new C01678_HJ(250, 400, new C05750_pQ(this)).a(new C01874_Ku(n), new C01874_Ku(n2 + 10))).bT("right-click-right-margin");
        this.KL.a(new C05751_pR(this, c03071_aHX), new C06310_zu[]{((C06309_zt)new C06309_zt().bT("party-menu-member-rc-anchor")).d(new C06310_zu[]{new C01328_Ae(C05272_gP.wA).bT("party-menu-member-rc-icon"), new C01331_Ah(C01883_LC.b("Kick Member", new Object[0])).bT("party-menu-member-rc-text")})});
        this.KL.FZ();
        this.KL.a(new C05753_pT(this, c03071_aHX), new C06310_zu[]{((C06309_zt)new C06309_zt().bT("party-menu-member-rc-anchor")).d(new C06310_zu[]{new C01328_Ae(C05272_gP.wz).bT("party-menu-member-rc-icon"), new C01331_Ah(C01883_LC.b("Make Leader", new Object[0])).bT("party-menu-member-rc-text")})});
        this.KL.FZ();
        C03844_aeS c03844_aeS = C05125_db.getInstance().getWrapper().getActiveModProfile().getTacticalMarkers();
        boolean bl = c03844_aeS.v(c03071_aHX.getUuid());
        this.KL.a(new C05755_pV(this, c03844_aeS, c03071_aHX), new C06310_zu[]{((C06309_zt)new C06309_zt().bT("party-menu-member-rc-anchor")).d(new C06310_zu[]{new C01328_Ae(C05272_gP.wA).bT("party-menu-member-rc-icon"), new C01331_Ah(bl ? C01883_LC.b("Unmute Pings", new Object[0]) : C01883_LC.b("Mute Pings", new Object[0])).bT("party-menu-member-rc-text")})});
        this.p(this.KL);
        this.KL.k(this);
        this.KL.Bl();
    }

    @Override
    protected void open() {
        super.open();
        C05125_db.getInstance().fn().a(C02027_No.CLIENT_OPEN_MENU, new C02031_Ns("Party").Qr());
    }

    static /* synthetic */ C01523_EN a(C05745_pL c05745_pL) {
        return c05745_pL.BY;
    }

    static /* synthetic */ C02046_OG b(C05745_pL c05745_pL) {
        return c05745_pL.kq;
    }
}

