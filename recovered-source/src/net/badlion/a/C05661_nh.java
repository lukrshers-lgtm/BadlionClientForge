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
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01554_Es;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01803_Jc;
import net.badlion.a.C01804_Jd;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01940_MG;
import net.badlion.a.C02027_No;
import net.badlion.a.C02031_Ns;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05523_lB;
import net.badlion.a.C05624_mx;
import net.badlion.a.C05656_nc;
import net.badlion.a.C05659_nf;
import net.badlion.a.C05660_ng;
import net.badlion.a.C05662_ni;
import net.badlion.a.C05669_np;
import net.badlion.a.C06108_wD;
import net.badlion.a.C06110_wF;
import net.badlion.a.C06154_wx;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06242_yf;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.cef.C06337_b;
import net.badlion.clientcommon.util.C07040_co;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C05661_nh<T extends C05661_nh<?>>
extends C01554_Es<T> {
    private C01325_Ab<?> GP;
    private final C01523_EN<?> BI;
    private C03084_aHk GQ;

    public C05661_nh() {
        this(false, false);
    }

    public C05661_nh(boolean bl) {
        this(bl, false);
    }

    public C05661_nh(boolean bl, boolean bl2) {
        boolean bl3 = C05125_db.minecraft.kA() != null;
        ArrayList<C03084_aHk> arrayList = bl3 ? new ArrayList<C03084_aHk>(Arrays.asList(C03084_aHk.MODS, C03084_aHk.SETTINGS, C03084_aHk.PROFILES, C03084_aHk.PREMIUM)) : new ArrayList<C03084_aHk>(Arrays.asList(C03084_aHk.SETTINGS, C03084_aHk.PROFILES));
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = new C05660_ng(true, "skyblock", null, new C06310_zu[0]);
        Object t = new C01325_Ab().bT("blc4-center-igm-submenu-container");
        c06310_zuArray[1] = t;
        ((C05661_nh)this.bT("lite-center-igm-container")).d(c06310_zuArray);
        MutableBoolean mutableBoolean = C05125_db.getInstance().fu().iv();
        boolean bl4 = mutableBoolean != null && mutableBoolean.isTrue();
        boolean bl5 = bl4 && C01940_MG.dh("premium_glowing_1sttime_opened");
        for (C03084_aHk c03084_aHk : arrayList) {
            C01729_IH<?> c01729_IH = ((C01729_IH)new C01729_IH("blc4-center-igm-submenu", (String)null, c03084_aHk.getName()).f(() -> {
                JsonObject jsonObject;
                if (c03084_aHk == C03084_aHk.PROFILES) {
                    C05125_db.getInstance().fn().a(C02027_No.CLIENT_OPEN_MENU, new C02031_Ns("Profiles").Qr());
                }
                if (c03084_aHk == C03084_aHk.PREMIUM && bl4) {
                    mutableBoolean.setValue(false);
                    jsonObject = new JsonObject();
                    jsonObject.addProperty("glow_shown", Boolean.valueOf(bl5));
                    C05125_db.getInstance().fn().a(C02027_No.CLIENT_PREMIUM_GLOW_OPENED_MENU_FIRSTTIME, jsonObject);
                }
                this.Hv.close();
                jsonObject = c03084_aHk.getMenuSupplier().get();
                C06223_yM c06223_yM = C05125_db.getInstance().fI().k((Class<? extends C06223_yM>)jsonObject).aY(true);
                C06223_yM c06223_yM2 = !bl3 ? new C06242_yf() : this.Hv.zH();
                c06223_yM.b(c06223_yM2);
                if (c03084_aHk == C03084_aHk.MODS && this.GQ == C03084_aHk.MODS && c06223_yM instanceof C05656_nc) {
                    C05656_nc c05656_nc = (C05656_nc)c06223_yM;
                    if (C05656_nc.Gl != null) {
                        c05656_nc.ah(true);
                    }
                }
            })).s(this.b(c03084_aHk));
            if (c03084_aHk == C03084_aHk.PREMIUM) {
                c01729_IH.bT("center-igm-submenu-premium-btn");
                if (bl4) {
                    C01803_Jc c01803_Jc = new C01803_Jc().a(C01804_Jd.NEW_USER);
                    String string = "premiumModMenuBttnNewlySubbedB";
                    if (bl5) {
                        string = "premiumModMenuBttnNewlySubbed";
                        c01803_Jc.h(0.2f, 0.4f, 0.8f);
                    }
                    c01729_IH.bV(string);
                    c01729_IH.a(c01803_Jc);
                }
            }
            ((C06310_zu)t).y(c01729_IH);
        }
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        c06310_zuArray2[0] = bl2 ? ((C01300_AC)new C01300_AC("blc4-igm-hamburger", C05272_gP.vA).f(() -> {
            MutableBoolean mutableBoolean;
            mutableBoolean.setValue(!(mutableBoolean = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCompactModSquares()).booleanValue());
            if (this.Hv instanceof C05656_nc) {
                C05656_nc c05656_nc = (C05656_nc)this.Hv;
                if (c05656_nc.sm() != null && c05656_nc.sm().isSupportingModSquareSizes()) {
                    c05656_nc.sf();
                }
                c05656_nc.sa();
            }
        })).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Toggle Mod Square Sizes", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.MOUSE_BOTTOM)) : null;
        this.BI = (C01523_EN)new C01523_EN().bT("blc4-center-igm-search" + (bl2 ? "-mods" : ""));
        c06310_zuArray2[1] = this.BI;
        ((C06310_zu)t).d(c06310_zuArray2);
        if (!bl) {
            C06310_zu[] c06310_zuArray3 = new C06310_zu[1];
            this.GP = (C01325_Ab)new C01325_Ab().bT("center-igm-filter-box");
            c06310_zuArray3[0] = this.GP;
            this.d(c06310_zuArray3);
        }
    }

    public void a(C06108_wD c06108_wD) {
        this.GP.d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Overview", new Object[0])).bT("blc4-center-igm-tab-title")});
        for (C06110_wF c06110_wF : C06110_wF.settings()) {
            if (c06110_wF == C06110_wF.NONE) continue;
            this.GP.y((C06310_zu<?>)new C05662_ni(c06110_wF.getLiteTexture(), c06110_wF.getName()).s(() -> C06154_wx.xx() == c06110_wF).f(() -> {
                c06108_wD.b(c06110_wF);
                C05656_nc c05656_nc = C05125_db.getInstance().fI().r(C05656_nc.rb());
                if (c05656_nc != null) {
                    c05656_nc.sd();
                }
            }));
        }
    }

    public void sr() {
        this.GP.d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Filter", new Object[0])).bT("blc4-center-igm-tab-title")});
        for (C02618_Yw c02618_Yw : C02618_Yw.values()) {
            this.GP.y((C06310_zu<?>)new C05662_ni(c02618_Yw.getTexture(), c02618_Yw.getName()).s(() -> C05669_np.Gf == c02618_Yw).f(() -> {
                C05669_np.Gf = c02618_Yw;
                C05656_nc c05656_nc = C05125_db.getInstance().fI().r(C05656_nc.rb());
                if (c05656_nc != null) {
                    c05656_nc.sa();
                }
            }));
        }
    }

    public void ss() {
        this.am(true);
    }

    public void am(boolean bl) {
        C06310_zu<?> c06310_zu;
        if (C05125_db.minecraft.kA() == null) {
            return;
        }
        if (bl && (c06310_zu = C05624_mx.ai(false)) != null) {
            this.GP.d(new C06310_zu[]{c06310_zu, ((C01312_AO)new C01312_AO(C01883_LC.b("Edit GUI", new Object[0])).bT("lite-center-igm-left-button-margin")).f(() -> {
                C05656_nc.Gt = this.BI.Eg().DU();
                C05125_db.getInstance().fI().l(C05523_lB.qS());
            })});
            return;
        }
        if (C01940_MG.dh("web_menu") && this.GQ == C03084_aHk.SETTINGS && C06337_b.gE()) {
            this.GP.y((C06310_zu<?>)((C01312_AO)new C01312_AO("Settings **").bT("lite-center-igm-left-button lite-center-igm-left-first-button")).f(() -> {
                C05125_db.getInstance().fI().o(this.Hv.getClass());
                C05125_db.getInstance().fI().d(new C05659_nf());
            }));
        }
        this.GP.d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Edit GUI", new Object[0])).bT("lite-center-igm-left-button lite-center-igm-left-first-button")).f(() -> {
            C05656_nc.Gt = this.BI.Eg().DU();
            C05125_db.getInstance().fI().l(C05523_lB.qS());
        })});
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

    @Override
    public void init() {
        super.init();
        if (!C05125_db.getInstance().getWrapper().getPermissions().contains("premiumplus")) {
            this.Hv.aO(false);
        }
    }
}

