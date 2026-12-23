/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.Date;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01334_Ak;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01597_Fi;
import net.badlion.a.C01663_Gv;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01803_Jc;
import net.badlion.a.C01855_Kb;
import net.badlion.a.C01869_Kp;
import net.badlion.a.C01874_Ku;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01940_MG;
import net.badlion.a.C02027_No;
import net.badlion.a.C02028_Np;
import net.badlion.a.C02031_Ns;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02509_Wt;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04908_ayW;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05455_jn;
import net.badlion.a.C05611_mk;
import net.badlion.a.C05743_pJ;
import net.badlion.a.C05799_qM;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06154_wx;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06236_yZ;
import net.badlion.a.C06240_yd;
import net.badlion.a.C06241_ye;
import net.badlion.a.C06247_yk;
import net.badlion.a.C06251_yo;
import net.badlion.a.C06254_yr;
import net.badlion.a.C06255_ys;
import net.badlion.a.C06266_zC;
import net.badlion.a.C06290_za;
import net.badlion.a.C06293_zd;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.cef.C06337_b;
import net.badlion.clientcommon.util.C07061_m;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06239_yc
extends C06223_yM {
    private static final Logger LOGGER = LogManager.getLogger(C06239_yc.class);
    public static boolean Sv = false;
    private static boolean Sw = false;
    private static boolean Sx = true;
    private static boolean Sy = false;
    private static boolean Sz = false;
    private static boolean SA = false;
    private final C06266_zC SB;
    private final C01663_Gv<?> SD;
    private final C06309_zt SF;
    private final C06309_zt SG;
    private final C06309_zt SI;
    private final C06309_zt SJ;
    protected C01300_AC<?> SK;
    protected C01730_II SL;
    protected C06310_zu<?> SM;
    private boolean init = false;
    private int Lk;
    private int step;

    public C06239_yc() {
        this.aI(false);
        this.aN(true);
        this.aM(true);
        if (!C05125_db.getInstance().fu().hK().booleanValue()) {
            Sx = false;
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[4];
        this.SG = this.ys();
        c06310_zuArray2[0] = this.SG;
        this.SI = this.yr();
        c06310_zuArray2[1] = this.SI;
        this.SJ = this.yo();
        c06310_zuArray2[2] = this.SJ;
        C06310_zu[] c06310_zuArray3 = new C06310_zu[1];
        C06310_zu[] c06310_zuArray4 = new C06310_zu[1];
        this.SD = this.yu();
        c06310_zuArray4[0] = this.SD;
        this.SB = (C06266_zC)((C06266_zC)new C06266_zC().bT("amm-slider-container")).d(new C06240_yd(this)).d(c06310_zuArray4);
        c06310_zuArray3[0] = this.SB;
        c06310_zuArray2[3] = ((C06309_zt)new C06309_zt().bT("full-screen-right-anchor")).d(c06310_zuArray3);
        c06310_zuArray[0] = this.yn().d(c06310_zuArray2);
        this.SF = this.yt();
        c06310_zuArray[1] = this.SF;
        this.c(c06310_zuArray);
        this.bQ("title-menu");
        this.yx();
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    public static void ym() {
        Sw = true;
    }

    protected C06310_zu<?> yn() {
        return new C06309_zt().bT("full-screen-anchor-corners");
    }

    protected C06309_zt yo() {
        return (C06309_zt)((C06309_zt)new C06309_zt().bT("full-screen-bottomleft-anchor")).y(C07061_m.bAj() ? this.yp() : this.yq());
    }

    protected C06310_zu<?> yp() {
        return ((C01300_AC)((C01300_AC)new C01300_AC("amm-advent", C05272_gP.we).f(() -> {
            C05102_dE c05102_dE = C05125_db.getInstance().fu();
            c05102_dE.b(System.currentTimeMillis());
            C05125_db.minecraft.dI("https://client.badlion.net/advent-calendar");
        })).c(() -> {
            C05102_dE c05102_dE = C05125_db.getInstance().fu();
            Long l = c05102_dE.hV();
            if (l == null) {
                return true;
            }
            Date date = new Date(l);
            return !C07061_m.l(date);
        })).c(new C06236_yZ(300L, 100L));
    }

    protected C06310_zu<?> yq() {
        this.SM = ((C01331_Ah)new C01331_Ah(C01883_LC.b("Badlion Client {0}", C05125_db.minecraft.getVersionName())).bT("amm-client-version")).c(new C06236_yZ(300L, 100L));
        return this.SM;
    }

    protected C06309_zt yr() {
        String string = C05125_db.minecraft.lT().getUsername();
        boolean bl = string.startsWith("BadlionEvent");
        return (C06309_zt)((C06309_zt)new C06309_zt().bT("full-screen-right-anchor")).d(new C06310_zu[]{bl ? null : ((C01334_Ak)((C01334_Ak)new C01334_Ak(C05125_db.minecraft.lT()).bT("amm-alt")).c(new C06236_yZ(300L, 100L))).c(new C06290_za(100.0f, 0.0f, 500L))});
    }

    protected C06309_zt ys() {
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.SL = (C01730_II)new C01730_II(C01883_LC.b("Advanced Settings", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.LEFT);
        this.SK = (C01300_AC)((C06310_zu)((C01300_AC)((C01300_AC)((C01300_AC)new C01300_AC("lite-top-left-icon", C05272_gP.vA).c(new C06236_yZ(300L, 100L))).c(new C06290_za(-100.0f, 0.0f, 500L))).f(() -> {
            C06227_yQ c06227_yQ = C05125_db.getInstance().fI();
            c06227_yQ.k(C06255_ys.class);
            this.X(true);
        })).b(C01328_Ae.N02077_a.BOTH)).y(this.SL);
        c06310_zuArray[0] = this.SK;
        return (C06309_zt)((C06309_zt)new C06309_zt().bT("full-screen-topleft-anchor")).d(c06310_zuArray);
    }

    public void X(boolean bl) {
        this.SM.bj(bl);
        this.SK.f(bl, true);
        if (!bl) {
            this.SL.cD(true);
        }
    }

    protected C06309_zt yt() {
        return this.bB("");
    }

    protected final C06309_zt bB(String string) {
        C02509_Wt c02509_Wt = C05125_db.jd.abQ().u(C06227_yQ.Aj());
        int n = 0;
        long l = 20L;
        return (C06309_zt)((C06309_zt)new C06309_zt().bT("full-screen-anchor-center-top")).d(new C06310_zu[]{((C01597_Fi)((C01597_Fi)((C01597_Fi)new C01597_Fi(true).bT("amm-logo")).c(new C06236_yZ(300L, 200L))).c(new C06290_za(0.0f, -100.0f, 500L, 100L))).aE(100.0f).aH(1), this.yv(), ((C01312_AO)((C01312_AO)new C01312_AO(string + "amm-big", C01883_LC.b("Singleplayer", new Object[0])).c(new C06236_yZ(300L, 100L + (long)n * l))).c(new C06290_za(0.0f, 100.0f, 500L, (long)n++ * l))).f(() -> {
            C05125_db.getInstance().fn().a(C02027_No.CLIENT_OPEN_MENU, new C02031_Ns("Singleplayer").Qr());
            this.close();
            C05125_db.minecraft.k(C05125_db.jd.abQ().o(c02509_Wt));
        }), ((C01312_AO)((C01312_AO)((C01312_AO)new C01312_AO(string + "amm-big", C01883_LC.b("Multiplayer", new Object[0])).c(new C06236_yZ(300L, 100L + (long)n * l))).c(new C06290_za(0.0f, 100.0f, 500L, (long)n++ * l))).f(() -> {
            this.close();
            C05125_db.getInstance().fI().k(C05743_pJ.class);
            C05125_db.getInstance().fn().a(C02027_No.CLIENT_OPEN_MENU, new C02031_Ns("Multiplayer Menu").Qr());
        })).y((C06310_zu<?>)((C06309_zt)new C06309_zt().a(new C01869_Kp(1.0f), new C01869_Kp(1.0f))).y((C06310_zu<?>)((C01348_Ay)((C01348_Ay)((C01348_Ay)((C01348_Ay)new C01348_Ay().bU("default-outline default-rounding")).a(new C01874_Ku(130.0f * C01855_Kb.DISPLAY_MULTIPLIER))).a(new C01869_Kp(56.0f), new C01869_Kp(50.0f))).d((C06310_zu)((C01325_Ab)((C01325_Ab)new C01325_Ab().a(new C02797_aCO(-13026502))).M(1.0f)).L(1.0f), (C06310_zu)((C01328_Ae)((C01328_Ae)new C01328_Ae(C05272_gP.vt).a(C02489_WZ.WHITE.getModColor())).a(new C01869_Kp(26.0f), new C01869_Kp(26.0f))).m(15.0f * C01855_Kb.DISPLAY_MULTIPLIER, 12.0f * C01855_Kb.DISPLAY_MULTIPLIER))).f(() -> {
            if (C01940_MG.dh("ShowPixelhostButton") || !C06337_b.gE()) {
                C05125_db.getInstance().fn().a(C02027_No.POCKETHOST_BROWSER, new JsonObject());
                C05125_db.minecraft.dI("https://badlion.pockethost.app/");
            } else {
                C05125_db.getInstance().fn().a(C02027_No.POCKETHOST_SERVERMOD, new JsonObject());
                C05125_db.getInstance().fI().c(new C04908_ayW(null, "https://badlion.pockethost.app/"), true);
            }
        }))), C05125_db.getInstance().fR() ? ((C01312_AO)((C01312_AO)new C01312_AO(string + "amm-big", C01883_LC.b("Realms", new Object[0])).c(new C06236_yZ(300L, 100L + (long)n * l))).c(new C06290_za(0.0f, 100.0f, 500L, (long)n++ * l))).f(() -> {
            this.close();
            C05125_db.getInstance().getWrapper().openRealmsMenu();
        }) : null, ((C06309_zt)new C06309_zt().bT("amm-small-btn-anchor")).d(new C06310_zu[]{((C01312_AO)((C01312_AO)new C01312_AO(string + "amm-small", C01883_LC.b("BLC Options", new Object[0])).c(new C06236_yZ(300L, 100L + (long)n * l))).c(new C06290_za(0.0f, 100.0f, 500L, (long)n * l))).f(() -> {
            C06223_yM c06223_yM = C05125_db.getInstance().fI().a(C06154_wx.rb(), true);
            c06223_yM.g(C06227_yQ.Aj());
            this.close();
        }), ((C01312_AO)((C01312_AO)((C01312_AO)new C01312_AO(string + "amm-small", C01883_LC.b("Cosmetics", new Object[0])).c(new C06236_yZ(300L, 100L + (long)n * l))).c(new C06290_za(0.0f, 100.0f, 500L, (long)n++ * l))).a(C05125_db.getInstance().eY().bsQ() ? new C01803_Jc() : null)).f(() -> {
            this.close();
            C05455_jn.N06824_a n06824_a = C05455_jn.N06824_a.YOUR_COSMETICS;
            if (C01940_MG.dh("cosmetics_landing_page_store")) {
                n06824_a = C05455_jn.N06824_a.STORE;
            }
            C06223_yM c06223_yM = C06227_yQ.a(C06227_yQ.Aj(), n06824_a);
            C05125_db.getInstance().fI().a(c06223_yM, true);
            C05125_db.getInstance().eY().hh(false);
            C06239_yc.a(n06824_a);
        }), ((C01312_AO)((C01312_AO)new C01312_AO(string + "amm-small", C01883_LC.b("Options", new Object[0])).c(new C06236_yZ(300L, 100L + (long)n * l))).c(new C06290_za(0.0f, 100.0f, 500L, (long)n * l))).f(() -> {
            this.close();
            C05125_db.minecraft.k(C05125_db.jd.abQ().m(c02509_Wt));
        }), ((C01312_AO)((C01312_AO)new C01312_AO(string + "amm-small", C01883_LC.b("Quit Game", new Object[0])).c(new C06236_yZ(300L, 100L + (long)n * l))).c(new C06290_za(0.0f, 100.0f, 500L, (long)n * l))).f(() -> C05125_db.minecraft.shutdown())})});
    }

    public static void a(C05455_jn.N06824_a n06824_a) {
        C05125_db.getInstance().fn().a(C02027_No.CLIENT_COSMETIC_WEB_STORE_OPEN, new C02028_Np().d("glowing_button", C01940_MG.dh("new_cosmetics_glowing_button")).d("landing_page", n06824_a.getNiceName()).Qr());
    }

    protected C01663_Gv<?> yu() {
        return (C01663_Gv)((C01663_Gv)new C01663_Gv(40.0f).bT("amm-image-ad")).aH(2);
    }

    protected C06310_zu<?> yv() {
        return ((C01331_Ah)((C01331_Ah)new C01331_Ah("BADLION CLIENT").bT("amm-logo-text")).c(new C06236_yZ(300L, 100L))).c(new C06290_za(0.0f, -100.0f, 500L));
    }

    protected void yw() {
        this.close();
        C05125_db.getInstance().fI().k(C06227_yQ.Al());
    }

    protected void yx() {
    }

    @Override
    public void open() {
        super.open();
        if (Sx) {
            this.yz();
        }
        if (Sv) {
            C05125_db.getInstance().fI().l(C06251_yo.class);
            return;
        }
        C05102_dE c05102_dE = C05125_db.getInstance().fu();
        if (!Sw) {
            Set<String> set = C05125_db.getInstance().fu().hs();
            HashSet<String> hashSet = new HashSet<String>();
            if (C06247_yk.imagePanels != null) {
                for (C06241_ye c06241_ye : C06247_yk.imagePanels.mainImagePanels) {
                    if (c06241_ye.yR() || c06241_ye.getTextureKey() == null) continue;
                    hashSet.add(c06241_ye.yQ());
                }
            }
            boolean bl = false;
            int n = c05102_dE.gZ();
            if (n > 1 && !set.equals(hashSet) || bl) {
                this.yw();
            }
            Sw = true;
            return;
        }
        this.yB();
        C05125_db.getInstance().fm().SP();
        if (C05125_db.getInstance().fh().o(this)) {
            return;
        }
        if (C05125_db.getInstance().fh().n(this)) {
            return;
        }
        this.yD().ifPresent(c06254_yr -> C05125_db.getInstance().fI().c((C06223_yM)c06254_yr, true));
        if (c05102_dE.gZ() == 1 && !C05799_qM.LF) {
            C05125_db.getInstance().fI().c(new C05799_qM(), true);
            C05799_qM.LF = true;
        }
        if (C05125_db.getInstance().fr().isVersionDeprecated()) {
            C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("Supported Versions", new Object[0]), C01883_LC.b("This Minecraft version of the Badlion Client will be removed on March 12th 2024, please upgrade to the latest version. Thank you!", new Object[0]), C01883_LC.b("Ok", new Object[0]), null, null), true);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.init && C06247_yk.imagePanels != null) {
            for (C06241_ye n2 : C06247_yk.imagePanels.bottomRightPanels) {
                this.SD.a(n2.getTextureKey().nz(), () -> {
                    try {
                        String string = c06241_ye.bC("bottomright");
                        if (string != null && !string.isEmpty()) {
                            C05125_db.minecraft.dI(string);
                        }
                    }
                    catch (Exception exception) {
                        LOGGER.catching((Throwable)exception);
                    }
                });
            }
            boolean n = C06247_yk.imagePanels.bottomRightPanels.size() == 0;
            this.SD.bj(n);
            this.init = true;
        }
        if (this.init) {
            int n = 140;
            if (!this.SD.Fe().isEmpty()) {
                int n2 = this.step % this.SD.Fe().size();
                String string = this.SD.Fe().get(n2);
                if (C05125_db.jl.md(string)) {
                    ++this.Lk;
                }
            }
            if (this.Lk >= n) {
                this.vH();
                this.Lk = 0;
            }
        }
    }

    @Override
    public void render() {
        C05611_mk c05611_mk;
        if (Sx && ((c05611_mk = C05125_db.getInstance().fI().r(C05611_mk.class)) == null || c05611_mk.rA())) {
            this.yy();
            Sx = false;
        }
        super.render();
    }

    private void vH() {
        ++this.step;
        this.SD.aI(this.step);
    }

    private void yy() {
        this.m(this.SF);
        this.m(this.SG);
        this.m(this.SI);
        this.m(this.SJ);
    }

    private void m(C06310_zu<?> c06310_zu) {
        for (C06310_zu<?> c06310_zu2 : c06310_zu.getChildren()) {
            c06310_zu2.AY();
            this.m(c06310_zu2);
        }
    }

    private void yz() {
        this.n(this.SF);
        this.n(this.SG);
        this.n(this.SI);
        this.n(this.SJ);
    }

    private void n(C06310_zu<?> c06310_zu) {
        for (C06310_zu<?> c06310_zu2 : c06310_zu.getChildren()) {
            if (c06310_zu2 instanceof C06293_zd) {
                ((C06293_zd)((Object)c06310_zu2)).setOpacity(0.0f);
            }
            this.n(c06310_zu2);
        }
    }

    private boolean yA() {
        return true;
    }

    private void yB() {
        C05102_dE c05102_dE = C05125_db.getInstance().fu();
        if (c05102_dE.hY().isFalse()) {
            if (c05102_dE.gZ() > 1) {
                C05125_db.getInstance().fI().f(new C05823_qk(C01883_LC.b("Raw Mouse Input", new Object[0]), C01883_LC.b("We recently added a new setting; 'Raw Mouse Input'!\nThis setting improves the accuracy of your mouse input and removes any previously added mouse acceleration.\n\nThe annoying bug from Vanilla Minecraft that would sometimes make your mouse spin randomly is also resolved by having this setting enabled.\n\nYou can disable this, although not recommended, in the 'General' category in the settings menu.", new Object[0]), C01883_LC.b("Continue", new Object[0]), null, null));
            }
            c05102_dE.hY().setValue(true);
        }
    }

    private void yC() {
        C05102_dE c05102_dE = C05125_db.getInstance().fu();
        if (!c05102_dE.if().booleanValue() && c05102_dE.gZ() >= 3) {
            C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("Store & Premium Survey", new Object[0]), C01883_LC.b("Your feedback is valuable to us as we continue to grow and improve. That's why we've created this Store and Premium survey to hear directly from you.", new Object[0]), C01883_LC.b("Enter", new Object[0]), C01883_LC.b("No Thanks", new Object[0]), bl -> {
                if (bl.booleanValue()) {
                    C05125_db.minecraft.dI("https://www.surveymonkey.com/r/5TTKD85");
                }
            }).ar(false), true);
            c05102_dE.if().setValue(true);
        }
    }

    private Optional<C06254_yr> yD() {
        JsonObject jsonObject = C05125_db.getInstance().fv().bpT();
        if (!jsonObject.has("name")) {
            return Optional.empty();
        }
        String string = jsonObject.get("name").getAsString();
        if (C05125_db.getInstance().fu().gR().equals(string)) {
            return Optional.empty();
        }
        return Optional.of(new C06254_yr(this, jsonObject));
    }

    static /* synthetic */ C06266_zC a(C06239_yc c06239_yc) {
        return c06239_yc.SB;
    }
}

