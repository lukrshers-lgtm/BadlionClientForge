/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01428_CY;
import net.badlion.a.C01483_Da;
import net.badlion.a.C01488_Df;
import net.badlion.a.C01511_EB;
import net.badlion.a.C01558_Ew;
import net.badlion.a.C01609_Fu;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04905_ayT;
import net.badlion.a.C05125_db;
import net.badlion.a.C05579_mE;
import net.badlion.a.C05597_mW;
import net.badlion.a.C05656_nc;
import net.badlion.a.C05673_nt;
import net.badlion.a.C05676_nw;
import net.badlion.a.C05677_nx;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07008_bo;

public class C05655_nb
extends C05579_mE {
    private static C04905_ayT Ge = null;
    private List<C05673_nt> Gg;
    private Set<C04905_ayT> Gh;

    public C05655_nb() {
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
        super.ah(bl);
        if (bl) {
            C05656_nc.Gl = null;
            Ge = null;
        }
        this.BI.Eg().cb(true);
    }

    @Override
    protected C01428_CY rN() {
        this.Gz = ((C01428_CY)new C01428_CY().bT("smm-mods-container-dragdrop-row")).a((C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) -> false).b((C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) -> false).c((C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) -> false);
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
            if (!this.Go.contains(c02613_Yr) || C05597_mW.Gf != C02618_Yw.ALL && !c02613_Yr.getModFilters().contains(C05597_mW.Gf)) continue;
            C04905_ayT c04905_ayT = c02613_Yr.getSection();
            if (c04905_ayT != null) {
                if (this.sg().isEmpty()) {
                    if (!this.Gh.add(c04905_ayT)) continue;
                    this.Gg.add(new C05677_nx(c04905_ayT));
                    continue;
                }
                this.Gg.add(new C05676_nw(c02613_Yr, c07008_bo, true));
                continue;
            }
            this.Gg.add(new C05676_nw(c02613_Yr, c07008_bo));
        }
    }

    public void a(C04905_ayT c04905_ayT) {
        super.se();
        C06310_zu[] c06310_zuArray = new C06310_zu[4];
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("smm-mod-options-header")).d(new C06310_zu[]{new C01331_Ah(c04905_ayT.getName()).bT("smm-mod-options-header-title"), ((C06309_zt)new C06309_zt().bT("sidebar-mod-options-info-container")).d(new C06310_zu[]{new C01299_AB("mod-options").f(() -> this.ah(true))})});
        c06310_zuArray[1] = new C01331_Ah(C01883_LC.translate(c04905_ayT.getDescription(), new Object[0])).bT("smm-mod-options-desc");
        c06310_zuArray[2] = new C01427_CX().bT("smm-mod-options-div");
        this.GC = (C06285_zV)new C06285_zV().bT("smm-mods-container-main");
        c06310_zuArray[3] = this.GC;
        this.GB = (C06309_zt)((C06309_zt)new C06309_zt().bT("smm-mod-options")).d(c06310_zuArray);
        ArrayList<C05676_nw> arrayList = new ArrayList<C05676_nw>();
        C07008_bo c07008_bo = C05125_db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCk();
        for (C02613_Yr object : c04905_ayT.bnd()) {
            arrayList.add(new C05676_nw(object, c07008_bo));
        }
        Collections.sort(arrayList);
        for (C05676_nw c05676_nw : arrayList) {
            C01609_Fu c01609_Fu = new C01609_Fu(true, this, c05676_nw.sy(), c05676_nw.getCategory(), "side-lite", false);
            this.GC.a(new C06285_zV.N07683_a(c05676_nw.getDisplayName(), c01609_Fu));
        }
        if (this.Gx != null) {
            this.Gx.rE();
            this.Gw.getChildren().remove(this.Gx);
        }
        this.Gw.y(this.GB);
        this.GB.k(this);
        this.Gw.Bl();
        this.BI.Eg().cf("");
        Ge = c04905_ayT;
        C05656_nc.Gm = C05125_db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo();
    }

    @Override
    public void d(C02613_Yr c02613_Yr) {
        super.d(c02613_Yr);
        Ge = null;
    }

    @Override
    protected C06310_zu<?> g(C02613_Yr c02613_Yr) {
        return (C06310_zu)((C01299_AB)new C01299_AB("mod-options").f(() -> {
            C02615_Yt c02615_Yt = (C02615_Yt)c02613_Yr;
            if (c02615_Yt.isShouldUseSettingsCategorySquares()) {
                if (c02615_Yt.getCurrentCategoryShown().isEmpty()) {
                    this.ah(true);
                } else {
                    c02615_Yt.setCurrentCategoryShown("");
                    this.d(c02613_Yr);
                }
                return;
            }
            if (c02613_Yr.getSection() != null) {
                C05656_nc.Gl = null;
                this.a(c02613_Yr.getSection());
                return;
            }
            this.ah(true);
        })).R(8.0f);
    }

    @Override
    protected C01558_Ew<?> rO() {
        C01488_Df[] c01488_DfArray = new C02618_Yw[C02618_Yw.values().length];
        int n = 0;
        C02618_Yw[] c02618_YwArray = C02618_Yw.values();
        int n2 = c02618_YwArray.length;
        for (int i = 0; i < n2; ++i) {
            C02618_Yw c02618_Yw2;
            c01488_DfArray[n] = c02618_Yw2 = c02618_YwArray[i];
            ++n;
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.Gw = (C06309_zt)new C06309_zt().bT("smm-mods-container");
        c06310_zuArray[0] = this.Gw;
        return (C01558_Ew)new C01511_EB(C01883_LC.b("Filter", new Object[0]), (C01488_Df)C02618_Yw.ALL, c01488_DfArray, c02618_Yw -> {
            this.Gu = c02618_Yw;
            if (this.GB == null) {
                this.Gy.Bj().Bz().nF();
            }
        }, C02618_Yw::getName).d(c06310_zuArray);
    }

    @Override
    protected /* synthetic */ C06310_zu rK() {
        return this.rN();
    }
}

