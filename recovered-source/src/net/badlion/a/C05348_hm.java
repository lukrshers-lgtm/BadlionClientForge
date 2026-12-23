/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01541_Ef;
import net.badlion.a.C01600_Fl;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01803_Jc;
import net.badlion.a.C01804_Jd;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01940_MG;
import net.badlion.a.C02027_No;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03964_agg;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05310_hA;
import net.badlion.a.C05311_hB;
import net.badlion.a.C05312_hC;
import net.badlion.a.C05313_hD;
import net.badlion.a.C05314_hE;
import net.badlion.a.C05315_hF;
import net.badlion.a.C05316_hG;
import net.badlion.a.C05317_hH;
import net.badlion.a.C05318_hI;
import net.badlion.a.C05319_hJ;
import net.badlion.a.C05320_hK;
import net.badlion.a.C05325_hP;
import net.badlion.a.C05349_hn;
import net.badlion.a.C05350_ho;
import net.badlion.a.C05351_hp;
import net.badlion.a.C05352_hq;
import net.badlion.a.C05353_hr;
import net.badlion.a.C05354_hs;
import net.badlion.a.C05355_ht;
import net.badlion.a.C05356_hu;
import net.badlion.a.C05357_hv;
import net.badlion.a.C05358_hw;
import net.badlion.a.C05359_hx;
import net.badlion.a.C05360_hy;
import net.badlion.a.C05361_hz;
import net.badlion.a.C05543_lV;
import net.badlion.a.C06184_xa;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06999_bf;
import net.badlion.clientcommon.util.C07036_ck;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C05348_hm
extends C06223_yM {
    private final C03897_afS jC;
    private C01730_II Aj;
    private boolean confirmDisconnect;
    private final C01312_AO<?> Ak;
    private C01300_AC<?> Al;
    private C01730_II Am;
    private C01312_AO<?> An;
    private C01541_Ef<?> Ao;

    public C05348_hm() {
        this.aM(true);
        this.jC = C05125_db.getInstance().fC();
        C03964_agg c03964_agg = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay();
        boolean bl = C05125_db.getInstance().fr().is1_16AndUp() && C05125_db.minecraft.Vu();
        String string = "esc-menu-button";
        String string2 = "esc-menu-large-button";
        if (C05125_db.eX()) {
            string = "lite-" + string;
            string2 = "lite-" + string2;
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        C06310_zu[] c06310_zuArray3 = new C06310_zu[1];
        this.An = (C01312_AO)new C01312_AO(C05125_db.eX() ? "lite-esc-menu-reload-resources" : "esc-menu-reload-resources", C01883_LC.b("Reload Resources", new Object[0])).f(new C05349_hn(this));
        c06310_zuArray3[0] = this.An;
        c06310_zuArray2[0] = ((C06309_zt)((C06309_zt)new C06309_zt().bT("full-screen-left-anchor")).y((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("full-screen-left-anchor-top")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("full-screen-left-top-container")).l(C05125_db.eX() ? this.oU() : this.a(bl, c03964_agg))}))).y((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("full-screen-left-bottom-anchor")).d(c06310_zuArray3));
        C06310_zu[] c06310_zuArray4 = new C06310_zu[1];
        this.Ao = !C06999_bf.hP ? null : (C01541_Ef)new C01541_Ef().bT("escape-menu-search-field");
        c06310_zuArray4[0] = this.Ao;
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("full-screen-right-anchor-full")).d(c06310_zuArray4);
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("full-screen-anchor-corners")).d(c06310_zuArray2);
        C06310_zu[] c06310_zuArray5 = new C06310_zu[1];
        C06310_zu[] c06310_zuArray6 = new C06310_zu[2];
        c06310_zuArray6[0] = ((C06309_zt)new C06309_zt().bT("esc-menu-header")).d(new C01600_Fl("esc-menu"));
        C06310_zu[] c06310_zuArray7 = new C06310_zu[11];
        c06310_zuArray7[0] = new C01312_AO(string2, C01883_LC.b("Back to Game", new Object[0])).f(new C05315_hF(this));
        c06310_zuArray7[1] = new C01312_AO(string, C01883_LC.b("Emotes", new Object[0])).f(new C05316_hG(this));
        Object t = ((C01312_AO)new C01312_AO(string, C01883_LC.b("Cosmetics", new Object[0])).a(C05125_db.getInstance().eY().bsQ() ? new C01803_Jc() : null)).f(new C05360_hy(this));
        c06310_zuArray7[2] = t;
        c06310_zuArray7[3] = new C01312_AO(string2, C01883_LC.b("Mods", new Object[0])).f(new C05317_hH(this));
        c06310_zuArray7[4] = new C01312_AO(string, C01883_LC.b("Server List", new Object[0])).f(new C05318_hI(this));
        c06310_zuArray7[5] = this.at(string);
        c06310_zuArray7[6] = new C01312_AO(string, C01883_LC.b("MC Options", new Object[0])).f(new C05319_hJ(this));
        c06310_zuArray7[7] = new C01312_AO(string, C01883_LC.b("BLC Options", new Object[0])).f(new C05320_hK(this));
        this.Ak = (C01312_AO)new C01312_AO(string2, C05125_db.minecraft.Vu() ? C01883_LC.b("Save and Quit", new Object[0]) : C01883_LC.b("Disconnect", new Object[0])).f(new C05314_hE(this));
        c06310_zuArray7[8] = this.Ak;
        C06310_zu c06310_zu = c03964_agg.isEnabled() && (c03964_agg.isPaused() || this.jC.isRecording()) ? (C06310_zu)new C01312_AO(this.jC.isRecording() ? string : string2, c03964_agg.isPaused() ? C01883_LC.b("Resume Recording", new Object[0]) : C01883_LC.b("Pause Recording", new Object[0])).f(new C05350_ho(this, c03964_agg)) : (c06310_zuArray7[9] = null);
        c06310_zuArray7[10] = c03964_agg.isEnabled() && !c03964_agg.isPaused() ? new C01312_AO(this.jC.isRecording() ? string : string2, this.jC.isRecording() ? C01883_LC.b("Stop Recording", new Object[0]) : C01883_LC.b("Start Recording", new Object[0])).f(new C05351_hp(this)) : null;
        c06310_zuArray6[1] = ((C06309_zt)new C06309_zt().bT("esc-menu-buttons-container")).d(c06310_zuArray7);
        c06310_zuArray5[0] = ((C06309_zt)new C06309_zt().bT("esc-menu-container")).d(c06310_zuArray6);
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("full-screen-anchor-center-top")).d(c06310_zuArray5);
        this.c(c06310_zuArray);
        this.bQ("escape-menu");
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        if (ThreadLocalRandom.current().nextFloat() < 0.1f && Calendar.getInstance().get(5) == 1 && Calendar.getInstance().get(2) == 3) {
            C05125_db.minecraft.a(C07036_ck.CREEPER_PRIMED, 0.5f);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.Aj != null) {
            String string = this.jC.isRecording() ? C01883_LC.b("Stop Recording", new Object[0]) : C01883_LC.b("Start Recording", new Object[0]);
            this.Aj.cA(string);
        }
    }

    @Override
    protected void oT() {
        List<String> list = C05125_db.getInstance().getWrapper().getPermissions();
        if (list.contains("insider") || list.contains("premiumplus")) {
            return;
        }
        C05125_db.getInstance().fI().a(C05325_hP.class, false);
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        C05125_db.getInstance().fI().o(C05325_hP.class);
    }

    private Collection<C06310_zu<?>> oU() {
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.Am = (C01730_II)new C01730_II(C01883_LC.b("Extra Settings", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.LEFT);
        c06310_zuArray[0] = this.Am;
        this.Al = (C01300_AC)((C06310_zu)((C01300_AC)new C01300_AC("lite-top-left-icon", C05272_gP.vA).f(new C05352_hq(this))).b(C01328_Ae.N02077_a.BOTH)).d(c06310_zuArray);
        return Collections.singletonList(this.Al);
    }

    private Collection<C06310_zu<?>> a(boolean bl, C03964_agg c03964_agg) {
        Object v2;
        C06310_zu[] c06310_zuArray = new C06310_zu[10];
        c06310_zuArray[0] = ((C06310_zu)((C01300_AC)new C01300_AC("top-left-icon", C05272_gP.yv).f(new C05353_hr(this))).b(C01328_Ae.N02077_a.BOTH)).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Achievements", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.LEFT));
        c06310_zuArray[1] = ((C06310_zu)((C01300_AC)new C01300_AC("top-left-icon", C05272_gP.yt).f(new C05354_hs(this))).b(C01328_Ae.N02077_a.BOTH)).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Statistics", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.LEFT));
        c06310_zuArray[2] = C05125_db.minecraft.Vu() ? ((C06310_zu)((C01300_AC)new C01300_AC("top-left-icon", C05272_gP.yu).f(new C05355_ht(this))).b(C01328_Ae.N02077_a.BOTH)).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Open to LAN", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.LEFT)) : null;
        c06310_zuArray[3] = ((C06310_zu)((C01300_AC)new C01300_AC("top-left-icon", C05272_gP.ww).f(new C05356_hu(this))).b(C01328_Ae.N02077_a.BOTH)).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Friends", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.LEFT));
        c06310_zuArray[4] = ((C06310_zu)((C01300_AC)new C01300_AC("top-left-icon", C05272_gP.yB).f(new C05357_hv(this))).b(C01328_Ae.N02077_a.BOTH)).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Party Menu", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.LEFT));
        c06310_zuArray[5] = ((C01300_AC)((C06310_zu)((C01300_AC)new C01300_AC("top-left-icon", C05272_gP.yC).f(new C05359_hx(this))).b(C01328_Ae.N02077_a.BOTH)).c(new C05358_hw(this))).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Private Messages", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.LEFT));
        C06310_zu c06310_zu = c06310_zuArray[6] = bl ? (C06310_zu)((C06310_zu)((C01300_AC)new C01300_AC("top-left-icon", C05272_gP.wc).f(new C05361_hz(this))).b(C01328_Ae.N02077_a.BOTH)).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Data Pack Editor", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.LEFT)) : null;
        if (c03964_agg.isEnabled()) {
            this.Aj = (C01730_II)new C01730_II(this.jC.isRecording() ? C01883_LC.b("Stop Recording", new Object[0]) : C01883_LC.b("Start Recording", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.LEFT);
            v2 = ((C06310_zu)((C01300_AC)((C01300_AC)new C01300_AC("top-left-icon", this.jC.isRecording() ? C05272_gP.xh : C05272_gP.xg).f(new C05311_hB(this))).i(new C05310_hA(this))).b(C01328_Ae.N02077_a.BOTH)).y(this.Aj);
        } else {
            v2 = null;
        }
        c06310_zuArray[7] = v2;
        c06310_zuArray[8] = ((C06310_zu)((C01300_AC)new C01300_AC("top-left-icon", C05272_gP.uM).f(new C05312_hC(this))).b(C01328_Ae.N02077_a.BOTH)).y((C06310_zu<?>)new C01730_II(C06184_xa.RK, new String[0]).a(C01731_IJ.N02504_a.LEFT));
        c06310_zuArray[9] = ((C06310_zu)((C01300_AC)new C01300_AC("top-left-icon", C05272_gP.uN).f(new C05313_hD(this))).b(C01328_Ae.N02077_a.BOTH)).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Sprays", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.LEFT));
        return Arrays.asList(c06310_zuArray);
    }

    private C01348_Ay<?> at(String string) {
        boolean bl;
        String string2 = "premiumEscMenuBttn";
        C01803_Jc c01803_Jc = new C01803_Jc().a(C01804_Jd.NEW_USER);
        MutableBoolean mutableBoolean = C05125_db.getInstance().fu().iv();
        boolean bl2 = mutableBoolean != null && mutableBoolean.isTrue();
        boolean bl3 = bl = bl2 && C01940_MG.dh("premium_glowing_1sttime_opened");
        if (bl) {
            string2 = "premiumEscMenuBttnNewlySubbed";
            c01803_Jc.h(0.2f, 0.4f, 0.8f);
        } else if (bl2) {
            string2 = "premiumEscMenuBttnNewlySubbedB";
            c01803_Jc = null;
        }
        return ((C01312_AO)((C01312_AO)new C01312_AO(string, C01883_LC.b("Premium", new Object[0])).bV(string2)).a(c01803_Jc)).f(() -> {
            this.close();
            C05125_db.getInstance().fI().k(C05543_lV.rb());
            if (bl2) {
                mutableBoolean.setValue(false);
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("glow_shown", Boolean.valueOf(bl));
                C05125_db.getInstance().fn().a(C02027_No.CLIENT_PREMIUM_GLOW_OPENED_MENU_FIRSTTIME, jsonObject);
            }
        });
    }

    public void X(boolean bl) {
        this.Al.f(bl, true);
        this.An.f(bl, true);
        if (!bl) {
            this.Am.cD(true);
        }
    }

    private void oV() {
        C05125_db.jg.cT();
    }

    public C01541_Ef<?> oW() {
        return this.Ao;
    }

    static /* synthetic */ void a(C05348_hm c05348_hm) {
        c05348_hm.oV();
    }

    static /* synthetic */ boolean b(C05348_hm c05348_hm) {
        return c05348_hm.confirmDisconnect;
    }

    static /* synthetic */ C01312_AO c(C05348_hm c05348_hm) {
        return c05348_hm.Ak;
    }

    static /* synthetic */ boolean a(C05348_hm c05348_hm, boolean bl) {
        c05348_hm.confirmDisconnect = bl;
        return c05348_hm.confirmDisconnect;
    }

    static /* synthetic */ C03897_afS d(C05348_hm c05348_hm) {
        return c05348_hm.jC;
    }

    static /* synthetic */ C01730_II e(C05348_hm c05348_hm) {
        return c05348_hm.Aj;
    }
}

