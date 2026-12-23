/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.net.URISyntaxException;
import java.util.Iterator;
import java.util.Random;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01340_Aq;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01428_CY;
import net.badlion.a.C01483_Da;
import net.badlion.a.C01554_Es;
import net.badlion.a.C01555_Et;
import net.badlion.a.C01563_FA;
import net.badlion.a.C01585_FW;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01803_Jc;
import net.badlion.a.C01804_Jd;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02535_XS;
import net.badlion.a.C02573_YD;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C05125_db;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05575_mA;
import net.badlion.a.C05576_mB;
import net.badlion.a.C05577_mC;
import net.badlion.a.C05578_mD;
import net.badlion.a.C05625_my;
import net.badlion.a.C05626_mz;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.C06624_aB;
import net.badlion.clientcommon.util.C07008_bo;

public class C05624_mx
extends C05656_nc {
    protected final C01554_Es<?> FJ = this.rJ();

    public C05624_mx() {
        this.BI = this.FJ.sk();
        this.BI.B(this::aK);
        this.FJ.a(C03084_aHk.MODS);
        this.p(this.FJ);
        this.ah(false);
        this.zy().v(this.FJ);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.a(new C06234_yX(C06292_zc.CENTER, 100L));
    }

    @Override
    public void ah(boolean bl) {
        if (this.Gx == null) {
            C06310_zu[] c06310_zuArray = new C06310_zu[1];
            this.Gy = (C06309_zt)((C06309_zt)new C06309_zt().bT("cmm-mods-container-main")).y(this.rK());
            c06310_zuArray[0] = this.Gy;
            this.Gx = (C06309_zt)((C06309_zt)new C06309_zt().bT("cmm-mods-container-anchor")).d(c06310_zuArray);
        }
        this.rL();
        this.FJ.aW(C01883_LC.b("Filters", new Object[0]));
        for (C02618_Yw c02618_Yw : C02618_Yw.values()) {
            if (c02618_Yw == C02618_Yw.HYPIXEL && !C05125_db.getInstance().fr().is1_8AndUp()) continue;
            this.a(c02618_Yw);
        }
        C06310_zu<?> c06310_zu = C05624_mx.ai(false);
        if (c06310_zu != null) {
            this.aO(false);
            this.FJ.st().y(c06310_zu);
        }
        if (this.FJ.st().isRegistered()) {
            this.FJ.st().Bl();
        }
        super.ah(bl);
    }

    public static C06310_zu<?> ai(boolean bl) {
        String string;
        C01300_AC c01300_AC;
        String string2;
        if (C05125_db.getInstance().getWrapper().getPermissions().contains("premiumplus")) {
            return null;
        }
        boolean bl2 = C05125_db.getInstance().getWrapper().getPermissions().contains("insider");
        int n = new Random(C05125_db.getInstance().getWrapper().getBadlionUUID().hashCode()).nextInt(3) + 1;
        String string3 = bl ? "mod-menu-ad" : "mod-menu-ad" + n;
        String string4 = string2 = bl ? "premium-sales" : "premium-test";
        C05270_gN c05270_gN = bl || n == 1 ? (bl2 ? C05272_gP.zL : C05272_gP.zJ) : (n == 2 ? C05272_gP.zT : C05272_gP.zU);
        C01300_AC c01300_AC2 = c01300_AC = bl || n == 1 ? new C01300_AC() : new C01300_AC("center-igm-premium-upsell", c05270_gN);
        if (C05125_db.getInstance().fh().bxT()) {
            string = ((C01325_Ab)new C01325_Ab().bT("lite-center-igm-premium-upsell-sale")).d(new C06310_zu[]{((C06310_zu)new C01328_Ae(C05272_gP.zS).a(C01328_Ae.N02077_a.VERTICAL)).bT("lite-center-igm-premium-upsell-sale-icon"), new C01331_Ah(C01883_LC.b("20% Sale", new Object[0])).bT("lite-center-igm-premium-upsell-sale-text")});
            if (bl || n == 1) {
                c01300_AC.y((C06310_zu<?>)((Object)string));
            } else {
                c01300_AC.a(0, (C06310_zu<?>)((Object)string));
            }
        }
        ((C01348_Ay)((C01348_Ay)((C01348_Ay)((C06310_zu)c01300_AC.bE(true)).a(new C01803_Jc().a(C01804_Jd.NEW_USER))).bT(bl ? "left-center-igm-premium-upsell" : "center-igm-premium-upsell")).bV("premium+UpsellAd")).f(() -> {
            try {
                C05125_db.minecraft.dI(C02535_XS.a("https://store.badlion.net/category/premium", string2, "minecraft-client", string3));
            }
            catch (URISyntaxException uRISyntaxException) {
                C05125_db.minecraft.dI("https://store.badlion.net/category/premium");
            }
        });
        if (bl || n == 1) {
            string = bl2 ? C01883_LC.b("Premium+", new Object[0]) : C01883_LC.b("Premium", new Object[0]);
            c01300_AC.y((C06310_zu<?>)((C01325_Ab)new C01325_Ab().bT("lite-center-igm-premium-upsell-icon-container")).d(new C06310_zu[]{new C01328_Ae(c05270_gN).bT("lite-center-igm-premium-upsell-icon"), ((C01331_Ah)new C01331_Ah(string + C01883_LC.b(" Features", new Object[0])).N(true)).bT("lite-center-igm-premium-upsell-title"), bl ? ((C01331_Ah)new C01331_Ah(C01883_LC.b(C05125_db.getInstance().fh().bxR(), new Object[0])).N(true)).bT("left-lite-center-igm-premium-upsell-text") : null}));
        }
        if (!bl && n == 1) {
            c01300_AC.y((C06310_zu<?>)((C01325_Ab)new C01325_Ab().bT("lite-center-igm-premium-upsell-text-container")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b(C05125_db.getInstance().fh().bxR(), new Object[0])).N(true)).bT("lite-center-igm-premium-upsell-text")}));
        }
        return c01300_AC;
    }

    @Override
    public void d(C02613_Yr c02613_Yr) {
        super.se();
        String string = c02613_Yr.isEnabled() ? C01883_LC.b("Enabled", new Object[0]) : C01883_LC.b("Disabled", new Object[0]);
        String string2 = c02613_Yr.isEnabled() ? "cmm-mod-options-footer-enable-btn" : "cmm-mod-options-footer-disable-btn";
        C02615_Yt c02615_Yt = (C02615_Yt)c02613_Yr;
        String string3 = c02615_Yt.isShouldUseSettingsCategorySquares() && c02615_Yt.getCurrentCategoryShown().isEmpty() ? "cmm-mod-category-squares-options-search" : "cmm-mod-options-search";
        Object t = ((C01312_AO)new C01312_AO(string).bT(string2)).f(() -> {
            if (!c02613_Yr.isForceDisabled() && !c02613_Yr.isForceEnabled()) {
                c02613_Yr.setEnabled(!c02613_Yr.isEnabled());
                this.d(c02613_Yr);
                this.Gx = null;
            }
        });
        this.a(c02613_Yr, (C01340_Aq<?>)t);
        C02573_YD c02573_YD = C05125_db.getInstance().getModProfileManager();
        boolean bl = false;
        boolean bl2 = false;
        if (!C05125_db.getInstance().fu().a(c02613_Yr)) {
            if (c02613_Yr instanceof C06624_aB || c02573_YD.aol().containsKey(c02613_Yr.getClass())) {
                bl = true;
            } else if (c02573_YD.v(c02613_Yr.getClass()) && !C05125_db.getInstance().fu().c(c02613_Yr)) {
                bl2 = true;
            }
        }
        C06310_zu<?> c06310_zu = null;
        if (bl || bl2) {
            c06310_zu = (C06310_zu<?>)((C01325_Ab)new C01325_Ab().bT("cmm-new-mod-tag-container")).d(new C06310_zu[]{new C01331_Ah(bl ? C01883_LC.b("New", new Object[0]) : C01883_LC.b("Updated", new Object[0])).bT("cmm-new-mod-tag-container-text")});
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = this.a(c02615_Yt, c06310_zu);
        this.GC = (C06285_zV)new C06285_zV().bT(string3);
        c06310_zuArray[1] = this.GC;
        c06310_zuArray[2] = this.b(c02615_Yt, (C06310_zu<?>)t);
        this.GB = (C06309_zt)((C06309_zt)new C06309_zt().bT("cmm-mod-options")).d(c06310_zuArray);
        this.l(c02613_Yr);
        this.rL();
        this.FJ.aW(C01883_LC.b("Go To", new Object[0]));
        this.a((C02615_Yt)c02613_Yr);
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
        return (C01554_Es)new C01555_Et(C01883_LC.b("Filters", new Object[0])).d(c06310_zuArray);
    }

    protected C01585_FW a(C02613_Yr c02613_Yr, C07008_bo c07008_bo) {
        return new C01585_FW(this, c02613_Yr, c07008_bo, "cmm");
    }

    @Override
    protected C06310_zu<?> rK() {
        this.Gz = ((C01428_CY)new C01428_CY().bT("cmm-mods-container-dragdrop")).b(new C05626_mz(this)).c(new C05625_my(this));
        for (C07008_bo c07008_bo : C05125_db.getInstance().getActiveModProfile().getModCategories().bCj()) {
            this.a(c07008_bo);
        }
        return this.Gz;
    }

    protected void a(C07008_bo c07008_bo) {
        this.Gz.d(new C01483_Da(new C01563_FA(this, c07008_bo)));
        if (c07008_bo.isOpen()) {
            for (C02613_Yr c02613_Yr : c07008_bo.bCq()) {
                if (!this.Go.contains(c02613_Yr)) continue;
                this.Gz.d(new C01483_Da(this.a(c02613_Yr, c07008_bo)).g(c02613_Yr.getClass()));
            }
        }
    }

    protected C06310_zu<?> a(C02615_Yt c02615_Yt, C06310_zu<?> c06310_zu) {
        return ((C01325_Ab)new C01325_Ab().bT("cmm-mod-options-header-main")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("cmm-mod-options-header")).d(new C06310_zu[]{new C01331_Ah(c02615_Yt.getDisplayName() + (!c02615_Yt.getCurrentCategoryShown().isEmpty() ? " - " + c02615_Yt.getCurrentCategoryShown() : "")).bT("cmm-mod-options-header-title"), c06310_zu, this.k(c02615_Yt)}), new C01331_Ah(C01883_LC.translate(c02615_Yt.getDescription(), new Object[0])).bT("cmm-mod-options-desc"), new C01427_CX().bT("cmm-mod-options-div")});
    }

    protected C06310_zu<?> b(C02615_Yt c02615_Yt, C06310_zu<?> c06310_zu) {
        return ((C01325_Ab)new C01325_Ab().bT("cmm-mod-options-footer-container")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Reset Mod", new Object[0])).bT("cmm-mod-options-footer-reset-btn")).f(new C05575_mA(this, c02615_Yt)), c06310_zu});
    }

    public void rL() {
        this.aj(false);
    }

    public void aj(boolean bl) {
        if (!this.FJ.st().isRegistered()) {
            return;
        }
        Iterator<C06310_zu<?>> iterator = this.FJ.st().getChildren().iterator();
        while (iterator.hasNext()) {
            C06310_zu<?> c06310_zu = iterator.next();
            if (c06310_zu instanceof C01331_Ah && !bl) continue;
            c06310_zu.rE();
            iterator.remove();
        }
    }

    public void a(C02618_Yw c02618_Yw) {
        this.FJ.st().y((C06310_zu<?>)new C01729_IH("center-igm-filter-tab", c02618_Yw.getTexture(), c02618_Yw.getName()).s(new C05577_mC(this, c02618_Yw)).f(new C05576_mB(this, c02618_Yw)));
    }

    protected void a(C02615_Yt c02615_Yt) {
        this.rL();
        this.FJ.aW(C01883_LC.b("Go To", new Object[0]));
        for (String string : this.GF.keySet()) {
            this.aQ(string);
        }
    }

    public void aQ(String string) {
        this.FJ.st().y((C06310_zu<?>)new C01729_IH("center-igm-filter-tab-to", (String)null, string).f(new C05578_mD(this, string)));
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        C05125_db.getInstance().fh().bxS();
    }

    public C01554_Es<?> rM() {
        return this.FJ;
    }
}

