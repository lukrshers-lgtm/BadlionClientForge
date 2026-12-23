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
import net.badlion.a.C01343_At;
import net.badlion.a.C01554_Es;
import net.badlion.a.C01585_FW;
import net.badlion.a.C01796_JV;
import net.badlion.a.C01860_Kg;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04905_ayT;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05308_gz;
import net.badlion.a.C05624_mx;
import net.badlion.a.C05656_nc;
import net.badlion.a.C05661_nh;
import net.badlion.a.C05663_nj;
import net.badlion.a.C05664_nk;
import net.badlion.a.C05665_nl;
import net.badlion.a.C05673_nt;
import net.badlion.a.C05691_oK;
import net.badlion.a.C05805_qS;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;
import net.badlion.clientcommon.util.C07008_bo;

public class C05669_np
extends C05624_mx {
    public static C04905_ayT Ge = null;
    public static C02618_Yw Gf = C02618_Yw.ALL;
    private final C05308_gz DP = new C05308_gz();
    private List<C05673_nt> Gg;
    private Set<C04905_ayT> Gh;
    private boolean Gi = false;
    private C06309_zt GX = null;

    public C05669_np() {
        this.zy().bg(false);
        this.zy().bf(true);
        this.ak(false);
        this.aT(true);
    }

    @Override
    protected void open() {
        if (C05125_db.getInstance().fu().hz().isTrue() && C04617_asx.isOnSkyblock()) {
            C05125_db.getInstance().fI().a(C05691_oK.class, false);
        }
        super.open();
        if (Ge != null && C05125_db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo() == C05656_nc.Gm) {
            this.a(Ge);
        }
    }

    @Override
    public void ah(boolean bl) {
        if (this.Gx == null) {
            C06310_zu[] c06310_zuArray = new C06310_zu[1];
            this.Gy = (C06309_zt)((C06309_zt)new C06309_zt().bT("blc4-cmm-mods-container-main")).y(this.rK());
            c06310_zuArray[0] = this.Gy;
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
        this.BI.Eg().cb(true);
    }

    @Override
    protected C01554_Es<?> rJ() {
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.Gw = (C06309_zt)new C06309_zt().bT("cmm-mods-container");
        c06310_zuArray[0] = this.Gw;
        return (C01554_Es)new C05661_nh(false, true).d(c06310_zuArray);
    }

    @Override
    public void sa() {
        C06310_zu<?> c06310_zu = this.Gy.getChildren().get(0);
        List<C06310_zu<?>> list = c06310_zu.getChildren();
        for (C06310_zu<?> c06310_zu2 : list) {
            c06310_zu2.an(true);
        }
        c06310_zu.Bi();
        this.b(c06310_zu);
        c06310_zu.Bl();
    }

    @Override
    protected C06310_zu<?> rK() {
        Object t = new C01325_Ab().bT("cmm-mods-container-dragdrop");
        if (C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getCompactModSquares().booleanValue()) {
            ((C06310_zu)t).bT("cmm-compact-mods-container-dragdrop");
        }
        this.b((C06310_zu<?>)t);
        return t;
    }

    private void b(C06310_zu<?> c06310_zu) {
        this.Gg = new ArrayList<C05673_nt>();
        this.Gh = new HashSet<C04905_ayT>();
        for (C07008_bo object : C05125_db.getInstance().getActiveModProfile().getModCategories().bCj()) {
            this.a(object);
        }
        Collections.sort(this.Gg);
        for (C05673_nt c05673_nt : this.Gg) {
            c06310_zu.y(c05673_nt.b(this));
        }
    }

    @Override
    protected void a(C07008_bo c07008_bo) {
        for (C02613_Yr c02613_Yr : c07008_bo.bCq()) {
            if (!this.Go.contains(c02613_Yr) || Gf != C02618_Yw.ALL && !c02613_Yr.getModFilters().contains(Gf)) continue;
            C04905_ayT c04905_ayT = c02613_Yr.getSection();
            C07008_bo c07008_bo2 = c02613_Yr.getCategory();
            if (c07008_bo2 == null) {
                c07008_bo2 = C05125_db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCk();
            }
            if (c04905_ayT != null) {
                if (this.sg().isEmpty()) {
                    if (!this.Gh.add(c04905_ayT)) continue;
                    this.Gg.add(new C05664_nk(c04905_ayT));
                    continue;
                }
                this.Gg.add(new C05663_nj(c02613_Yr, c07008_bo2, true));
                continue;
            }
            this.Gg.add(new C05663_nj(c02613_Yr, c07008_bo2, false));
        }
    }

    @Override
    protected C01585_FW a(C02613_Yr c02613_Yr, C07008_bo c07008_bo) {
        return new C05665_nl(this, c02613_Yr, c07008_bo);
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
        ((C05661_nh)this.FJ).ss();
    }

    @Override
    public void aQ(String string) {
        if (this.GX == null) {
            this.GX = (C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.COLUMN, C06312_zw.N07717_c.FLEX_START, C06312_zw.N07718_d.HIDDEN, C06312_zw.N07718_d.SCROLL))).K(1.0f)).Z(12.0f)).L(false)).K(false)).b(new C01860_Kg());
            this.FJ.st().y(this.GX);
        }
        this.GX.y((C06310_zu<?>)new C01312_AO("lite-center-igm-filter-button-to", string).f(() -> {
            C02615_Yt c02615_Yt;
            boolean bl;
            C02613_Yr c02613_Yr = this.GA;
            boolean bl2 = bl = c02613_Yr != null;
            if (bl && (c02615_Yt = (C02615_Yt)c02613_Yr).isShouldUseSettingsCategorySquares()) {
                c02615_Yt.setCurrentCategoryShown(string);
                this.d(c02613_Yr);
                return;
            }
            this.aT(string);
        }));
        this.GX.Bb();
    }

    @Override
    public void d(C02613_Yr c02613_Yr) {
        if (c02613_Yr == null || !c02613_Yr.hasModOptions()) {
            return;
        }
        super.d(c02613_Yr);
        Ge = null;
    }

    public void a(C04905_ayT c04905_ayT) {
        super.se();
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = ((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("cmm-mod-options-header-main")).bT("lite-cmm-mod-options-header-main")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("lite-cmm-mod-options-header")).d(new C06310_zu[]{new C01300_AC("lite-cmm-mod-options-header-back", C05272_gP.wN).f(() -> this.ah(true)), new C01331_Ah(c04905_ayT.getName()).bT("cmm-mod-options-header-title"), new C01331_Ah(" | " + C01883_LC.translate(c04905_ayT.getDescription(), new Object[0])).bT("cmm-mod-options-desc")})});
        this.GC = (C06285_zV)new C06285_zV().bT("cmm-mod-category-squares-options-search");
        c06310_zuArray[1] = this.GC;
        this.GB = (C06309_zt)((C06309_zt)new C06309_zt().bT("cmm-mod-options")).d(c06310_zuArray);
        ArrayList<C05663_nj> arrayList = new ArrayList<C05663_nj>();
        C07008_bo c07008_bo = C05125_db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCk();
        for (C02613_Yr object : c04905_ayT.bnd()) {
            arrayList.add(new C05663_nj(object, c07008_bo));
        }
        Collections.sort(arrayList);
        for (C05663_nj c05663_nj : arrayList) {
            C05665_nl c05665_nl = new C05665_nl(true, this, c05663_nj.sy(), c05663_nj.getCategory());
            this.GC.a(new C06285_zV.N07683_a(c05663_nj.getDisplayName(), c05665_nl));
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
        return new C01300_AC("lite-mod-options-info-mod-help", C05272_gP.vD).f(() -> C05125_db.minecraft.dI(c02613_Yr.getWikiUrl()));
    }

    @Override
    protected C06310_zu<?> a(C02615_Yt c02615_Yt, C06310_zu<?> c06310_zu) {
        return ((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("cmm-mod-options-header-main")).bT("lite-cmm-mod-options-header-main")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("lite-cmm-mod-options-header")).d(new C06310_zu[]{new C01300_AC("lite-cmm-mod-options-header-back", C05272_gP.wN).f(() -> {
            C01343_At.N02094_a n02094_a = c02615_Yt.getCustomBackButtonCallback();
            if (n02094_a != null) {
                n02094_a.onClick();
                return;
            }
            if (c02615_Yt.isShouldUseSettingsCategorySquares() && !c02615_Yt.getCurrentCategoryShown().isEmpty()) {
                c02615_Yt.setCurrentCategoryShown("");
                this.d(c02615_Yt);
                return;
            }
            C04905_ayT c04905_ayT = c02615_Yt.getSection();
            if (c02615_Yt.getSection() != null) {
                C05656_nc.Gl = null;
                this.a(c04905_ayT);
                return;
            }
            this.ah(true);
        }), new C01331_Ah(c02615_Yt.getDisplayName() + (!c02615_Yt.getCurrentCategoryShown().isEmpty() ? " - " + c02615_Yt.getCurrentCategoryShown() : "")).bT("cmm-mod-options-header-title"), c06310_zu, (C06310_zu)((C01331_Ah)new C01331_Ah("| " + C01883_LC.translate(c02615_Yt.getDescription(), new Object[0])).bT("cmm-mod-options-desc")).oc(), this.k(c02615_Yt)})});
    }

    @Override
    protected C06310_zu<?> b(C02615_Yt c02615_Yt, C06310_zu<?> c06310_zu) {
        return ((C01325_Ab)new C01325_Ab().bT("lite-cmm-mod-options-footer-container")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Reset Mod", new Object[0])).bT("cmm-mod-options-footer-reset-btn")).f(() -> {
            if (!c02615_Yt.isShouldUseSettingsCategorySquares() || !c02615_Yt.getCurrentCategoryShown().isEmpty()) {
                // empty if block
            }
            C05805_qS c05805_qS = new C05805_qS(c02615_Yt);
            C05125_db.getInstance().fI().a((C06223_yM)c05805_qS, true);
        }), c06310_zu});
    }

    private void rW() {
        if (!this.Gi) {
            this.rL();
            ((C05661_nh)this.FJ).sr();
            ((C05661_nh)this.FJ).ss();
            if (this.FJ.st().isRegistered()) {
                this.FJ.st().Bl();
            }
        }
        this.Gi = true;
    }

    @Override
    public void rL() {
        super.aj(true);
        this.Gi = false;
        if (this.GX != null) {
            this.GX.getChildren().forEach(C06310_zu::rE);
            this.GX.Bi();
            this.GX = null;
        }
    }

    @Override
    public void sd() {
        List<C02613_Yr> list = C05125_db.getInstance().getWrapper().getActiveModProfile().getAllMods();
        this.Go.clear();
        String string = this.sg();
        for (C02613_Yr c02613_Yr : list) {
            if (!this.d(c02613_Yr, string)) continue;
            this.Go.add(c02613_Yr);
        }
    }
}

