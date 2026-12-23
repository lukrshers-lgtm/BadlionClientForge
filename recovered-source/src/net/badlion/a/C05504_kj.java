/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import net.badlion.a.C01306_AI;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01438_Ci;
import net.badlion.a.C01439_Cj;
import net.badlion.a.C01440_Ck;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01595_Fg;
import net.badlion.a.C01797_JW;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05113_dP;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05505_kk;
import net.badlion.a.C05506_kl;
import net.badlion.a.C05507_km;
import net.badlion.a.C05508_kn;
import net.badlion.a.C05509_ko;
import net.badlion.a.C05510_kp;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;

public abstract class C05504_kj
extends C06223_yM {
    private C05113_dP Cy;
    private C06285_zV BX;
    private final List<C01439_Cj> Cz = new ArrayList<C01439_Cj>();
    private int CA;
    private String CB;
    private C01595_Fg<?> CC;
    private C01595_Fg<?> CD;
    private C01523_EN<?> CE;
    private C01328_Ae<?> CF;
    private C01331_Ah<?> CG;
    private C01440_Ck CI;
    private final Set<String> BQ;
    private final C03374_aNI type;
    private C06309_zt CJ;

    public C05504_kj(C03374_aNI c03374_aNI) {
        Object v14;
        String string;
        this.aM(true);
        this.BQ = C05125_db.getInstance().fu().hi();
        this.type = c03374_aNI;
        switch (c03374_aNI) {
            case EMOTE: {
                this.CB = C01883_LC.b("Emote", new Object[0]);
                string = C01883_LC.b("Emotes", new Object[0]);
                this.Cy = C05125_db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
                break;
            }
            case SPRAY: {
                this.CB = C01883_LC.b("Spray", new Object[0]);
                string = C01883_LC.b("Sprays", new Object[0]);
                this.Cy = C05125_db.getInstance().getWrapper().getActiveModProfile().getSpraySettings();
                break;
            }
            default: {
                return;
            }
        }
        this.Cy.validate();
        String string2 = this.Cy.U(this.CA);
        String string3 = this.Cy.T(string2);
        String string4 = this.aH(string2);
        this.aI(string2);
        C06310_zu<?> c06310_zu = null;
        C01325_Ab c01325_Ab = (C01325_Ab)new C01325_Ab().bT("abstract-cosmetic-menu-container");
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = new C01324_Aa();
        C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT("abstract-cosmetic-menu-main-container");
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        C01325_Ab c01325_Ab2 = (C01325_Ab)new C01325_Ab().bT("abstract-cosmetic-menu-left-container");
        C06310_zu[] c06310_zuArray3 = new C06310_zu[5];
        c06310_zuArray3[0] = ((C06309_zt)new C06309_zt().bT("abstract-cosmetic-menu-left-title-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Current {0}", this.CB)).bT("abstract-cosmetic-menu-left-title")});
        c06310_zuArray3[1] = new C01427_CX().bT("abstract-cosmetic-menu-divider");
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        C06310_zu[] c06310_zuArray5 = new C06310_zu[2];
        C06310_zu[] c06310_zuArray6 = new C06310_zu[1];
        this.CF = ((C01328_Ae)new C01328_Ae(string4).bT("abstract-cosmetic-menu-current-cosmetic-icon")).bx(true);
        c06310_zuArray6[0] = this.CF;
        c06310_zuArray5[0] = ((C06309_zt)new C06309_zt().bT("abstract-cosmetic-menu-current-cosmetic-icon-container")).d(c06310_zuArray6);
        this.CG = (C01331_Ah)new C01331_Ah(string3 != null ? string3 : "").bT("abstract-cosmetic-menu-current-cosmetic-name");
        c06310_zuArray5[1] = this.CG;
        c06310_zuArray4[0] = ((C06309_zt)new C06309_zt().bT("abstract-cosmetic-menu-current-cosmetic-container")).d(c06310_zuArray5);
        C06310_zu[] c06310_zuArray7 = new C06310_zu[3];
        c06310_zuArray7[0] = ((C01312_AO)new C01312_AO(C01883_LC.b("Remove", new Object[0])).bT("abstract-cosmetic-menu-current-cosmetic-remove-btn")).f(new C05505_kk(this));
        this.CC = (C01595_Fg)new C01595_Fg("abstract-cosmetic-menu-current-cosmetic-keybind", C01883_LC.b("{0} Keybind", this.CB), this.Cy.R(this.CA), this.CB).bT("abstract-cosmetic-menu-current-cosmetic-keybind-element");
        c06310_zuArray7[1] = this.CC;
        c06310_zuArray7[2] = this.Cy.S(this.CA) != null ? (this.CD = (C01595_Fg)new C01595_Fg("abstract-cosmetic-menu-current-auto-cosmetic-keybind", C01883_LC.b("Auto Keybind", this.CB), this.Cy.S(this.CA), this.CB).bT("abstract-cosmetic-menu-current-auto-cosmetic-keybind")) : null;
        this.CJ = (C06309_zt)((C06309_zt)new C06309_zt().bT("abstract-cosmetic-menu-current-cosmetic-manage-container")).d(c06310_zuArray7);
        c06310_zuArray4[1] = this.CJ;
        c06310_zuArray3[2] = ((C06309_zt)new C06309_zt().bT("abstract-cosmetic-menu-left-icon-keybinds")).d(c06310_zuArray4);
        C06310_zu[] c06310_zuArray8 = new C06310_zu[1];
        this.CI = (C01440_Ck)new C01440_Ck(false, this.Cy, 3, new C05506_kl(this)).bT("abstract-cosmetic-menu-wheel");
        c06310_zuArray8[0] = this.CI;
        c06310_zuArray3[3] = ((C06309_zt)new C06309_zt().bT("abstract-cosmetic-menu-wheel-container")).d(c06310_zuArray8);
        C06309_zt c06309_zt2 = (C06309_zt)new C06309_zt().bT("abstract-cosmetic-menu-buy-container");
        C06310_zu[] c06310_zuArray9 = new C06310_zu[2];
        c06310_zuArray9[0] = new C01306_AI("abstract-cosmetic-menu-buy", C05272_gP.uD, C01883_LC.b("Buy {0}", string)).f(new C05507_km(this));
        if (this.type == C03374_aNI.EMOTE) {
            Object t = new C01306_AI("abstract-cosmetic-menu-buy", C05272_gP.vv, C01883_LC.b("Settings", new Object[0])).f(new C05508_kn(this));
            v14 = t;
            c06310_zu = (C06310_zu<?>)t;
        } else {
            v14 = null;
        }
        c06310_zuArray9[1] = v14;
        c06310_zuArray3[4] = c06309_zt2.d(c06310_zuArray9);
        c06310_zuArray2[0] = c01325_Ab2.d(c06310_zuArray3);
        C06310_zu[] c06310_zuArray10 = new C06310_zu[4];
        C06310_zu[] c06310_zuArray11 = new C06310_zu[2];
        c06310_zuArray11[0] = new C01331_Ah(C01883_LC.b("Available {0}", string)).bT("abstract-cosmetic-menu-right-header-title");
        this.CE = (C01523_EN)new C01523_EN(new C05509_ko(this)).bT("abstract-cosmetic-menu-right-header-search");
        c06310_zuArray11[1] = this.CE;
        c06310_zuArray10[0] = ((C06309_zt)new C06309_zt().bT("abstract-cosmetic-menu-right-header-container")).d(c06310_zuArray11);
        c06310_zuArray10[1] = new C01427_CX().bT("abstract-cosmetic-menu-divider");
        this.BX = ((C06285_zV)new C06285_zV().bT("abstract-cosmetic-menu-right-elements-search-container")).n(this.qy());
        c06310_zuArray10[2] = ((C01325_Ab)new C01325_Ab().bT("abstract-cosmetic-menu-right-elements-container")).y(this.BX);
        c06310_zuArray10[3] = ((C06309_zt)new C06309_zt().bT("abstract-cosmetic-menu-right-footer-container")).d(new C06310_zu[]{new C01595_Fg("abstract-cosmetic-menu-right-wheel-keybind", C01883_LC.b("Wheel Keybind", new Object[0]), this.Cy.iQ(), this.CB).bT("abstract-cosmetic-menu-right-wheel-keybind"), new C01595_Fg("abstract-cosmetic-menu-right-emote-menu-keybind", C01883_LC.b("{0} Menu Keybind", this.CB), this.Cy.iR(), this.CB).bT("abstract-cosmetic-menu-right-emote-menu-keybind")});
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("abstract-cosmetic-menu-right-container")).d(c06310_zuArray10);
        c06310_zuArray[1] = c06309_zt.d(c06310_zuArray2);
        C01325_Ab c01325_Ab3 = (C01325_Ab)c01325_Ab.d(c06310_zuArray);
        ((C06310_zu)this.CI.CQ().a(C06312_zw.N07717_c.FLEX_START, C06312_zw.N07718_d.VISIBLE, C06312_zw.N07718_d.VISIBLE)).y((C06310_zu<?>)this.CI.CO().bT("abstract-cosmetic-menu-wheel-navigation"));
        this.CI.m(new C05510_kp(this));
        if (this.type == C03374_aNI.EMOTE) {
            this.bQ("emote-menu");
            this.a(1, new C01797_JW(C01883_LC.b("New Emote Settings", new Object[0]), C01883_LC.b("We added new options for emotes for you to use", new Object[0]), c06310_zu));
        }
        this.p(c01325_Ab3);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.al(this.CA);
        this.a(new C06234_yX(C06292_zc.CENTER, 100L));
    }

    @Override
    protected void open() {
        super.open();
        if (this.Cy != null) {
            this.Cy.validate();
        }
    }

    private Collection<C06285_zV.N07683_a> qy() {
        this.Cz.clear();
        List<C02804_aCV> list = C05125_db.getInstance().eY().bsd().i(this.type);
        ArrayList<C06285_zV.N07683_a> arrayList = new ArrayList<C06285_zV.N07683_a>();
        for (String object : this.Cy.iU()) {
            if (!this.aG(object)) continue;
            String string = this.Cy.T(object);
            String string2 = this.aH(object);
            boolean bl2 = false;
            if (this.type == C03374_aNI.EMOTE) {
                int n = C05125_db.getInstance().fk().ac(object);
                Optional<C02804_aCV> optional = list.stream().filter(c02804_aCV -> c02804_aCV.brv() == n).findFirst();
                if (!optional.isPresent()) continue;
                C02804_aCV c02804_aCV2 = optional.get();
                bl2 = c02804_aCV2.isLocked();
            }
            C01439_Cj c01439_Cj3 = new C01439_Cj(this.type, object, string, string2, this.BQ.contains(object), () -> this.aF(object), void_ -> this.aI(object), bl2);
            c01439_Cj3.l(bl -> {
                if (Boolean.TRUE.equals(bl)) {
                    this.BQ.add(object);
                } else {
                    this.BQ.remove(object);
                }
                this.BX.BN();
                this.BX.n(this.qy());
                this.BX.aK(this.CE.Eg().DU());
                C05125_db.getInstance().fB();
            });
            this.Cz.add(c01439_Cj3);
        }
        this.Cz.sort((c01439_Cj, c01439_Cj2) -> {
            if (c01439_Cj.isFavorite() && c01439_Cj2.isFavorite()) {
                return 0;
            }
            if (c01439_Cj.isFavorite()) {
                return -1;
            }
            if (c01439_Cj2.isFavorite()) {
                return 1;
            }
            return 0;
        });
        for (C01439_Cj c01439_Cj4 : this.Cz) {
            arrayList.add(new C06285_zV.N07683_a(c01439_Cj4.getName(), c01439_Cj4));
        }
        return arrayList;
    }

    private void al(int n) {
        this.CA = n;
        int n2 = 0;
        for (C01438_Ci object2 : this.CI.CP()) {
            object2.setSelected(n2 == n % 6);
            ++n2;
        }
        String string = this.Cy.U(n);
        String string2 = this.Cy.T(string);
        String string3 = this.aH(string);
        this.CG.ca(string2 != null ? string2 : "");
        this.CF.cb(string3);
        this.CC.Ex().e(this.Cy.R(n));
        this.b(this.Cy.S(n));
    }

    private void aF(String string) {
        String string2 = this.Cy.T(string);
        this.CG.ca(string2);
        for (C01439_Cj c06310_zu2 : this.Cz) {
            c06310_zu2.setSelected(c06310_zu2.CM().equals(string));
        }
        this.Cy.c(this.CA, string);
        this.b(this.Cy.S(this.CA));
        String string3 = this.aH(string);
        this.CF.cb(string3);
        C01438_Ci c01438_Ci = this.CI.CP().get(this.CA % 6);
        c01438_Ci.Ca().cb(string3);
        c01438_Ci.Ce().ca(string2);
    }

    public abstract boolean aG(String var1);

    public abstract String aH(String var1);

    public abstract void aI(String var1);

    public abstract String qz();

    private void b(C05295_gm c05295_gm) {
        if (c05295_gm != null) {
            if (this.CD == null) {
                this.CD = (C01595_Fg)new C01595_Fg("abstract-cosmetic-menu-current-auto-cosmetic-keybind", C01883_LC.b("Auto Keybind", this.CB), this.Cy.S(this.CA), this.CB).bT("abstract-cosmetic-menu-current-auto-cosmetic-keybind");
            }
            if (!this.CJ.getChildren().contains(this.CD)) {
                this.CJ.y(this.CD);
                this.CD.k(this);
                this.CJ.Bl();
            }
            this.CD.Ex().e(c05295_gm);
        } else if (this.CD != null) {
            this.CD.rE();
            this.CJ.x(this.CD);
            this.CJ.Bl();
        }
    }

    static /* synthetic */ void a(C05504_kj c05504_kj, String string) {
        c05504_kj.aF(string);
    }

    static /* synthetic */ C06285_zV a(C05504_kj c05504_kj) {
        return c05504_kj.BX;
    }

    static /* synthetic */ C05113_dP b(C05504_kj c05504_kj) {
        return c05504_kj.Cy;
    }

    static /* synthetic */ void a(C05504_kj c05504_kj, int n) {
        c05504_kj.al(n);
    }
}

