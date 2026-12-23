/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01554_Es;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02027_No;
import net.badlion.a.C02031_Ns;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C05125_db;
import net.badlion.a.C05523_lB;
import net.badlion.a.C05624_mx;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06281_zR;
import net.badlion.a.C06310_zu;

public class C01510_EA<T extends C01510_EA<?>>
extends C01554_Es<T> {
    private final C01523_EN<?> BI;
    private C01325_Ab<?> GP;
    private C03084_aHk GQ;

    public C01510_EA() {
        this(false);
    }

    public C01510_EA(boolean bl) {
        C06281_zR c06281_zR;
        ((C01510_EA)this.bT("lite-center-igm-container")).d(new C06310_zu[]{c06281_zR = new C06281_zR()});
        if (bl) {
            c06281_zR.BI();
        }
        this.BI = c06281_zR.sk();
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.GP = (C01325_Ab)new C01325_Ab().bT("center-igm-filter-box");
        c06310_zuArray[0] = this.GP;
        this.d(c06310_zuArray);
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

    public void DJ() {
        boolean bl;
        ArrayList<C03084_aHk> arrayList = new ArrayList<C03084_aHk>();
        boolean bl2 = bl = C05125_db.minecraft.kA() != null;
        if (bl) {
            arrayList.addAll(Arrays.asList(C03084_aHk.MODS, C03084_aHk.SETTINGS, C03084_aHk.PROFILES, C03084_aHk.PREMIUM));
        }
        for (C03084_aHk c03084_aHk : arrayList) {
            this.GP.y((C06310_zu<?>)new C01729_IH("lite-center-igm-tab", (String)null, c03084_aHk.getName()).s(() -> this.GQ == c03084_aHk).f(() -> {
                if (c03084_aHk == C03084_aHk.PROFILES) {
                    C05125_db.getInstance().fn().a(C02027_No.CLIENT_OPEN_MENU, new C02031_Ns("Profiles").Qr());
                }
                this.Hv.close();
                Class<? extends C06223_yM> clazz = c03084_aHk.getMenuSupplier().get();
                if (C05656_nc.class.isAssignableFrom(clazz)) {
                    C05656_nc.Gl = null;
                }
                C06223_yM c06223_yM = C05125_db.getInstance().fI().k(clazz).aY(true);
                c06223_yM.b(this.Hv.zH());
            }));
        }
    }

    public void ss() {
        C06310_zu<?> c06310_zu = C05624_mx.ai(false);
        if (c06310_zu != null) {
            this.GP.d(new C06310_zu[]{c06310_zu, ((C01312_AO)new C01312_AO(C01883_LC.b("Edit GUI", new Object[0])).bT("lite-center-igm-left-button-margin")).f(() -> C05125_db.getInstance().fI().l(C05523_lB.qS()))});
            return;
        }
        this.GP.d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Edit GUI", new Object[0])).bT("lite-center-igm-left-button lite-center-igm-left-first-button")).f(() -> C05125_db.getInstance().fI().l(C05523_lB.qS()))});
    }

    @Override
    public void init() {
        super.init();
        if (!C05125_db.getInstance().getWrapper().getPermissions().contains("premiumplus")) {
            this.Hv.aO(false);
        }
    }
}

