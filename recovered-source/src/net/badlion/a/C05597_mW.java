/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01428_CY;
import net.badlion.a.C01483_Da;
import net.badlion.a.C01489_Dg;
import net.badlion.a.C01510_EA;
import net.badlion.a.C01554_Es;
import net.badlion.a.C01585_FW;
import net.badlion.a.C01609_Fu;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04905_ayT;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05308_gz;
import net.badlion.a.C05592_mR;
import net.badlion.a.C05598_mX;
import net.badlion.a.C05599_mY;
import net.badlion.a.C05600_mZ;
import net.badlion.a.C05624_mx;
import net.badlion.a.C05654_na;
import net.badlion.a.C05656_nc;
import net.badlion.a.C05673_nt;
import net.badlion.a.C05674_nu;
import net.badlion.a.C05675_nv;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07008_bo;

public class C05597_mW
extends C05624_mx {
    public static C04905_ayT Ge = null;
    public static C02618_Yw Gf = C02618_Yw.ALL;
    private final C05308_gz DP = new C05308_gz();
    private List<C05673_nt> Gg;
    private Set<C04905_ayT> Gh;
    private boolean Gi = false;

    public C05597_mW() {
        this.zy().bg(false);
        this.zy().bf(true);
        this.ak(false);
        this.aT(true);
    }

    @Override
    protected void open() {
        super.open();
        if (Ge != null && C05125_db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo() == C05656_nc.Gm) {
            this.a(Ge);
        }
    }

    @Override
    public void ah(boolean bl) {
        if (this.Gx == null) {
            C06310_zu[] c06310_zuArray = new C06310_zu[2];
            c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("lite-cmm-mods-header-main")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Available Mods", new Object[0])).bT("lite-cmm-mod-options-header-title"), new C01489_Dg<C02618_Yw>(Gf, C02618_Yw.values(), c02618_Yw -> {
                Gf = c02618_Yw;
                for (C06310_zu<?> c06310_zu : this.Gy.getChildren()) {
                    c06310_zu.rE();
                }
                this.Gy.Bi();
                this.Gy.y(this.rN());
                this.Gy.Bl();
            }, C02618_Yw::getName, true).bT("lite-cmm-mods-header-dropdown"), new C01312_AO("lite-cmm-mods-header", C01883_LC.b("Add Mods", new Object[0])).f(() -> C05125_db.getInstance().fI().l(C05592_mR.class))});
            this.Gy = (C06309_zt)((C06309_zt)new C06309_zt().bT("cmm-mods-container-main")).y(this.rN());
            c06310_zuArray[1] = this.Gy;
            this.Gx = (C06309_zt)((C06309_zt)new C06309_zt().bT("lite-cmm-mods-container-anchor")).d(c06310_zuArray);
        }
        this.rW();
        this.se();
        this.GA = null;
        this.Gw.y(this.Gx);
        if (bl) {
            this.Gx.k(this);
            this.Gw.Bl();
        }
        this.BI.Eg().cf(this.Gp);
        this.Gr = null;
        this.Gs = "";
        if (bl) {
            C05656_nc.Gl = null;
            Ge = null;
        }
    }

    @Override
    protected boolean a(C01483_Da c01483_Da, C01483_Da c01483_Da2) {
        return true;
    }

    @Override
    protected C01554_Es<?> rJ() {
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.Gw = (C06309_zt)new C06309_zt().bT("cmm-mods-container");
        c06310_zuArray[0] = this.Gw;
        return (C01554_Es)new C01510_EA().d(c06310_zuArray);
    }

    protected C01428_CY rN() {
        this.Gz = ((C01428_CY)new C01428_CY().bT("cmm-mods-container-dragdrop")).a((C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) -> false).b((C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) -> false).c((C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) -> false);
        this.Gg = new ArrayList<C05673_nt>();
        this.Gh = new HashSet<C04905_ayT>();
        for (C07008_bo object : C05125_db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCj()) {
            this.a(object);
        }
        Collections.sort(this.Gg);
        for (C05673_nt c05673_nt : this.Gg) {
            this.Gz.d(new C01483_Da(c05673_nt.b(this)).g(c05673_nt.getDisplayName()));
        }
        return this.Gz;
    }

    @Override
    protected void a(C07008_bo c07008_bo) {
        for (C02613_Yr c02613_Yr : c07008_bo.bCq()) {
            if (!this.Go.contains(c02613_Yr) || Gf != C02618_Yw.ALL && !c02613_Yr.getModFilters().contains(Gf)) continue;
            C04905_ayT c04905_ayT = c02613_Yr.getSection();
            if (c04905_ayT != null && c04905_ayT.bnf()) {
                if (this.sg().isEmpty()) {
                    if (!this.Gh.add(c04905_ayT)) continue;
                    this.Gg.add(new C05675_nv(c04905_ayT));
                    continue;
                }
                this.Gg.add(new C05674_nu(c02613_Yr, c07008_bo, true));
                continue;
            }
            if (!c02613_Yr.isModAdded()) continue;
            this.Gg.add(new C05674_nu(c02613_Yr, c07008_bo));
        }
    }

    @Override
    protected C01585_FW a(C02613_Yr c02613_Yr, C07008_bo c07008_bo) {
        return new C01609_Fu(this, c02613_Yr, c07008_bo, "lite");
    }

    @Override
    protected void qr() {
        super.qr();
        this.DP.render();
    }

    @Override
    public boolean e(int n, int n2, boolean bl) {
        boolean bl2 = super.e(n, n2, bl);
        this.DP.c(n, n2, bl2 || this.H(n, n2));
        return bl2;
    }

    @Override
    public boolean p(int n, int n2, int n3) {
        boolean bl = super.p(n, n2, n3);
        if (!bl && !this.H(n, n2)) {
            this.DP.z(n, n2);
        }
        return bl;
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        C05263_gG.N06624_a n06624_a = super.B(n, n2);
        if (n06624_a == null) {
            n06624_a = this.DP.B(n, n2);
        }
        return n06624_a;
    }

    @Override
    protected void a(C02615_Yt c02615_Yt) {
        if (c02615_Yt.isShouldUseSettingsCategorySquares()) {
            this.rW();
            return;
        }
        super.a(c02615_Yt);
        ((C01510_EA)this.FJ).ss();
    }

    @Override
    public void aQ(String string) {
        this.FJ.st().y((C06310_zu<?>)new C01312_AO("lite-center-igm-filter-button-to", string).f(new C05598_mX(this, string)));
    }

    @Override
    public void d(C02613_Yr c02613_Yr) {
        if (!c02613_Yr.hasModOptions()) {
            return;
        }
        super.d(c02613_Yr);
        Ge = null;
    }

    public void a(C04905_ayT c04905_ayT) {
        super.se();
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = ((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("cmm-mod-options-header-main")).bT("lite-cmm-mod-options-header-main")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("lite-cmm-mod-options-header")).d(new C06310_zu[]{new C01300_AC("lite-cmm-mod-options-header-back", C05272_gP.wN).f(() -> this.ah(true)), new C01331_Ah(c04905_ayT.getName()).bT("cmm-mod-options-header-title")}), new C01331_Ah(C01883_LC.translate(c04905_ayT.getDescription(), new Object[0])).bT("cmm-mod-options-desc"), new C01427_CX().bT("cmm-mod-options-div")});
        this.GC = (C06285_zV)new C06285_zV().bT("cmm-mod-category-squares-options-search");
        c06310_zuArray[1] = this.GC;
        this.GB = (C06309_zt)((C06309_zt)new C06309_zt().bT("cmm-mod-options")).d(c06310_zuArray);
        ArrayList<C05674_nu> arrayList = new ArrayList<C05674_nu>();
        C07008_bo c07008_bo = C05125_db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCk();
        for (C02613_Yr object : c04905_ayT.bnd()) {
            arrayList.add(new C05674_nu(object, c07008_bo));
        }
        Collections.sort(arrayList);
        for (C05674_nu c05674_nu : arrayList) {
            C01609_Fu c01609_Fu = new C01609_Fu(true, this, c05674_nu.sy(), c05674_nu.getCategory(), "lite", false);
            this.GC.a(new C06285_zV.N07683_a(c05674_nu.getDisplayName(), c01609_Fu));
        }
        if (this.Gx != null) {
            this.Gx.rE();
            this.Gw.getChildren().remove(this.Gx);
        }
        this.Gw.y(this.GB);
        this.GB.k(this);
        this.Gw.Bl();
        this.rW();
        this.BI.Eg().cf("");
        Ge = c04905_ayT;
        C05656_nc.Gm = C05125_db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo();
    }

    @Override
    protected C06310_zu<?> g(C02613_Yr c02613_Yr) {
        return null;
    }

    @Override
    protected C06310_zu<?> h(C02613_Yr c02613_Yr) {
        return new C01300_AC("lite-mod-options-info-mod-help", C05272_gP.vD).f(new C05599_mY(this, c02613_Yr));
    }

    @Override
    protected C06310_zu<?> a(C02615_Yt c02615_Yt, C06310_zu<?> c06310_zu) {
        return ((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("cmm-mod-options-header-main")).bT("lite-cmm-mod-options-header-main")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("lite-cmm-mod-options-header")).d(new C06310_zu[]{new C01300_AC("lite-cmm-mod-options-header-back", C05272_gP.wN).f(new C05600_mZ(this, c02615_Yt)), new C01331_Ah(c02615_Yt.getDisplayName() + (!c02615_Yt.getCurrentCategoryShown().isEmpty() ? " - " + c02615_Yt.getCurrentCategoryShown() : "")).bT("cmm-mod-options-header-title"), c06310_zu, this.k(c02615_Yt)}), new C01331_Ah(C01883_LC.translate(c02615_Yt.getDescription(), new Object[0])).bT("cmm-mod-options-desc"), new C01427_CX().bT("cmm-mod-options-div")});
    }

    @Override
    protected C06310_zu<?> b(C02615_Yt c02615_Yt, C06310_zu<?> c06310_zu) {
        return ((C01325_Ab)new C01325_Ab().bT("lite-cmm-mod-options-footer-container")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Reset Mod", new Object[0])).bT("cmm-mod-options-footer-reset-btn")).f(new C05654_na(this, c02615_Yt)), c06310_zu});
    }

    private void rW() {
        if (!this.Gi) {
            this.rL();
            ((C01510_EA)this.FJ).DJ();
            ((C01510_EA)this.FJ).ss();
            if (this.FJ.st().isRegistered()) {
                this.FJ.st().Bl();
            }
        }
        this.Gi = true;
    }

    @Override
    public void rL() {
        super.rL();
        this.Gi = false;
    }

    protected /* synthetic */ C06310_zu rK() {
        return this.rN();
    }
}

