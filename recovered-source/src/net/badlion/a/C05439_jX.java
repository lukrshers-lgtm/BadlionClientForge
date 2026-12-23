/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01361_BK;
import net.badlion.a.C01373_BW;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01600_Fl;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01926_Lt;
import net.badlion.a.C02027_No;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02863_aDb;
import net.badlion.a.C02865_aDd;
import net.badlion.a.C03373_aNH;
import net.badlion.a.C05125_db;
import net.badlion.a.C05425_jJ;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06277_zN;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.type.cosmetics.response.C06869_a;

public class C05439_jX
extends C06223_yM {
    private C03373_aNH BL = C03373_aNH.OTHER;
    private final C06277_zN<C02804_aCV> BJ;
    private final C01523_EN<?> BI;
    private final C01373_BW BZ;
    private C02804_aCV BN;

    public C05439_jX(Class<? extends C06223_yM> clazz) {
        C02055_OP.aEl = true;
        this.BJ = new C06277_zN<C02804_aCV>(50, 4, this.pU(), c02804_aCV -> (C01361_BK)new C01361_BK((C02804_aCV)c02804_aCV).f(() -> {
            this.BN = c02804_aCV;
        })).b((T c02804_aCV, String string) -> c02804_aCV.getName().toLowerCase(Locale.ROOT).contains(string.toLowerCase(Locale.ROOT)));
        this.BI = new C01523_EN(this.BJ::aK);
        this.BZ = (C01373_BW)new C01373_BW(-0.4f, true).bT("cosmetics-menu-player-preview");
        Object t = ((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-root")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("cosmetics-store-menu-main-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("cosmetics-store-menu-header")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-header-left")).d(new C01600_Fl("center-menu")), ((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-header-center")).d(new C06310_zu[]{new C01729_IH("cosmetics-store-menu-header-center", (String)null, C01883_LC.b("Store", new Object[0])).f(() -> C05125_db.getInstance().fI().d(new C05425_jJ(clazz), true)), new C01729_IH("cosmetics-store-menu-header-center", (String)null, C01883_LC.b("Your Cosmetics", new Object[0])).s(() -> true)}), ((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-header-right")).d(new C06310_zu[]{this.BI.bT("cosmetics-store-menu-header-right-search"), new C01299_AB("cosmetics-store-menu-header-right").f(() -> this.close(true))})}), ((C01325_Ab)new C01325_Ab().bT("cosmetics-store-menu-content-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("new-cosmetics-menu-left-container")).l(this.qs()), ((C01325_Ab)new C01325_Ab().bT("new-cosmetics-menu-middle-container")).d(new C06310_zu[]{this.BJ.bT("new-cosmetics-menu-cosmetics-container")}), ((C01325_Ab)new C01325_Ab().bT("new-cosmetics-menu-right-container")).d(new C06310_zu[]{this.BZ})})})});
        this.p((C06310_zu<?>)t);
        this.init();
        this.g(clazz);
        this.aO(false);
        if (C05125_db.minecraft.kA() == null) {
            this.aN(true);
        }
        this.aM(true);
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

    @Override
    protected void open() {
        super.open();
        C05439_jX.qt();
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        C02055_OP.aEl = false;
        C05125_db.getInstance().eY().bsh();
    }

    @Override
    public void render() {
        super.render();
        C05125_db.getInstance().eY().bsi().G(8.0f, 3.0f);
    }

    private void pS() {
        this.BJ.m(this.pU());
        this.BI.Eg().cf("");
        this.BN = null;
    }

    private List<C02804_aCV> pU() {
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        C06869_a c06869_a = c02807_aCY.bsd();
        if (c06869_a == null) {
            return Collections.emptyList();
        }
        List<C02804_aCV> list = c06869_a.buL();
        if (list == null) {
            return Collections.emptyList();
        }
        ArrayList<C02804_aCV> arrayList = new ArrayList<C02804_aCV>(list);
        if (this.BL == C03373_aNH.PREMIUM) {
            arrayList.removeIf(c02804_aCV -> {
                C02863_aDb c02863_aDb = c02804_aCV.brS();
                return c02804_aCV.getName() == null || c02863_aDb != C02863_aDb.PREMIUM && c02863_aDb != C02863_aDb.PREMIUM_PLUS && c02863_aDb != C02863_aDb.COSMETIC_ROTATION || c02804_aCV.isLocked() && c02804_aCV.brR();
            });
        } else {
            arrayList.removeIf(c02804_aCV -> c02804_aCV.getName() == null || c02804_aCV.isLocked() && c02804_aCV.brR() || c02804_aCV.brw().getCategory() == C03373_aNH.OTHER || this.BL != C03373_aNH.OTHER && c02804_aCV.brw().getCategory() != this.BL);
        }
        arrayList.sort((c02804_aCV, c02804_aCV2) -> Boolean.compare(c02804_aCV2.isActive(), c02804_aCV.isActive()));
        return arrayList;
    }

    private List<C06310_zu<?>> qs() {
        ArrayList arrayList = new ArrayList();
        for (C03373_aNH c03373_aNH : C03373_aNH.values()) {
            C01729_IH<?> c01729_IH = ((C01729_IH)new C01729_IH("new-cosmetics-menu-category-tab", this.c(c03373_aNH), C02865_aDd.i(c03373_aNH)).f(() -> {
                if (this.BL != c03373_aNH) {
                    this.BL = c03373_aNH;
                    this.pS();
                }
            })).s(() -> this.BL == c03373_aNH);
            if (c03373_aNH == C03373_aNH.OTHER) {
                c01729_IH.bT("new-cosmetics-menu-category-tab-centered");
            }
            arrayList.add(c01729_IH);
        }
        return arrayList;
    }

    private String c(C03373_aNH c03373_aNH) {
        if (c03373_aNH == C03373_aNH.OTHER) {
            return null;
        }
        String string = c03373_aNH.getIconName();
        String string2 = "cosmetics-category-icon-" + string;
        if (!C05125_db.jl.md(string2)) {
            C05125_db.jl.ad(string2, "blc/textures/slideout/cosmetics/" + c03373_aNH.getIconName() + ".png");
        }
        return string2;
    }

    private static void qt() {
        C01926_Lt c01926_Lt = C05125_db.getInstance().fn();
        c01926_Lt.a(C02027_No.CLIENT_COSMETIC_MENU_OPEN, new JsonObject());
    }
}

