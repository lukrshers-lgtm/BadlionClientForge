/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01340_Aq;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01428_CY;
import net.badlion.a.C01483_Da;
import net.badlion.a.C01554_Es;
import net.badlion.a.C01588_FZ;
import net.badlion.a.C01609_Fu;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02573_YD;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04905_ayT;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05523_lB;
import net.badlion.a.C05624_mx;
import net.badlion.a.C05656_nc;
import net.badlion.a.C05673_nt;
import net.badlion.a.C05674_nu;
import net.badlion.a.C05675_nv;
import net.badlion.a.C05691_oK;
import net.badlion.a.C05698_oR;
import net.badlion.a.C05702_oV;
import net.badlion.a.C05805_qS;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.C06624_aB;
import net.badlion.clientcommon.util.C07008_bo;

public class C05701_oU
extends C05656_nc {
    private static C05702_oV Jy = C05702_oV.ALL;
    protected final C01554_Es<?> FJ = this.rJ();
    protected C05702_oV Jz = null;
    private List<C05673_nt> Gg;
    private Set<C04905_ayT> Gh;

    public C05701_oU() {
        this.BI = this.FJ.sk();
        this.BI.B(this::aK);
        this.FJ.a(C03084_aHk.MODS);
        this.p(this.FJ);
        this.ah(false);
        this.zy().bg(false);
        this.zy().bf(true);
        this.ak(false);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.a(new C06234_yX(C06292_zc.CENTER, 100L));
    }

    @Override
    public void ah(boolean bl) {
        if (bl) {
            this.sl();
        }
        if (this.Gx == null) {
            C06310_zu[] c06310_zuArray = new C06310_zu[1];
            this.Gy = (C06309_zt)((C06309_zt)new C06309_zt().bT("cmm-mods-container-main")).y(this.rN());
            this.Gy = (C06309_zt)((C06309_zt)new C06309_zt().bT("cmm-mods-container-main")).y(this.Gy);
            c06310_zuArray[0] = this.Gy;
            this.Gx = (C06309_zt)((C06309_zt)new C06309_zt().bT("lite-cmm-mods-container-anchor")).d(c06310_zuArray);
        }
        this.rL();
        for (C05702_oV c05702_oV : C05702_oV.getFilters()) {
            this.a(c05702_oV);
        }
        C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT("skyblock-center-igm-filter-tab-btn-editgui-anchor");
        this.FJ.st().y(c06309_zt);
        C06310_zu<?> c06310_zu = C05624_mx.ai(false);
        if (c06310_zu != null) {
            this.aO(false);
            c06309_zt.y(c06310_zu);
        }
        c06309_zt.d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Edit GUI", new Object[0])).f(() -> C05125_db.getInstance().fI().l(C05523_lB.qS()))).bT("skyblock-center-igm-filter-tab-btn-editgui")});
        if (this.FJ.st().isRegistered()) {
            this.FJ.st().Bl();
        }
        this.se();
        this.Gw.y(this.Gx);
        if (bl) {
            this.GA = null;
            this.Gx.k(this);
            this.Gw.Bl();
            C05656_nc.Gl = null;
        }
        this.BI.Eg().cf(this.Gp);
        this.Gr = null;
        this.Gs = "";
    }

    @Override
    protected void open() {
        if (C05125_db.getInstance().fu().hz().isTrue()) {
            C05125_db.getInstance().fI().a(C05691_oK.class, false);
        }
        super.open();
        if (C05656_nc.Gl != null && C05125_db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo() == C05656_nc.Gm) {
            this.d(C05656_nc.Gl);
        }
    }

    @Override
    public void d(C02613_Yr c02613_Yr) {
        super.se();
        boolean bl = !(c02613_Yr instanceof C04083_ait) || !((C04083_ait)c02613_Yr).getCurrentCategoryShown().isEmpty();
        String string = c02613_Yr.isEnabled() ? C01883_LC.b("Enabled", new Object[0]) : C01883_LC.b("Disabled", new Object[0]);
        String string2 = c02613_Yr.isEnabled() ? "cmm-mod-options-footer-enable-btn" : "cmm-mod-options-footer-disable-btn";
        C02615_Yt c02615_Yt = (C02615_Yt)c02613_Yr;
        String string3 = c02615_Yt.isShouldUseSettingsCategorySquares() && c02615_Yt.getCurrentCategoryShown().isEmpty() ? "cmm-mod-category-squares-options-search" : "cmm-mod-options-search";
        C01340_Aq<?> c01340_Aq = null;
        if (!(c02615_Yt instanceof C04083_ait)) {
            c01340_Aq = (C01340_Aq<?>)((C01312_AO)new C01312_AO(string).bT(string2)).f(() -> {
                if (!c02613_Yr.isForceDisabled() && !c02613_Yr.isForceEnabled()) {
                    c02613_Yr.setEnabled(!c02613_Yr.isEnabled());
                    this.d(c02613_Yr);
                    this.Gx = null;
                }
            });
        }
        this.a(c02613_Yr, c01340_Aq);
        C02573_YD c02573_YD = C05125_db.getInstance().getModProfileManager();
        boolean bl2 = false;
        boolean bl3 = false;
        if (!C05125_db.getInstance().fu().a(c02613_Yr)) {
            if (c02613_Yr instanceof C06624_aB || c02573_YD.aol().containsKey(c02613_Yr.getClass())) {
                bl2 = true;
            } else if (c02573_YD.v(c02613_Yr.getClass()) && !C05125_db.getInstance().fu().c(c02613_Yr)) {
                bl3 = true;
            }
        }
        C06310_zu<?> c06310_zu = null;
        if (bl2 || bl3) {
            c06310_zu = (C06310_zu<?>)((C01325_Ab)new C01325_Ab().bT("cmm-new-mod-tag-container")).d(new C06310_zu[]{new C01331_Ah(bl2 ? C01883_LC.b("New", new Object[0]) : C01883_LC.b("Updated", new Object[0])).bT("cmm-new-mod-tag-container-text")});
        }
        this.GB = (C06309_zt)new C06309_zt().bT("cmm-mod-options");
        if (bl) {
            this.GB.y(this.a(c02615_Yt, c06310_zu));
        }
        this.GC = (C06285_zV)new C06285_zV().bT(string3);
        this.GB.y(this.GC);
        if (bl) {
            this.GB.y(this.b(c02615_Yt, c01340_Aq));
        }
        this.a(c02613_Yr, Jy::shouldInclude);
        if (this.Gx != null) {
            this.Gx.rE();
            this.Gw.getChildren().remove(this.Gx);
        }
        this.Gw.y(this.GB);
        this.GB.k(this);
        this.Gw.Bl();
        this.FJ.st().Bl();
        super.d(c02613_Yr);
    }

    protected C01554_Es<?> rJ() {
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.Gw = (C06309_zt)new C06309_zt().bT("cmm-mods-container");
        c06310_zuArray[0] = this.Gw;
        return (C01554_Es)new C05698_oR(true).d(c06310_zuArray);
    }

    private List<C06285_zV.N07683_a> uL() {
        ArrayList<C06285_zV.N07683_a> arrayList = new ArrayList<C06285_zV.N07683_a>();
        this.Gg = new ArrayList<C05673_nt>();
        this.Gh = new HashSet<C04905_ayT>();
        for (C02613_Yr object : C05125_db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
            if (object instanceof C04083_ait) continue;
            this.p(object);
        }
        Collections.sort(this.Gg);
        for (C05673_nt c05673_nt : this.Gg) {
            arrayList.add(new C06285_zV.N07683_a(c05673_nt.getDisplayName(), c05673_nt.b(this)));
        }
        return arrayList;
    }

    protected C01428_CY rN() {
        this.Gz = ((C01428_CY)new C01428_CY().bT("cmm-mods-container-dragdrop")).a((C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) -> false).b((C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) -> false).c((C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) -> false);
        this.Gg = new ArrayList<C05673_nt>();
        this.Gh = new HashSet<C04905_ayT>();
        for (C02613_Yr object : C05125_db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
            if (object instanceof C04083_ait) continue;
            this.p(object);
        }
        Collections.sort(this.Gg);
        for (C05673_nt c05673_nt : this.Gg) {
            this.Gz.d(new C01483_Da(c05673_nt.b(this)).g(c05673_nt.getDisplayName()));
        }
        return this.Gz;
    }

    @Override
    protected boolean a(C01483_Da c01483_Da, C01483_Da c01483_Da2) {
        return true;
    }

    protected void p(C02613_Yr c02613_Yr) {
        if (!this.Go.contains(c02613_Yr)) {
            return;
        }
        C04905_ayT c04905_ayT = c02613_Yr.getSection();
        C07008_bo c07008_bo = c02613_Yr.getCategory();
        if (c07008_bo == null) {
            c07008_bo = C05125_db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCk();
        }
        if (c04905_ayT != null) {
            if (this.sg().isEmpty()) {
                if (this.Gh.add(c04905_ayT)) {
                    this.Gg.add(new C05675_nv(c04905_ayT, true));
                }
            } else {
                this.Gg.add(new C05674_nu(c02613_Yr, c07008_bo, true, true));
            }
        } else {
            this.Gg.add(new C05674_nu(c02613_Yr, c07008_bo, false, true));
        }
    }

    protected C06310_zu<?> a(C02615_Yt c02615_Yt, C06310_zu<?> c06310_zu) {
        return ((C01325_Ab)new C01325_Ab().bT("cmm-mod-options-header-main")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("cmm-mod-options-header")).d(new C06310_zu[]{new C01331_Ah(c02615_Yt.getDisplayName() + (!c02615_Yt.getCurrentCategoryShown().isEmpty() ? " - " + c02615_Yt.getCurrentCategoryShown() : "")).bT("cmm-mod-options-header-title"), c06310_zu, this.k(c02615_Yt)}), new C01331_Ah(C01883_LC.translate(c02615_Yt.getDescription(), new Object[0])).bT("cmm-mod-options-desc"), new C01427_CX().bT("cmm-mod-options-div")});
    }

    public void a(C04905_ayT c04905_ayT) {
        super.se();
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = ((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("cmm-mod-options-header-main")).bT("lite-cmm-mod-options-header-main")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("lite-cmm-mod-options-header")).d(new C06310_zu[]{new C01300_AC("lite-cmm-mod-options-header-back", C05272_gP.wN).f(() -> {
            this.Jz = C05702_oV.NONE;
        }), new C01331_Ah(c04905_ayT.getName()).bT("cmm-mod-options-header-title")}), new C01331_Ah(C01883_LC.translate(c04905_ayT.getDescription(), new Object[0])).bT("cmm-mod-options-desc"), new C01427_CX().bT("cmm-mod-options-div")});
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
        this.BI.Eg().cf("");
    }

    @Override
    protected C06310_zu<?> g(C02613_Yr c02613_Yr) {
        return (C06310_zu)((C01299_AB)new C01299_AB("mod-options").f(() -> {
            C05656_nc.Gl = null;
            this.Jz = C05702_oV.NONE;
        })).R(8.0f);
    }

    protected C06310_zu<?> b(C02615_Yt c02615_Yt, C06310_zu<?> c06310_zu) {
        Object t = ((C01325_Ab)new C01325_Ab().bT("cmm-mod-options-footer-container")).y((C06310_zu<?>)((C01312_AO)new C01312_AO(C01883_LC.b("Reset Mod", new Object[0])).bT("cmm-mod-options-footer-reset-btn")).f(() -> {
            C05805_qS c05805_qS = new C05805_qS(c02615_Yt);
            C05125_db.getInstance().fI().a((C06223_yM)c05805_qS, true);
        }));
        if (c06310_zu != null) {
            ((C06310_zu)t).y(c06310_zu);
        }
        return t;
    }

    public void rL() {
        if (!this.FJ.st().isRegistered()) {
            return;
        }
        Iterator<C06310_zu<?>> iterator = this.FJ.st().getChildren().iterator();
        while (iterator.hasNext()) {
            C06310_zu<?> c06310_zu = iterator.next();
            if (c06310_zu instanceof C01331_Ah) continue;
            c06310_zu.rE();
            iterator.remove();
        }
    }

    public void a(C05702_oV c05702_oV) {
        C01729_IH c01729_IH = (C01729_IH)new C01729_IH("center-igm-filter-tab", (String)null, c05702_oV.getName()).s(() -> c05702_oV == Jy).f(() -> {
            Jy = c05702_oV;
            if (this.GB == null) {
                this.Gy.Bj().Bz().nF();
            }
        });
        this.FJ.st().y(c01729_IH);
        c01729_IH.bT("skyblock-center-igm-filter-tab-btn");
    }

    @Override
    protected void a(C01588_FZ<?> c01588_FZ) {
        c01588_FZ.bT("skyblock-center-igm-container-settingscategory");
        for (C06310_zu<?> c06310_zu : c01588_FZ.getChildren()) {
            if (c06310_zu instanceof C01331_Ah) {
                c06310_zu.bT("lite-mods-container-mod-text");
                continue;
            }
            if (!(c06310_zu instanceof C01328_Ae)) continue;
            c06310_zu.bT("lite-mods-container-mod-icon");
        }
    }

    @Override
    public void sa() {
        this.Jz = null;
    }

    @Override
    public boolean sc() {
        if (this.Jz != Jy) {
            Iterator<Object> iterator;
            if (this.Jz == null && C05656_nc.Gl != null) {
                boolean bl = true;
                if (C05656_nc.Gl instanceof C04083_ait && (!((C02615_Yt)((Object)(iterator = (C04083_ait)C05656_nc.Gl))).isShouldUseSettingsCategorySquares() || ((C02615_Yt)((Object)iterator)).getCurrentCategoryShown().isEmpty())) {
                    bl = false;
                }
                if (bl) {
                    this.Jz = Jy;
                    this.d(C05656_nc.Gl);
                    return false;
                }
            }
            this.Jz = Jy;
            C02613_Yr c02613_Yr = this.GA;
            if (c02613_Yr instanceof C04083_ait && ((C02615_Yt)((Object)(iterator = (C04083_ait)c02613_Yr))).isShouldUseSettingsCategorySquares() && !((C02615_Yt)((Object)iterator)).getCurrentCategoryShown().isEmpty()) {
                ((C02615_Yt)((Object)iterator)).setCurrentCategoryShown("");
            }
            if (Jy == C05702_oV.ALL) {
                for (C06310_zu<?> object : this.Gy.getChildren()) {
                    object.rE();
                }
                this.Gy.getChildren().clear();
                this.uM();
                this.sd();
                this.GC.d(new C06310_zu[]{new C01427_CX().bT("skyblock-all-mods-divider")});
                for (C06285_zV.N07683_a n07683_a : this.uL()) {
                    this.GC.a(n07683_a);
                    n07683_a.BP().bT("skyblock-all-mods-container-mod");
                }
                this.GC.Bl();
                return false;
            }
            if (Jy == C05702_oV.DEFAULT) {
                this.ah(true);
                this.sd();
                return true;
            }
            for (C06310_zu<?> c06310_zu : this.Gy.getChildren()) {
                c06310_zu.rE();
            }
            this.Gy.getChildren().clear();
            this.uM();
            return false;
        }
        return false;
    }

    private void uM() {
        this.Go.clear();
        this.d(C05125_db.getInstance().getActiveModProfile().getSkyblockAddons());
    }

    @Override
    protected boolean d(C02613_Yr c02613_Yr, String string) {
        if (!c02613_Yr.isShowInModslist()) {
            return false;
        }
        if (!string.isEmpty()) {
            Object object;
            boolean bl = false;
            ArrayList<String> arrayList = new ArrayList<String>(c02613_Yr.getNames());
            if (C05125_db.eX() && (object = c02613_Yr.getSection()) != null) {
                arrayList.add(((C04905_ayT)object).getName());
            }
            for (String string2 : arrayList) {
                if (!(string2 = string2.toLowerCase(Locale.ROOT).replaceAll(" ", "")).contains(string)) continue;
                bl = true;
                break;
            }
            if (!bl) {
                return false;
            }
        }
        return Jy == C05702_oV.DEFAULT || Jy == C05702_oV.ALL;
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        C05125_db.getInstance().fh().bxS();
        C05125_db.getInstance().fI().o(C05691_oK.class);
    }

    protected /* synthetic */ C06310_zu rK() {
        return this.rN();
    }
}

