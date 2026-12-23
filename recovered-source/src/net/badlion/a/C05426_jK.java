/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01299_AB;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01600_Fl;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05424_jI;
import net.badlion.a.C05425_jJ;
import net.badlion.a.C05439_jX;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05426_jK
extends C06223_yM {
    public C05426_jK(Class<? extends C06223_yM> clazz) {
        Object t = ((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-root")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("cosmetics-store-menu-main-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("cosmetics-store-menu-header")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-header-left")).d(new C01600_Fl("center-menu")), ((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-header-center")).d(new C06310_zu[]{new C01729_IH("cosmetics-store-menu-header-center", (String)null, C01883_LC.b("Store", new Object[0])).s(() -> true), new C01729_IH("cosmetics-store-menu-header-center", (String)null, C01883_LC.b("Your Cosmetics", new Object[0])).f(() -> C05125_db.getInstance().fI().d(new C05439_jX(clazz), true))}), ((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-header-right")).d(new C06310_zu[]{new C01523_EN().bT("cosmetics-store-menu-header-right-search"), new C01299_AB("cosmetics-store-menu-header-right").f(() -> this.close(true))})}), ((C01325_Ab)new C01325_Ab().bT("cosmetics-store-menu-sub-header")).d(new C06310_zu[]{new C01729_IH("cosmetics-store-menu-sub-header", (String)null, C01883_LC.b("Featured", new Object[0])).f(() -> {
            this.close();
            C05125_db.getInstance().fI().f(new C05425_jJ(this.zI()));
        }), new C01729_IH("cosmetics-store-menu-sub-header", (String)null, C01883_LC.b("Cosmetics", new Object[0])).f(() -> {
            this.close();
            C05125_db.getInstance().fI().f(new C05424_jI(this.zI()));
        }), new C01729_IH("cosmetics-store-menu-sub-header-premium", (String)null, C01883_LC.b("Premium", new Object[0])).s(() -> true)}), ((C01325_Ab)new C01325_Ab().bT("cosmetics-store-menu-content-container")).d(new C06310_zu[]{((C06310_zu)((C01328_Ae)((C01328_Ae)new C01328_Ae(C05272_gP.zV).bT("cosmetics-store-menu-content-container-store-promo")).bx(true)).a(C01328_Ae.N02077_a.BOTH)).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("cosmetics-store-menu-content-container-store-promo-container")).d(new C06310_zu[]{new C01312_AO("cosmetics-store-menu-content-container-store-promo", C01883_LC.b("View More", new Object[0])).f(() -> C05125_db.minecraft.dI("https://store.badlion.net/category/premium?utm_campaign=PremESCMenu&utm_medium=Client&utm_source=Cosmetic_Menu"))})})})})});
        this.p((C06310_zu<?>)t);
        this.init();
        this.g(clazz);
        if (C05125_db.minecraft.kA() == null) {
            this.aN(true);
        }
        this.aM(true);
        this.aG(false);
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }
}

