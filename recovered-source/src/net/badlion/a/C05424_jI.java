/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01310_AM;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01373_BW;
import net.badlion.a.C01400_Bx;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01600_Fl;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01940_MG;
import net.badlion.a.C02535_XS;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02865_aDd;
import net.badlion.a.C03373_aNH;
import net.badlion.a.C05125_db;
import net.badlion.a.C05425_jJ;
import net.badlion.a.C05426_jK;
import net.badlion.a.C05439_jX;
import net.badlion.a.C05445_jd;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.cef.C06337_b;
import net.badlion.clientcommon.type.cosmetics.response.C06869_a;

public class C05424_jI
extends C06223_yM {
    private C03373_aNH category = C03373_aNH.OTHER;
    private C06285_zV BX;
    private C01523_EN<?> BY;
    private C01373_BW BZ;
    private C02804_aCV BN;

    public C05424_jI(Class<? extends C06223_yM> clazz) {
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        C06310_zu[] c06310_zuArray3 = new C06310_zu[3];
        c06310_zuArray3[0] = ((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-header-left")).d(new C01600_Fl("center-menu"));
        c06310_zuArray3[1] = ((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-header-center")).d(new C06310_zu[]{new C01729_IH("cosmetics-store-menu-header-center", (String)null, C01883_LC.b("Store", new Object[0])).s(() -> true), new C01729_IH("cosmetics-store-menu-header-center", (String)null, C01883_LC.b("Your Cosmetics", new Object[0])).f(() -> C05125_db.getInstance().fI().d(new C05439_jX(clazz), true))});
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        this.BY = ((C01523_EN)new C01523_EN().bT("cosmetics-store-menu-header-right-search")).B(string -> {
            if (this.BX != null) {
                this.BX.aK((String)string);
            }
        });
        c06310_zuArray4[0] = this.BY;
        c06310_zuArray4[1] = new C01299_AB("cosmetics-store-menu-header-right").f(() -> this.close(true));
        c06310_zuArray3[2] = ((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-header-right")).d(c06310_zuArray4);
        c06310_zuArray2[0] = ((C01325_Ab)new C01325_Ab().bT("cosmetics-store-menu-header")).d(c06310_zuArray3);
        c06310_zuArray2[1] = ((C01325_Ab)new C01325_Ab().bT("cosmetics-store-menu-sub-header")).d(new C06310_zu[]{new C01729_IH("cosmetics-store-menu-sub-header", (String)null, C01883_LC.b("Featured", new Object[0])).f(() -> {
            this.close();
            C05125_db.getInstance().fI().f(new C05425_jJ(this.zI()));
        }), new C01729_IH("cosmetics-store-menu-sub-header", (String)null, C01883_LC.b("Cosmetics", new Object[0])).s(() -> true), new C01729_IH("cosmetics-store-menu-sub-header-premium", (String)null, C01883_LC.b("Premium", new Object[0])).f(() -> {
            this.close();
            C05125_db.getInstance().fI().f(new C05426_jK(this.zI()));
        })});
        C06310_zu[] c06310_zuArray5 = new C06310_zu[3];
        c06310_zuArray5[0] = ((C01325_Ab)new C01325_Ab().bT("cosmetics-store-menu-content-container-cosmetic-selector")).l(this.qg());
        this.BX = ((C06285_zV)new C06285_zV().bT("cosmetics-store-menu-content-container-cosmetic-search")).n((Collection<C06285_zV.N07683_a>)this.qh());
        c06310_zuArray5[1] = this.BX;
        C06310_zu[] c06310_zuArray6 = new C06310_zu[1];
        this.BZ = (C01373_BW)new C01373_BW().bT("cosmetics-store-menu-content-container-player-viewer");
        c06310_zuArray6[0] = this.BZ;
        c06310_zuArray5[2] = ((C01325_Ab)new C01325_Ab().bT("cosmetics-store-menu-content-container-player-viewer-container")).d(c06310_zuArray6);
        c06310_zuArray2[2] = ((C01325_Ab)new C01325_Ab().bT("cosmetics-store-menu-content-container")).d(c06310_zuArray5);
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("cosmetics-store-menu-main-container")).d(c06310_zuArray2);
        Object t = ((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-root")).d(c06310_zuArray);
        this.p((C06310_zu<?>)t);
        this.init();
        this.g(clazz);
        this.aO(false);
        if (C05125_db.minecraft.kA() == null) {
            this.aN(true);
        }
        this.aM(true);
        this.aG(false);
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public void tick() {
        C06869_a c06869_a;
        super.tick();
        ArrayList<C02804_aCV> arrayList = new ArrayList<C02804_aCV>();
        if (this.BN != null) {
            arrayList.add(this.BN);
        }
        if ((c06869_a = C05125_db.getInstance().eY().bsd()) != null) {
            for (C02804_aCV c02804_aCV : c06869_a.bwQ().buF()) {
                if (this.BN != null && this.BN.brw() == c02804_aCV.brw()) continue;
                arrayList.add(c02804_aCV);
            }
        }
        this.BZ.o(arrayList);
    }

    private List<C06310_zu<?>> qg() {
        Set set = C05125_db.getInstance().eY().bsj().buL().stream().map(c02804_aCV -> c02804_aCV.brw().getCategory()).collect(Collectors.toSet());
        ArrayList arrayList = new ArrayList();
        for (C03373_aNH c03373_aNH : C03373_aNH.values()) {
            if (c03373_aNH != C03373_aNH.OTHER && !set.contains((Object)c03373_aNH)) continue;
            C01729_IH c01729_IH = new C01729_IH("new-cosmetics-menu-category-tab", this.c(c03373_aNH), C02865_aDd.i(c03373_aNH));
            arrayList.add((C06310_zu<?>)c01729_IH.s(() -> this.category.equals((Object)c03373_aNH)).f(() -> {
                this.category = c03373_aNH;
                this.BX.BN();
                this.BX.n((Collection<C06285_zV.N07683_a>)this.qh());
                this.BX.aK(this.BY.Eg().DU());
            }));
            if (c03373_aNH != C03373_aNH.OTHER) continue;
            c01729_IH.bT("new-cosmetics-menu-category-tab-centered");
        }
        return arrayList;
    }

    private List<C06285_zV.N07683_a> qh() {
        List<C02804_aCV> list = C05125_db.getInstance().eY().bsj().buL();
        if (Objects.requireNonNull(this.category) == C03373_aNH.OTHER) {
            ArrayList<C06285_zV.N07683_a> arrayList = new ArrayList<C06285_zV.N07683_a>();
            for (C03373_aNH c03373_aNH : C03373_aNH.values()) {
                List list2;
                if (c03373_aNH == C03373_aNH.OTHER || c03373_aNH == C03373_aNH.NAMETAG_ICONS || (list2 = list.stream().filter(c02804_aCV -> c02804_aCV.brw().getCategory().equals((Object)c03373_aNH)).collect(Collectors.toList())).isEmpty()) continue;
                arrayList.add(this.d(c03373_aNH));
                list2.stream().map(this::e).forEach(arrayList::add);
            }
            return arrayList;
        }
        return list.stream().filter(c02804_aCV -> c02804_aCV.brw().getCategory().equals((Object)this.category)).map(this::e).collect(Collectors.toList());
    }

    private C06285_zV.N07683_a d(C03373_aNH c03373_aNH) {
        Object t = ((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-category-separator")).d(new C06310_zu[]{new C01325_Ab().bT("cosmetics-store-menu-category-separator-line"), new C01331_Ah(C02865_aDd.i(c03373_aNH)).bT("cosmetics-store-menu-category-separator-text"), new C01325_Ab().bT("cosmetics-store-menu-category-separator-line")});
        return new C06285_zV.N07683_a("", (C06310_zu<?>)t, c03373_aNH.name(), true);
    }

    private C06285_zV.N07683_a e(C02804_aCV c02804_aCV) {
        return new C06285_zV.N07683_a(c02804_aCV.getName(), this.f(c02804_aCV), c02804_aCV.brw().getCategory().name());
    }

    private C06310_zu<?> f(C02804_aCV c02804_aCV) {
        boolean bl = C06337_b.gE() && C01940_MG.dh("in-game-purchase");
        return ((C01310_AM)((C01310_AM)((C01348_Ay)new C01310_AM().j(() -> Objects.equals(this.BN, c02804_aCV))).f(() -> {
            this.BN = c02804_aCV;
        })).bT("cosmetics-store-menu-element-cosmetics")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-element-header")).d(new C06310_zu[]{(c02804_aCV.brr() ? new C01322_AY(c02804_aCV.getModColor()).bJ(true) : new C06309_zt()).bT("cosmetics-store-menu-element-header-color"), new C01331_Ah(c02804_aCV.getName()).bT("cosmetics-store-menu-element-header-title"), new C06309_zt().bT("cosmetics-store-menu-element-header-btn")}), new C01400_Bx(c02804_aCV).bT("cosmetics-store-menu-element-preview"), ((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-element-footer")).bT("cosmetics-store-menu-element-footer" + (bl ? "-large" : ""))).y(bl ? (C06310_zu<?>)((C06310_zu)((C01348_Ay)new C01348_Ay().bT("cosmetics-store-menu-element-footer-button")).f(() -> C05125_db.getInstance().fI().a((C06223_yM)new C05445_jd(c02804_aCV.brB()), true))).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Buy Now", new Object[0])).bT("cosmetics-store-menu-element-footer-price")}) : null)).d(new C06310_zu[]{((C06310_zu)((C01348_Ay)new C01348_Ay().bT("cosmetics-store-menu-element-footer-button")).f(() -> this.g(c02804_aCV))).d(new C06310_zu[]{c02804_aCV.brD() != 0 ? new C01331_Ah("\u00a7m$" + String.format(Locale.ROOT, "%.2f", (double)c02804_aCV.brD() / 100.0)).bT("cosmetics-store-menu-element-footer-discount-price") : null, new C01331_Ah("$" + String.format(Locale.ROOT, "%.2f", (double)c02804_aCV.brC() / 100.0)).bT("cosmetics-store-menu-element-footer-price")})})});
    }

    private String c(C03373_aNH c03373_aNH) {
        if (c03373_aNH == C03373_aNH.OTHER) {
            return null;
        }
        String string = "cosmetics-category-icon-" + c03373_aNH.getIconName();
        if (!C05125_db.jl.md(string)) {
            C05125_db.jl.ad(string, "blc/textures/slideout/cosmetics/" + c03373_aNH.getIconName() + ".png");
        }
        return string;
    }

    private void g(C02804_aCV c02804_aCV) {
        try {
            C05125_db.minecraft.dI(C02535_XS.a("https://store.badlion.net/product/" + c02804_aCV.brB(), "store", "minecraft", "cosmetics"));
        }
        catch (URISyntaxException uRISyntaxException) {
            C05125_db.minecraft.dI("https://store.badlion.net/product/" + c02804_aCV.brB());
        }
    }
}

