/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01554_Es;
import net.badlion.a.C01556_Eu;
import net.badlion.a.C01557_Ev;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01803_Jc;
import net.badlion.a.C01804_Jd;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01940_MG;
import net.badlion.a.C02027_No;
import net.badlion.a.C02031_Ns;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07040_co;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C01555_Et<T extends C01555_Et<?>>
extends C01554_Es<T> {
    private C01325_Ab<?> GP;
    private final C01523_EN<?> BI;
    private C01331_Ah<?> adF;
    private C03084_aHk GQ;

    public C01555_Et(String string) {
        MutableBoolean mutableBoolean;
        C01324_Aa c01324_Aa;
        boolean bl;
        ArrayList<C03084_aHk> arrayList = new ArrayList<C03084_aHk>();
        boolean bl2 = bl = C05125_db.minecraft.kA() != null;
        if (bl) {
            arrayList.addAll(Arrays.asList(C03084_aHk.MODS, C03084_aHk.SETTINGS, C03084_aHk.PROFILES, C03084_aHk.PREMIUM));
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = c01324_Aa = new C01324_Aa();
        Object t = new C01325_Ab().bT("center-igm-submenu-container");
        c06310_zuArray[1] = t;
        ((C01555_Et)this.bT("center-igm-container")).d(c06310_zuArray);
        if (!bl) {
            c01324_Aa.BU();
            ((C06310_zu)t).y((C06310_zu<?>)new C01331_Ah(C01883_LC.b("BLC Options", new Object[0])).bT("center-igm-title-text"));
        }
        boolean bl3 = (mutableBoolean = C05125_db.getInstance().fu().iv()) != null && mutableBoolean.isTrue();
        boolean bl4 = bl3 && C01940_MG.dh("premium_glowing_1sttime_opened");
        for (C03084_aHk c03084_aHk : arrayList) {
            C01729_IH<?> c01729_IH = ((C01729_IH)new C01729_IH("center-igm-submenu", (String)null, c03084_aHk.getName()).f(() -> {
                JsonObject jsonObject;
                if (c03084_aHk == C03084_aHk.PROFILES) {
                    C05125_db.getInstance().fn().a(C02027_No.CLIENT_OPEN_MENU, new C02031_Ns("Profiles").Qr());
                }
                if (c03084_aHk == C03084_aHk.PREMIUM && bl3) {
                    mutableBoolean.setValue(false);
                    jsonObject = new JsonObject();
                    jsonObject.addProperty("glow_shown", Boolean.valueOf(bl4));
                    C05125_db.getInstance().fn().a(C02027_No.CLIENT_PREMIUM_GLOW_OPENED_MENU_FIRSTTIME, jsonObject);
                }
                this.Hv.close();
                jsonObject = c03084_aHk.getMenuSupplier().get();
                if (C05656_nc.class.isAssignableFrom((Class<?>)jsonObject)) {
                    C05656_nc.Gl = null;
                }
                C06223_yM c06223_yM = C05125_db.getInstance().fI().k((Class<? extends C06223_yM>)jsonObject).aY(true);
                c06223_yM.b(this.Hv.zH());
            })).s(this.b(c03084_aHk));
            if (c03084_aHk == C03084_aHk.PREMIUM) {
                c01729_IH.bT("center-igm-submenu-premium-btn");
                if (bl4) {
                    c01729_IH.bV("premiumCenterModMenuBttn");
                    C01803_Jc c01803_Jc = new C01803_Jc().h(0.2f, 0.4f, 0.8f).a(C01804_Jd.NEW_USER);
                    c01729_IH.a(c01803_Jc);
                }
            }
            ((C06310_zu)t).y(c01729_IH);
        }
        if (string != null) {
            C06310_zu[] c06310_zuArray2 = new C06310_zu[1];
            this.GP = (C01325_Ab)new C01325_Ab().bT("center-igm-filter-box");
            c06310_zuArray2[0] = this.GP;
            this.d(c06310_zuArray2);
            if (!string.isEmpty()) {
                C06310_zu[] c06310_zuArray3 = new C06310_zu[1];
                this.adF = (C01331_Ah)new C01331_Ah(string).bT("center-igm-filter-box-title");
                c06310_zuArray3[0] = this.adF;
                this.GP.d(c06310_zuArray3);
            }
        }
        if (bl) {
            ((C06310_zu)t).y((C06310_zu<?>)((C01300_AC)new C01300_AC("center-igm-pencil", C05272_gP.wJ).f(new C01556_Eu(this))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Enable GUI Editing", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN)}));
        }
        C06310_zu[] c06310_zuArray4 = new C06310_zu[1];
        this.BI = (C01523_EN)new C01523_EN().bT("center-igm-search");
        c06310_zuArray4[0] = this.BI;
        ((C06310_zu)t).d(c06310_zuArray4);
        if (!bl) {
            this.BI.bT("center-igm-search-alone");
        }
    }

    @Override
    public C01325_Ab<?> st() {
        return this.GP;
    }

    @Override
    public void aW(String string) {
        if (this.adF != null) {
            this.adF.ca(string);
        }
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
        return new C01557_Ev(this, c03084_aHk);
    }

    static /* synthetic */ C03084_aHk a(C01555_Et c01555_Et) {
        return c01555_Et.GQ;
    }
}

