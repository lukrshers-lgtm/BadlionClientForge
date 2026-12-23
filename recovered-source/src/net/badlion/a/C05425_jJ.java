/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.net.URISyntaxException;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.stream.Collectors;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01400_Bx;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01600_Fl;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02535_XS;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03373_aNH;
import net.badlion.a.C05125_db;
import net.badlion.a.C05424_jI;
import net.badlion.a.C05426_jK;
import net.badlion.a.C05439_jX;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06241_ye;
import net.badlion.a.C06247_yk;
import net.badlion.a.C06277_zN;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05425_jJ
extends C06223_yM {
    private C06277_zN<?> Ca;

    public C05425_jJ(Class<? extends C06223_yM> clazz) {
        C06247_yk.za().ifPresent(c06241_ye -> c06241_ye.aB(true));
        List list = C05125_db.getInstance().eY().bsj().buL().stream().filter(c02804_aCV -> c02804_aCV.brw().getCategory() != C03373_aNH.OTHER).collect(Collectors.toList());
        String string2 = "https://store.badlion.net/";
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        c06310_zuArray2[0] = ((C01325_Ab)new C01325_Ab().bT("cosmetics-store-menu-header")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-header-left")).d(new C01600_Fl("center-menu")), ((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-header-center")).d(new C06310_zu[]{new C01729_IH("cosmetics-store-menu-header-center", (String)null, C01883_LC.b("Store", new Object[0])).s(() -> true), new C01729_IH("cosmetics-store-menu-header-center", (String)null, C01883_LC.b("Your Cosmetics", new Object[0])).f(() -> C05125_db.getInstance().fI().d(new C05439_jX(clazz), true))}), ((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-header-right")).d(new C06310_zu[]{((C01523_EN)new C01523_EN().bT("cosmetics-store-menu-header-right-search")).B(string -> {
            if (this.Ca != null) {
                this.Ca.aK((String)string);
            }
        }), new C01299_AB("cosmetics-store-menu-header-right").f(() -> this.close(true))})});
        c06310_zuArray2[1] = ((C01325_Ab)new C01325_Ab().bT("cosmetics-store-menu-sub-header")).d(new C06310_zu[]{new C01729_IH("cosmetics-store-menu-sub-header", (String)null, C01883_LC.b("Featured", new Object[0])).s(() -> true), new C01729_IH("cosmetics-store-menu-sub-header", (String)null, C01883_LC.b("Cosmetics", new Object[0])).f(() -> {
            this.close();
            C05125_db.getInstance().fI().f(new C05424_jI(this.zI()));
        }), new C01729_IH("cosmetics-store-menu-sub-header-premium", (String)null, C01883_LC.b("Premium", new Object[0])).f(() -> {
            this.close();
            C05125_db.getInstance().fI().f(new C05426_jK(this.zI()));
        })});
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        c06310_zuArray3[0] = ((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-content-container-left")).d(new C06310_zu[]{((C01300_AC)new C01300_AC("cosmetics-store-menu-content-container-left-image", C06247_yk.za().map(C06241_ye::getTextureKey).orElse(null)).f(() -> {
            try {
                C05125_db.minecraft.dI(C02535_XS.a(string2, "store", "minecraft", "mainpromo"));
            }
            catch (URISyntaxException uRISyntaxException) {
                C05125_db.minecraft.dI(string2);
            }
        })).b(C01328_Ae.N02077_a.BOTH), ((C01325_Ab)new C01325_Ab().bT("cosmetics-store-menu-content-container-left-hot")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("What's Hot!", new Object[0])).bT("cosmetics-store-menu-content-container-left-hot-title"), new C01331_Ah(C01883_LC.b("12d 10h 30m", new Object[0])).bT("cosmetics-store-menu-content-container-left-hot-time"), ((C01325_Ab)new C01325_Ab().bT("cosmetics-store-menu-content-container-left-hot-content")).l(this.ql())})});
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        this.Ca = (C06277_zN)new C06277_zN<C02804_aCV>(30, 4, list, c02804_aCV -> this.a((C02804_aCV)c02804_aCV, false)).b((T c02804_aCV, String string) -> c02804_aCV.getName().toLowerCase(Locale.ROOT).contains(string.toLowerCase(Locale.ROOT))).bT("cosmetics-store-menu-content-container-right-content");
        c06310_zuArray4[0] = this.Ca;
        c06310_zuArray4[1] = ((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-content-container-right-bottom")).d(new C06310_zu[]{new C01312_AO("cosmetics-store-menu-content-container-right", C01883_LC.b("View More", new Object[0])).f(() -> {
            try {
                C05125_db.minecraft.dI(C02535_XS.a(string2, "store", "minecraft", "viewmore"));
            }
            catch (URISyntaxException uRISyntaxException) {
                C05125_db.minecraft.dI(string2);
            }
        })});
        c06310_zuArray3[1] = ((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-content-container-right")).d(c06310_zuArray4);
        c06310_zuArray2[2] = ((C01325_Ab)new C01325_Ab().bT("cosmetics-store-menu-content-container")).d(c06310_zuArray3);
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

    private List<C06310_zu<?>> ql() {
        return C05125_db.getInstance().eY().bsj().buL().stream().filter(c02804_aCV -> Objects.nonNull(c02804_aCV.brx())).filter(c02804_aCV -> c02804_aCV.brx().has("hot_cosmetic")).filter(c02804_aCV -> c02804_aCV.brx().get("hot_cosmetic").getAsBoolean()).map(c02804_aCV -> this.a((C02804_aCV)c02804_aCV, true)).collect(Collectors.toList());
    }

    private C06310_zu<?> a(C02804_aCV c02804_aCV, boolean bl) {
        return ((C01325_Ab)new C01325_Ab().bT("cosmetics-store-menu-element" + (bl ? "-featured" : ""))).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-element-header")).d(new C06310_zu[]{(c02804_aCV.brr() ? new C01322_AY(c02804_aCV.getModColor()).bJ(true) : new C06309_zt()).bT("cosmetics-store-menu-element-header-color"), new C01331_Ah(c02804_aCV.getName()).bT("cosmetics-store-menu-element-header-title"), new C06309_zt().bT("cosmetics-store-menu-element-header-btn")}), new C01400_Bx(c02804_aCV).bT("cosmetics-store-menu-element-preview"), ((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-element-footer")).d(new C06310_zu[]{((C06310_zu)((C01348_Ay)new C01348_Ay().bT("cosmetics-store-menu-element-footer-button")).f(() -> this.b(c02804_aCV, bl))).d(new C06310_zu[]{c02804_aCV.brD() != 0 ? new C01331_Ah("\u00a7m$" + String.format(Locale.ROOT, "%.2f", (double)c02804_aCV.brD() / 100.0)).bT("cosmetics-store-menu-element-footer-discount-price") : null, new C01331_Ah("$" + String.format(Locale.ROOT, "%.2f", (double)c02804_aCV.brC() / 100.0)).bT("cosmetics-store-menu-element-footer-price")})})});
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        C06247_yk.za().ifPresent(C06241_ye::yN);
    }

    private void b(C02804_aCV c02804_aCV, boolean bl) {
        try {
            C05125_db.minecraft.dI(C02535_XS.a("https://store.badlion.net/product/" + c02804_aCV.brB(), "store", "minecraft", bl ? "whatshot" : "featured"));
        }
        catch (URISyntaxException uRISyntaxException) {
            C05125_db.minecraft.dI("https://store.badlion.net/product/" + c02804_aCV.brB());
        }
    }
}

