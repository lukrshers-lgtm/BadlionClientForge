/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01340_Aq;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01428_CY;
import net.badlion.a.C01483_Da;
import net.badlion.a.C01488_Df;
import net.badlion.a.C01558_Ew;
import net.badlion.a.C01563_FA;
import net.badlion.a.C01583_FU;
import net.badlion.a.C01585_FW;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02573_YD;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C05125_db;
import net.badlion.a.C05656_nc;
import net.badlion.a.C05657_nd;
import net.badlion.a.C05805_qS;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.C06624_aB;
import net.badlion.clientcommon.util.C07008_bo;

public class C05579_mE
extends C05656_nc {
    private final C01558_Ew<?> FO;
    private final boolean FP = C05125_db.getInstance().fu().hl() == C05657_nd.SLIDEOUT_SQUARE;

    public C05579_mE() {
        this.FO = this.rO();
        this.BI = this.FO.sk();
        this.BI.B(this::aK);
        this.FO.a(C03084_aHk.MODS);
        this.zy().v(this.FO);
        this.p(this.FO);
        this.ah(false);
        this.a(new C06234_yX(C06292_zc.RIGHT, 100L));
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public void ah(boolean bl) {
        if (this.Gx == null) {
            C06310_zu[] c06310_zuArray = new C06310_zu[1];
            this.Gy = (C06309_zt)((C06309_zt)new C06309_zt().bT("smm-mods-container-main")).y(this.rN());
            c06310_zuArray[0] = this.Gy;
            this.Gx = (C06309_zt)((C06309_zt)new C06309_zt().bT("smm-mods-container-anchor")).d(c06310_zuArray);
        }
        super.ah(bl);
        if (bl) {
            this.FO.a(C01883_LC.b("Filter", new Object[0]), C02618_Yw.ALL, C02618_Yw.values(), c02618_Yw -> {
                this.Gu = c02618_Yw;
                if (this.GB == null) {
                    this.Gy.Bj().Bz().nF();
                } else {
                    this.ah(true);
                }
            }, C02618_Yw::getName);
        }
    }

    @Override
    public void d(C02613_Yr c02613_Yr) {
        super.se();
        String string2 = c02613_Yr.isEnabled() ? C01883_LC.b("Enabled", new Object[0]) : C01883_LC.b("Disabled", new Object[0]);
        String string3 = c02613_Yr.isEnabled() ? "smm-mod-options-footer-enable-btn" : "smm-mod-options-footer-disable-btn";
        C02615_Yt c02615_Yt = (C02615_Yt)c02613_Yr;
        String string4 = c02615_Yt.isShouldUseSettingsCategorySquares() && c02615_Yt.getCurrentCategoryShown().isEmpty() ? "smm-mods-container-main" : "smm-mod-options-search";
        Object t = ((C01312_AO)new C01312_AO(string2).bT(string3)).f(() -> {
            if (!c02613_Yr.isForceDisabled() && !c02613_Yr.isForceEnabled()) {
                c02613_Yr.setEnabled(!c02613_Yr.isEnabled());
                this.d(c02613_Yr);
                this.Gx = null;
            }
        });
        this.a(c02613_Yr, (C01340_Aq<?>)t);
        C02573_YD c02573_YD = C05125_db.getInstance().getWrapper().getModProfileManager();
        boolean bl = false;
        boolean bl2 = false;
        if (!C05125_db.getInstance().fu().a(c02613_Yr)) {
            if (c02613_Yr instanceof C06624_aB || c02573_YD.aol().containsKey(c02613_Yr.getClass())) {
                bl = true;
            } else if (c02573_YD.v(c02613_Yr.getClass()) && !C05125_db.getInstance().fu().c(c02613_Yr)) {
                bl2 = true;
            }
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[5];
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("smm-mod-options-header")).d(new C06310_zu[]{new C01331_Ah(c02613_Yr.getDisplayName()).bT("smm-mod-options-header-title"), bl || bl2 ? ((C01325_Ab)new C01325_Ab().bT("smm-new-mod-tag-container")).d(new C06310_zu[]{new C01331_Ah(bl ? C01883_LC.b("New", new Object[0]) : C01883_LC.b("Updated", new Object[0])).bT("smm-new-mod-tag-container-text")}) : null, this.f(c02613_Yr, "sidebar")});
        c06310_zuArray[1] = new C01331_Ah(C01883_LC.translate(c02613_Yr.getDescription(), new Object[0])).bT("smm-mod-options-desc");
        c06310_zuArray[2] = new C01427_CX().bT("smm-mod-options-div");
        this.GC = (C06285_zV)new C06285_zV().bT(string4);
        c06310_zuArray[3] = this.GC;
        c06310_zuArray[4] = ((C01325_Ab)new C01325_Ab().bT("smm-mod-options-footer-container")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Reset Mod", new Object[0])).bT("smm-mod-options-footer-reset-btn")).f(() -> {
            C05805_qS c05805_qS = new C05805_qS(c02613_Yr);
            C05125_db.getInstance().fI().a((C06223_yM)c05805_qS, true);
        }), t});
        this.GB = (C06309_zt)((C06309_zt)new C06309_zt().bT("smm-mod-options")).d(c06310_zuArray);
        this.l(c02613_Yr);
        ArrayList arrayList = new ArrayList(this.GF.keySet());
        if (arrayList.size() == 0) {
            arrayList.add(C01883_LC.cW("All"));
        }
        String[] stringArray = new String[arrayList.size()];
        arrayList.toArray(stringArray);
        String string5 = c02615_Yt.getCurrentCategoryShown().isEmpty() ? C01883_LC.b("Overview", new Object[0]) : c02615_Yt.getCurrentCategoryShown();
        this.FO.a(C01883_LC.b("Category", new Object[0]), string5, stringArray, string -> {
            C02615_Yt c02615_Yt;
            boolean bl;
            C02613_Yr c02613_Yr = this.GA;
            boolean bl2 = bl = c02613_Yr != null;
            if (bl && (c02615_Yt = (C02615_Yt)c02613_Yr).isShouldUseSettingsCategorySquares()) {
                c02615_Yt.setCurrentCategoryShown((String)string);
                this.d(c02613_Yr);
                return;
            }
            this.aT((String)string);
        }, string -> string);
        if (this.Gx != null) {
            this.Gx.rE();
            this.Gw.getChildren().remove(this.Gx);
        }
        this.Gw.y(this.GB);
        this.GB.k(this);
        this.Gw.Bl();
        super.d(c02613_Yr);
    }

    protected C01428_CY rN() {
        this.Gz = ((C01428_CY)new C01428_CY().bT("smm-mods-container-dragdrop-row")).b((C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) -> this.a(c01483_Da, c01483_Da2)).c((C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) -> {
            boolean bl = this.b(c01483_Da, c01483_Da2);
            if (bl) {
                this.sa();
            }
            return bl;
        });
        for (C07008_bo c07008_bo : C05125_db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCj()) {
            this.a(c07008_bo);
        }
        return this.Gz;
    }

    protected void a(C07008_bo c07008_bo) {
        this.Gz.d(new C01483_Da(new C01563_FA(this, c07008_bo)));
        if (c07008_bo.isOpen()) {
            for (C02613_Yr c02613_Yr : c07008_bo.bCq()) {
                if (!this.Go.contains(c02613_Yr)) continue;
                if (this.FP) {
                    this.Gz.d(new C01483_Da(new C01585_FW(this, c02613_Yr, c07008_bo, "smm")).g(c02613_Yr.getClass()));
                    continue;
                }
                this.Gz.d(new C01483_Da(new C01583_FU(this, c02613_Yr, c07008_bo, "smm-row")).g(c02613_Yr.getClass()));
            }
        }
    }

    protected C01558_Ew<?> rO() {
        boolean bl = !C05125_db.getInstance().fr().is1_8AndUp();
        C01488_Df[] c01488_DfArray = new C02618_Yw[C02618_Yw.values().length - (bl ? 1 : 0)];
        int n = 0;
        for (C02618_Yw c02618_Yw2 : C02618_Yw.values()) {
            if (c02618_Yw2 == C02618_Yw.HYPIXEL && bl) continue;
            c01488_DfArray[n] = c02618_Yw2;
            ++n;
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.Gw = (C06309_zt)new C06309_zt().bT("smm-mods-container");
        c06310_zuArray[0] = this.Gw;
        return (C01558_Ew)new C01558_Ew(C01883_LC.b("Filter", new Object[0]), (C01488_Df)C02618_Yw.ALL, c01488_DfArray, c02618_Yw -> {
            this.Gu = c02618_Yw;
            if (this.GB == null) {
                this.Gy.Bj().Bz().nF();
            }
        }, C02618_Yw::getName).d(c06310_zuArray);
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        C05125_db.getInstance().fh().bxS();
    }

    protected /* synthetic */ C06310_zu rK() {
        return this.rN();
    }
}

