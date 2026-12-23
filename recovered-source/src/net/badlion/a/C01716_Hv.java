/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.SimpleDateFormat;
import java.util.Date;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01598_Fj;
import net.badlion.a.C01717_Hw;
import net.badlion.a.C01718_Hx;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03114_aIN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01716_Hv
extends C01325_Ab<C01716_Hv> {
    private final C01598_Fj<?> ajn;
    private final C03114_aIN ajo;

    public C01716_Hv(C03114_aIN c03114_aIN, String string, String string2, String string3, String string4, Date date, int n, int n2, int n3) {
        this.ajo = c03114_aIN;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
        String string5 = simpleDateFormat.format(date);
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        c06310_zuArray2[0] = new C01328_Ae(c03114_aIN.thumbnailKey).bT("resource-pack-search-menu-pack-search-element-icon");
        C06310_zu[] c06310_zuArray3 = new C06310_zu[6];
        C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT("resource-pack-search-menu-pack-search-element-text-section-header")).d(new C06310_zu[]{new C01331_Ah(string).bT("resource-pack-search-menu-pack-search-element-text-section-header-text")});
        c06310_zuArray3[0] = c06309_zt;
        c06310_zuArray3[1] = new C01331_Ah(string3).bT("resource-pack-search-menu-pack-search-element-text-section-description-text");
        c06310_zuArray3[2] = new C01331_Ah(C01883_LC.b("Size: {0}kb", n)).bT("resource-pack-search-menu-pack-search-element-text-section-description-text");
        c06310_zuArray3[3] = new C01331_Ah(C01883_LC.b("Tags: {0}", string4)).bT("resource-pack-search-menu-pack-search-element-text-section-description-text");
        c06310_zuArray3[4] = new C01331_Ah(C01883_LC.b("Created: {0}", string5)).bT("resource-pack-search-menu-pack-search-element-text-section-description-text");
        c06310_zuArray3[5] = new C01331_Ah(C01883_LC.b("Downloads: {0}", n2)).bT("resource-pack-search-menu-pack-search-element-text-section-description-text");
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("resource-pack-search-menu-pack-search-element-text-section")).d(c06310_zuArray3);
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("resource-pack-search-menu-pack-search-element-top-section")).d(c06310_zuArray2);
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("resource-pack-search-menu-pack-search-element-button-container")).d(new C06310_zu[]{((C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Preview", new Object[0])).f(new C01717_Hw(this))).bT("resource-pack-search-menu-pack-search-element-button")).bj(c03114_aIN.screenshots.size() == 0), ((C01312_AO)new C01312_AO(C01883_LC.b("Download", new Object[0])).f(new C01718_Hx(this))).bT("resource-pack-search-menu-pack-search-element-button")});
        this.ajn = (C01598_Fj)new C01598_Fj().bT("resource-pack-search-menu-pack-search-element-bar");
        c06310_zuArray[2] = this.ajn;
        ((C01716_Hv)this.bT("resource-pack-search-menu-pack-search-element-container")).d(c06310_zuArray);
        C01328_Ae[] c01328_AeArray = new C01328_Ae[5];
        for (int i = 0; i < 5; ++i) {
            c01328_AeArray[i] = (C01328_Ae)new C01328_Ae(C05272_gP.vx).bT("resource-pack-search-menu-pack-search-element-star");
            if (i >= n3) continue;
            c01328_AeArray[i].a(new C02797_aCO(-80570));
        }
        c06309_zt.d(c01328_AeArray);
        this.c(C01856_Kc.TICK);
    }

    @Override
    public void tick() {
        super.tick();
        this.ajn.bj(!this.ajo.downloading);
        this.ajn.aG((float)this.ajo.downloadProgress / 100.0f);
        if (this.ajo.downloadProgress == 100) {
            this.ajn.bT("resource-pack-search-menu-pack-search-element-bar-done");
            this.ajn.nx();
        }
    }

    static /* synthetic */ C03114_aIN a(C01716_Hv c01716_Hv) {
        return c01716_Hv.ajo;
    }
}

