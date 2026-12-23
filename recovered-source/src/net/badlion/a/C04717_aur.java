/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  com.google.gson.JsonPrimitive
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.io.BufferedWriter;
import java.io.File;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02617_Yv;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02675_a;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C04675_auB;
import net.badlion.a.C04677_auD;
import net.badlion.a.C04678_auE;
import net.badlion.a.C04679_auF;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04711_aul;
import net.badlion.a.C04713_aun;
import net.badlion.a.C04714_auo;
import net.badlion.a.C04716_auq;
import net.badlion.a.C04718_aus;
import net.badlion.a.C04719_aut;
import net.badlion.a.C04720_auu;
import net.badlion.a.C04721_auv;
import net.badlion.a.C04722_auw;
import net.badlion.a.C04723_aux;
import net.badlion.a.C04724_auy;
import net.badlion.a.C04725_auz;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05222_fS;
import net.badlion.a.C05239_fj;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05271_gO;
import net.badlion.a.C05307_gy;
import net.badlion.a.C05362_i;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07042_cq;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04717_aur
extends C06681_bF {
    private static final JsonParser chq = new JsonParser();
    private static final Logger LOGGER = LogManager.getLogger(C04717_aur.class);
    private static final C05270_gN chr = C05271_gO.c("hystats", "minecraft", "blc/textures/mod/icon/hystats.png").oN();
    private static final C05270_gN chs = C05271_gO.c("hystatsBedwars", "minecraft", "blc/textures/mod/icon/hystats/bedwars.png").oN();
    private static final C05270_gN cht = C05271_gO.c("hystatsSkywars", "minecraft", "blc/textures/mod/icon/hystats/skywars.png").oN();
    private static final C05270_gN chu = C05271_gO.c("hystatsDuels", "minecraft", "blc/textures/mod/icon/hystats/duels.png").oN();
    private static final C05270_gN chv = C05271_gO.c("hystatsMurdermystery", "minecraft", "blc/textures/mod/icon/hystats/murdermystery.png").oN();
    private static final C05270_gN chw = C05271_gO.c("hystatsPit", "minecraft", "blc/textures/mod/icon/hystats/pit.png").oN();
    private static final C05270_gN chx = C05271_gO.c("hystatsHungerGames", "minecraft", "blc/textures/mod/icon/hystats/hungergames.png").oN();
    private static final C05270_gN chy = C05271_gO.c("hystatsMegaWalls", "minecraft", "blc/textures/mod/icon/hystats/megawalls.png").oN();
    @C02746_aBQ
    private final MutableBoolean showSession = new MutableBoolean(false);
    @C02746_aBQ
    protected final MutableBoolean showKillStats = new MutableBoolean(true);
    @C02746_aBQ
    protected final MutableBoolean showKillStatsSession = new MutableBoolean(true);
    @C02746_aBQ
    protected final MutableBoolean showWinStats = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showWinStatsSession = new MutableBoolean(true);
    @C02746_aBQ
    protected final MutableBoolean showCoins = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showWinstreak = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showWinstreakSession = new MutableBoolean(true);
    @C02746_aBQ
    protected final C02797_aCO generalLabelColor = new C02797_aCO(new C06908_U(-65536));
    @C02746_aBQ
    protected final C02797_aCO sessionLabelColor = new C02797_aCO(new C06908_U(-8552966));
    @C02746_aBQ
    protected final C02797_aCO numberColorText = new C02797_aCO(new C06908_U(-1));
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    protected final C02797_aCO generalTitleColor = new C02797_aCO(new C06908_U(-65536));
    @C02746_aBQ
    protected final MutableBoolean generalTitleColorToggled = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    protected final C02797_aCO sessionTitleColor = new C02797_aCO(new C06908_U(-8552966));
    @C02746_aBQ
    protected final MutableBoolean sessionTitleColorToggled = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableDouble decimalAmount = new MutableDouble(1.0);
    @C02746_aBQ
    private final MutableBoolean showApiKey = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean showGeneralStats = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showKDR = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showKDRSession = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showWinRatio = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showWinRatioSession = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showGeneralTitle = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showSessionTitle = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    private final MutableBoolean separateBoxes = new MutableBoolean(true);
    @C02746_aBQ
    private C04991_b sessionBox;
    @C02746_aBQ
    private C04991_b sessionDefaultBox;
    @C02746_aBQ
    private C05203_f generalDefaultBox;
    @C02746_aBQ
    private final C04711_aul bedwars = new C04711_aul();
    @C02746_aBQ
    private final C04679_auF skywars = new C04679_auF();
    @C02746_aBQ
    private final C04714_auo duels = new C04714_auo();
    @C02746_aBQ
    private final C04677_auD pit = new C04677_auD();
    @C02746_aBQ
    private final C04675_auB murderMystery = new C04675_auB();
    @C02746_aBQ
    private final C04716_auq hungerGames = new C04716_auq();
    @C02746_aBQ
    private final C04725_auz megaWalls = new C04725_auz();
    protected transient C07049_cx<MutableBoolean> chz = this.refreshSettingsPageCallback();
    private final transient C07049_cx<MutableBoolean> chA = new C04718_aus(this);
    private transient boolean chB = false;
    private transient C04722_auw chC = null;
    private final transient MutableInt[] caZ = new MutableInt[64];
    private final transient C04708_aui aUG;
    private final transient C04708_aui chD;
    protected transient JsonObject chE;
    private transient int chF = 0;
    protected final transient File chG = new File(C05125_db.minecraft.UF(), "BLClient-HyStats");
    private transient C04722_auw<?>[] chH;
    protected transient int width;
    private transient C05203_f chI;
    private transient C05203_f chJ;
    private transient File chK;
    private transient String chL = null;

    public C04717_aur() {
        super("HyStats", C01883_LC.cW("Shows your current stats for different Hypixel games."), false, C02618_Yw.HYPIXEL);
        this.names.add("Hypixel");
        this.h(new C04991_b(C05521_l.MIDDLE_RIGHT, 0.547f, 0.0f, 330.0f, 200.0f, 1920, 1080));
        this.biu();
        this.aUG = new C04708_aui(this);
        this.chD = new C04708_aui(this);
        for (int i = 0; i < this.caZ.length; ++i) {
            this.caZ[i] = new MutableInt(-1);
        }
        this.addModCredits(new C02617_Yv(C01883_LC.cW("Created by KAD7")).a(C02617_Yv.N03516_a.YOUTUBE, "https://www.youtube.com/channel/UChu2M5dWnvZpkD4iAWiR_Iw").a(C02617_Yv.N03516_a.TWITTER, "https://twitter.com/kad7gaming"));
        this.iconDimension = new C06935_aU(222, 300);
        this.setShouldUseSettingsCategorySquares(true);
        this.forceNoLiteIcon = true;
        this.setSection(C04906_ayU.cos);
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.HYPIXEL_CHANGE_LOCATION);
        this.registerEvent(C06391_a.SWITCH_ACCOUNT);
        this.chK = new File(this.chG, C05125_db.minecraft.lT().getPlayerUUID().toString());
        this.chH = new C04722_auw[]{this.bedwars, this.skywars, this.duels, this.pit, this.murderMystery, this.hungerGames, this.megaWalls};
        for (C04722_auw<?> c04722_auw : this.chH) {
            c04722_auw.chU = this;
            c04722_auw.chW = new File(this.chK, c04722_auw.getApiName() + ".json");
        }
        this.biy();
        if (this.showSession.getValue().booleanValue() && this.separateBoxes.getValue().booleanValue()) {
            C02675_a c02675_a = C05125_db.getInstance().getModProfileManager().aoo();
            c02675_a.a(this.sessionBox);
        }
        if (this.generalDefaultBox != null) {
            this.defaultBox = this.generalDefaultBox;
        }
        if (this.chC instanceof C04714_auo && this.chC.lastGameMode == null) {
            this.chC.lastGameMode = C04714_auo.N05998_b.UHCDEATHMATCH;
        }
        super.init();
        if (this.generalDefaultBox == null) {
            if (this.box instanceof C05362_i) {
                C05307_gy.a((C05362_i)this.box);
            }
            if (this.box != null) {
                this.box.setSize(330.0f, 200.0f);
                this.defaultBox = this.generalDefaultBox = this.box.clone();
            }
        }
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05239_fj) {
            C05239_fj c05239_fj = (C05239_fj)event;
            C03255_aKw.N04287_b n04287_b = c05239_fj.kQ();
            if (n04287_b == null) {
                return;
            }
            String string = n04287_b.getServer();
            if (!Objects.equals(this.chL, string) && this.chB) {
                if (this.chL != null && this.chL.contains("lobby") && string != null && string.equals("lobby") && Objects.equals(this.bix(), this.chC)) {
                    return;
                }
                C05125_db.jp.l(this::biv);
                this.chC = this.bix();
            }
            this.chL = string;
        } else if (event instanceof C05222_fS) {
            C05222_fS c05222_fS = (C05222_fS)event;
            this.chK = new File(this.chG, c05222_fS.lT().getPlayerUUID().toString());
            this.biy();
        } else if (event instanceof C05206_fC) {
            this.generalLabelColor.awr();
            this.numberColorText.awr();
        }
        super.onEvent(event);
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.NONE);
        C02587_YR c02587_YR2 = c02587_YR.b(C01883_LC.b("Common", new Object[0]), chr);
        this.a(c02585_YP, f2, new C06681_bF[0]);
        C02587_YR c02587_YR3 = c02587_YR2.fi(C01883_LC.b("General", new Object[0]));
        c02587_YR3.a(new C02657_Zi(C01883_LC.b("Show General State", new Object[0]), this.showGeneralStats), new C02657_Zi(C01883_LC.b("Show Kill Stats", new Object[0]), this.showKillStats, this.chz));
        String string = C01883_LC.b("Show KDR", new Object[0]);
        if (this.showKillStats.getValue().booleanValue()) {
            c02587_YR3.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Show KDR", new Object[0]), this.showKDR)});
        }
        c02587_YR3.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Show Win Stats", new Object[0]), this.showWinStats, this.chz)});
        String string2 = C01883_LC.b("Show Win Loss Ratio", new Object[0]);
        if (this.showWinStats.getValue().booleanValue()) {
            c02587_YR3.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Show Win/Loss Ratio", new Object[0]), this.showWinRatio)});
        }
        c02587_YR3.a(new C02657_Zi(C01883_LC.b("Show Coins", new Object[0]), this.showCoins), new C02657_Zi(C01883_LC.b("Show Win Streak", new Object[0]), this.showWinstreak), new C02659_Zk(C01883_LC.b("General Color", new Object[0]), this.generalLabelColor), new C02659_Zk(C01883_LC.b("General Title Color", new Object[0]), this.generalTitleColor));
        C02587_YR c02587_YR4 = c02587_YR2.fi(C01883_LC.b("HyStats", new Object[0]));
        c02587_YR4.a(new C02657_Zi(C01883_LC.b("Separate Boxes", new Object[0]), this.separateBoxes), new C02659_Zk(C01883_LC.b("Number Color", new Object[0]), this.numberColorText), new C02661_Zm(C01883_LC.b("Decimal Amount", new Object[0]), this.decimalAmount, 0.0f, 3.0f, 1.0f));
        c02587_YR4.a(C01883_LC.b("Reset Session", new Object[0]), new C04719_aut(this));
        C02587_YR c02587_YR5 = c02587_YR2.fi(C01883_LC.b("Session", new Object[0]));
        c02587_YR5.a(new C02657_Zi(C01883_LC.b("Show Session", new Object[0]), this.showSession, this.chA), new C02657_Zi(C01883_LC.b("Show Kill Stats", new Object[0]), this.showKillStatsSession, this.refreshSettingsPageCallback()));
        if (this.showKillStatsSession.getValue().booleanValue()) {
            c02587_YR5.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Show KDR", new Object[0]), this.showKDRSession)});
        }
        c02587_YR5.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Show Win Stats", new Object[0]), this.showWinStatsSession, this.refreshSettingsPageCallback())});
        if (this.showWinStatsSession.getValue().booleanValue()) {
            c02587_YR5.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Show Win/Loss Ratio", new Object[0]), this.showWinRatioSession)});
        }
        c02587_YR5.a(new C02657_Zi(C01883_LC.b("Show Win Streak", new Object[0]), this.showWinstreakSession), new C02659_Zk(C01883_LC.b("Session Title Color", new Object[0]), this.sessionTitleColor), new C02659_Zk(C01883_LC.b("Session Color", new Object[0]), this.sessionLabelColor));
        C02587_YR c02587_YR6 = c02587_YR.b(C01883_LC.b("Bedwars", new Object[0]), chs);
        this.bedwars.b(c02587_YR6);
        C02587_YR c02587_YR7 = c02587_YR.b(C01883_LC.b("Skywars", new Object[0]), cht);
        this.skywars.b(c02587_YR7);
        C02587_YR c02587_YR8 = c02587_YR.b(C01883_LC.b("Duels", new Object[0]), chu);
        this.duels.b(c02587_YR8);
        this.pit.b(c02587_YR.b(C01883_LC.b("Pit", new Object[0]), chw));
        C02587_YR c02587_YR9 = c02587_YR.b(C01883_LC.b("Murder Mystery", new Object[0]), chv);
        this.murderMystery.b(c02587_YR9);
        C02587_YR c02587_YR10 = c02587_YR.b(C01883_LC.b("Blitz Survival Games", new Object[0]), chx);
        this.hungerGames.b(c02587_YR10);
        C02587_YR c02587_YR11 = c02587_YR.b(C01883_LC.b("Mega Walls", new Object[0]), chy);
        this.megaWalls.b(c02587_YR11);
        C02587_YR[] c02587_YRArray = new C02587_YR[]{c02587_YR6, c02587_YR7, c02587_YR8, null, c02587_YR9, c02587_YR10, c02587_YR11};
        int n = 0;
        for (C04722_auw<?> c04722_auw : this.chH) {
            String string3 = C01883_LC.b("Game Mode", new Object[0]);
            Enum[] enumArray = (Enum[])c04722_auw.biF().getClass().getEnumConstants();
            if (enumArray.length <= 1) {
                ++n;
                continue;
            }
            String[] stringArray = new String[enumArray.length + 1];
            int n2 = 0;
            Object object = enumArray;
            int n3 = ((Enum[])object).length;
            for (int i = 0; i < n3; ++i) {
                Enum enum_ = object[i];
                stringArray[n2] = c04722_auw.a(enum_);
                ++n2;
            }
            stringArray[enumArray.length] = object = C01883_LC.b("Auto", new Object[0]);
            Object object2 = c04722_auw.biG() ? object : stringArray[((Enum)c04722_auw.biF()).ordinal()];
            c02587_YRArray[n].a(new C02584_YO[]{new C02654_Zf<String>(string3, (String)object2, (V[])stringArray, new C04720_auu(this, c04722_auw, (String)object, stringArray, enumArray))});
            ++n;
        }
        this.generalLabelColor.init();
        this.numberColorText.init();
        super.a(c02585_YP, f2);
        return c02585_YP.r(this);
    }

    @Override
    public void reset() {
        this.generalLabelColor.setColor(-65536);
        this.sessionLabelColor.setColor(-8552966);
        this.numberColorText.setColor(-1);
        this.generalTitleColor.setColor(-65536);
        this.sessionTitleColor.setColor(-8552966);
        this.decimalAmount.setValue(1.0);
        if (this.showSession.getValue().booleanValue()) {
            C04722_auw<?>[] c04722_auwArray = C05125_db.getInstance().getModProfileManager().aoo();
            c04722_auwArray.b(this.sessionBox);
        }
        this.showSession.setValue(false);
        this.showKillStats.setValue(true);
        this.showKDR.setValue(true);
        this.showWinStats.setValue(true);
        this.showWinRatio.setValue(true);
        this.showCoins.setValue(true);
        this.showWinstreak.setValue(true);
        this.showApiKey.setValue(false);
        this.chE = null;
        this.showGeneralStats.setValue(true);
        this.showWinStatsSession.setValue(true);
        this.showWinStatsSession.setValue(true);
        this.showKillStatsSession.setValue(true);
        this.showWinStatsSession.setValue(true);
        this.showKDRSession.setValue(true);
        this.showWinRatioSession.setValue(true);
        this.showWinstreakSession.setValue(true);
        this.showGeneralTitle.setValue(true);
        this.showSessionTitle.setValue(true);
        this.separateBoxes.setValue(true);
        for (C04722_auw<?> c04722_auw : this.chH) {
            c04722_auw.ahV();
        }
        this.bit();
        super.reset();
    }

    public void bit() {
        for (C04722_auw<?> c04722_auw : this.chH) {
            c04722_auw.o(null);
            if (!c04722_auw.chW.isFile() || c04722_auw.chW.delete()) continue;
            LOGGER.error("Failed to delete hystats session files.");
        }
    }

    public void biu() {
        this.sessionBox = new C04991_b(C05521_l.MIDDLE_RIGHT, 0.547f, 0.5f, 330.0f, 200.0f, 1920, 1080);
        this.sessionDefaultBox = (C04991_b)this.sessionBox.clone();
    }

    @Override
    protected void eF(boolean bl) {
        int n;
        boolean bl2 = C05125_db.getInstance().fD().isOpen();
        if (!this.isEnabled() || this.chC == null) {
            if (!bl2) {
                return;
            }
            this.aDZ();
            this.aUG.c(0.0f, 0.0f, this.ayh(), this.ayg(), this.graphicModeSettings.jg());
            this.a(this.caZ[0], 0, -7, C06942_ab.a(C01883_LC.b("Hystats:", new Object[0]), C02489_WZ.RED));
            this.a(this.caZ[1], 0, 7, C06942_ab.a(C01883_LC.b("No game found or disabled", new Object[0]), C02489_WZ.RED));
            this.aEa();
            return;
        }
        boolean bl3 = this.graphicModeSettings.iG().getValue();
        boolean bl4 = bl3 || !C05125_db.jn.Mm() || bl;
        this.chC.acc = 0;
        this.chF = 0;
        this.fd(bl4);
        if (this.chE == null) {
            this.a(new C07042_cq(this.caZ[this.chF++], C01883_LC.b(this.chC.getApiName() + " Display", new Object[0])), new C07042_cq(this.caZ[this.chF++], C01883_LC.b("Waiting for data from API...", new Object[0])));
            this.aUG.c(0.0f, 0.0f, this.ayh(), this.ayg(), this.graphicModeSettings.jg());
            this.fe(bl4);
            return;
        }
        JsonElement[] jsonElementArray = new JsonElement[this.chC.biC().length];
        C04678_auE c04678_auE = new C04678_auE(jsonElementArray);
        C03255_aKw c03255_aKw = C05125_db.getInstance().getActiveModProfile().getHypixelDetector();
        C03255_aKw.N04287_b n04287_b = c03255_aKw.bEc();
        String string = null;
        if (n04287_b != null) {
            string = n04287_b.getMode();
        }
        if (string != null && !string.isEmpty() && this.chC.biG()) {
            this.chC.kQ(string);
        }
        String string2 = this.chC.getPrefix();
        String string3 = this.chC.getSuffix();
        JsonObject jsonObject = this.chE;
        if (this.chC instanceof C04677_auD && jsonObject.has("pit_stats_ptl")) {
            jsonObject = jsonObject.get("pit_stats_ptl").getAsJsonObject();
        }
        for (n = 0; n < jsonElementArray.length; ++n) {
            JsonElement jsonElement = jsonObject.get(this.b(n, string2, string3));
            if (jsonElement == null) {
                jsonElement = new JsonPrimitive((Number)0);
            }
            jsonElementArray[n] = jsonElement;
        }
        if (this.showGeneralStats.getValue().booleanValue()) {
            this.chC.acc = 0;
            this.width = 0;
            this.chC.a(c04678_auE, false, this.generalLabelColor);
        } else if (bl2) {
            this.a(new C07042_cq(this.caZ[this.chF++], C01883_LC.b("HyStats General Settings", new Object[0])));
        }
        if (this.separateBoxes.getValue().booleanValue()) {
            this.fe(bl4);
        }
        n = this.chC.acc * 2 + 20;
        int n2 = this.width;
        this.generalDefaultBox = this.defaultBox;
        JsonObject jsonObject2 = this.chC.biE();
        if (this.chC instanceof C04677_auD) {
            if (jsonObject2 == null) {
                if (!this.separateBoxes.getValue().booleanValue()) {
                    this.fe(bl4);
                }
                return;
            }
            if (jsonObject2.has("pit_stats_ptl")) {
                jsonObject2 = jsonObject2.get("pit_stats_ptl").getAsJsonObject();
            }
        }
        if (this.chC.biE() != null && this.showSession.getValue().booleanValue() && !bl) {
            int n3;
            JsonElement[] jsonElementArray2 = new JsonElement[this.chC.biC().length];
            C04678_auE c04678_auE2 = new C04678_auE(jsonElementArray2);
            for (n3 = 0; n3 < jsonElementArray2.length; ++n3) {
                JsonElement jsonElement = jsonObject2.get(this.b(n3, string2, string3));
                if (jsonElement == null) {
                    jsonElement = new JsonPrimitive((Number)0);
                }
                jsonElementArray2[n3] = new JsonPrimitive((Number)(c04678_auE.getInt(n3) - jsonElement.getAsInt()));
            }
            if (this.showGeneralStats.getValue().booleanValue()) {
                this.chC.acc += 12;
            }
            if (!(this.chC instanceof C04677_auD) && (n3 = c04678_auE2.c(C04713_aun.WINSTREAK)) < 0) {
                this.chC.biE().add(this.b(C04713_aun.WINSTREAK.ordinal(), string2, string3), (JsonElement)new JsonPrimitive((Number)0));
            }
            if (this.separateBoxes.getValue().booleanValue()) {
                this.gB(bl4);
            }
            this.chC.a(c04678_auE2, true, this.sessionLabelColor);
            if (this.separateBoxes.getValue().booleanValue()) {
                this.gC(bl4);
            }
        }
        if (!this.separateBoxes.getValue().booleanValue()) {
            this.fe(bl4);
        }
        if (this.separateBoxes.getValue().booleanValue()) {
            if (this.showGeneralStats.getValue().booleanValue() || bl2) {
                this.aUG.c(0.0f, 0.0f, this.ayh(), n, this.graphicModeSettings.jg());
                this.H(0, 0, (int)((double)n2 * 2.1), n);
            }
        } else {
            this.aUG.c(0.0f, 0.0f, this.ayh(), this.chC.acc * 2 + 20, this.graphicModeSettings.jg());
            this.H(0, 0, (int)((double)this.width * 2.1), this.chC.acc * 2 + 20);
        }
    }

    public void b(C04678_auE c04678_auE, boolean bl, C02797_aCO c02797_aCO) {
        this.a(c04678_auE, bl, c02797_aCO, true);
    }

    public void a(C04678_auE c04678_auE, boolean bl, C02797_aCO c02797_aCO, boolean bl2) {
        this.a(c04678_auE, bl, c02797_aCO, bl2, true, true);
    }

    public void a(C04678_auE c04678_auE, boolean bl, C02797_aCO c02797_aCO, boolean bl2, boolean bl3, boolean bl4) {
        this.a(bl, c02797_aCO);
        if (bl3) {
            this.e(c04678_auE, bl, c02797_aCO);
        }
        if (bl4) {
            this.d(c04678_auE, bl, c02797_aCO);
        }
        this.c(c04678_auE, bl, c02797_aCO);
        if (bl2 && (this.showWinstreak.getValue().booleanValue() && !bl || bl && this.showWinstreakSession.getValue().booleanValue())) {
            this.chC.acc += 12;
            this.a(2, C01883_LC.b("Winstreak", new Object[0]) + ": ", c02797_aCO, String.valueOf(c04678_auE.c(C04713_aun.WINSTREAK)));
        }
    }

    public void a(boolean bl, C02797_aCO c02797_aCO) {
        this.chC.acc += 2;
        C02797_aCO c02797_aCO2 = c02797_aCO;
        if (bl) {
            if (this.sessionTitleColorToggled.getValue().booleanValue()) {
                c02797_aCO2 = this.sessionTitleColor;
            }
        } else if (this.generalTitleColorToggled.getValue().booleanValue()) {
            c02797_aCO2 = this.generalTitleColor;
        }
        this.a(2.0f, this.chC.a(this.chC.biF()) + (bl ? C01883_LC.b(" Session ", new Object[0]) : " ") + C01883_LC.b("Stats", new Object[0]), c02797_aCO2);
    }

    public void c(C04678_auE c04678_auE, boolean bl, C02797_aCO c02797_aCO) {
        if (this.showCoins.getValue().booleanValue() && !bl) {
            this.chC.acc += 12;
            this.a(2, C01883_LC.b("Total Coins", new Object[0]) + ": ", c02797_aCO, String.valueOf(c04678_auE.c(C04713_aun.COINS)));
        }
    }

    public void d(C04678_auE c04678_auE, boolean bl, C02797_aCO c02797_aCO) {
        int n = c04678_auE.c(C04713_aun.LOSSES);
        int n2 = c04678_auE.c(C04713_aun.WINS);
        float f2 = (float)n2 / (float)n;
        if (Float.isInfinite(f2)) {
            f2 = c04678_auE.d(C04713_aun.WINS);
        }
        if (this.showWinStats.getValue().booleanValue() && !bl || bl && this.showWinStatsSession.getValue().booleanValue()) {
            this.chC.acc += 12;
            this.a(c04678_auE.c(C04713_aun.WINS), f2, C01883_LC.b("Wins", new Object[0]) + ": ", " W/L: ", c02797_aCO, (boolean)(bl ? this.showWinRatioSession.getValue() : this.showWinRatio.getValue()));
        }
    }

    public void e(C04678_auE c04678_auE, boolean bl, C02797_aCO c02797_aCO) {
        int n = c04678_auE.c(C04713_aun.DEATHS);
        float f2 = c04678_auE.d(C04713_aun.KILLS) / (float)n;
        if (Float.isInfinite(f2)) {
            f2 = c04678_auE.d(C04713_aun.KILLS);
        }
        if (this.showKillStats.getValue().booleanValue() && !bl || bl && this.showKillStatsSession.getValue().booleanValue()) {
            this.chC.acc += 12;
            this.a(c04678_auE.c(C04713_aun.KILLS), f2, C01883_LC.b("Kills", new Object[0]) + ": ", " K/D: ", c02797_aCO, (boolean)(bl ? this.showKDRSession.getValue() : this.showKDR.getValue()));
        }
    }

    public void gB(boolean bl) {
        this.chI = this.box;
        this.box = this.sessionBox;
        this.chJ = this.defaultBox;
        this.defaultBox = this.sessionDefaultBox;
        this.fd(bl);
        this.chC.acc = 0;
        this.width = 0;
    }

    private void gC(boolean bl) {
        int n = this.chC.acc * 2 + 20;
        this.chD.c(0.0f, 0.0f, this.ayh(), n, this.graphicModeSettings.jg());
        this.H(0, 0, (int)((double)this.width * 2.1), n);
        this.fe(bl);
        this.box = this.chI;
        this.defaultBox = this.chJ;
    }

    protected void a(int n, String string, C02797_aCO c02797_aCO, String string2) {
        this.a((float)n, string, c02797_aCO);
        int n2 = this.cq(string);
        this.a((float)(n + n2), string2, this.numberColorText);
        this.width = Math.max(n2 + this.cq(string2), this.width);
    }

    protected float a(float f2, String string, C02797_aCO c02797_aCO) {
        float f3 = this.a(this.caZ[this.chF++], f2, (float)this.chC.acc, string, c02797_aCO);
        this.width = Math.max((int)f3, this.width);
        return f3;
    }

    protected void a(int n, float f2, String string, String string2, C02797_aCO c02797_aCO, boolean bl) {
        this.a(n, f2, string, string2, 0, "", c02797_aCO, bl);
    }

    protected void a(int n, float f2, String string, String string2, int n2, String string3, C02797_aCO c02797_aCO, boolean bl) {
        int n3 = this.a(n, string, c02797_aCO);
        if (bl) {
            this.a(this.caZ[this.chF++], (float)(n3 + 2 - n2), (float)this.chC.acc, string2, c02797_aCO);
            String string4 = this.dx(f2) + string3;
            this.a(this.caZ[this.chF++], (float)((n3 += this.cq(string2) - n2) + 2), (float)this.chC.acc, string4, this.numberColorText);
            this.width = Math.max(n3 + this.cq(string4), this.width);
        }
    }

    protected void a(int n, int n2, String string, String string2, C02797_aCO c02797_aCO, boolean bl) {
        this.a(n, n2, string, string2, 0, "", c02797_aCO, bl);
    }

    protected void a(int n, int n2, String string, String string2, int n3, String string3, C02797_aCO c02797_aCO, boolean bl) {
        int n4 = this.a(n, string, c02797_aCO);
        if (bl) {
            this.a(this.caZ[this.chF++], (float)(n4 + 2 - n3), (float)this.chC.acc, string2, c02797_aCO);
            String string4 = n2 + string3;
            this.a(this.caZ[this.chF++], (float)((n4 += this.cq(string2) - n3) + 2), (float)this.chC.acc, string4, this.numberColorText);
            this.width = Math.max(n4 + this.cq(string4), this.width);
        }
    }

    private int a(int n, String string, C02797_aCO c02797_aCO) {
        this.a(this.caZ[this.chF++], 2.0f, (float)this.chC.acc, string, c02797_aCO);
        int n2 = this.cq(string);
        this.a(this.caZ[this.chF++], (float)(n2 + 2), (float)this.chC.acc, String.valueOf(n), this.numberColorText);
        n2 += this.cq(String.valueOf(n)) + 4;
        n2 = Math.max(this.cq(C01883_LC.b("Overall Stats", new Object[0])) + 28, n2);
        return n2;
    }

    private void biv() {
        C04722_auw<?> c04722_auw = this.bix();
        if (c04722_auw == null) {
            return;
        }
        JsonObject jsonObject = this.biw();
        if (jsonObject == null || !jsonObject.has("playerData")) {
            return;
        }
        JsonObject jsonObject2 = jsonObject.get("playerData").getAsJsonObject();
        if (jsonObject2 == null || !jsonObject2.has("stats")) {
            return;
        }
        JsonObject jsonObject3 = jsonObject2.get("stats").getAsJsonObject();
        if (jsonObject3 == null || !jsonObject3.has(c04722_auw.getApiName())) {
            return;
        }
        JsonObject jsonObject4 = jsonObject3.getAsJsonObject(c04722_auw.getApiName());
        C05125_db.minecraft.q(() -> {
            this.chE = jsonObject4;
            this.chC = c04722_auw;
        });
        this.biA();
    }

    private JsonObject biw() {
        String string = C05125_db.iR.toJson((Object)new C04723_aux(C05125_db.minecraft.lT().getPlayerUUID()));
        LOGGER.info("Sending HyStats api request: {}", (Object)string);
        String string2 = C05125_db.getInstance().getWrapper().getHypixelData(string);
        LOGGER.info("Received HyStats api response: {}", (Object)string2);
        C04724_auy c04724_auy = (C04724_auy)C05125_db.iR.fromJson(string2, C04724_auy.class);
        if (c04724_auy.success) {
            return c04724_auy.data;
        }
        LOGGER.error("Failed to get HyStats data");
        return null;
    }

    protected String dx(float f2) {
        if (Float.isNaN(f2)) {
            return "0";
        }
        if (this.decimalAmount.getValue() == 0.0) {
            return String.valueOf((int)f2);
        }
        StringBuilder stringBuilder = new StringBuilder(String.valueOf(this.e(f2, this.decimalAmount.getValue().intValue())));
        int n = stringBuilder.indexOf(".");
        if (n == -1) {
            n = stringBuilder.indexOf(",");
        }
        if (n == -1) {
            return stringBuilder.toString();
        }
        int n2 = stringBuilder.length() - 1 - n;
        int n3 = 0;
        while ((double)n3 < this.decimalAmount.getValue() - (double)n2) {
            stringBuilder.append("0");
            ++n3;
        }
        return stringBuilder.toString();
    }

    public double e(double d2, int n) {
        double d3 = Math.pow(10.0, n);
        int n2 = (int)(d2 * d3);
        return (double)n2 / d3;
    }

    protected int h(char c2) {
        if (this.graphicModeSettings.iG().getValue().booleanValue()) {
            float f2 = this.getGraphicModeSettings().js().getValue().floatValue() * 11.0f;
            return (int)C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f2, c2);
        }
        return C05125_db.minecraft.UP().h(c2);
    }

    protected int cq(String string) {
        if (this.graphicModeSettings.iG().getValue().booleanValue()) {
            float f2 = this.getGraphicModeSettings().js().getValue().floatValue() * 11.0f;
            return (int)C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f2, string);
        }
        return C05125_db.minecraft.UP().cq(string);
    }

    private C04722_auw<?> bix() {
        C03255_aKw.N04287_b n04287_b = C05125_db.getInstance().getActiveModProfile().getHypixelDetector().bEc();
        if (n04287_b == null) {
            return null;
        }
        String string = n04287_b.bEl();
        if (string == null) {
            return null;
        }
        switch (string = string.toLowerCase(Locale.ROOT)) {
            case "bedwars": {
                return this.bedwars;
            }
            case "skywars": {
                return this.skywars;
            }
            case "duels": {
                return this.duels;
            }
            case "pit": {
                return this.pit;
            }
            case "murder_mystery": {
                return this.murderMystery;
            }
            case "survival_games": {
                return this.hungerGames;
            }
            case "walls3": {
                return this.megaWalls;
            }
        }
        return null;
    }

    public void biy() {
        this.gD(true);
        AtomicInteger atomicInteger = new AtomicInteger(this.chH.length);
        for (C04722_auw<?> c04722_auw : this.chH) {
            C05125_db.jp.l(new C04721_auv(this, c04722_auw, atomicInteger));
        }
    }

    public void biz() {
        File[] fileArray = this.chG.listFiles();
        if (fileArray == null) {
            return;
        }
        for (File file : fileArray) {
            if (!file.getName().endsWith(".json")) continue;
            if (!file.renameTo(new File(this.chK, file.getName()))) {
                LOGGER.error("Failed to move file " + file.getName() + " to user directory.");
                continue;
            }
            LOGGER.debug("Moved file " + file.getName() + " to user directory.");
        }
    }

    public void biA() {
        this.gD(false);
        if (this.chC.chW.isFile()) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        for (Map.Entry entry : this.chE.entrySet()) {
            jsonObject.add((String)entry.getKey(), (JsonElement)entry.getValue());
        }
        this.chC.o(this.chE);
        C05125_db.jp.l(() -> {
            try (BufferedWriter bufferedWriter = C07072_x.v(this.chC.chW);){
                C05125_db.iQ.toJson((JsonElement)jsonObject, (Appendable)bufferedWriter);
            }
            catch (Throwable throwable) {
                LOGGER.error("Failed to write session to file");
            }
        });
    }

    public void gD(boolean bl) {
        if (!this.chG.exists() && !this.chG.mkdirs()) {
            LOGGER.error("Failed to make hystats directories");
            return;
        }
        if (!this.chK.exists()) {
            if (!this.chK.mkdirs()) {
                LOGGER.error("Failed to make user dir");
            } else if (bl) {
                this.biz();
            }
        }
    }

    public String b(int n, String string, String string2) {
        boolean bl;
        String string3 = this.chC.biC()[n];
        boolean bl2 = bl = n != C04713_aun.COINS.ordinal() && n != C04713_aun.WINSTREAK.ordinal() && this.chC.hh(n);
        if (n == C04713_aun.WINSTREAK.ordinal() && this.chC instanceof C04714_auo) {
            bl = true;
            if (string.length() > 2) {
                string2 = "_mode_" + string.substring(0, string.length() - 1);
                string = "";
            }
        }
        if (this.chC.lastGameMode == C04714_auo.N05998_b.BRIDGE && (n == C04714_auo.N05997_a.KILLS.ordinal() || n == C04714_auo.N05997_a.DEATHS.ordinal())) {
            string = string + "bridge_";
        }
        return (bl ? string : "") + string3 + (bl ? string2 : "");
    }

    static /* synthetic */ MutableBoolean a(C04717_aur c04717_aur) {
        return c04717_aur.separateBoxes;
    }

    static /* synthetic */ C04991_b b(C04717_aur c04717_aur) {
        return c04717_aur.sessionBox;
    }

    static /* synthetic */ JsonParser biB() {
        return chq;
    }

    static /* synthetic */ Logger vV() {
        return LOGGER;
    }

    static /* synthetic */ boolean a(C04717_aur c04717_aur, boolean bl) {
        c04717_aur.chB = bl;
        return c04717_aur.chB;
    }
}

