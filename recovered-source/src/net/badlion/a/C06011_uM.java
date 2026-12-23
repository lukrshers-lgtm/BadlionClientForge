/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01326_Ac;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01508_Dz;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01667_Gz;
import net.badlion.a.C01716_Hv;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03104_aID;
import net.badlion.a.C03105_aIE;
import net.badlion.a.C03114_aIN;
import net.badlion.a.C05125_db;
import net.badlion.a.C06012_uN;
import net.badlion.a.C06013_uO;
import net.badlion.a.C06014_uP;
import net.badlion.a.C06015_uQ;
import net.badlion.a.C06016_uR;
import net.badlion.a.C06017_uS;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C06011_uM
extends C06223_yM {
    private static String Ps = C05125_db.jl.ad("debug-pack-icon", "blc/textures/gui/modprofile/default_icon.png");
    private static final int Pt = 9;
    private static final int Pu = 9;
    private static final String[] Pv = new String[]{"PvP", "Realistic", "Default", "Modern", "Simplistic", "Cartoon", "Themed", "Fpsboost", "Animated", "Modsupport", "Sound", "Other"};
    private final C01667_Gz HF;
    private volatile List<C03114_aIN> Pw = null;
    private String Px = "PvP";

    public C06011_uM() {
        this.aN(true);
        this.aM(true);
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = new C01326_Ac(C01883_LC.b("Search Packs", new Object[0])).BV();
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        c06310_zuArray2[0] = ((C01325_Ab)new C01325_Ab().bT("resource-pack-search-menu-header-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Search For Packs Online", new Object[0])).bT("resource-pack-search-menu-header-title"), new C01523_EN(new C06012_uN(this)).bT("resource-pack-search-menu-search"), new C01508_Dz<String>(this.Px, Pv, new C06013_uO(this)).bT("resource-pack-search-menu-category-dropdown")});
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        c06310_zuArray3[0] = ((C01325_Ab)new C01325_Ab().bT("resource-pack-search-menu-left-container")).d(new C06310_zu[]{new C01312_AO("resource-pack-search-menu-left-button", C01883_LC.b("Random Resources", new Object[0])).f(new C06014_uP(this)), new C01312_AO("resource-pack-search-menu-left-button", C01883_LC.b("Trending Resources", new Object[0])).f(new C06015_uQ(this)), new C01312_AO("resource-pack-search-menu-left-button", C01883_LC.b("Packs of the Week", new Object[0])).f(new C06016_uR(this))});
        this.HF = ((C01667_Gz)new C01667_Gz(false, 9).bT("resource-pack-search-menu-page-container")).f(this.wT());
        c06310_zuArray3[1] = this.HF;
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("resource-pack-search-menu-bottom-container")).d(c06310_zuArray3);
        c06310_zuArray2[2] = ((C01325_Ab)new C01325_Ab().bT("resource-pack-search-menu-page-footer-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Information provided by our friends at ", new Object[0])).bT("resource-pack-search-menu-page-footer-text"), ((C01331_Ah)new C01331_Ah(C01883_LC.b("resourcepacks24.de", new Object[0])).bT("resource-pack-search-menu-page-footer-text")).bT("resource-pack-search-menu-page-footer-text-link")});
        c06310_zuArray[1] = ((C01325_Ab)new C01325_Ab().bT("resource-pack-search-menu-main-container")).d(c06310_zuArray2);
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("full-screen-menu-container")).d(c06310_zuArray);
        this.HF.Fj().bT("resource-pack-search-menu-page-navigation");
        this.p(c01325_Ab);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.a(C03104_aID.GET_RANDOM_RESOURCE_PACKS);
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        if (bl) {
            C05125_db.getInstance().fI().k(C06227_yQ.Ak());
        }
    }

    private C06310_zu<?> wT() {
        return this.i(Collections.singletonList(((C06309_zt)new C06309_zt().bT("resource-pack-search-menu-blank-page")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Loading...", new Object[0])).bT("resource-pack-search-menu-blank-page-text")})));
    }

    private C06310_zu<?> wU() {
        return this.i(Collections.singletonList(((C06309_zt)new C06309_zt().bT("resource-pack-search-menu-blank-page")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Couldn't load resource packs. Please try again later...", new Object[0])).bT("resource-pack-search-menu-blank-page-text")})));
    }

    private C06310_zu<?> i(Collection<C06310_zu<?>> collection) {
        return ((C06309_zt)new C06309_zt().bT("resource-pack-search-menu-blank-page")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("resource-pack-search-menu-entries-container")).l(collection)});
    }

    private Collection<C06310_zu<?>> j(Collection<C03114_aIN> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (C03114_aIN c03114_aIN : collection) {
            arrayList.add(new C01716_Hv(c03114_aIN, c03114_aIN.ingame_name, c03114_aIN.creator_name, c03114_aIN.description, c03114_aIN.tags, c03114_aIN.created_at, c03114_aIN.size, (int)c03114_aIN.download, c03114_aIN.rating));
        }
        return arrayList;
    }

    @Override
    public void tick() {
        super.tick();
        this.wV();
    }

    private void wV() {
        if (this.Pw != null) {
            if (this.Pw.size() > 0) {
                ArrayList arrayList = new ArrayList(9);
                for (int i = 0; i < 9 && i * 9 < this.Pw.size(); ++i) {
                    arrayList.add(this.i(this.j(this.Pw.subList(i * 9, Math.min((i + 1) * 9, this.Pw.size())))));
                }
                this.k(arrayList);
            } else {
                this.k(Collections.singletonList(this.wU()));
            }
            this.Pw = null;
        }
    }

    private void k(Collection<C06310_zu<?>> collection) {
        this.HF.Fh().q(collection);
    }

    private void a(C03104_aID c03104_aID) {
        C03105_aIE c03105_aIE = new C03105_aIE();
        c03105_aIE.requestType = c03104_aID;
        this.a(c03105_aIE);
    }

    private void a(C03105_aIE c03105_aIE) {
        this.k(Collections.singletonList(this.wT()));
        c03105_aIE.page = 1;
        int n = 9;
        if (c03105_aIE.requestType == C03104_aID.GET_RANDOM_RESOURCE_PACKS) {
            n = 1;
        }
        this.a(c03105_aIE, n, new ArrayList<C03114_aIN>(81));
    }

    private void a(C03105_aIE c03105_aIE, int n, List<C03114_aIN> list) {
        C05125_db.jL.a(c03105_aIE, new C06017_uS(this, list, c03105_aIE, n));
    }

    static /* synthetic */ void a(C06011_uM c06011_uM, C03105_aIE c03105_aIE) {
        c06011_uM.a(c03105_aIE);
    }

    static /* synthetic */ String a(C06011_uM c06011_uM, String string) {
        c06011_uM.Px = string;
        return c06011_uM.Px;
    }

    static /* synthetic */ void a(C06011_uM c06011_uM, C03104_aID c03104_aID) {
        c06011_uM.a(c03104_aID);
    }

    static /* synthetic */ void a(C06011_uM c06011_uM, C03105_aIE c03105_aIE, int n, List list) {
        c06011_uM.a(c03105_aIE, n, list);
    }

    static /* synthetic */ List a(C06011_uM c06011_uM, List list) {
        c06011_uM.Pw = list;
        return c06011_uM.Pw;
    }
}

