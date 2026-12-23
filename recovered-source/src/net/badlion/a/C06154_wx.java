/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.ArrayUtils
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01508_Dz;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01553_Er;
import net.badlion.a.C01593_Fe;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C01770_Iw;
import net.badlion.a.C01849_KV;
import net.badlion.a.C01855_Kb;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C01961_Mb;
import net.badlion.a.C01973_Mn;
import net.badlion.a.C02027_No;
import net.badlion.a.C02031_Ns;
import net.badlion.a.C02032_Nt;
import net.badlion.a.C02046_OG;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02869_aDh;
import net.badlion.a.C02871_aDj;
import net.badlion.a.C03025_aGe;
import net.badlion.a.C03026_aGf;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03070_aHW;
import net.badlion.a.C03157_aJD;
import net.badlion.a.C03159_aJF;
import net.badlion.a.C03210_aKD;
import net.badlion.a.C03245_aKm;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04963_azY;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05110_dM;
import net.badlion.a.C05114_dQ;
import net.badlion.a.C05116_dS;
import net.badlion.a.C05119_dV;
import net.badlion.a.C05125_db;
import net.badlion.a.C05178_eb;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C05321_hL;
import net.badlion.a.C05348_hm;
import net.badlion.a.C05657_nd;
import net.badlion.a.C05671_nr;
import net.badlion.a.C05691_oK;
import net.badlion.a.C05704_oX;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06110_wF;
import net.badlion.a.C06111_wG;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.a.ModelBatchRenderer;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.redirect.C06844_e;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07012_bs;
import net.badlion.clientcommon.util.C07018_by;
import net.badlion.clientcommon.util.C07040_co;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.SystemUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class C06154_wx
extends C06223_yM {
    protected static final Logger LOGGER = LogManager.getLogger(C06154_wx.class);
    private static C06154_wx QU = null;
    protected final Map<C06110_wF, List<C06285_zV.N07683_a>> QV = new HashMap<C06110_wF, List<C06285_zV.N07683_a>>();
    protected C01523_EN<?> BI;
    protected C06285_zV Ew;
    protected boolean QW = false;
    protected boolean QX = false;
    protected boolean QY = false;
    protected C02871_aDj QZ = null;
    protected boolean Ra = false;
    protected JsonObject Rb = null;
    protected boolean Rc = false;
    protected JsonObject Rd = null;
    protected boolean Re = false;
    protected JsonObject Rf = null;
    protected long Rg = 0L;
    protected boolean Rh = false;
    protected JsonObject Ri = null;
    protected long Rj = 0L;
    protected C06110_wF Rk;
    protected C06110_wF Rl;
    protected boolean Rm = false;
    protected final String ED;

    public C06154_wx(String string) {
        this.ED = string;
        this.aM(true);
        this.aN(C05125_db.minecraft.kA() == null);
        this.b(this.sO(), null);
        QU = this;
    }

    protected abstract C06110_wF sO();

    @Override
    public void tick() {
        super.tick();
        if (!this.QW && C05125_db.getInstance().eY().bsd() == null) {
            C05125_db.getInstance().eY().brW();
            this.QW = true;
        }
        if (!this.QX && C05125_db.getInstance().eY().bsd() != null) {
            this.QX = true;
            List<C02804_aCV> list = C05125_db.getInstance().eY().bsd().buL();
            for (C02804_aCV c02804_aCV : list) {
                switch (c02804_aCV.brw()) {
                    case CAPE: {
                        if (this.QY) break;
                        this.QY = true;
                        try {
                            this.QZ = (C02871_aDj)C05125_db.iR.fromJson((JsonElement)c02804_aCV.brz(), C02871_aDj.class);
                        }
                        catch (Exception exception) {
                            LOGGER.catching((Throwable)exception);
                        }
                        break;
                    }
                    case SHIELD: {
                        this.Ra = true;
                        this.Rb = c02804_aCV.brz();
                        break;
                    }
                    case BOW: {
                        this.Rc = true;
                        this.Rd = c02804_aCV.brz();
                        break;
                    }
                    case MASK: 
                    case NOSE: 
                    case EYES: {
                        this.Re = true;
                        this.Rf = c02804_aCV.brz();
                        break;
                    }
                    case BANDANA: {
                        this.Rh = true;
                        this.Ri = c02804_aCV.brz();
                    }
                }
            }
            this.qX();
        }
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        C05125_db.getInstance().getModProfileManager().aof();
        QU = null;
    }

    public void a(C06110_wF c06110_wF, C06285_zV.N07683_a ... n07683_aArray) {
        this.a(c06110_wF, Arrays.asList(n07683_aArray));
    }

    public void a(C06110_wF c06110_wF, List<C06285_zV.N07683_a> list) {
        List<C06285_zV.N07683_a> list2 = this.QV.get(c06110_wF);
        if (list2 == null) {
            list2 = new ArrayList<C06285_zV.N07683_a>();
            this.QV.put(c06110_wF, list2);
        }
        list2.addAll(list);
    }

    private void qX() {
        double d2;
        String string = C06110_wF.COSMETICS.getName();
        ArrayList<C06285_zV.N07683_a> arrayList = new ArrayList<C06285_zV.N07683_a>();
        if (this.QY) {
            if (this.QZ == null) {
                this.QZ = new C02871_aDj();
            }
            arrayList.add(this.a(string, C01883_LC.b("Cloak Type", new Object[0]), this.QZ.buc(), BetterFramesConfig.N06437_c.values(), (T n06437_c) -> {
                this.QZ.c((BetterFramesConfig.N06437_c)((Object)n06437_c));
                C05125_db.getInstance().eY().a(C03374_aNI.CAPE, (JsonObject)C05125_db.iR.toJsonTree((Object)this.QZ));
            }));
            arrayList.add(this.a(string, C01883_LC.b("Cloak Shoulders", new Object[0]), C01883_LC.b("Disable/Enable the shoulder part on your cloak", new Object[0]), new MutableBoolean(this.QZ.bud()), (MutableBoolean mutableBoolean) -> {
                this.QZ.hj(mutableBoolean.booleanValue());
                C05125_db.getInstance().eY().a(C03374_aNI.CAPE, (JsonObject)C05125_db.iR.toJsonTree((Object)this.QZ));
            }));
        }
        if (this.Ra) {
            arrayList.add(this.a(string, C01883_LC.b("Shield Location", new Object[0]), C02869_aDh.fromGlobalData(this.Rb), C02869_aDh.values(), (T c02869_aDh) -> {
                if (this.Rb == null) {
                    this.Rb = new JsonObject();
                }
                this.Rb.addProperty("location", c02869_aDh.name());
                C05125_db.getInstance().eY().a(C03374_aNI.SHIELD, this.Rb);
            }));
        }
        if (this.Rc) {
            arrayList.add(this.a(string, C01883_LC.b("Bow Location", new Object[0]), C02869_aDh.fromGlobalData(this.Rd), C02869_aDh.values(), (T c02869_aDh) -> {
                if (this.Rd == null) {
                    this.Rd = new JsonObject();
                }
                this.Rd.addProperty("location", c02869_aDh.name());
                C05125_db.getInstance().eY().a(C03374_aNI.BOW, this.Rd);
            }));
        }
        if (this.Re) {
            d2 = 0.0;
            if (this.Rf != null && this.Rf.has("location")) {
                d2 = this.Rf.get("location").getAsDouble();
            }
            arrayList.add(this.a(string, C01883_LC.b("Face Cosmetic Location", new Object[0]), new DecimalFormat("0.0"), -1.0f, 1.0f, 0.1f, new MutableDouble(d2), (C01764_Iq<?> c01764_Iq, float f2) -> {
                if (System.currentTimeMillis() - 600L > this.Rg) {
                    this.Rg = System.currentTimeMillis();
                    C05125_db.jp.a(() -> {
                        if (this.Rf == null) {
                            this.Rf = new JsonObject();
                        }
                        this.Rf.addProperty("location", (Number)Float.valueOf(f2));
                        C05125_db.getInstance().eY().a(C03374_aNI.EYES, this.Rf);
                    }, 600L);
                }
            }));
        }
        if (this.Rh) {
            d2 = 0.0;
            if (this.Ri != null && this.Ri.has("location")) {
                d2 = this.Ri.get("location").getAsDouble();
            }
            arrayList.add(this.a(string, C01883_LC.b("Bandana Location", new Object[0]), new DecimalFormat("0.0"), -1.0f, 1.0f, 0.1f, new MutableDouble(d2), (C01764_Iq<?> c01764_Iq, float f2) -> {
                if (System.currentTimeMillis() - 600L > this.Rj) {
                    this.Rj = System.currentTimeMillis();
                    C05125_db.jp.a(() -> {
                        if (this.Ri == null) {
                            this.Ri = new JsonObject();
                        }
                        this.Ri.addProperty("location", (Number)Float.valueOf(f2));
                        C05125_db.getInstance().eY().a(C03374_aNI.BANDANA, this.Ri);
                    }, 600L);
                }
            }));
        }
        this.a(C06110_wF.COSMETICS, arrayList);
        if (this.Ew != null) {
            this.Ew.Bl();
        }
    }

    protected void bw(String string) {
        if (!this.Rm) {
            this.Rl = this.Rk;
            this.Rm = true;
            this.Ew.n(this.xw());
        }
        this.Ew.aK(string);
    }

    protected void xv() {
        this.Rm = false;
        this.b(this.Rl == null ? this.Rk : this.Rl, null);
    }

    protected List<C06285_zV.N07683_a> xw() {
        ArrayList<C06285_zV.N07683_a> arrayList = new ArrayList<C06285_zV.N07683_a>();
        for (Map.Entry<C06110_wF, List<C06285_zV.N07683_a>> entry : this.QV.entrySet()) {
            if (entry.getKey() == null || entry.getKey().equals(C06110_wF.NONE)) continue;
            for (C06285_zV.N07683_a n07683_a : entry.getValue()) {
                if (n07683_a == null) continue;
                arrayList.add(n07683_a);
            }
        }
        return arrayList;
    }

    public void b(C06110_wF c06110_wF) {
        this.b(c06110_wF, null);
    }

    protected void b(C06110_wF c06110_wF, List<C06285_zV.N07683_a> list) {
        this.Rk = c06110_wF;
        if (this.Ew != null) {
            if (list != null) {
                this.Ew.n(list);
            } else {
                this.Ew.n(this.c(c06110_wF));
                if (this.Ew.isRegistered()) {
                    this.Ew.Bj().Bz().nF();
                    this.Ew.reset();
                }
            }
        }
        if (this.BI != null && !this.Rm) {
            this.BI.Eg().cf(null);
        }
    }

    public static C06110_wF xx() {
        if (QU == null) {
            return C06110_wF.NONE;
        }
        return C06154_wx.QU.Rk;
    }

    public void xy() {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        C05102_dE c05102_dE = C05125_db.getInstance().fu();
        BetterFramesConfig betterFramesConfig = c02608_Ym.getBetterframesConfig();
        C01849_KV c01849_KV = C05125_db.getInstance().eZ();
        C05110_dM c05110_dM = c02608_Ym.getFriendSettings();
        C05178_eb c05178_eb = c02608_Ym.getSlideoutSettings();
        C02046_OG c02046_OG = C05125_db.getInstance().fl();
        this.a(betterFramesConfig);
        this.b(betterFramesConfig);
        this.a(c05102_dE, betterFramesConfig);
        this.a(c05102_dE, c01849_KV, c05110_dM, c02046_OG, c02608_Ym.getLocalPartySettings(), c02608_Ym.getRemotePartySettings());
        this.a(betterFramesConfig, c05102_dE, c05178_eb);
        this.d(betterFramesConfig);
        this.e(betterFramesConfig);
        this.xz();
    }

    private void a(BetterFramesConfig betterFramesConfig) {
        String string = C06110_wF.GENERAL.getName();
        C06285_zV.N07683_a[] n07683_aArray = new C06285_zV.N07683_a[7];
        n07683_aArray[0] = this.bx(string);
        n07683_aArray[1] = this.a(string, C01883_LC.b("Gui Debug", new Object[0]), C01883_LC.b("Enable / Disable Debug on GUI editor {0}Helps the developers to investigate any GUI issues", "\n"), betterFramesConfig.getGuiDebug(), (MutableBoolean mutableBoolean) -> betterFramesConfig.getGuiDebug().setValue(mutableBoolean.getValue()));
        n07683_aArray[2] = this.a(string, C01883_LC.b("Smart Disconnect", new Object[0]), C01883_LC.b("Shows a popup making sure you want to disconnect from a world / server.", new Object[0]), betterFramesConfig.getSmartDisconnect(), (MutableBoolean mutableBoolean) -> betterFramesConfig.getSmartDisconnect().setValue(mutableBoolean.getValue()));
        n07683_aArray[3] = this.a(string, C01883_LC.b("Auto Reconnect", new Object[0]), C01883_LC.b("Automatically reconnect to servers when you get disconnected.", new Object[0]), betterFramesConfig.getAutoReconnect(), (MutableBoolean mutableBoolean) -> betterFramesConfig.getAutoReconnect().setValue(mutableBoolean.getValue()));
        n07683_aArray[4] = this.a(string, C01883_LC.b("Badlion Logo Location", new Object[0]), betterFramesConfig.getWatermarkLocation(), BetterFramesConfig.N06442_h.values(), betterFramesConfig::setWatermarkLocation);
        n07683_aArray[5] = this.a(string, C01883_LC.b("Auto Reconnect Seconds", new Object[0]), new DecimalFormat("0"), 3.0f, 15.0f, 1.0f, betterFramesConfig.getAutoReconnectSeconds(), null);
        n07683_aArray[6] = C05125_db.getInstance().fr().is1_16AndUp() && C05125_db.minecraft.Vu() ? this.a(string, C01883_LC.b("BLC Menu's", new Object[0]), C01883_LC.b("Data Pack Editor", new Object[0]), C05125_db.getInstance().fu().iw()) : null;
        this.a(C06110_wF.GENERAL, n07683_aArray);
        if (C05125_db.eX()) {
            this.a(C06110_wF.GENERAL, this.bx(C01883_LC.b("Mods", new Object[0])), this.a(string, C01883_LC.b("Mod Text Shadow", new Object[0]), C01883_LC.b("Enable / Disable Text Shadow on mods", new Object[0]), betterFramesConfig.getLiteTextShadow(), (MutableBoolean mutableBoolean) -> C05125_db.jn.clearCache()), this.a(string, C01883_LC.b("Mod Badlion Font", new Object[0]), C01883_LC.b("Enable / Disable Badlion font on mods", new Object[0]), betterFramesConfig.getLiteFancyFont(), (MutableBoolean mutableBoolean) -> {
                C05125_db.jn.clearCache();
                for (C02613_Yr c02613_Yr : C05125_db.getInstance().getActiveModProfile().getAllMods()) {
                    if (!(c02613_Yr instanceof C06681_bF)) continue;
                    ((C06681_bF)c02613_Yr).aqX();
                }
            }), this.a(string, C01883_LC.b("Mod Vanilla Font", new Object[0]), C01883_LC.b("Enable / Disable Vanilla font on mods", new Object[0]), betterFramesConfig.getLiteVanillaFont(), (MutableBoolean mutableBoolean) -> C05125_db.jn.clearCache()), this.a(string, C01883_LC.b("Hide Mods in F3", new Object[0]), C01883_LC.b("Hides mods in the debug screen that have support for it", new Object[0]), betterFramesConfig.getLiteHideInF3(), (MutableBoolean mutableBoolean) -> betterFramesConfig.getLiteHideInF3().setValue(mutableBoolean.getValue())));
        }
        if (SystemUtils.IS_OS_WINDOWS && !C05125_db.getInstance().fr().is1_14AndUp()) {
            this.a(C06110_wF.GENERAL, this.a(string, C01883_LC.b("Use Raw Mouse Input", new Object[0]), betterFramesConfig.getUseRawInput(), (MutableBoolean mutableBoolean) -> C07012_bs.hB(mutableBoolean.isTrue())));
        }
        this.a(C06110_wF.GENERAL, this.a(string, C01883_LC.b("Disable Scroll Wheel", new Object[0]), C01883_LC.b("Disable scrolling in the hotbar", new Object[0]), betterFramesConfig.getDisableScroll(), null));
    }

    private void b(BetterFramesConfig betterFramesConfig) {
        boolean bl;
        String string = C06110_wF.GRAPHICS.getName();
        String string2 = C01883_LC.b("Render Options", new Object[0]);
        this.a(C06110_wF.GRAPHICS, this.bx(string), this.a(string, C01883_LC.b("Modern Keybind Handling", new Object[0]), C01883_LC.b("Enable / Disable not having to press movement keys again after closing inventory or other GUIs.", new Object[0]), betterFramesConfig.getPersistMovement(), null).d(C01883_LC.b("Persist", new Object[0]), C01883_LC.b("Movement", new Object[0])), this.a(string, C01883_LC.b("Scrollable Tooltips", new Object[0]), C01883_LC.b("Enable / Disable scrollable tooltips", new Object[0]), betterFramesConfig.getScrollableTooltip(), null), this.a(string, C01883_LC.b("Scrollable Size Limit", new Object[0]), C01883_LC.b("Enable / Disable height limit for scrollables", new Object[0]), betterFramesConfig.getScrollableSizeLimit(), null), this.a(string, C01883_LC.b("Scrollable Max Height", new Object[0]), new DecimalFormat("0"), 0.0f, 50.0f, 1.0f, betterFramesConfig.getScrollableMaxHeight(), null));
        if (betterFramesConfig.getScrollableTooltip().isTrue()) {
            this.a(C06110_wF.GRAPHICS, this.a(string, C01883_LC.b("Scrollable Tooltips Smooth Mode", new Object[0]), C01883_LC.b("Move the tooltip rendering up and down instead of removing the first lines", new Object[0]), betterFramesConfig.getScrollableTooltipSmooth(), null));
        }
        this.a(C06110_wF.GRAPHICS, this.bx(string2), this.a(string2, C01883_LC.b("Fix Item Stitching", new Object[0]), C01883_LC.b("Removes pixel cracks in items", new Object[0]), betterFramesConfig.getItemStitching(), (MutableBoolean mutableBoolean) -> C05125_db.jg.cT()), this.a(string2, C01883_LC.b("Weather", new Object[0]), C01883_LC.b("Enable / Disable the weather", new Object[0]), betterFramesConfig.isWeather(), null), this.a(string2, C01883_LC.b("Dirt Screen", new Object[0]), C01883_LC.b("Turn on/off the dirt screen you see when you change worlds.", new Object[0]), betterFramesConfig.isWorldSwitchDirtScreen(), null), !C05125_db.getInstance().fr().is1_18AndUp() ? this.a(string2, C01883_LC.b("Centered Potion Inventory", new Object[0]), C01883_LC.b("Always keep your inventory center when you have potion effects.", new Object[0]), betterFramesConfig.getCenteredPotionInventory(), null) : null, this.a(string2, C01883_LC.b("Borderless Fullscreen", new Object[0]), betterFramesConfig.getBorderlessWindow(), (MutableBoolean mutableBoolean) -> {
            if (C05125_db.minecraft.UD()) {
                try {
                    C05125_db.getInstance().getWrapper().handleFullScreen();
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }), this.a(string2, C01883_LC.b("Block Harvest Particles", new Object[0]), betterFramesConfig.getBlockHarvestParticles(), null), this.a(string2, C01883_LC.b("Model Bobbing Only", new Object[0]), C01883_LC.b("Eliminate the world bobbing, if view bobbing is enabled.", new Object[0]), betterFramesConfig.getModelBobbingOnly(), null), this.a(string2, C01883_LC.b("Disable Achievements", new Object[0]), C01883_LC.b("Disable in-game achievement notifications.", new Object[0]), betterFramesConfig.isDisableAcheievements(), null), this.a(string2, C01883_LC.b("Crosshair in F5", new Object[0]), C01883_LC.b("Disable / enable the crosshair in F5.", new Object[0]), betterFramesConfig.getCrosshairInF5(), (MutableBoolean mutableBoolean) -> C05125_db.getInstance().getActiveModProfile().getCrosshair().bek().setValue(mutableBoolean.getValue())), C05125_db.getInstance().fr().is1_12AndUp() ? this.a(string2, C01883_LC.b("Hide Vanilla PotionStatus", new Object[0]), C01883_LC.b("Turn on/off the vanilla minecraft potionstatus hud.", new Object[0]), betterFramesConfig.getRemoveVanillaPotionHud(), null) : null);
        boolean bl2 = bl = C03210_aKD.bEz() && C05125_db.getInstance().fr().is1_19AndUp();
        if (!C05125_db.getInstance().ft() && !bl) {
            this.a(C06110_wF.GRAPHICS, this.a(string2, C01883_LC.b("No Fog", new Object[0]), C01883_LC.b("Disables Fog", new Object[0]), betterFramesConfig.getNoFog(), null));
        }
    }

    private void a(C05102_dE c05102_dE, BetterFramesConfig betterFramesConfig) {
        String string2 = C01883_LC.b("FPS Boost", new Object[0]);
        String string3 = C01883_LC.b("Visuals", new Object[0]);
        String string4 = C01883_LC.b("Render Distance", new Object[0]);
        String string5 = C01883_LC.b("Extra", new Object[0]);
        BetterFramesConfig.N06440_f[] n06440_fArray = BetterFramesConfig.N06440_f.values();
        BetterFramesConfig.N06436_b[] n06436_bArray = BetterFramesConfig.N06436_b.values();
        ArrayUtils.reverse((Object[])n06440_fArray);
        ArrayUtils.reverse((Object[])n06436_bArray);
        C07049_cx<MutableBoolean> c07049_cx = mutableBoolean -> {};
        C06285_zV.N07683_a[] n07683_aArray = new C06285_zV.N07683_a[9];
        n07683_aArray[0] = this.bx(string2);
        n07683_aArray[1] = this.a(string2, C01883_LC.b("FPS Boost/Improved Rendering", new Object[0]), C01883_LC.b("Speeds up the Font rendering and general miscellaneous improvements", new Object[0]), betterFramesConfig.getFpsBoost(), (MutableBoolean mutableBoolean) -> C05125_db.jn.clearCache());
        n07683_aArray[2] = this.a(string2, C01883_LC.b("Chunk Optimizations", new Object[0]), C01883_LC.b("Optimize GPU load to speed up chunk Rendering. Not recommended for integrated graphics cards", new Object[0]), betterFramesConfig.getWorldOptimization(), (MutableBoolean mutableBoolean) -> {
            C05125_db.minecraft.Vh();
            C05125_db.jr.onSettingsChanged();
        }, C05125_db.jq::Nf);
        n07683_aArray[3] = C05125_db.getInstance().fr().is1_19AndUp() ? this.a(string2, C01883_LC.b("Experimental Chunk Optimizations", new Object[0]), C01883_LC.b("Experimental Chunk Optimizations", new Object[0]), betterFramesConfig.getExperimentalWorldOptimizations(), (MutableBoolean mutableBoolean) -> {
            if (mutableBoolean.isTrue() && C05125_db.getInstance().getActiveModProfile().getShaders().isEnabled()) {
                C05125_db.getInstance().fI().d(new C05823_qk(C01883_LC.b("Betterframes", new Object[0]), C01883_LC.b("Please disable BLC Shaders to use experimental Chunk Optimisations", new Object[0]), null, null, null));
                mutableBoolean.setFalse();
                return;
            }
            C05125_db.minecraft.Vh();
            C05125_db.jr.onSettingsChanged();
        }, C01973_Mn::Nf) : null;
        n07683_aArray[4] = this.a(string2, C01883_LC.b("Tile Entity VBOs", new Object[0]), C01883_LC.b("Enable / Disable Tile Entity VBOs", new Object[0]), betterFramesConfig.getTileEntityBatching(), null, () -> {
            if (!C03245_aKm.cKu && !C05125_db.getInstance().fr().is1_12AndUp()) {
                return Collections.singletonList(C01883_LC.b("Not supported on your GPU", new Object[0]));
            }
            return Collections.emptyList();
        });
        n07683_aArray[5] = this.a(string2, C01883_LC.b("Buffer Improvements", new Object[0]), C01883_LC.b("Enable / Disable Buffer Improvements", new Object[0]), betterFramesConfig.getBufferImprovements(), (MutableBoolean mutableBoolean) -> {
            if (mutableBoolean.booleanValue()) {
                C03157_aJD.b(C03157_aJD.bDD());
            } else {
                C03157_aJD.b(C03159_aJF.cJX);
            }
            C03157_aJD.reload();
        });
        n07683_aArray[6] = this.a(string2, C01883_LC.b("MultiCore Optimization", new Object[0]), C01883_LC.b("Recommended for Low end systems", new Object[0]), betterFramesConfig.getMultiCoreOptimization(), (MutableBoolean mutableBoolean) -> {
            betterFramesConfig.getMultiCoreOptimization().setValue(mutableBoolean.getValue());
            if (C06844_e.cpV != null) {
                C06844_e.cpV.boU();
            }
        });
        n07683_aArray[7] = this.a(string2, C01883_LC.b("Limit Unfocused FPS", new Object[0]), C01883_LC.b("Limit FPS to a custom value when the game is out of focus/minimized, to prevent unnecessary CPU usage", new Object[0]), betterFramesConfig.getLimitUnfocusedFPS(), (MutableBoolean mutableBoolean) -> {
            this.close();
            C06223_yM c06223_yM = C05125_db.getInstance().fI().k(C06154_wx.rb());
            if (c06223_yM != null) {
                c06223_yM.aY(true);
                c06223_yM.b(this.zH());
                c06223_yM.g(this.zI());
                String string = this.BI.Eg().DU();
                if (string != null && !string.trim().isEmpty()) {
                    ((C06154_wx)c06223_yM).BI.Eg().cf(string);
                    ((C06154_wx)c06223_yM).bw(string);
                    ((C06154_wx)c06223_yM).Rm = false;
                } else {
                    ((C06154_wx)c06223_yM).b(C06110_wF.BETTER_FRAMES);
                }
            }
        });
        n07683_aArray[8] = betterFramesConfig.getLimitUnfocusedFPS().isFalse() ? null : this.a(string2, C01883_LC.b("Unfocused FPS Limit", new Object[0]), C01883_LC.b("Unfocused FPS limit value", new Object[0]), new DecimalFormat("0"), 10.0f, 200.0f, 1.0f, betterFramesConfig.getUnfocusedFPSLimitValue(), null);
        this.a(C06110_wF.BETTER_FRAMES, n07683_aArray);
        C06285_zV.N07683_a[] n07683_aArray2 = new C06285_zV.N07683_a[1];
        n07683_aArray2[0] = this.a(string2, C01883_LC.b("Entity FPS Boost", new Object[0]), C01883_LC.b("Renders Entities and Items faster", new Object[0]), betterFramesConfig.getAdvancedFpsBoost(), c07049_cx, ModelBatchRenderer.Ok()::Nf);
        this.a(C06110_wF.BETTER_FRAMES, n07683_aArray2);
        if ((SystemUtils.IS_OS_MAC || SystemUtils.IS_OS_MAC_OSX) && C05125_db.getInstance().fr().is1_14AndUp()) {
            this.a(C06110_wF.BETTER_FRAMES, this.a(string2, C01883_LC.b("Disable Retina Display", new Object[0]), C01883_LC.b("Enable / Disable MacOS Retina Display Scaling{0}This option will increase performance, but reduce the visual quality of your game.{0}{0}Note: A game restart is required to apply this setting.", "\n"), betterFramesConfig.getForceDisableRetina(), (MutableBoolean mutableBoolean) -> C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Restart Required", new Object[0])).lN(C01883_LC.b("A restart is required to apply this setting", new Object[0])).a(C03056_aHI.N04018_a.INFO).byT())));
        }
        String[] stringArray = new String[]{C01883_LC.b("Default", new Object[0]), C01883_LC.b("Half", new Object[0]), C01883_LC.b("Quarter", new Object[0]), C01883_LC.b("Eighth", new Object[0]), C01883_LC.b("Sixteenth", new Object[0])};
        this.a(C06110_wF.BETTER_FRAMES, this.a(string2, C01883_LC.b("Fast Entity Collision", new Object[0]), C01883_LC.b("Speeds up entity collision checks, useful for Singleplayer", new Object[0]), betterFramesConfig.getOptimizedEntityMovement(), null), this.a(string2, C01883_LC.b("Async Lighting", new Object[0]), C01883_LC.b("Improves FPS of lighting", new Object[0]), betterFramesConfig.getSmoothLightning(), null), this.a(string2, C01883_LC.b("GUI Pre Render [Experimental]", new Object[0]), C01883_LC.b("Improves static GUI rendering performance", "\n"), betterFramesConfig.getGuiPreRender(), null), this.a(string2, C01883_LC.b("Entity Culling", new Object[0]), C01883_LC.b("Prevents non-visible entities from taking up performance", new Object[0]), betterFramesConfig.getOcclusionCulling(), n06440_fArray, (T n06440_f) -> {
            C07018_by.update();
            betterFramesConfig.setOcclusionCulling((BetterFramesConfig.N06440_f)((Object)n06440_f));
        }, BetterFramesConfig.N06440_f::toString), this.a(string2, C01883_LC.b("Texture Resolution", new Object[0]), C01883_LC.b("Adjust your texture pack resolution.", new Object[0]), stringArray[C01961_Mb.Nb().Na()], stringArray, (T string) -> {
            int n = 0;
            int n2 = 0;
            for (String string2 : stringArray) {
                if (string2.equals(string)) {
                    n = n2;
                    break;
                }
                ++n2;
            }
            betterFramesConfig.getMinLod().setValue((double)n);
            C01961_Mb.Nb().MZ();
        }, string -> string), this.a(string2, C01883_LC.b("Improved Lazy Chunk Loading", new Object[0]), C01883_LC.b("Improved Chunk loading, loads chunks smoother over multiple ticks", new Object[0]), betterFramesConfig.getChunkLoadingSpeed(), n06436_bArray, (T n06436_b) -> {
            C04963_azY c04963_azY = C05125_db.getInstance().fK();
            betterFramesConfig.setChunkLoadingSpeed((BetterFramesConfig.N06436_b)((Object)n06436_b));
            c04963_azY.k("ofLazyChunkLoading", n06436_b != BetterFramesConfig.N06436_b.OFF);
            c04963_azY.save();
        }, BetterFramesConfig.N06436_b::toString));
        this.a(C06110_wF.BETTER_FRAMES, this.bx(string3), this.a(string3, C01883_LC.b("Minimal Portal Textures", new Object[0]), betterFramesConfig.getDisablePortalTextures(), null), this.a(string3, C01883_LC.b("Hide Tall Grass", new Object[0]), betterFramesConfig.getDisableTallGrass(), (MutableBoolean mutableBoolean) -> C05125_db.minecraft.Vh()), this.a(string3, C01883_LC.b("Hide Double Tall Grass", new Object[0]), betterFramesConfig.getDisableDoubleTallGrass(), (MutableBoolean mutableBoolean) -> C05125_db.minecraft.Vh()), this.a(string3, C01883_LC.b("Hide Flowers", new Object[0]), betterFramesConfig.getDisableFlowers(), (MutableBoolean mutableBoolean) -> C05125_db.minecraft.Vh()), this.a(string3, C01883_LC.b("Hide Double Tall Flowers", new Object[0]), betterFramesConfig.getDisableDoubleTallFlowers(), (MutableBoolean mutableBoolean) -> C05125_db.minecraft.Vh()), this.a(string3, C01883_LC.b("Hide Fences", new Object[0]), betterFramesConfig.getDisableFences(), (MutableBoolean mutableBoolean) -> C05125_db.minecraft.Vh()), this.a(string3, C01883_LC.b("Hide Fence Gates", new Object[0]), betterFramesConfig.getDisableFenceGates(), (MutableBoolean mutableBoolean) -> C05125_db.minecraft.Vh()), this.a(string3, C01883_LC.b("Hide Skulls", new Object[0]), betterFramesConfig.getDisableSkulls(), (MutableBoolean mutableBoolean) -> C05125_db.minecraft.Vh()), this.a(string3, C01883_LC.b("Hide Armor Stands", new Object[0]), C01883_LC.b("Hide armor stands and their armor/held items. Does not hide name tags.", new Object[0]), betterFramesConfig.getHideArmorStands(), null), this.a(string3, C01883_LC.b("Hide Item Frames", new Object[0]), betterFramesConfig.getHideItemFrames(), null), this.a(string3, C01883_LC.b("Hide Maps In Item Frames", new Object[0]), betterFramesConfig.getDisableMapRendering(), null), this.a(string3, C01883_LC.b("Hide Stuck Arrows", new Object[0]), C01883_LC.b("Hide arrows stuck in players.", new Object[0]), betterFramesConfig.getHideStuckArrows(), null), this.a(string3, C01883_LC.b("Hide Ground Arrows", new Object[0]), C01883_LC.b("Hide arrows stuck in the ground.", new Object[0]), betterFramesConfig.getHideGroundArrows(), null), this.a(string3, C01883_LC.b("Hide Particle Lighting", new Object[0]), C01883_LC.b("Make particles unaffected by world lighting (always max brightness).", new Object[0]), betterFramesConfig.getDisableParticleLighting(), null), this.a(string3, C01883_LC.b("Hide Lava Particles", new Object[0]), betterFramesConfig.getDisableLavaParticles(), null), this.a(string3, C01883_LC.b("Hide Mob in Spawner", new Object[0]), betterFramesConfig.getDisableMobInSpawner(), null), this.a(string3, C01883_LC.b("Hide Spawner Particles", new Object[0]), betterFramesConfig.getDisableSpawnerParticles(), null));
        this.a(C06110_wF.BETTER_FRAMES, this.bx(string4), this.a(string3, C01883_LC.b("Player Render Distance", new Object[0]), new DecimalFormat("0.00"), 0.1f, 1.0f, 0.01f, betterFramesConfig.getPlayerRenderDistanceMultiplier(), null), this.a(string3, C01883_LC.b("Passive Entity Render Distance", new Object[0]), new DecimalFormat("0.00"), 0.1f, 1.0f, 0.01f, betterFramesConfig.getPassiveRenderDistanceMultiplier(), null), this.a(string3, C01883_LC.b("Hostile Entity Render Distance", new Object[0]), new DecimalFormat("0.00"), 0.1f, 1.0f, 0.01f, betterFramesConfig.getHostileRenderDistanceMultiplier(), null), this.a(string3, C01883_LC.b("Misc. Entity Render Distance", new Object[0]), new DecimalFormat("0.00"), 0.1f, 1.0f, 0.01f, betterFramesConfig.getMiscRenderDistanceMultiplier(), null));
        this.a(C06110_wF.BETTER_FRAMES, this.bx(string5), this.a(string5, C01883_LC.b("Check glError", new Object[0]), betterFramesConfig.getCheckGlError(), null), this.a(string5, C01883_LC.b("Do memory debug", new Object[0]), c05102_dE.hM(), null), this.a(string5, C01883_LC.b("Profiler", new Object[0]), C01883_LC.b("Start", new Object[0]), () -> C05125_db.getInstance().fI().d(new C05823_qk(C01883_LC.b("Badlion Profiler", new Object[0]), C01883_LC.b("This will run a 1 minute performance test during gameplay.{0}Please play the game as normal if experiencing issues.", "\n"), C01883_LC.b("Ok", new Object[0]), C01883_LC.b("Cancel", new Object[0]), bl -> {
            if (bl.booleanValue()) {
                C06154_wx.xA();
            }
        }))));
    }

    private void c(BetterFramesConfig betterFramesConfig) {
        String string = C01883_LC.b("Test", new Object[0]);
        C06966_az c06966_az = betterFramesConfig.getChunkBuildOptimization18();
        if (!C05125_db.getInstance().fr().is1_8()) {
            c06966_az.a(false, C01883_LC.b("Only for 1.8", new Object[0]));
        }
        if (!C05125_db.getInstance().fr().is1_8() || !C05125_db.iW.aeG()) {
            betterFramesConfig.getAMDFSR().a(false, C01883_LC.b("Only for 1.8 for testing and OpenGL 4.3", new Object[0]));
        }
        if (C05125_db.getInstance().fr() != C02749_aBT.v1_19_3 || !C05125_db.getInstance().ft()) {
            betterFramesConfig.getDisableFrustumOptimisations().a(false, C01883_LC.b("Only for 1.19.3 OF", new Object[0]));
        }
        this.a(C06110_wF.BETTER_FRAMES, this.bx(string), this.a(string, C01883_LC.b("Enable AMD FSR 1.0", new Object[0]), C01883_LC.b("Enable / Disable AMD FSR 1.0", new Object[0]), betterFramesConfig.getAMDFSR(), null), this.a(string, C01883_LC.b("AMD FSR Resolution {0}", "%"), C01883_LC.b("{0} of resolution to render at", "%"), new DecimalFormat("#.#"), 0.1f, 0.8f, 0.1f, betterFramesConfig.getAmdfsrRes(), (C01764_Iq<?> c01764_Iq, float f2) -> {
            if (!c01764_Iq.Gr() && C05125_db.getInstance().fY().lC != null) {
                int n = C05125_db.minecraft.UI();
                int n2 = C05125_db.minecraft.UJ();
                C05125_db.getInstance().fY().lC.as((int)((float)n * f2), (int)((float)n2 * f2));
            }
        }), this.a(string, C01883_LC.b("Sign Text Optimization", new Object[0]), betterFramesConfig.getSignTextOptimization(), null), this.a(string, C01883_LC.b("Chunk Build Optimization", new Object[0]), c06966_az, null), C05125_db.getInstance().fr().ordinal() >= C02749_aBT.v1_21_9.ordinal() ? null : this.a(string, C01883_LC.b("Faster World Loading", new Object[0]), C01883_LC.b("Skips Chunk generation to load world faster", new Object[0]), betterFramesConfig.getInstantWorldLoad(), null), this.a(string, C01883_LC.b("Disable Frustum Optimisations", new Object[0]), betterFramesConfig.getDisableFrustumOptimisations(), null));
    }

    private void a(C05102_dE c05102_dE, C01849_KV c01849_KV, C05110_dM c05110_dM, C02046_OG c02046_OG, C05114_dQ c05114_dQ, C05119_dV c05119_dV) {
        String string = C01883_LC.b("Friends", new Object[0]);
        String string2 = C01883_LC.b("Chat", new Object[0]);
        String string3 = C01883_LC.b("Parties", new Object[0]);
        this.a(C06110_wF.FRIENDS, this.bx(string), this.a(string, C01883_LC.b("Show Current Server to Friends", new Object[0]), c05110_dM.jc(), (MutableBoolean mutableBoolean) -> c01849_KV.zc()), this.a(string, C01883_LC.b("Notify Friend Status Change", new Object[0]), C01883_LC.b("Show a notification when your friend goes online or offline", new Object[0]), c05110_dM.jd(), null), this.a(string, C01883_LC.b("Notify Only Favorite Friends", new Object[0]), C01883_LC.b("When enabled & status change notifications are enabled it will only alert you for favorite friends", new Object[0]), c05110_dM.je(), null), this.a(string, C01883_LC.b("Show last online to friends", new Object[0]), c05110_dM.jf(), (MutableBoolean mutableBoolean) -> c01849_KV.zc()), this.a(string, C01883_LC.b("Inform about offline friend requests", new Object[0]), C01883_LC.b("Shows a notification when you launch the game and you received friend requests while being offline", new Object[0]), c05102_dE.hQ(), null), this.a(string, C01883_LC.b("Friends", new Object[0]), C01883_LC.b("Toggle Friends", new Object[0]), C05125_db.getInstance().getWrapper().getActiveModProfile().getFriendSettings().iZ()), this.a(string, C01883_LC.b("Allow Invites From", new Object[0]), c01849_KV.LG(), C03025_aGe.values(), (T c03025_aGe) -> {
            C03025_aGe c03025_aGe2 = c01849_KV.LG();
            c01849_KV.a((C03025_aGe)((Object)c03025_aGe));
            if (c03025_aGe != c03025_aGe2) {
                c01849_KV.zc();
            }
        }), this.a(string, C01883_LC.b("Status", new Object[0]), c01849_KV.LD().bxp(), C01849_KV.aqI, (T c03026_aGf) -> {
            C03026_aGf c03026_aGf2 = c01849_KV.LD().bxp();
            c01849_KV.b((C03026_aGf)((Object)c03026_aGf));
            if (c03026_aGf2 != c03026_aGf) {
                c01849_KV.zc();
            }
        }));
        this.a(C06110_wF.FRIENDS, this.bx(string2), this.a(string, C01883_LC.b("Notify On New PM", new Object[0]), C01883_LC.b("Show a notification when a friend sends you a private message", new Object[0]), c05102_dE.hO(), null), this.a(string, C01883_LC.b("Notify On New Public Message", new Object[0]), C01883_LC.b("Show a notification when someones sends a message in the public channels", new Object[0]), c05102_dE.hP(), null), this.a(string, C01883_LC.b("BLC Chat", new Object[0]), C01883_LC.b("Open BLC Chat", new Object[0]), c05102_dE.hu()));
        this.a(C06110_wF.FRIENDS, this.bx(string3), this.a(string3, C01883_LC.b("Party Join/Leave Notifications", new Object[0]), c05114_dQ.jw(), (MutableBoolean mutableBoolean) -> c05114_dQ.jw().setValue(mutableBoolean.booleanValue())), this.a(string3, C01883_LC.b("Party", new Object[0]), C01883_LC.b("Open Party Menu", new Object[0]), C05125_db.getInstance().getWrapper().getActiveModProfile().getLocalPartySettings().jv()), !c02046_OG.Rt() ? null : this.a(string3, C01883_LC.b("Allow Party Invites From", new Object[0]), c05119_dV.jz(), C03070_aHW.values(), (T c03070_aHW) -> {
            if (!c02046_OG.Rt() || c03070_aHW == c05119_dV.jz()) {
                return;
            }
            C03070_aHW c03070_aHW2 = c05119_dV.jz();
            c05119_dV.a((C03070_aHW)((Object)c03070_aHW));
            if (!c02046_OG.Ry().Rn()) {
                c05119_dV.a(c03070_aHW2);
            }
        }, C03070_aHW::getTranslation));
    }

    private void a(BetterFramesConfig betterFramesConfig, C05102_dE c05102_dE, C05178_eb c05178_eb) {
        String string = C01883_LC.b("Menus", new Object[0]);
        String string2 = C01883_LC.b("Notifications", new Object[0]);
        String string3 = C01883_LC.b("Animations", new Object[0]);
        this.a(C06110_wF.MENUS, this.bx(string));
        this.a(C06110_wF.MENUS, this.a(string, C01883_LC.b("In Game Mod Menu Position", new Object[0]), c05102_dE.hl(), C05657_nd.getTypes(), (T c05657_nd) -> {
            boolean bl;
            c05102_dE.a((C05657_nd)((Object)c05657_nd));
            boolean bl2 = bl = C05125_db.minecraft.kA() == null;
            if (bl || c05657_nd == C05657_nd.SLIDEOUT_SQUARE) {
                C05125_db.getInstance().fI().o(C05691_oK.class);
            } else if (C05125_db.getInstance().fu().hz().isTrue() && C04617_asx.isOnSkyblock()) {
                C05125_db.getInstance().fI().a(C05691_oK.class, false);
            }
            if (!bl) {
                this.close();
                C06223_yM c06223_yM = C05125_db.getInstance().fI().k(C06154_wx.rb());
                if (c06223_yM != null) {
                    ((C06154_wx)c06223_yM).b(C06110_wF.MENUS);
                    c06223_yM.b(this.zH());
                    c06223_yM.g(this.zI());
                }
            }
        }, C05657_nd::getNiceName));
        this.a(C06110_wF.MENUS, C05125_db.eX() ? this.a(string, C01883_LC.b("Vanilla ESC Menu Layout", new Object[0]), betterFramesConfig.getLiteShowVanillaEscapeMenu(), (MutableBoolean mutableBoolean) -> {
            Class<? extends C06223_yM> clazz = this.zI();
            if (C05348_hm.class.equals(clazz) || C05321_hL.class.equals(clazz)) {
                if (mutableBoolean.booleanValue()) {
                    this.g(C05321_hL.class);
                } else {
                    this.g(C05348_hm.class);
                }
            }
        }) : null, this.a(string, C01883_LC.b("Badlion Button Sounds", new Object[0]), betterFramesConfig.getButtonSounds(), null), this.a(string, C01883_LC.b("Menu Background Blur", new Object[0]), C01883_LC.b("Will reduce FPS when menus are open.", new Object[0]), betterFramesConfig.getBackgroundBlur(), null), !C05125_db.getInstance().fr().is1_19_4AndUp() ? null : this.a(string, C01883_LC.b("Old Single Player world Menu", new Object[0]), C01883_LC.b("Show old singleplayer world creation menu (1.19.4+ only)", new Object[0]), betterFramesConfig.getOldSingleplayerMenu(), null));
        if (!C05125_db.eX()) {
            this.a(C06110_wF.MENUS, this.a(string, C01883_LC.b("Show Favorite Button For Mod Menu", new Object[0]), betterFramesConfig.getShowModFavoriteButtons(), null));
        }
        C06285_zV.N07683_a[] n07683_aArray = new C06285_zV.N07683_a[16];
        n07683_aArray[0] = this.a(string, C01883_LC.b("BLC Menu's", new Object[0]), C01883_LC.b("Mod Menu Keybind", new Object[0]), c05178_eb.jv());
        n07683_aArray[1] = this.a(string, C01883_LC.b("BLC Menu's", new Object[0]), C01883_LC.b("Global Search Keybind", new Object[0]), c05102_dE.ht());
        n07683_aArray[2] = this.a(string, C01883_LC.b("UI Scale", new Object[0]), c05102_dE.hy(), C01855_Kb.values(), (T c01855_Kb) -> {
            c05102_dE.a((C01855_Kb)((Object)c01855_Kb));
            this.close();
            C06223_yM c06223_yM = C05125_db.getInstance().fI().k(C06154_wx.rb());
            if (c06223_yM != null) {
                ((C06154_wx)c06223_yM).b(C06110_wF.MENUS);
                c06223_yM.b(this.zH());
                c06223_yM.g(this.zI());
            }
        }, C01855_Kb::getName);
        n07683_aArray[3] = this.a(string, C01883_LC.b("Show Skyblock Infobar Menu", new Object[0]), C01883_LC.b("Displays Infobar When Skyblock Menu Is Open", new Object[0]), c05102_dE.hz(), (MutableBoolean mutableBoolean) -> {
            C02032_Nt.aAN.dn(mutableBoolean.booleanValue());
            if (mutableBoolean.isFalse()) {
                C05125_db.getInstance().fI().o(C05691_oK.class);
            }
        });
        n07683_aArray[4] = this.a(string, C01883_LC.b("Enhanced Mod Sorting", new Object[0]), C01883_LC.b("Enhances mod overview by showing enabled mods first", new Object[0]), betterFramesConfig.getEnhancedModSorting(), null);
        n07683_aArray[5] = this.a(string, C01883_LC.b("Menu Font", new Object[0]), betterFramesConfig.getDefaultFont(), new C01953_MT[]{C01953_MT.ROBOTO_REGULAR, C01953_MT.OPEN_SANS_SEMIBOLD, C01953_MT.OPEN_SANS_REGULAR}, betterFramesConfig::setDefaultFont, c01953_MT -> {
            switch (c01953_MT) {
                default: {
                    return "BLC 4.0";
                }
                case OPEN_SANS_SEMIBOLD: {
                    return "BLC 3.0";
                }
                case OPEN_SANS_REGULAR: 
            }
            return "BLC 2.0";
        });
        n07683_aArray[6] = this.bx(string2);
        n07683_aArray[7] = this.a(string2, C01883_LC.b("Outline On Notifications", new Object[0]), c05102_dE.hH(), null);
        n07683_aArray[8] = this.a(string2, C01883_LC.b("Rounded Corners On Notifications", new Object[0]), c05102_dE.hG(), null);
        n07683_aArray[9] = this.a(string2, C01883_LC.b("Allow Notifications From Servers", new Object[0]), c05102_dE.hJ(), null);
        n07683_aArray[10] = this.a(string2, C01883_LC.b("Show Example Notification", new Object[0]), C01883_LC.b("Show", new Object[0]), () -> C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Example Notification", new Object[0])).lN(C01883_LC.b("This is an example notification", new Object[0])).a(C03056_aHI.N04018_a.INFO).byT()));
        n07683_aArray[11] = this.a(string2, C01883_LC.b("Notification Position", new Object[0]), c05102_dE.hF(), new C05116_dS[]{C05116_dS.TOP_LEFT, C05116_dS.TOP_RIGHT, C05116_dS.BOTTOM_LEFT, C05116_dS.BOTTOM_RIGHT}, c05102_dE::a);
        n07683_aArray[12] = this.a(string2, C01883_LC.b("Notification Slide Speed", new Object[0]), new DecimalFormat("0"), 0.0f, 1000.0f, 1.0f, c05102_dE.hI(), null);
        n07683_aArray[13] = this.bx(string3);
        n07683_aArray[14] = this.a(string2, C01883_LC.b("Menu Animations", new Object[0]), C01883_LC.b("Enable / Disable menu animations.", new Object[0]), c05102_dE.hK(), null);
        n07683_aArray[15] = this.a(string2, C01883_LC.b("Menu Animation Speed", new Object[0]), new DecimalFormat("0.0"), 0.2f, 2.0f, 0.1f, c05102_dE.hL(), null);
        this.a(C06110_wF.MENUS, n07683_aArray);
    }

    private void d(BetterFramesConfig betterFramesConfig) {
        String string = C06110_wF.COSMETICS.getName();
        this.a(C06110_wF.COSMETICS, this.bx(string), this.a(string, C01883_LC.b("Sprays", new Object[0]), C01883_LC.b("Turn on/off sprays.", new Object[0]), new MutableBoolean(!betterFramesConfig.getDisableSprays().booleanValue()), (MutableBoolean mutableBoolean) -> betterFramesConfig.getDisableSprays().setValue(!mutableBoolean.booleanValue())), this.a(string, C01883_LC.b("Spray Sound", new Object[0]), C01883_LC.b("Turn on/off the sound sprays make.", new Object[0]), betterFramesConfig.getSpraySound(), null), this.a(string, C01883_LC.b("Cloaks", new Object[0]), C01883_LC.b("Turn on/off cloak cosmetics.", new Object[0]), betterFramesConfig.getShowCloaks(), (MutableBoolean mutableBoolean) -> {
            C04963_azY c04963_azY = C05125_db.getInstance().fK();
            c04963_azY.k("ofShowCapes", mutableBoolean.getValue());
        }), this.a(string, C01883_LC.b("Elytras", new Object[0]), C01883_LC.b("Turn on/off elytra cosmetics.", new Object[0]), betterFramesConfig.getShowElytras(), null), this.a(string, C01883_LC.b("Cosmetic Particles", new Object[0]), C01883_LC.b("Turn on/off cosmetic particles.", new Object[0]), betterFramesConfig.getShowCloakParticles(), null), this.a(string, C01883_LC.b("Cosmetic Particles in First Person", new Object[0]), C01883_LC.b("Displays your own particles spawning in first person", new Object[0]), betterFramesConfig.getShowOwnParticlesFP(), null), this.a(string, C01883_LC.b("Cosmetic Effects", new Object[0]), C01883_LC.b("Turn on/off cosmetic effects. Not compatible with fast render and shaders.", new Object[0]), betterFramesConfig.getShowCosmeticEffects(), null), this.a(string, C01883_LC.b("Wings", new Object[0]), C01883_LC.b("Turn on/off wing cosmetics.", new Object[0]), betterFramesConfig.getShowWings(), null), this.a(string, C01883_LC.b("Shields", new Object[0]), C01883_LC.b("Turn on/off shield cosmetics.", new Object[0]), betterFramesConfig.getShowShield(), null), this.a(string, C01883_LC.b("Hats", new Object[0]), C01883_LC.b("Turn on/off hats cosmetics.", new Object[0]), betterFramesConfig.getShowHats(), null), this.a(string, C01883_LC.b("Companions", new Object[0]), C01883_LC.b("Turn on/off companions.", new Object[0]), betterFramesConfig.getShowPets(), null), this.a(string, C01883_LC.b("Boots", new Object[0]), C01883_LC.b("Turn on/off boots.", new Object[0]), betterFramesConfig.getShowBoots(), null), this.a(string, C01883_LC.b("HD Skins", new Object[0]), C01883_LC.b("Turn on/off HD skins.", new Object[0]), betterFramesConfig.getShowHighDefSkins(), null), this.a(string, C01883_LC.b("Item Cosmetics", new Object[0]), C01883_LC.b("Turn on/off in-game item cosmetics.", new Object[0]), betterFramesConfig.getShowItemCosmetics(), null), this.a(string, C01883_LC.b("GUI Item Cosmetics", new Object[0]), C01883_LC.b("Turn on/off item cosmetics in your inventory.", new Object[0]), betterFramesConfig.getGuiItemCosmetics(), null), this.a(string, C01883_LC.b("Head Cosmetics With Helmet", new Object[0]), C01883_LC.b("Turn on/off head cosmetics when players are wearing helmets.", new Object[0]), betterFramesConfig.getHeadCosmeticsWithHelmet(), null), this.a(string, C01883_LC.b("Item Cosmetics First-Person Scale", new Object[0]), new DecimalFormat("0.00"), 0.5f, 1.0f, 0.01f, betterFramesConfig.getItemCosmeticsScale(), null), this.a(string, C01883_LC.b("Wings Scale", new Object[0]), new DecimalFormat("0.00"), 1.0f, 5.0f, 0.05f, betterFramesConfig.getWingsScaling(), null));
    }

    private void e(BetterFramesConfig betterFramesConfig) {
        String string = C06110_wF.EMOTES.getName();
        C06285_zV.N07683_a[] n07683_aArray = new C06285_zV.N07683_a[10];
        n07683_aArray[0] = this.bx(string);
        n07683_aArray[1] = this.a(string, C01883_LC.b("Emotes", new Object[0]), C01883_LC.b("Turn on/off emote cosmetics.", new Object[0]), C05125_db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings().getEnabled(), null);
        n07683_aArray[2] = this.a(string, C01883_LC.b("Hide cosmetics in emotes", new Object[0]), C01883_LC.b("Hide/show cosmetics from any player while they perform emotes.", new Object[0]), betterFramesConfig.getHideCosmeticsInEmotes(), null);
        n07683_aArray[3] = this.a(string, C01883_LC.b("Hide held items in emotes", new Object[0]), C01883_LC.b("Hide/show held items from any player while they perform emotes.", new Object[0]), betterFramesConfig.getHideHeldItemsInEmotes(), null);
        n07683_aArray[4] = this.a(string, C01883_LC.b("Hide name tags in emotes", new Object[0]), C01883_LC.b("Hide/show name tags from any player while they perform emotes.", new Object[0]), betterFramesConfig.getHideNameTagsInEmotes(), null);
        n07683_aArray[5] = this.a(string, C01883_LC.b("Hide armor in emotes", new Object[0]), C01883_LC.b("Hide/show armor from any player while they perform emotes.", new Object[0]), betterFramesConfig.getHideArmorInEmotes(), null);
        n07683_aArray[6] = this.a(string, C01883_LC.b("Make all emotes infinite", new Object[0]), C01883_LC.b("Makes all emotes infinite.", new Object[0]), betterFramesConfig.getAllEmotesInfinite(), null);
        n07683_aArray[7] = this.a(string, C01883_LC.b("Enable running in emotes", new Object[0]), C01883_LC.b("Turn on/off if you want to be able to run during emotes.", new Object[0]), betterFramesConfig.getAllowRunningInEmotes(), null);
        n07683_aArray[8] = this.a(string, C01883_LC.b("See other players emotes while running", new Object[0]), C01883_LC.b("Turn on/off if you want to see other players emotes if they are running around.", new Object[0]), betterFramesConfig.getSeeOthersRunningEmotes(), null);
        n07683_aArray[9] = this.a(string, C01883_LC.b("Default Emote Perspective", new Object[0]), C01883_LC.b("Set the default perspective for when you start playing an emote", new Object[0]), betterFramesConfig.getEmotePerspective(), new BetterFramesConfig.N06438_d[]{BetterFramesConfig.N06438_d.SECOND_PERSON, BetterFramesConfig.N06438_d.THIRD_PERSON}, betterFramesConfig::setEmotePerspective, BetterFramesConfig.N06438_d::getName);
        this.a(C06110_wF.EMOTES, n07683_aArray);
    }

    private void xz() {
        ArrayList<C06285_zV.N07683_a> arrayList = new ArrayList<C06285_zV.N07683_a>();
        String string = C01883_LC.b("Controls", new Object[0]);
        TreeMap<String, ArrayList<C05296_gn>> treeMap = new TreeMap<String, ArrayList<C05296_gn>>(String::compareTo);
        for (C05296_gn object : C05125_db.jI.me()) {
            if (!object.mt()) continue;
            String string2 = object.mq();
            ArrayList<C05296_gn> arrayList2 = (ArrayList<C05296_gn>)treeMap.get(string2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<C05296_gn>();
                treeMap.put(string2, arrayList2);
            }
            arrayList2.add(object);
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            arrayList.add(this.bx((String)entry.getKey()));
            for (ArrayList<C05296_gn> arrayList2 : (ArrayList)entry.getValue()) {
                C06285_zV.N07683_a n07683_a = this.a(string, ((C05296_gn)((Object)arrayList2)).mq(), ((C05296_gn)((Object)arrayList2)).getName(), ((C05296_gn)((Object)arrayList2)).mr());
                arrayList.add(n07683_a);
            }
        }
        this.a(C06110_wF.CONTROLS, arrayList);
    }

    public List<C06285_zV.N07683_a> c(C06110_wF c06110_wF) {
        return this.QV.get(c06110_wF) == null ? new ArrayList<C06285_zV.N07683_a>() : this.QV.get(c06110_wF);
    }

    protected C06285_zV.N07683_a a(String string, String string2, String string3, C05295_gm c05295_gm) {
        Object t = ((C06309_zt)new C06309_zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new C06310_zu[]{new C01331_Ah(string3).bT(this.ED + "-mod-option-label"), new C01300_AC(this.ED + "-mod-option-reset", C05272_gP.vL).f(() -> {
            C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Reset keybind", new Object[0]), C01883_LC.b("Are you sure you want to reset the keybind for \"{0}.\"", string3), C01883_LC.b("Confirm", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C05823_qk.N07207_a.CONFIRM, bl -> {
                if (bl.booleanValue()) {
                    c05295_gm.reset();
                }
            });
            C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
        }), new C01593_Fe(c05295_gm, string2).c("mod-option-keybind", this.ED + "-mod-option-keybind")});
        return new C06285_zV.N07683_a(string3, (C06310_zu<?>)t, string);
    }

    protected C06285_zV.N07683_a a(String string, String string2, DecimalFormat decimalFormat, float f2, float f3, float f4, MutableDouble mutableDouble, C01764_Iq.N02551_a n02551_a) {
        return this.a(string, string2, null, decimalFormat, f2, f3, f4, mutableDouble, n02551_a);
    }

    protected C06285_zV.N07683_a a(String string, String string2, String string3, DecimalFormat decimalFormat, float f3, float f4, float f5, MutableDouble mutableDouble, C01764_Iq.N02551_a n02551_a) {
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = new C01331_Ah(string2).bT(this.ED + "-mod-option-label");
        C01331_Ah c01331_Ah = (C01331_Ah)new C01331_Ah(decimalFormat.format(mutableDouble.doubleValue())).bT(this.ED + "-mod-option-slider-value");
        c06310_zuArray[1] = c01331_Ah;
        c06310_zuArray[2] = ((C01770_Iw)((C01770_Iw)((C01770_Iw)new C01770_Iw((c01764_Iq, f2) -> {
            mutableDouble.setValue((double)f2);
            if (n02551_a != null) {
                n02551_a.slide(c01764_Iq, f2);
            }
            c01331_Ah.ca(decimalFormat.format(mutableDouble));
        }).D(f3, f4)).aN(mutableDouble.floatValue())).aM(f5)).bT(this.ED + "-mod-option-slider");
        Object t = ((C06309_zt)new C06309_zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(c06310_zuArray);
        if (string3 != null) {
            this.a((C06310_zu<?>)t, string3);
        }
        return new C06285_zV.N07683_a(string2, (C06310_zu<?>)t, string).bY("");
    }

    protected <T> C06285_zV.N07683_a a(String string, String string2, T t, T[] TArray, C07049_cx<T> c07049_cx) {
        return this.a(string, string2, t, TArray, c07049_cx, Object::toString);
    }

    protected <T> C06285_zV.N07683_a a(String string, String string2, T t, T[] TArray, C07049_cx<T> c07049_cx, Function<T, String> function) {
        return this.a(string, string2, null, t, TArray, c07049_cx, function);
    }

    protected <T> C06285_zV.N07683_a a(String string, String string2, String string3, T t, T[] TArray, C07049_cx<T> c07049_cx, Function<T, String> function) {
        Object t2 = ((C06309_zt)new C06309_zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new C06310_zu[]{new C01331_Ah(string2).bT(this.ED + "-mod-option-label"), new C01508_Dz<T>(t, TArray, c07049_cx, function).bT(this.ED + "-mod-option-dropdown")});
        if (string3 != null) {
            this.a((C06310_zu<?>)t2, string3);
        }
        return new C06285_zV.N07683_a(string2, (C06310_zu<?>)t2, string);
    }

    protected C06285_zV.N07683_a a(String string, String string2, MutableBoolean mutableBoolean, C07049_cx<MutableBoolean> c07049_cx) {
        return this.a(string, string2, null, mutableBoolean, c07049_cx);
    }

    protected C06285_zV.N07683_a a(String string, String string2, String string3, MutableBoolean mutableBoolean, C07049_cx<MutableBoolean> c07049_cx) {
        Object t = ((C06309_zt)new C06309_zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b(string2, new Object[0])).bT(this.ED + "-mod-option-label"), new C01346_Aw(mutableBoolean, c07049_cx).bT(this.ED + "-mod-option-toggle")});
        if (mutableBoolean instanceof C06966_az && ((C06966_az)mutableBoolean).bBv() && ((C06966_az)mutableBoolean).getForceReason() != null) {
            this.a((C06310_zu<?>)t, ((C06966_az)mutableBoolean).getForceReason());
        } else if (string3 != null) {
            this.a((C06310_zu<?>)t, string3);
        }
        return new C06285_zV.N07683_a(string2, (C06310_zu<?>)t, string).bY("");
    }

    protected C06285_zV.N07683_a a(String string, String string2, String string3, MutableBoolean mutableBoolean, C07049_cx<MutableBoolean> c07049_cx, C07040_co<List<String>> c07040_co) {
        List<String> list;
        Object t = ((C06309_zt)new C06309_zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b(string2, new Object[0])).bT(this.ED + "-mod-option-label"), new C01346_Aw(mutableBoolean, c07049_cx).bT(this.ED + "-mod-option-toggle")});
        boolean bl = false;
        if (mutableBoolean instanceof C06966_az && ((C06966_az)mutableBoolean).bBv() && ((C06966_az)mutableBoolean).getForceReason() != null) {
            this.a((C06310_zu<?>)t, ((C06966_az)mutableBoolean).getForceReason());
            bl = true;
        } else if (string3 != null) {
            this.a((C06310_zu<?>)t, string3);
        }
        if (!bl && (list = c07040_co.get()) != null && !list.isEmpty()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(C01883_LC.b("Conflicts", new Object[0]));
            stringBuilder.append(":\n");
            for (String string4 : list) {
                stringBuilder.append(string4);
                stringBuilder.append("\n");
            }
            ((C06310_zu)t).a(1, (C06310_zu<?>)new C01553_Er(this.ED, C05272_gP.uT.nz(), stringBuilder.toString(), new C02797_aCO(C06910_W.E(1.0f, 0.8627f, 0.3765f, 0.1412f))).bT("mod-option-error-icon"));
        }
        return new C06285_zV.N07683_a(string2, (C06310_zu<?>)t, string).bY("");
    }

    protected C06285_zV.N07683_a a(String string, String string2, String string3, C01343_At.N02094_a n02094_a) {
        Object t = ((C06309_zt)new C06309_zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b(string2, new Object[0])).bT(this.ED + "-mod-option-label"), new C01312_AO(this.ED + "-mod-option", string3).f(n02094_a)});
        return new C06285_zV.N07683_a(string2, (C06310_zu<?>)t, string).bY("");
    }

    protected C06285_zV.N07683_a bx(String string) {
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT(this.ED + "-category-container")).d(new C06310_zu[]{new C01331_Ah(string).bT(this.ED + "-category-container-text")});
        return new C06285_zV.N07683_a("", c01325_Ab, string, true);
    }

    protected void a(C06310_zu<?> c06310_zu, String string) {
        c06310_zu.y((C06310_zu<?>)new C01730_II(string, "mod-options").a(C01731_IJ.N02504_a.LEFT));
    }

    public static void xA() {
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM("Badlion Profiler").lN(C01883_LC.b("Started profiler", new Object[0])).a(C03056_aHI.N04018_a.INFO).byT());
        CompletableFuture<Boolean> completableFuture = C05125_db.getInstance().fX().a(20L, 60000L, TimeUnit.MILLISECONDS);
        completableFuture.thenAccept(bl -> C05125_db.getInstance().fJ().a(new C03057_aHJ().lM("Badlion Profiler").lN(bl != false ? C01883_LC.b("Profiler Test Complete", new Object[0]) : C01883_LC.b("Profiler Test Failed", new Object[0])).a(bl != false ? C03056_aHI.N04018_a.SUCCESS : C03056_aHI.N04018_a.ERROR).byT()));
    }

    public static Class<? extends C06154_wx> rb() {
        if (C05125_db.minecraft.kA() != null) {
            C05657_nd c05657_nd = C05125_db.getInstance().fu().hl();
            if (C04083_ait.aDA()) {
                return C05704_oX.class;
            }
            if (c05657_nd != null) {
                return c05657_nd == C05657_nd.CENTER ? C05671_nr.class : C06111_wG.class;
            }
        }
        return C05671_nr.class;
    }

    @Override
    protected void open() {
        super.open();
        C05125_db.getInstance().fn().a(C02027_No.CLIENT_OPEN_MENU, new C02031_Ns("Settings").Qr());
    }
}

