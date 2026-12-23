/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01554_Es;
import net.badlion.a.C01729_IH;
import net.badlion.a.C02027_No;
import net.badlion.a.C02031_Ns;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C05125_db;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06281_zR;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07040_co;

public class C05698_oR<T extends C05698_oR<?>>
extends C01554_Es<T> {
    private C01325_Ab<?> GP;
    private final C01523_EN<?> BI;
    private C03084_aHk GQ;

    public C05698_oR(boolean bl) {
        C06281_zR c06281_zR;
        ArrayList<C03084_aHk> arrayList = new ArrayList<C03084_aHk>(Arrays.asList(C03084_aHk.MODS, C03084_aHk.SKYBLOCK_STATS, C03084_aHk.SETTINGS, C03084_aHk.PROFILES, C03084_aHk.PREMIUM));
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = c06281_zR = new C06281_zR(true, "skyblock", null, new C06310_zu[0]);
        Object t = new C01325_Ab().bT("center-igm-submenu-container");
        c06310_zuArray[1] = t;
        ((C05698_oR)this.bT("lite-center-igm-container")).d(c06310_zuArray);
        for (C03084_aHk c03084_aHk : arrayList) {
            C01729_IH<?> c01729_IH = ((C01729_IH)new C01729_IH("skyblock-center-igm-submenu", (String)null, c03084_aHk.getName()).f(() -> {
                if (c03084_aHk == C03084_aHk.PROFILES) {
                    C05125_db.getInstance().fn().a(C02027_No.CLIENT_OPEN_MENU, new C02031_Ns("Profiles").Qr());
                }
                this.Hv.close();
                Class<? extends C06223_yM> clazz = c03084_aHk.getMenuSupplier().get();
                C06223_yM c06223_yM = C05125_db.getInstance().fI().k(clazz).aY(true);
                c06223_yM.b(this.Hv.zH());
            })).s(this.b(c03084_aHk));
            if (c03084_aHk == C03084_aHk.PREMIUM) {
                c01729_IH.bT("center-igm-submenu-premium-btn");
            }
            ((C06310_zu)t).y(c01729_IH);
        }
        if (bl) {
            C06310_zu[] c06310_zuArray2 = new C06310_zu[1];
            this.GP = (C01325_Ab)new C01325_Ab().bT("center-igm-filter-box");
            c06310_zuArray2[0] = this.GP;
            this.d(c06310_zuArray2);
        }
        this.BI = c06281_zR.sk();
    }

    @Override
    public C01325_Ab<?> st() {
        return this.GP;
    }

    @Override
    public void aW(String string) {
    }

    @Override
    public C01523_EN<?> sk() {
        return this.BI;
    }

    @Override
    public void a(C03084_aHk c03084_aHk) {
        this.GQ = c03084_aHk;
    }

    private C07040_co<Boolean> b(C03084_aHk c03084_aHk) {
        return () -> this.GQ == c03084_aHk;
    }
}

