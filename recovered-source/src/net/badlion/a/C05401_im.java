/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01302_AE;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01474_DR;
import net.badlion.a.C01476_DT;
import net.badlion.a.C01479_DW;
import net.badlion.a.C01482_DZ;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01678_HJ;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01849_KV;
import net.badlion.a.C01874_Ku;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01890_LJ;
import net.badlion.a.C02027_No;
import net.badlion.a.C02031_Ns;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C02809_aCa;
import net.badlion.a.C02813_aCe;
import net.badlion.a.C03022_aGb;
import net.badlion.a.C03027_aGg;
import net.badlion.a.C03068_aHU;
import net.badlion.a.C04966_azb;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05367_iE;
import net.badlion.a.C05402_in;
import net.badlion.a.C05403_io;
import net.badlion.a.C05404_ip;
import net.badlion.a.C05745_pL;
import net.badlion.a.C05828_qp;
import net.badlion.a.C06110_wF;
import net.badlion.a.C06154_wx;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.main.Launch;

public class C05401_im
extends C06223_yM {
    @C02752_aBW
    public static final String AN = C01883_LC.b("Friends", new Object[0]);
    @C02752_aBW
    public static final String AO = C01883_LC.b("Friend Requests", new Object[0]);
    private final C01849_KV ko;
    private final C06310_zu<?> AP;
    private final C01482_DZ AQ;
    private final C01331_Ah<?> AR;
    private final C01312_AO<?> AS;
    private final C01312_AO<?> AT;
    private final C01474_DR AU;
    private final C01474_DR AV;
    private final C06285_zV AW;
    private final C06309_zt AX;
    private final C06309_zt AY;
    private C01678_HJ AZ;
    private N06769_a Ba = N06769_a.FRIENDS;

    public C05401_im() {
        this.ko = C05125_db.getInstance().eZ();
        C06310_zu[] c06310_zuArray = new C06310_zu[4];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        this.AQ = (C01482_DZ)new C01482_DZ(this.ko.LD().Fm(), this.ko.LD().bxp().getIconColor()).bT("friends-menu-avatar-player-head");
        c06310_zuArray3[0] = this.AQ;
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        c06310_zuArray4[0] = new C01331_Ah(Launch.BADLION_USERNAME).bT("friends-menu-avatar-username");
        C06310_zu[] c06310_zuArray5 = new C06310_zu[2];
        this.AR = (C01331_Ah)((C01331_Ah)new C01331_Ah(this.ko.LD().bxp().toString()).bT("friends-menu-avatar-online-status")).a(new C01813_Jm(this.ko.LD().bxp().getTextColor()));
        c06310_zuArray5[0] = this.AR;
        c06310_zuArray5[1] = new C01302_AE("friends-menu-avatar-online", C05272_gP.vj, C01849_KV.aqI, new C05402_in(this));
        c06310_zuArray4[1] = ((C06309_zt)new C06309_zt().bT("friends-menu-avatar-status")).d(c06310_zuArray5);
        c06310_zuArray3[1] = ((C06309_zt)new C06309_zt().bT("friends-menu-avatar-container-info")).d(c06310_zuArray4);
        c06310_zuArray2[0] = ((C06309_zt)new C06309_zt().bT("friends-menu-avatar-container")).d(c06310_zuArray3);
        c06310_zuArray2[1] = new C01299_AB("friends-menu").f(this::close);
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("friends-menu-header")).d(c06310_zuArray2);
        C06310_zu[] c06310_zuArray6 = new C06310_zu[2];
        this.AS = (C01312_AO)((C01312_AO)new C01312_AO("friends-menu-submenu", AN).f(() -> this.a(N06769_a.FRIENDS))).bT("tab-active");
        c06310_zuArray6[0] = this.AS;
        this.AT = (C01312_AO)new C01312_AO("friends-menu-submenu", this.po()).f(() -> this.a(N06769_a.REQUESTS));
        c06310_zuArray6[1] = this.AT;
        c06310_zuArray[1] = ((C01325_Ab)new C01325_Ab().bT("friends-menu-submenu-container")).d(c06310_zuArray6);
        C06310_zu[] c06310_zuArray7 = new C06310_zu[5];
        c06310_zuArray7[0] = new C01523_EN(new C05403_io(this)).bT("friends-menu-search-container-search");
        c06310_zuArray7[1] = ((C01300_AC)new C01300_AC("friends-menu-search-container-button", C05272_gP.wv).f(() -> {
            C05828_qp c05828_qp = new C05828_qp(C01883_LC.b("Add Friend", new Object[0]), C01883_LC.b("BLC Username:", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C01883_LC.b("Add", new Object[0]), new C05404_ip(this));
            C05125_db.getInstance().fI().a((C06223_yM)c05828_qp, true);
        })).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Add friend", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN));
        c06310_zuArray7[2] = ((C01300_AC)new C01300_AC("friends-menu-search-container-button", C05272_gP.yB).f(() -> {
            C05125_db.getInstance().fI().zW();
            C05125_db.getInstance().fI().k(C05745_pL.class);
        })).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Open Party Menu", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN));
        c06310_zuArray7[3] = ((C01300_AC)new C01300_AC("friends-menu-search-container-button", C05272_gP.wf).f(C04966_azb.bnB()::bnh)).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Open Voice Mod", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN));
        c06310_zuArray7[4] = ((C01300_AC)new C01300_AC("friends-menu-search-container-button", C05272_gP.vv).f(() -> {
            C05125_db.getInstance().fI().zW();
            C06154_wx c06154_wx = (C06154_wx)C05125_db.getInstance().fI().k(C06154_wx.rb());
            c06154_wx.g(C05401_im.class);
            c06154_wx.b(C06110_wF.FRIENDS);
        })).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Friend Settings", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN));
        c06310_zuArray[2] = ((C01325_Ab)new C01325_Ab().bT("friends-menu-search-container")).d(c06310_zuArray7);
        C06310_zu[] c06310_zuArray8 = new C06310_zu[3];
        this.AU = new C01474_DR(this, C01883_LC.b("Favorites", new Object[0]), this.ko, true);
        c06310_zuArray8[0] = this.AU;
        c06310_zuArray8[1] = new C01427_CX().bT("friends-menu-friends-container-divider");
        this.AV = new C01474_DR(this, AN, this.ko, false);
        c06310_zuArray8[2] = this.AV;
        this.AX = (C06309_zt)((C06309_zt)new C06309_zt().bT("friends-menu-friends-parent-container")).d(c06310_zuArray8);
        c06310_zuArray[3] = this.AX;
        this.AP = ((C01325_Ab)new C01325_Ab().bT("friends-menu-container")).d(c06310_zuArray);
        C06310_zu[] c06310_zuArray9 = new C06310_zu[1];
        this.AW = ((C06285_zV)new C06285_zV().bT("friends-menu-friends-request-search-container")).n((Collection<C06285_zV.N07683_a>)this.pq());
        c06310_zuArray9[0] = this.AW;
        this.AY = (C06309_zt)((C06309_zt)new C06309_zt().bT("friends-menu-friends-parent-container")).d(c06310_zuArray9);
        this.zy().be(true).v(this.AP);
        this.p(this.AP);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.a(new C06234_yX(C06292_zc.RIGHT, 100L));
    }

    private void pn() {
        this.AQ.m(this.ko.LD().bxp().getIconColor());
        this.AR.a(new C01813_Jm(this.ko.LD().bxp().getTextColor()));
        this.AR.ca(this.ko.LD().bxp().toString());
        this.AR.Bd().Bl();
    }

    private String po() {
        List<C03027_aGg> list = this.ko.LF();
        int n = 0;
        for (C03027_aGg c03027_aGg : list) {
            if (!c03027_aGg.bxw()) continue;
            ++n;
        }
        String string = n > 99 ? "99+" : String.valueOf(n);
        return C01883_LC.b("Requests ({0})", string);
    }

    public void pp() {
        this.Ba = N06769_a.REQUESTS;
        this.AP.getChildren().remove(this.AX);
        this.AX.rE();
        this.AP.getChildren().add(this.AY);
        this.AY.k(this);
        this.AP.Bl();
    }

    private List<C06285_zV.N07683_a> pq() {
        ArrayList<C06285_zV.N07683_a> arrayList = new ArrayList<C06285_zV.N07683_a>();
        for (C03027_aGg c03027_aGg : this.ko.LF()) {
            arrayList.add(new C06285_zV.N07683_a(c03027_aGg.getUsername(), new C01479_DW(this, c03027_aGg)));
        }
        return arrayList;
    }

    public void pr() {
        if (this.Ba == N06769_a.FRIENDS) {
            this.AU.refresh();
            this.AV.refresh();
            this.AX.Bl();
        }
    }

    public void ps() {
        if (this.Ba == N06769_a.REQUESTS) {
            this.AW.BN();
            this.AW.n((Collection<C06285_zV.N07683_a>)this.pq());
            this.AW.Bl();
            this.AT.setLabel(this.po());
        }
    }

    public void a(C03027_aGg c03027_aGg, int n, int n2) {
        if (this.AZ != null) {
            this.AZ.rE();
            this.getElements().remove(this.AZ);
            this.AZ = null;
        }
        if (c03027_aGg != null) {
            this.AZ = (C01678_HJ)((C01678_HJ)new C01678_HJ(250, 400, () -> this.a((C03022_aGb)null, 0, 0)).a(new C01874_Ku(n), new C01874_Ku(n2 + 10))).bT("right-click-right-margin");
            this.AZ.a(() -> C05125_db.getInstance().eZ().c(c03027_aGg), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Accept", new Object[0])).bT("right-click-option-text")});
            this.AZ.FZ();
            this.AZ.a(() -> C05125_db.getInstance().eZ().d(c03027_aGg), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Deny", new Object[0])).bT("right-click-option-text")});
            this.p(this.AZ);
            this.AZ.k(this);
            this.AZ.Bl();
        }
    }

    private void a(N06769_a n06769_a) {
        if (this.Ba == n06769_a) {
            return;
        }
        this.Ba = n06769_a;
        if (this.Ba == N06769_a.FRIENDS) {
            this.AP.getChildren().remove(this.AY);
            this.AY.rE();
            this.AP.getChildren().add(this.AX);
            this.AX.k(this);
            this.AP.Bl();
            this.AS.bT("tab-active");
            this.AT.bU("tab-active");
        } else {
            this.AP.getChildren().remove(this.AX);
            this.AX.rE();
            this.AP.getChildren().add(this.AY);
            this.AY.k(this);
            this.AP.Bl();
            this.AS.bU("tab-active");
            this.AT.bT("tab-active");
        }
    }

    public C01476_DT a(C03022_aGb c03022_aGb) {
        if (C05125_db.eX()) {
            return new C01476_DT("lite", this, c03022_aGb);
        }
        return new C01476_DT(this, c03022_aGb);
    }

    public void b(C03022_aGb c03022_aGb) {
        C01890_LJ c01890_LJ = C05125_db.jF;
        boolean bl = c01890_LJ.MI() != C02809_aCa.BLC_DM;
        boolean bl2 = true;
        c01890_LJ.b(C02809_aCa.BLC_DM);
        C02813_aCe c02813_aCe = c01890_LJ.i(c03022_aGb.getUuid());
        if (c02813_aCe == null) {
            if (!c01890_LJ.a(c03022_aGb.getUsername(), c03022_aGb.getUuid())) {
                return;
            }
            bl = true;
        } else if (c02813_aCe.isSelected()) {
            bl2 = false;
        } else {
            c02813_aCe.setHidden(false);
            bl = true;
            C02809_aCa.BLC_DM.setSelectedChat(c02813_aCe);
            c01890_LJ.c(c02813_aCe);
        }
        C06227_yQ c06227_yQ = C05125_db.getInstance().fI();
        C05367_iE c05367_iE = c06227_yQ.r(C05367_iE.class);
        if (c05367_iE == null) {
            c06227_yQ.k(C05367_iE.class);
        } else {
            C05367_iE c05367_iE2 = c05367_iE;
            if (bl) {
                c05367_iE2.pE();
            }
            if (bl || bl2) {
                c05367_iE2.pF();
            }
        }
    }

    public void a(C03022_aGb c03022_aGb, int n, int n2) {
        if (this.AZ != null) {
            this.AZ.rE();
            this.getElements().remove(this.AZ);
            this.AZ = null;
        }
        if (c03022_aGb != null) {
            this.AZ = (C01678_HJ)((C01678_HJ)new C01678_HJ(250, 400, () -> this.a((C03022_aGb)null, 0, 0)).a(new C01874_Ku(n), new C01874_Ku(n2 + 10))).bT("right-click-right-margin");
            this.AZ.a(() -> this.b(c03022_aGb), new C06310_zu[]{((C06309_zt)new C06309_zt().bT("friends-menu-friends-rc-anchor")).d(new C06310_zu[]{new C01328_Ae(C05272_gP.vw).bT("friends-menu-friends-rc-send"), new C01331_Ah(C01883_LC.b("Send Message", new Object[0])).bT("friends-menu-friends-rc-text")})});
            this.AZ.FZ();
            boolean bl = c03022_aGb.isFavorite();
            this.AZ.a(() -> C05125_db.getInstance().eZ().n(c03022_aGb), new C06310_zu[]{((C06309_zt)new C06309_zt().bT("friends-menu-friends-rc-anchor")).d(new C06310_zu[]{new C01328_Ae(bl ? C05272_gP.vy : C05272_gP.vx).bT("friends-menu-friends-rc-fav"), new C01331_Ah(bl ? C01883_LC.b("Unfavorite", new Object[0]) : C01883_LC.b("Favorite", new Object[0])).bT("friends-menu-friends-rc-text")})});
            C03068_aHU c03068_aHU = C05125_db.getInstance().fl().Rv();
            if (c03068_aHU == null || c03068_aHU.bzb().getUuid().equals(Launch.BADLION_UUID) && c03068_aHU.O(c03022_aGb.getUuid()) == null) {
                this.AZ.FZ();
                this.AZ.a(() -> C05125_db.jp.l(() -> C05125_db.getInstance().fl().Ry().l(c03022_aGb.getUuid())), new C06310_zu[]{((C06309_zt)new C06309_zt().bT("friends-menu-friends-rc-anchor")).d(new C06310_zu[]{new C01328_Ae(C05272_gP.wx).bT("friends-menu-friends-rc-fav"), new C01331_Ah(C01883_LC.b("Invite to Party", new Object[0])).bT("friends-menu-friends-rc-text")})});
            } else if (c03068_aHU.bzb().getUuid().equals(Launch.BADLION_UUID) && c03068_aHU.O(c03022_aGb.getUuid()) != null) {
                this.AZ.FZ();
                this.AZ.a(() -> C05125_db.jp.l(() -> C05125_db.getInstance().fl().Ry().m(c03022_aGb.getUuid())), new C06310_zu[]{((C06309_zt)new C06309_zt().bT("friends-menu-friends-rc-anchor")).d(new C06310_zu[]{new C01328_Ae(C05272_gP.wA).bT("friends-menu-friends-rc-remove"), new C01331_Ah(C01883_LC.b("Kick from party", new Object[0])).bT("friends-menu-friends-rc-text")})});
            }
            if (c03022_aGb.getServer() != null && !c03022_aGb.getServer().isEmpty()) {
                this.AZ.FZ();
                this.AZ.a(() -> {
                    String string = c03022_aGb.getServer();
                    if (string != null && !string.isEmpty()) {
                        C05125_db.minecraft.k(C05125_db.jd.abQ().a(C05125_db.jd.abQ().acN(), string, false));
                    }
                }, new C06310_zu[]{((C06309_zt)new C06309_zt().bT("friends-menu-friends-rc-anchor")).d(new C06310_zu[]{new C01328_Ae(C05272_gP.vz).bT("friends-menu-friends-rc-connect"), new C01331_Ah(C01883_LC.b("Connect To Server", new Object[0])).bT("friends-menu-friends-rc-text")})});
            }
            this.AZ.FZ();
            this.AZ.a(() -> C05125_db.getInstance().eZ().m(c03022_aGb), new C06310_zu[]{((C06309_zt)new C06309_zt().bT("friends-menu-friends-rc-anchor")).d(new C06310_zu[]{new C01328_Ae(C05272_gP.wr).bT("friends-menu-friends-rc-remove"), new C01331_Ah(C01883_LC.b("Remove Friend", new Object[0])).bT("friends-menu-friends-rc-text")})});
            this.p(this.AZ);
            this.AZ.k(this);
            this.AZ.Bl();
        }
    }

    @Override
    protected void open() {
        super.open();
        C05125_db.getInstance().fn().a(C02027_No.CLIENT_OPEN_MENU, new C02031_Ns("Friends").Qr());
    }

    static /* synthetic */ C01849_KV a(C05401_im c05401_im) {
        return c05401_im.ko;
    }

    static /* synthetic */ void b(C05401_im c05401_im) {
        c05401_im.pn();
    }

    static /* synthetic */ N06769_a c(C05401_im c05401_im) {
        return c05401_im.Ba;
    }

    static /* synthetic */ C01474_DR d(C05401_im c05401_im) {
        return c05401_im.AV;
    }

    static /* synthetic */ C01474_DR e(C05401_im c05401_im) {
        return c05401_im.AU;
    }

    static /* synthetic */ C06309_zt f(C05401_im c05401_im) {
        return c05401_im.AX;
    }

    static /* synthetic */ C06285_zV g(C05401_im c05401_im) {
        return c05401_im.AW;
    }

    private static enum N06769_a {
        FRIENDS,
        REQUESTS;

    }
}

