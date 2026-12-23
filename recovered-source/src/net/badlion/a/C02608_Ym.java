/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Supplier
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.base.Supplier;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01832_KE;
import net.badlion.a.C01936_MC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02572_YC;
import net.badlion.a.C02579_YJ;
import net.badlion.a.C02581_YL;
import net.badlion.a.C02609_Yn;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02745_aBP;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02952_aFK;
import net.badlion.a.C03000_aGF;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C03614_aaA;
import net.badlion.a.C03626_aaM;
import net.badlion.a.C03628_aaO;
import net.badlion.a.C03629_aaP;
import net.badlion.a.C03630_aaQ;
import net.badlion.a.C03632_aaS;
import net.badlion.a.C03635_aaV;
import net.badlion.a.C03636_aaW;
import net.badlion.a.C03637_aaX;
import net.badlion.a.C03647_aah;
import net.badlion.a.C03648_aai;
import net.badlion.a.C03651_aal;
import net.badlion.a.C03658_aas;
import net.badlion.a.C03659_aat;
import net.badlion.a.C03673_abG;
import net.badlion.a.C03679_abM;
import net.badlion.a.C03682_abP;
import net.badlion.a.C03683_abQ;
import net.badlion.a.C03686_abT;
import net.badlion.a.C03687_abU;
import net.badlion.a.C03688_abV;
import net.badlion.a.C03690_abX;
import net.badlion.a.C03699_abg;
import net.badlion.a.C03701_abi;
import net.badlion.a.C03703_abk;
import net.badlion.a.C03704_abl;
import net.badlion.a.C03708_abp;
import net.badlion.a.C03710_abr;
import net.badlion.a.C03794_adV;
import net.badlion.a.C03841_aeP;
import net.badlion.a.C03844_aeS;
import net.badlion.a.C03887_afI;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03906_afb;
import net.badlion.a.C03914_afj;
import net.badlion.a.C03919_afo;
import net.badlion.a.C03929_afy;
import net.badlion.a.C03964_agg;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04048_aiK;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04577_asJ;
import net.badlion.a.C04585_asR;
import net.badlion.a.C04626_atF;
import net.badlion.a.C04640_atT;
import net.badlion.a.C04642_atV;
import net.badlion.a.C04643_atW;
import net.badlion.a.C04645_atY;
import net.badlion.a.C04646_atZ;
import net.badlion.a.C04654_ath;
import net.badlion.a.C04659_atm;
import net.badlion.a.C04660_atn;
import net.badlion.a.C04661_ato;
import net.badlion.a.C04681_auH;
import net.badlion.a.C04698_auY;
import net.badlion.a.C04700_aua;
import net.badlion.a.C04701_aub;
import net.badlion.a.C04717_aur;
import net.badlion.a.C04740_avN;
import net.badlion.a.C04744_avR;
import net.badlion.a.C04754_avb;
import net.badlion.a.C04785_awF;
import net.badlion.a.C04826_awu;
import net.badlion.a.C04831_awz;
import net.badlion.a.C04843_axK;
import net.badlion.a.C04861_axc;
import net.badlion.a.C04865_axg;
import net.badlion.a.C04877_axs;
import net.badlion.a.C04907_ayV;
import net.badlion.a.C04966_azb;
import net.badlion.a.C05104_dG;
import net.badlion.a.C05106_dI;
import net.badlion.a.C05110_dM;
import net.badlion.a.C05112_dO;
import net.badlion.a.C05114_dQ;
import net.badlion.a.C05118_dU;
import net.badlion.a.C05119_dV;
import net.badlion.a.C05121_dX;
import net.badlion.a.C05125_db;
import net.badlion.a.C05143_dt;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05167_eQ;
import net.badlion.a.C05168_eR;
import net.badlion.a.C05169_eS;
import net.badlion.a.C05172_eV;
import net.badlion.a.C05178_eb;
import net.badlion.a.C05180_ed;
import net.badlion.a.C05184_eh;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05207_fD;
import net.badlion.a.C05212_fI;
import net.badlion.a.C05213_fJ;
import net.badlion.a.C05216_fM;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05229_fZ;
import net.badlion.a.C05239_fj;
import net.badlion.a.C05244_fo;
import net.badlion.a.C05245_fp;
import net.badlion.a.C05247_fr;
import net.badlion.a.C05254_fy;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05309_h;
import net.badlion.a.C05362_i;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.hooks.C06396_d;
import net.badlion.clientcommon.hooks.C06405_m;
import net.badlion.clientcommon.mods.render.BedwarsTweaks;
import net.badlion.clientcommon.mods.render.C06599_D;
import net.badlion.clientcommon.mods.render.C06604_I;
import net.badlion.clientcommon.mods.render.C06606_K;
import net.badlion.clientcommon.mods.render.C06608_M;
import net.badlion.clientcommon.mods.render.C06615_T;
import net.badlion.clientcommon.mods.render.C06618_W;
import net.badlion.clientcommon.mods.render.C06621_Z;
import net.badlion.clientcommon.mods.render.C06622_a;
import net.badlion.clientcommon.mods.render.C06633_aK;
import net.badlion.clientcommon.mods.render.C06634_aL;
import net.badlion.clientcommon.mods.render.C06637_aO;
import net.badlion.clientcommon.mods.render.C06639_aQ;
import net.badlion.clientcommon.mods.render.C06646_aX;
import net.badlion.clientcommon.mods.render.C06648_aZ;
import net.badlion.clientcommon.mods.render.C06665_aq;
import net.badlion.clientcommon.mods.render.C06667_as;
import net.badlion.clientcommon.mods.render.C06671_aw;
import net.badlion.clientcommon.mods.render.C06675_b;
import net.badlion.clientcommon.mods.render.C06678_bC;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06700_bY;
import net.badlion.clientcommon.mods.render.C06704_bc;
import net.badlion.clientcommon.mods.render.C06706_be;
import net.badlion.clientcommon.mods.render.C06709_bh;
import net.badlion.clientcommon.mods.render.C06715_bn;
import net.badlion.clientcommon.mods.render.C06720_bs;
import net.badlion.clientcommon.mods.render.C06728_c;
import net.badlion.clientcommon.mods.render.C06731_cC;
import net.badlion.clientcommon.mods.render.C06736_cH;
import net.badlion.clientcommon.mods.render.C06738_cJ;
import net.badlion.clientcommon.mods.render.C06741_cM;
import net.badlion.clientcommon.mods.render.C06742_cN;
import net.badlion.clientcommon.mods.render.C06750_cV;
import net.badlion.clientcommon.mods.render.C06763_ci;
import net.badlion.clientcommon.mods.render.C06768_cn;
import net.badlion.clientcommon.mods.render.C06771_cq;
import net.badlion.clientcommon.mods.render.C06772_cr;
import net.badlion.clientcommon.mods.render.C06784_cz;
import net.badlion.clientcommon.mods.render.C06785_d;
import net.badlion.clientcommon.mods.render.C06786_da;
import net.badlion.clientcommon.mods.render.C06787_db;
import net.badlion.clientcommon.mods.render.C06792_dg;
import net.badlion.clientcommon.mods.render.C06793_dh;
import net.badlion.clientcommon.mods.render.C06795_dj;
import net.badlion.clientcommon.mods.render.C06798_dm;
import net.badlion.clientcommon.mods.render.C06803_e;
import net.badlion.clientcommon.mods.render.C06804_f;
import net.badlion.clientcommon.mods.render.C06805_g;
import net.badlion.clientcommon.mods.render.C06835_w;
import net.badlion.clientcommon.mods.render.C06837_y;
import net.badlion.clientcommon.mods.render.C06838_z;
import net.badlion.clientcommon.mods.render.mousestrokes.MouseStrokes;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07007_bn;
import net.badlion.clientcommon.util.C07012_bs;
import net.badlion.clientcommon.util.C07018_by;
import net.badlion.clientcommon.util.C07056_h;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@C02744_aBO
@C02745_aBP
public class C02608_Ym {
    private static final Logger LOGGER = LogManager.getLogger(C02608_Ym.class);
    protected transient C02572_YC modProfileInfo;
    protected transient List<C02613_Yr> allMods;
    private transient Map<C06391_a, List<C02613_Yr>> registeredEvents;
    private final transient C02579_YJ modProvider;
    private final transient List<C02613_Yr> dynamicallyEnabledMods = new ArrayList<C02613_Yr>();
    @Deprecated
    private final List<Integer> recentColors = new ArrayList<Integer>();
    private final LinkedList<C02797_aCO> recentModColors = new LinkedList();
    private final C07007_bn modCategories = new C07007_bn();
    @Deprecated
    private final C06966_az successNotification = new C06966_az(true);
    @Deprecated
    private final C06966_az warningNotification = new C06966_az(true);
    @Deprecated
    private final C06966_az infoNotification = new C06966_az(true);
    @Deprecated
    private final C06966_az errorNotification = new C06966_az(true);
    @Deprecated
    private int lastDisplayWidth;
    @Deprecated
    private int lastDisplayHeight;
    private BetterFramesConfig betterframesConfig;
    private C05104_dG chatSettingsNew;
    private C05110_dM friendSettings;
    private C05114_dQ localPartySettings;
    private transient C05119_dV remotePartySettings;
    private C05178_eb slideoutSettings;
    private C05106_dI emoteSettings;
    private C05180_ed spraySettings;
    private C05118_dU petEmoteSettings;
    private C05121_dX schematicaSettings;
    private C05284_gb defaultModMode = C05284_gb.GRAPHICS;
    private C05184_eh textModeSettings = new C05184_eh();
    private C05112_dO graphicModeSettings = new C05112_dO();
    private MutableBoolean hideModsInF3 = new MutableBoolean(false);
    private final Set<C05203_f> boxes = new HashSet<C05203_f>();
    protected C06675_b hitboxes;
    protected C03651_aal enchantGlint;
    protected C06763_ci scoreboard;
    protected C03648_aai blockOverlay;
    protected C06622_a clearWater;
    protected C03658_aas perspective;
    protected C06771_cq shinypots;
    protected C06785_d particles;
    protected C06728_c itemPhysic;
    protected C03647_aah antiXray;
    protected C03628_aaO autotip;
    private C03614_aaA autoGG;
    private C03626_aaM autoGL;
    protected C06704_bc levelHead;
    private C03659_aat autoFriend;
    private C03887_afI quickPlay;
    private C04717_aur bedwarsDisplay;
    private C06837_y bedwarsDisplayMod;
    private C04083_ait skyblockAddons;
    private C06792_dg tntTime;
    private C06639_aQ heightLimitBlockOverlay;
    private C06835_w bedwarsBeds;
    private C04640_atT bedwarsTeams;
    private C03699_abg hypixelUtils;
    protected C04643_atW chooseMap;
    private C04700_aua showUsersLeft;
    private C04701_aub showUsersRight;
    private C04642_atV cwModToggle;
    protected C06803_e showItemPickupInfo;
    private C03914_afj notEnoughUpdates;
    private C06621_Z coordinates;
    private C04660_atn toggleSneak;
    private C04661_ato toggleSprint;
    private C04626_atF armorStatus;
    private C06720_bs potionStatus;
    private C06731_cC showFPS;
    private C06784_cz showDirection;
    private C06772_cr showCPS;
    private C06738_cJ showPing;
    private C06742_cN showTps;
    private C06741_cM showProtection;
    private C06736_cH showItemInfo;
    private C06787_db stopwatch;
    private C04754_avb keyStroke;
    private C06634_aL fullbright;
    private C04831_awz saturation;
    private C03686_abT timeChanger;
    private C03688_abV weatherChanger;
    private C04744_avR newMiniMap;
    private C06665_aq crosshair;
    private C03636_aaW fovChanger;
    private C04681_auH itemCounter;
    private C04843_axK waypoints;
    private C06604_I chat;
    private C03630_aaQ bossBar;
    private C03690_abX zoom;
    private C06805_g autoText;
    private C06678_bC reachDisplay;
    private C04645_atY showTimeIcon;
    private C03682_abP tcpNoDelay;
    private C06795_dj timers;
    private C04877_axs music;
    private C04785_awF schematica;
    private C06793_dh teamSpeak;
    private C06706_be mlgCobweb;
    private C03703_abk mumbleLink;
    private C03964_agg replay;
    private C03919_afo nickHider;
    private C04826_awu motionBlur;
    private C06648_aZ inventoryBlur;
    private C06786_da sponsoredBy;
    private C06608_M clock;
    private C06700_bY resourcePackDisplay;
    private C06804_f animations;
    private C06709_bh memoryDisplay;
    private C06618_W comboCounter;
    private C06768_cn serverAddress;
    private C06646_aX hitColor;
    private C06606_K chunkBorders;
    private C03632_aaS clearGlass;
    private C03704_abl nameHistory;
    private C06715_bn playerCounter;
    private C03687_abU toggleChat;
    private C06599_D blockInfo;
    private C03841_aeP justEnoughItems;
    private C06667_as customFonts;
    private C03710_abr packTweaks;
    private C04698_auY itemTracker;
    private C04654_ath worldEditCUI;
    private C06615_T colorSaturation;
    private C06798_dm uptime;
    private C03906_afb nameTags;
    private C03673_abG playerList;
    private C06838_z blockCounter;
    private C03929_afy oofMod;
    private C06750_cV speedometer;
    private C06671_aw damageTint;
    private MouseStrokes mouse;
    private C04861_axc shaders;
    private C03637_aaX guiMod;
    private C03708_abp pvpInfo;
    private C03844_aeS tacticalMarkers;
    private C04740_avN lightOverlay;
    private C04585_asR survival;
    private C03629_aaP autoWho;
    private C03683_abQ teamMarker;
    private C03679_abM skinsMod;
    private C04659_atm afkDetector;
    private C04966_azb voiceMod;
    private C03701_abi itemSize;
    private C04577_asJ soundsMod;
    private C06633_aK fogCustomizer;
    private C04907_ayV serversMod;
    private BedwarsTweaks bedwarsTweaks;
    private C03635_aaV debugOverlayMod;
    private C03794_adV distantHorizons;
    private C04865_axg speedrun;

    public C02608_Ym(C02579_YJ c02579_YJ) {
        this.modProvider = c02579_YJ;
        this.betterframesConfig = new BetterFramesConfig();
        this.chatSettingsNew = new C05104_dG();
        this.friendSettings = new C05110_dM();
        this.slideoutSettings = new C05178_eb();
        this.emoteSettings = new C05106_dI();
        this.spraySettings = new C05180_ed();
        this.petEmoteSettings = new C05118_dU();
        this.schematicaSettings = new C05121_dX();
        this.allMods = new ArrayList<C02613_Yr>();
        this.registeredEvents = new EnumMap<C06391_a, List<C02613_Yr>>(C06391_a.class);
    }

    public C02608_Ym(C02579_YJ c02579_YJ, String string) {
        this(c02579_YJ);
        this.modProfileInfo = new C02572_YC();
        this.modProfileInfo.k(12);
        this.modProfileInfo.l(12);
        this.modProfileInfo.a(C05125_db.getInstance().fr());
        this.modProfileInfo.eW("4.4.4");
        this.modProfileInfo.fc(C02572_YC.m(C05125_db.minecraft.getGameSettings().ahp()));
        this.modProfileInfo.setName(string);
    }

    public void setModProfileInfo(C02572_YC c02572_YC) {
        this.modProfileInfo = c02572_YC;
    }

    public C02572_YC getModProfileInfo() {
        return this.modProfileInfo;
    }

    public void registerMods() {
        this.allMods = new ArrayList<C02613_Yr>();
        this.createMods();
        this.allMods.add(this.hitboxes);
        this.allMods.add(this.enchantGlint);
        this.allMods.add(this.blockOverlay);
        this.allMods.add(this.perspective);
        this.allMods.add(this.particles);
        this.allMods.add(this.shinypots);
        this.allMods.add(this.itemPhysic);
        this.allMods.add(this.antiXray);
        if (C05125_db.getInstance().fr().is1_8AndUp()) {
            this.allMods.add(this.levelHead);
            this.allMods.add(this.autotip);
        }
        this.allMods.add(this.armorStatus);
        this.allMods.add(this.coordinates);
        this.allMods.add(this.fullbright);
        this.allMods.add(this.keyStroke);
        this.allMods.add(this.newMiniMap);
        this.allMods.add(this.potionStatus);
        this.allMods.add(this.showCPS);
        this.allMods.add(this.showDirection);
        this.allMods.add(this.showFPS);
        this.allMods.add(this.showPing);
        this.allMods.add(this.showTps);
        this.allMods.add(this.showProtection);
        this.allMods.add(this.showItemInfo);
        this.allMods.add(this.stopwatch);
        this.allMods.add(this.toggleSneak);
        this.allMods.add(this.toggleSprint);
        this.allMods.add(this.timeChanger);
        this.allMods.add(this.weatherChanger);
        this.allMods.add(this.saturation);
        this.allMods.add(this.crosshair);
        this.allMods.add(this.fovChanger);
        this.allMods.add(this.itemCounter);
        this.allMods.add(this.waypoints);
        this.allMods.add(this.chat);
        this.allMods.add(this.bossBar);
        this.allMods.add(this.zoom);
        this.allMods.add(this.autoText);
        this.allMods.add(this.reachDisplay);
        this.allMods.add(this.showUsersLeft);
        this.allMods.add(this.showUsersRight);
        this.allMods.add(this.timers);
        this.allMods.add(this.schematica);
        this.allMods.add(this.teamSpeak);
        this.allMods.add(this.mlgCobweb);
        this.allMods.add(this.mumbleLink);
        this.allMods.add(this.replay);
        this.allMods.add(this.motionBlur);
        this.allMods.add(this.inventoryBlur);
        this.allMods.add(this.sponsoredBy);
        this.allMods.add(this.memoryDisplay);
        this.allMods.add(this.comboCounter);
        this.allMods.add(this.serverAddress);
        this.allMods.add(this.clock);
        this.allMods.add(this.resourcePackDisplay);
        this.allMods.add(this.hitColor);
        this.allMods.add(this.chunkBorders);
        this.allMods.add(this.clearGlass);
        this.allMods.add(this.nameHistory);
        this.allMods.add(this.playerCounter);
        this.allMods.add(this.blockInfo);
        this.allMods.add(this.justEnoughItems);
        this.allMods.add(this.packTweaks);
        this.allMods.add(this.itemTracker);
        this.allMods.add(this.worldEditCUI);
        this.allMods.add(this.colorSaturation);
        this.allMods.add(this.tntTime);
        this.allMods.add(this.uptime);
        this.allMods.add(C05125_db.iS);
        this.allMods.add(this.playerList);
        this.allMods.add(this.nameTags);
        this.allMods.add(this.heightLimitBlockOverlay);
        this.allMods.add(this.blockCounter);
        this.allMods.add(this.oofMod);
        this.allMods.add(this.damageTint);
        this.allMods.add(this.guiMod);
        this.allMods.add(this.mouse);
        this.allMods.add(this.lightOverlay);
        this.allMods.add(this.tacticalMarkers);
        this.allMods.add(this.scoreboard);
        this.allMods.add(this.teamMarker);
        this.allMods.add(this.skinsMod);
        this.allMods.add(this.afkDetector);
        this.allMods.add(this.voiceMod);
        this.allMods.add(this.itemSize);
        this.allMods.add(this.soundsMod);
        this.allMods.add(this.fogCustomizer);
        this.allMods.add(this.bedwarsTeams);
        this.allMods.add(this.serversMod);
        this.allMods.add(this.debugOverlayMod);
        this.allMods.add(this.speedrun);
        C02749_aBT c02749_aBT = C05125_db.getInstance().fr();
        if (c02749_aBT != C02749_aBT.v1_7) {
            this.allMods.add(this.cwModToggle);
            this.allMods.add(this.skyblockAddons);
            this.skyblockAddons.M(this.allMods);
            this.allMods.add(this.nickHider);
            this.allMods.add(this.toggleChat);
            this.allMods.add(this.autoGG);
            this.allMods.add(this.autoGL);
            this.allMods.add(this.autoFriend);
            this.allMods.add(this.hypixelUtils);
            this.allMods.add(this.quickPlay);
            this.quickPlay.M(this.allMods);
            this.allMods.add(this.bedwarsDisplay);
            this.allMods.add(this.animations);
            this.allMods.add(this.bedwarsDisplayMod);
            this.allMods.add(this.autoWho);
        }
        if (c02749_aBT == C02749_aBT.v1_7) {
            this.allMods.add(this.tcpNoDelay);
        }
        if (c02749_aBT == C02749_aBT.v1_8) {
            this.allMods.add(this.bedwarsBeds);
            this.allMods.add(this.bedwarsTweaks);
            this.allMods.add(this.pvpInfo);
        }
        this.allMods.add(this.showTimeIcon);
        this.allMods.add(this.speedometer);
        if (c02749_aBT.is1_18AndUp()) {
            this.allMods.add(this.shaders);
        }
        if (c02749_aBT.is1_17AndUp()) {
            this.allMods.add(this.survival);
            this.survival.M(this.allMods);
        }
        if (c02749_aBT.is1_20AndUp()) {
            this.allMods.add(this.distantHorizons);
        }
    }

    /*
     * WARNING - void declaration
     */
    public void activate() {
        void var4_8;
        Iterator<C05203_f> iterator2 = this.boxes.iterator();
        while (iterator2.hasNext()) {
            if (iterator2.next() != null) continue;
            iterator2.remove();
        }
        this.registeredEvents = new EnumMap<C06391_a, List<C02613_Yr>>(C06391_a.class);
        this.betterframesConfig.init();
        C05125_db.jI.clear();
        C02614_Ys c02614_Ys = new C02614_Ys(C05125_db.jI);
        this.friendSettings.registerKeybinds(c02614_Ys);
        this.slideoutSettings.registerKeybinds(c02614_Ys);
        this.emoteSettings.registerKeybinds(c02614_Ys);
        this.spraySettings.registerKeybinds(c02614_Ys);
        this.schematicaSettings.registerKeybinds(c02614_Ys);
        this.localPartySettings.registerKeybinds(c02614_Ys);
        this.petEmoteSettings.registerKeybinds(c02614_Ys);
        C05125_db.getInstance().fI().registerKeybinds(c02614_Ys);
        for (C02613_Yr iterator3 : this.allMods) {
            iterator3.registerKeybinds(c02614_Ys);
        }
        C05125_db.jp.l(() -> {
            long l = System.currentTimeMillis();
            c02614_Ys.anD();
            LOGGER.error("Registering keybinds took " + (System.currentTimeMillis() - l) + " ms");
        });
        HashSet hashSet = new HashSet();
        for (C02613_Yr c02613_Yr : this.allMods) {
            if (!(c02613_Yr instanceof C06637_aO)) continue;
            hashSet.add((C06637_aO)c02613_Yr);
        }
        Iterator iterator4 = hashSet.iterator();
        while (iterator4.hasNext()) {
            C06637_aO c06637_aO = (C06637_aO)iterator4.next();
            c06637_aO.registerChildren();
        }
        boolean bl = false;
        while (var4_8 < this.allMods.size()) {
            C02613_Yr c02613_Yr = this.allMods.get((int)var4_8);
            try {
                c02613_Yr.init();
            }
            catch (Exception exception) {
                LOGGER.info("ERROR LOADING MOD init(): " + c02613_Yr.getDisplayName() + " - " + exception.getMessage());
                LOGGER.catching((Throwable)exception);
            }
            ++var4_8;
        }
        for (C02613_Yr c02613_Yr : this.allMods) {
            void var7_27;
            C06681_bF c06681_bF;
            if (!c02613_Yr.isEnabled() || !(c02613_Yr instanceof C06681_bF) || !(c06681_bF = (C06681_bF)c02613_Yr).apI()) continue;
            C05203_f c05203_f = c06681_bF.mz();
            if (c05203_f instanceof C05362_i) {
                C05309_h c05309_h = ((C05362_i)c05203_f).getParent();
            }
            if (var7_27 == null) continue;
            this.registerBox((C05203_f)var7_27);
        }
        this.sortMods();
        ListIterator<String> listIterator = this.modProfileInfo.anG().listIterator();
        while (listIterator.hasNext()) {
            String string = listIterator.next();
            if (string.equals("PvE")) {
                listIterator.set("PVE");
                continue;
            }
            if (string.equals("PvP")) {
                listIterator.set("PVP");
                continue;
            }
            boolean bl2 = false;
            for (C02581_YL c02581_YL : (C02581_YL[])C02581_YL.class.getEnumConstants()) {
                if (!c02581_YL.getInternalName().equals(string)) continue;
                bl2 = true;
                break;
            }
            if (bl2) continue;
            listIterator.remove();
        }
        if (C05125_db.getInstance().getModProfileManager().aoj() != null) {
            for (Map.Entry<String, C03000_aGF> entry : C05125_db.getInstance().getModProfileManager().aoj().entrySet()) {
                for (C02613_Yr c02613_Yr : this.allMods) {
                    if (!c02613_Yr.getName().equals(entry.getKey())) continue;
                    c02613_Yr.handleDisallowedMods(entry.getValue());
                }
            }
        }
        C05125_db.getInstance().getModProfileManager().aoh();
        if (!this.getBetterframesConfig().getWorldOptimization().booleanValue()) {
            C05125_db.minecraft.getGameSettings().ef(true);
        }
        C07012_bs.hB(this.getBetterframesConfig().getUseRawInput().isTrue());
    }

    public void deactivate() {
        for (C02613_Yr c02613_Yr : this.allMods) {
            c02613_Yr.clearEvents();
        }
        this.registeredEvents.clear();
        C07012_bs.hB(false);
    }

    public void registerEvent(C02613_Yr c02613_Yr, C06391_a c06391_a) {
        List<C02613_Yr> list = this.registeredEvents.get((Object)c06391_a);
        if (list == null) {
            list = new ArrayList<C02613_Yr>();
            this.registeredEvents.put(c06391_a, list);
        }
        if (!list.contains(c02613_Yr)) {
            list.add(c02613_Yr);
        }
    }

    public void unregisterEvent(C02613_Yr c02613_Yr, C06391_a c06391_a) {
        List<C02613_Yr> list = this.registeredEvents.get((Object)c06391_a);
        if (list != null) {
            list.remove(c02613_Yr);
        }
    }

    public void registerMod(C02613_Yr c02613_Yr) {
        if (!this.allMods.contains(c02613_Yr)) {
            this.allMods.add(c02613_Yr);
        }
    }

    public void resetForcableValues() {
        C05125_db.getInstance().getModProfileManager().aok().clear();
        for (C02613_Yr c02613_Yr : C05125_db.getInstance().getActiveModProfile().getAllMods()) {
            c02613_Yr.setForceDisabled(false);
            c02613_Yr.resetModServerSettings();
            for (Field field : c02613_Yr.getClass().getDeclaredFields()) {
                try {
                    C06966_az c06966_az;
                    field.setAccessible(true);
                    Object object = field.get(c02613_Yr);
                    if (!(object instanceof C06966_az) || (c06966_az = (C06966_az)((Object)object)).getForceReason() != null) continue;
                    c06966_az.Z(null);
                }
                catch (IllegalAccessException illegalAccessException) {
                    illegalAccessException.printStackTrace();
                }
            }
        }
    }

    public boolean equals(Object object) {
        if (!(object instanceof C02608_Ym)) {
            return false;
        }
        C02608_Ym c02608_Ym = (C02608_Ym)object;
        return this.modProfileInfo.getName().equalsIgnoreCase(c02608_Ym.getModProfileInfo().getName());
    }

    public void sortMods() {
        Collections.sort(this.allMods, new C02609_Yn(this));
    }

    public void postTick() {
        this.checkDynamicallyEnabledMods();
    }

    private void checkDynamicallyEnabledMods() {
        for (C02613_Yr c02613_Yr : this.dynamicallyEnabledMods) {
            boolean bl;
            boolean bl2 = c02613_Yr.isCurrentlyEnabled();
            if (bl2 == (bl = c02613_Yr.isEnabled())) continue;
            c02613_Yr.setEnabled(bl);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @C02746_aBQ
    public void passEvent(Event event) {
        boolean bl;
        Object object;
        Object object2;
        Object object3;
        if (event instanceof C05254_fy) {
            C05254_fy c05254_fy = (C05254_fy)event;
            if (c05254_fy.kw().equals(C05125_db.minecraft.Vk())) {
                Object object4 = object3 = C05125_db.minecraft.kA() != null ? C05125_db.minecraft.kA().getEntities() : null;
                if (object3 != null) {
                    object2 = object3.iterator();
                    while (object2.hasNext()) {
                        object = (C02367_UJ)object2.next();
                        if (object.XK() == null) continue;
                        object.XK().invalidate();
                    }
                }
            } else {
                object3 = c05254_fy.kw().XK();
                if (object3 != null) {
                    ((C01936_MC)object3).invalidate();
                }
            }
        }
        if (bl = C05143_dt.isEnabled()) {
            C05143_dt.w("event-" + event.getEventType().getDescriptor());
        }
        try {
            if (event instanceof C05172_eV) {
                object3 = (C05172_eV)event;
                object2 = C05125_db.getInstance().fC();
                if (((C03897_afS)object2).ayw() && !((String)(object = ((C03897_afS)object2).ayu().aze())).equals("") && ((String)object).equals(((C05172_eV)object3).kw().WM().toString())) {
                    ((C03897_afS)object2).wr().q(((C05172_eV)object3).kw());
                    ((C03897_afS)object2).ayu().ga("");
                }
            }
            if (event instanceof C05168_eR) {
                if (C05125_db.minecraft.UQ() != null && C05125_db.minecraft.UQ().Xw() > 0.0f) {
                    int n = Math.abs(((int)C05125_db.minecraft.UQ().lO() >> 4) - ((C05168_eR)event).getX());
                    int n2 = Math.abs(((int)C05125_db.minecraft.UQ().lQ() >> 4) - ((C05168_eR)event).getZ());
                    int n3 = Math.min(256, Math.max(n, n2));
                    if (C06396_d.SERVER_VIEW_DISTANCE == -1 || n3 < C06396_d.SERVER_VIEW_DISTANCE) {
                        C06396_d.SERVER_VIEW_DISTANCE = n3;
                    }
                }
            } else if (event instanceof C05167_eQ) {
                int n = Math.abs(((int)C05125_db.minecraft.UQ().lO() >> 4) - ((C05167_eQ)event).getX());
                int n4 = Math.abs(((int)C05125_db.minecraft.UQ().lQ() >> 4) - ((C05167_eQ)event).getZ());
                int n5 = Math.min(256, Math.max(n, n4));
                C06396_d.SERVER_VIEW_DISTANCE = Math.max(C06396_d.SERVER_VIEW_DISTANCE, n5);
            }
            if (event instanceof C05229_fZ) {
                C06405_m.apd = true;
            }
            if (event instanceof C05206_fC) {
                C05184_eh c05184_eh = this.textModeSettings;
                c05184_eh.jJ().awr();
                c05184_eh.jj().awr();
                c05184_eh.jQ().awr();
                c05184_eh.jK().awr();
                c05184_eh.jN().awr();
                c05184_eh.jM().awr();
                c05184_eh.jL().awr();
                C05112_dO c05112_dO = this.graphicModeSettings;
                c05112_dO.jg().awr();
                c05112_dO.ji().awr();
                c05112_dO.jj().awr();
                if (C05125_db.getInstance().fD().shouldRender()) {
                    C05125_db.getInstance().fD().render();
                }
                C06920_aF.setupNormalMatrixForHud();
            }
            if (event instanceof C05212_fI || event instanceof C05213_fJ || event instanceof C05216_fM) {
                this.resetForcableValues();
                C05125_db.jD.anE();
            }
            if (event instanceof C05213_fJ) {
                C05125_db.getInstance().fl().Ry().Rp();
                C05125_db.getInstance().eZ().cO(((C05213_fJ)event).getServerName());
            }
            if (event instanceof C05212_fI) {
                C05125_db.getInstance().fl().Ry().Rq();
                C05125_db.getInstance().eZ().cO("");
            }
            if (event instanceof C05228_fY) {
                C06405_m.KX();
                C05125_db.getInstance().eY().hf(false);
                C04083_ait.bho.cX(C05125_db.minecraft.US().akf());
            }
            if (event instanceof C05229_fZ) {
                C06405_m.KY();
            }
            if (event instanceof C05207_fD) {
                C01832_KE.apo = -1;
            }
            if (event instanceof C05247_fr) {
                if (C05125_db.minecraft.Vp() != 0) {
                    C05125_db.jK.Mf();
                }
                C01832_KE.Le();
            }
            if (C05125_db.getInstance().fI() != null) {
                List<C02613_Yr> list;
                C05245_fp c05245_fp;
                C05169_eS c05169_eS;
                if (event instanceof C05228_fY) {
                    C05125_db.getInstance().eY().bsF().bwB();
                }
                if (C05125_db.getInstance().fC().ayw() && this.replay != null) {
                    this.replay.onEvent(event);
                    return;
                }
                if (event instanceof C05169_eS && (c05169_eS = (C05169_eS)event).kI() == 0 && C05125_db.getInstance().eY().bsF().bwD()) {
                    c05169_eS.setCancelled(true);
                    return;
                }
                if (event instanceof C05245_fp && (c05245_fp = (C05245_fp)event).isPressed() && c05245_fp.kO() == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_ESCAPE) && C05125_db.getInstance().eY().bsF().bwE()) {
                    event.setCancelled(true);
                    return;
                }
                if (event instanceof C05216_fM || event instanceof C05213_fJ || event instanceof C05212_fI || event instanceof C05244_fo && ((C05244_fo)event).kw().lb()) {
                    C05125_db.getInstance().eY().bsF().a((C02952_aFK)null);
                    C07018_by.update();
                    if (!(event instanceof C05212_fI)) {
                        this.getNewMiniMap().bjA();
                    }
                }
                if (event instanceof C05239_fj) {
                    C05125_db.getInstance().fl().Rz().a((C05239_fj)event);
                }
                if (event instanceof C05165_eO && C05125_db.getInstance().fl().Rz().Rs()) {
                    C05125_db.getInstance().fl().Rz().dn(((C05165_eO)event).kE().ajr());
                }
                if ((list = this.registeredEvents.get((Object)event.getEventType())) != null) {
                    if (event instanceof C05206_fC) {
                        C07056_h.cCy = C05125_db.jn.Mm();
                    }
                    try {
                        int n = list.size();
                        for (int i = 0; i < n; ++i) {
                            C02613_Yr c02613_Yr = list.get(i);
                            if (c02613_Yr.isForceDisabled()) continue;
                            if (event.getEventType() == C06391_a.RENDER_GAME && C05125_db.minecraft.getGameSettings().ahh() && c02613_Yr.doesSupportDisableInF3()) {
                                boolean bl2;
                                if (C05125_db.eX()) {
                                    bl2 = this.betterframesConfig.getLiteHideInF3().booleanValue();
                                } else {
                                    boolean bl3 = bl2 = c02613_Yr.getDisableInF3().isSet() ? c02613_Yr.getDisableInF3().booleanValue() : C05125_db.getInstance().getWrapper().getActiveModProfile().getHideModsInF3().booleanValue();
                                }
                                if (bl2) continue;
                            }
                            if (bl) {
                                C05143_dt.w("mod-" + c02613_Yr.getDescriptor());
                            }
                            C06681_bF c06681_bF = c02613_Yr instanceof C06681_bF ? (C06681_bF)c02613_Yr : null;
                            boolean bl4 = c06681_bF != null && (c06681_bF.aSw() == C05284_gb.GRAPHICS && c06681_bF.getGraphicModeSettings().jq().isTrue() || c06681_bF.aSw() == C05284_gb.TEXT && c06681_bF.getTextModeSettings().jq().isTrue());
                            boolean bl5 = C05125_db.minecraft.UP().acf();
                            try {
                                C05125_db.minecraft.UP().dF(bl4);
                                for (C04045_aiH.N05172_a n05172_a : C04045_aiH.N05172_a.VALUES) {
                                    c02613_Yr.onEvent(event, n05172_a);
                                }
                            }
                            finally {
                                C05125_db.minecraft.UP().dF(bl5);
                            }
                            if (!bl) continue;
                            C05143_dt.x("mod-" + c02613_Yr.getDescriptor());
                        }
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        ArrayList<String> arrayList = new ArrayList<String>();
                        for (C02613_Yr c02613_Yr : list) {
                            arrayList.add(c02613_Yr.getName());
                        }
                        C05125_db.jZ = "Error looping registered events \nType: " + event.getEventType().name() + " \nRegistered Mods: " + StringUtils.join(arrayList, (String)", ");
                        throw concurrentModificationException;
                    }
                    finally {
                        if (event instanceof C05206_fC) {
                            C07056_h.cCy = false;
                        }
                    }
                }
            }
            if (event instanceof C05206_fC) {
                C05125_db.iW.aeb();
                C05125_db.iW.aea();
                C05125_db.iW.o(770, 771, 1, 0);
                C05125_db.iW.adT();
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            }
        }
        finally {
            if (bl) {
                C05143_dt.x("event-" + event.getEventType().getDescriptor());
            }
        }
    }

    public C02613_Yr getModFromName(String string) {
        for (C02613_Yr c02613_Yr : this.allMods) {
            if (!c02613_Yr.getName().equalsIgnoreCase(string)) continue;
            return c02613_Yr;
        }
        return null;
    }

    public C02613_Yr getModFromBox(C05203_f c05203_f) {
        for (C02613_Yr c02613_Yr : this.allMods) {
            if (c02613_Yr instanceof C04048_aiK && ((C04048_aiK)((Object)c02613_Yr)).getBoxId().equalsIgnoreCase(c05203_f.getIdentifier())) {
                return c02613_Yr;
            }
            if (!(c02613_Yr instanceof C06637_aO) || !((C06637_aO)c02613_Yr).getBoxId().equalsIgnoreCase(c05203_f.getIdentifier())) continue;
            return c02613_Yr;
        }
        return null;
    }

    public C02613_Yr getModFromNameExact(String string) {
        for (C02613_Yr c02613_Yr : this.allMods) {
            if (!c02613_Yr.getName().equals(string)) continue;
            return c02613_Yr;
        }
        return null;
    }

    public C05203_f getBoxForName(String string) {
        for (C05203_f c05203_f : this.boxes) {
            C05203_f c05203_f2 = c05203_f.matchesIdentifier(string);
            if (c05203_f2 == null) continue;
            LOGGER.debug("Box found for " + string);
            return c05203_f2;
        }
        LOGGER.debug("No Box found for " + string);
        return null;
    }

    public C05203_f getBoxForMod(C06681_bF c06681_bF) {
        return this.getBoxForName(c06681_bF.getBoxId());
    }

    public void registerBox(C05203_f c05203_f) {
        if (c05203_f.getIdentifier() == null && !(c05203_f instanceof C05309_h)) {
            return;
        }
        if (c05203_f instanceof C05362_i) {
            return;
        }
        this.addBox(c05203_f);
        C05125_db.getInstance().getModProfileManager().aoo().a(c05203_f);
    }

    public void unregisterBox(C05203_f c05203_f) {
        C05125_db.getInstance().getModProfileManager().aoo().b(c05203_f);
    }

    public boolean isBoxRegistered(C05203_f c05203_f) {
        return C05125_db.getInstance().getModProfileManager().aoo().cr().contains(c05203_f);
    }

    public void addBox(C05203_f c05203_f) {
        this.boxes.add(c05203_f);
    }

    public void removeBox(C05203_f c05203_f) {
        this.boxes.remove(c05203_f);
    }

    public void clearBoxes() {
        this.boxes.clear();
    }

    public List<C05203_f> getBoxes() {
        return new ArrayList<C05203_f>(this.boxes);
    }

    @Deprecated
    public int getLastDisplayWidth() {
        return this.lastDisplayWidth;
    }

    @Deprecated
    public int getLastDisplayHeight() {
        return this.lastDisplayHeight;
    }

    public C04744_avR getNewMiniMap() {
        return this.newMiniMap;
    }

    public C06621_Z getCoordinates() {
        return this.coordinates;
    }

    public C04626_atF getArmorStatus() {
        return this.armorStatus;
    }

    public C06720_bs getPotionStatus() {
        return this.potionStatus;
    }

    public C06731_cC getShowFPS() {
        return this.showFPS;
    }

    public C06772_cr getShowCPS() {
        return this.showCPS;
    }

    @C02746_aBQ
    public C06634_aL getFullbright() {
        return this.fullbright;
    }

    public C03686_abT getTimeChanger() {
        return this.timeChanger;
    }

    public C03688_abV getWeatherChanger() {
        return this.weatherChanger;
    }

    public List<C02613_Yr> getAllMods() {
        return this.allMods;
    }

    public C06738_cJ getShowPing() {
        return this.showPing;
    }

    public C06742_cN getShowTps() {
        return this.showTps;
    }

    public C06741_cM getShowProtection() {
        return this.showProtection;
    }

    @C02746_aBQ
    public BetterFramesConfig getBetterframesConfig() {
        return this.betterframesConfig;
    }

    public C05104_dG getChatSettings() {
        return this.chatSettingsNew;
    }

    public C04831_awz getSaturation() {
        return this.saturation;
    }

    public C06665_aq getCrosshair() {
        return this.crosshair;
    }

    public C03636_aaW getFovChanger() {
        return this.fovChanger;
    }

    public C04681_auH getItemCounter() {
        return this.itemCounter;
    }

    public C04843_axK getWaypoints() {
        return this.waypoints;
    }

    public C05110_dM getFriendSettings() {
        return this.friendSettings;
    }

    public C05114_dQ getLocalPartySettings() {
        return this.localPartySettings;
    }

    public C05119_dV getRemotePartySettings() {
        return this.remotePartySettings;
    }

    public C05106_dI getEmoteSettings() {
        return this.emoteSettings;
    }

    public C05180_ed getSpraySettings() {
        return this.spraySettings;
    }

    public C06604_I getChat() {
        return this.chat;
    }

    public C03630_aaQ getBossBar() {
        return this.bossBar;
    }

    public C03690_abX getZoom() {
        return this.zoom;
    }

    public C06805_g getAutoText() {
        return this.autoText;
    }

    public C05178_eb getSlideoutSettings() {
        return this.slideoutSettings;
    }

    public C05121_dX getSchematicaSettings() {
        return this.schematicaSettings;
    }

    public LinkedList<C02797_aCO> getRecentModColors() {
        return this.recentModColors;
    }

    public C04642_atV getCWModToggle() {
        return this.cwModToggle;
    }

    public C04646_atZ getShowUsersLeft() {
        return this.showUsersLeft;
    }

    public C04646_atZ getShowUsersRight() {
        return this.showUsersRight;
    }

    public C04645_atY getShowTimeIcon() {
        return this.showTimeIcon;
    }

    public C03682_abP getTcpNoDelay() {
        return this.tcpNoDelay;
    }

    public C04877_axs getMusic() {
        return this.music;
    }

    public C06675_b getHitboxes() {
        return this.hitboxes;
    }

    public C03651_aal getEnchantGlint() {
        return this.enchantGlint;
    }

    public C06763_ci getScoreboard() {
        return this.scoreboard;
    }

    public C03648_aai getBlockOverlay() {
        return this.blockOverlay;
    }

    public C06622_a getClearWater() {
        return this.clearWater;
    }

    public C03658_aas getPerspective() {
        return this.perspective;
    }

    public C06771_cq getShinypots() {
        return this.shinypots;
    }

    public C06728_c getItemPhysic() {
        return this.itemPhysic;
    }

    public C04740_avN getLightOverlay() {
        return this.lightOverlay;
    }

    public C06835_w getBedColorChanger() {
        return this.bedwarsBeds;
    }

    public C04643_atW getChooseMap() {
        return this.chooseMap;
    }

    public C06795_dj getTimers() {
        return this.timers;
    }

    public C04785_awF getSchematica() {
        return this.schematica;
    }

    public C06793_dh getTeamSpeak() {
        return this.teamSpeak;
    }

    public C06706_be getMlgCobweb() {
        return this.mlgCobweb;
    }

    public C03703_abk getMumbleLink() {
        return this.mumbleLink;
    }

    public C03964_agg getReplay() {
        return this.replay;
    }

    public C04083_ait getSkyblockAddons() {
        return this.skyblockAddons;
    }

    public C03919_afo getNickHider() {
        return this.nickHider;
    }

    public C04826_awu getMotionBlur() {
        return this.motionBlur;
    }

    public C06648_aZ getInventoryBlur() {
        return this.inventoryBlur;
    }

    public C03628_aaO getAutotip() {
        return this.autotip;
    }

    public C06704_bc getLevelHead() {
        return this.levelHead;
    }

    public C06804_f getAnimations() {
        return this.animations;
    }

    public C06608_M getClock() {
        return this.clock;
    }

    public C06646_aX getHitColor() {
        return this.hitColor;
    }

    public C06606_K getChunkBorders() {
        return this.chunkBorders;
    }

    public C03632_aaS getClearGlass() {
        return this.clearGlass;
    }

    public C04754_avb getKeyStroke() {
        return this.keyStroke;
    }

    public C03841_aeP getJustEnoughItems() {
        return this.justEnoughItems;
    }

    public C06667_as getCustomFonts() {
        return this.customFonts;
    }

    public C05284_gb getDefaultModMode() {
        return this.defaultModMode;
    }

    public void setDefaultModMode(C05284_gb c05284_gb) {
        this.defaultModMode = c05284_gb;
    }

    public C05184_eh getTextModeSettings() {
        return this.textModeSettings;
    }

    public C05112_dO getGraphicModeSettings() {
        return this.graphicModeSettings;
    }

    public MutableBoolean getHideModsInF3() {
        return this.hideModsInF3;
    }

    public C06715_bn getPlayerCounter() {
        return this.playerCounter;
    }

    public C07007_bn getModCategories() {
        return this.modCategories;
    }

    public C03710_abr getPackTweaks() {
        return this.packTweaks;
    }

    public void addDynamicallyEnabledMod(C02613_Yr c02613_Yr) {
        this.dynamicallyEnabledMods.add(c02613_Yr);
    }

    public C03887_afI getQuickPlay() {
        return this.quickPlay;
    }

    public C06785_d getParticles() {
        return this.particles;
    }

    public C04698_auY getItemTracker() {
        return this.itemTracker;
    }

    public C04654_ath getWorldEditCUI() {
        return this.worldEditCUI;
    }

    public C06615_T getColorSaturation() {
        return this.colorSaturation;
    }

    public C03255_aKw getHypixelDetector() {
        return C05125_db.iS;
    }

    public C03673_abG getPlayerList() {
        return this.playerList;
    }

    public C03906_afb getNameTags() {
        return this.nameTags;
    }

    public C06639_aQ getHeightLimitBlockOverlay() {
        return this.heightLimitBlockOverlay;
    }

    public C06838_z getBlockCounter() {
        return this.blockCounter;
    }

    public C03929_afy getOofMod() {
        return this.oofMod;
    }

    public MouseStrokes getMouseStrokes() {
        return this.mouse;
    }

    public C06792_dg getTntTime() {
        return this.tntTime;
    }

    public C04861_axc getShaders() {
        return this.shaders;
    }

    public C03637_aaX getGuiMod() {
        return this.guiMod;
    }

    public C03708_abp getPvpInfo() {
        return this.pvpInfo;
    }

    public C03844_aeS getTacticalMarkers() {
        return this.tacticalMarkers;
    }

    public C04585_asR getSurvival() {
        return this.survival;
    }

    public C04661_ato getToggleSprint() {
        return this.toggleSprint;
    }

    public C04660_atn getToggleSneak() {
        return this.toggleSneak;
    }

    public C03683_abQ getTeamMarker() {
        return this.teamMarker;
    }

    public C03679_abM getSkinsMod() {
        return this.skinsMod;
    }

    public C04966_azb getVoiceMod() {
        return this.voiceMod;
    }

    public C03701_abi getItemSize() {
        return this.itemSize;
    }

    public C04577_asJ getSoundsMod() {
        return this.soundsMod;
    }

    public C06633_aK getFogCustomizer() {
        return this.fogCustomizer;
    }

    public C04640_atT getBedwarsTeams() {
        return this.bedwarsTeams;
    }

    public C03794_adV getDistantHorizons() {
        return this.distantHorizons;
    }

    public void setRemotePartySettings(C05119_dV c05119_dV) {
        this.remotePartySettings = c05119_dV;
    }

    public void forceAdd(C02613_Yr c02613_Yr) {
        if (!this.allMods.contains(c02613_Yr)) {
            this.allMods.add(c02613_Yr);
        }
    }

    public void forceRemove(C02613_Yr c02613_Yr) {
        this.allMods.remove(c02613_Yr);
        for (List<C02613_Yr> list : this.registeredEvents.values()) {
            list.remove(c02613_Yr);
        }
    }

    protected void createMods() {
        Supplier<C04643_atW> supplier;
        if (this.armorStatus == null) {
            this.armorStatus = new C04626_atF();
        }
        if (this.coordinates == null) {
            this.coordinates = new C06621_Z();
        }
        if (this.fullbright == null) {
            this.fullbright = new C06634_aL();
        }
        if (this.keyStroke == null) {
            this.keyStroke = new C04754_avb();
        }
        if (this.newMiniMap == null) {
            this.newMiniMap = new C04744_avR();
        }
        if (this.potionStatus == null) {
            this.potionStatus = new C06720_bs();
        }
        if (this.showCPS == null) {
            this.showCPS = new C06772_cr();
        }
        if (this.showDirection == null) {
            this.showDirection = new C06784_cz();
        }
        if (this.showFPS == null) {
            this.showFPS = new C06731_cC();
        }
        if (this.showPing == null) {
            this.showPing = new C06738_cJ();
        }
        if (this.showTps == null) {
            this.showTps = new C06742_cN();
        }
        if (this.showProtection == null) {
            this.showProtection = new C06741_cM();
        }
        if (this.showItemInfo == null) {
            this.showItemInfo = new C06736_cH();
        }
        if (this.stopwatch == null) {
            this.stopwatch = new C06787_db();
        }
        if (this.toggleSneak == null) {
            this.toggleSneak = new C04660_atn();
        }
        if (this.toggleSprint == null) {
            this.toggleSprint = new C04661_ato();
        }
        if (this.timeChanger == null) {
            this.timeChanger = new C03686_abT();
        }
        if (this.weatherChanger == null) {
            this.weatherChanger = new C03688_abV();
        }
        if (this.saturation == null) {
            this.saturation = new C04831_awz();
        }
        if (this.crosshair == null) {
            this.crosshair = new C06665_aq();
        }
        if (this.fovChanger == null) {
            this.fovChanger = new C03636_aaW();
        }
        if (this.itemCounter == null) {
            this.itemCounter = new C04681_auH();
        }
        if (this.waypoints == null) {
            this.waypoints = new C04843_axK();
        }
        if (this.chatSettingsNew == null) {
            this.chatSettingsNew = new C05104_dG();
        }
        if (this.friendSettings == null) {
            this.friendSettings = new C05110_dM();
        }
        if (this.localPartySettings == null) {
            this.localPartySettings = new C05114_dQ();
        }
        if (this.remotePartySettings == null) {
            this.remotePartySettings = new C05119_dV();
        }
        if (this.emoteSettings == null) {
            this.emoteSettings = new C05106_dI();
        }
        if (this.spraySettings == null) {
            this.spraySettings = new C05180_ed();
        }
        if (this.petEmoteSettings == null) {
            this.petEmoteSettings = new C05118_dU();
        }
        if (this.chat == null) {
            this.chat = new C06604_I();
        }
        if (this.bossBar == null) {
            this.bossBar = new C03630_aaQ();
        }
        if (this.zoom == null) {
            this.zoom = new C03690_abX();
        }
        if (this.autoText == null) {
            this.autoText = new C06805_g();
        }
        if (this.autoGG == null) {
            this.autoGG = new C03614_aaA();
        }
        if (this.autoGL == null) {
            this.autoGL = new C03626_aaM();
        }
        if (this.reachDisplay == null) {
            this.reachDisplay = new C06678_bC();
        }
        if (this.slideoutSettings == null) {
            this.slideoutSettings = new C05178_eb();
        }
        if (this.schematicaSettings == null) {
            this.schematicaSettings = new C05121_dX();
        }
        if (this.showUsersLeft == null) {
            this.showUsersLeft = new C04700_aua();
        }
        if (this.showUsersRight == null) {
            this.showUsersRight = new C04701_aub();
        }
        if (this.cwModToggle == null) {
            this.cwModToggle = new C04642_atV();
        }
        if (this.showTimeIcon == null) {
            this.showTimeIcon = new C04645_atY();
        }
        if (this.tcpNoDelay == null) {
            this.tcpNoDelay = new C03682_abP();
        }
        if (this.timers == null) {
            this.timers = new C06795_dj();
        }
        if (this.music == null) {
            this.music = new C04877_axs();
        }
        if (this.schematica == null) {
            this.schematica = new C04785_awF();
        }
        if (this.teamSpeak == null) {
            this.teamSpeak = new C06793_dh();
        }
        if (this.mlgCobweb == null) {
            this.mlgCobweb = new C06706_be();
        }
        if (this.mumbleLink == null) {
            this.mumbleLink = new C03703_abk();
        }
        if (this.replay == null) {
            this.replay = new C03964_agg();
        }
        if (this.skyblockAddons == null) {
            this.skyblockAddons = new C04083_ait();
        }
        if (this.nickHider == null) {
            this.nickHider = new C03919_afo();
        }
        if (this.motionBlur == null) {
            this.motionBlur = new C04826_awu();
        }
        if (this.inventoryBlur == null) {
            this.inventoryBlur = new C06648_aZ();
        }
        if (this.sponsoredBy == null) {
            this.sponsoredBy = new C06786_da();
        }
        if (this.clock == null) {
            this.clock = new C06608_M();
        }
        if (this.memoryDisplay == null) {
            this.memoryDisplay = new C06709_bh();
        }
        if (this.comboCounter == null) {
            this.comboCounter = new C06618_W();
        }
        if (this.serverAddress == null) {
            this.serverAddress = new C06768_cn();
        }
        if (this.resourcePackDisplay == null) {
            this.resourcePackDisplay = new C06700_bY();
        }
        if (this.animations == null) {
            this.animations = new C06804_f();
        }
        if (this.hitColor == null) {
            this.hitColor = new C06646_aX();
        }
        if (this.chunkBorders == null) {
            this.chunkBorders = new C06606_K();
        }
        if (this.autoFriend == null) {
            this.autoFriend = new C03659_aat();
        }
        if (this.nameHistory == null) {
            this.nameHistory = new C03704_abl();
        }
        if (this.clearGlass == null) {
            this.clearGlass = new C03632_aaS();
        }
        if (this.playerCounter == null) {
            this.playerCounter = new C06715_bn();
        }
        if (this.toggleChat == null) {
            this.toggleChat = new C03687_abU();
        }
        if (this.blockInfo == null) {
            this.blockInfo = new C06599_D();
        }
        if (this.justEnoughItems == null) {
            this.justEnoughItems = new C03841_aeP();
        }
        if (this.customFonts == null) {
            this.customFonts = new C06667_as();
        }
        if (this.packTweaks == null) {
            this.packTweaks = new C03710_abr();
        }
        if (this.quickPlay == null) {
            this.quickPlay = new C03887_afI();
        }
        if (this.itemTracker == null) {
            this.itemTracker = new C04698_auY();
        }
        if (this.worldEditCUI == null) {
            this.worldEditCUI = new C04654_ath();
        }
        if (this.colorSaturation == null) {
            this.colorSaturation = new C06615_T();
        }
        if (this.tntTime == null) {
            this.tntTime = new C06792_dg();
        }
        if (this.uptime == null) {
            this.uptime = new C06798_dm();
        }
        if (this.bedwarsBeds == null) {
            this.bedwarsBeds = new C06835_w();
        }
        if (this.nameTags == null) {
            this.nameTags = new C03906_afb();
        }
        if (this.bedwarsDisplay == null) {
            this.bedwarsDisplay = new C04717_aur();
        }
        if (this.playerList == null) {
            this.playerList = new C03673_abG();
        }
        if (this.heightLimitBlockOverlay == null) {
            this.heightLimitBlockOverlay = new C06639_aQ();
        }
        if (this.blockCounter == null) {
            this.blockCounter = new C06838_z();
        }
        if (this.oofMod == null) {
            this.oofMod = new C03929_afy();
        }
        if (this.speedometer == null) {
            this.speedometer = new C06750_cV();
        }
        if (this.damageTint == null) {
            this.damageTint = new C06671_aw();
        }
        if (this.mouse == null) {
            this.mouse = new MouseStrokes();
        }
        if (this.shaders == null) {
            this.shaders = new C04861_axc();
        }
        if (this.bedwarsDisplayMod == null) {
            this.bedwarsDisplayMod = new C06837_y();
        }
        if (this.guiMod == null) {
            this.guiMod = new C03637_aaX();
        }
        if (this.pvpInfo == null) {
            this.pvpInfo = new C03708_abp();
        }
        if (this.tacticalMarkers == null) {
            this.tacticalMarkers = new C03844_aeS();
        }
        if (this.lightOverlay == null) {
            this.lightOverlay = new C04740_avN();
        }
        if (this.scoreboard == null) {
            this.scoreboard = new C06763_ci();
        }
        if (this.survival == null) {
            this.survival = new C04585_asR();
        }
        if (this.autoWho == null) {
            this.autoWho = new C03629_aaP();
        }
        if (this.teamMarker == null) {
            this.teamMarker = new C03683_abQ();
        }
        if (this.skinsMod == null) {
            this.skinsMod = new C03679_abM();
        }
        if (this.afkDetector == null) {
            this.afkDetector = new C04659_atm();
        }
        if (this.levelHead == null) {
            this.levelHead = new C06704_bc();
        }
        if (this.autotip == null) {
            this.autotip = new C03628_aaO();
        }
        if (this.voiceMod == null) {
            this.voiceMod = new C04966_azb();
        }
        if (this.itemSize == null) {
            this.itemSize = new C03701_abi();
        }
        if (this.soundsMod == null) {
            this.soundsMod = new C04577_asJ();
        }
        if (this.fogCustomizer == null) {
            this.fogCustomizer = new C06633_aK();
        }
        if (this.serversMod == null) {
            this.serversMod = new C04907_ayV();
        }
        if (this.bedwarsTeams == null) {
            this.bedwarsTeams = new C04640_atT();
        }
        if (this.shinypots == null) {
            this.shinypots = new C06771_cq();
        }
        if (this.distantHorizons == null) {
            this.distantHorizons = new C03794_adV();
        }
        C02579_YJ c02579_YJ = this.modProvider;
        if (this.hitboxes == null) {
            this.hitboxes = c02579_YJ.dh();
        }
        if (this.enchantGlint == null) {
            this.enchantGlint = c02579_YJ.di();
        }
        if (this.blockOverlay == null) {
            this.blockOverlay = c02579_YJ.dj();
        }
        if (this.clearWater == null) {
            this.clearWater = c02579_YJ.dk();
        }
        if (this.perspective == null) {
            this.perspective = c02579_YJ.dl();
        }
        if (this.particles == null) {
            this.particles = c02579_YJ.dm();
        }
        if (this.particles == null) {
            this.particles = c02579_YJ.dm();
        }
        if (this.itemPhysic == null) {
            this.itemPhysic = c02579_YJ.dn();
        }
        if (this.antiXray == null) {
            this.antiXray = c02579_YJ.do();
        }
        if (this.chooseMap == null && (supplier = c02579_YJ.dp()) != null) {
            this.chooseMap = (C04643_atW)supplier.get();
        }
        if (this.bedwarsTweaks == null) {
            this.bedwarsTweaks = new BedwarsTweaks();
        }
        if (this.hypixelUtils == null) {
            this.hypixelUtils = new C03699_abg();
        }
        if (this.debugOverlayMod == null) {
            this.debugOverlayMod = new C03635_aaV();
        }
        if (this.speedrun == null) {
            this.speedrun = new C04865_axg();
        }
    }

    public C04659_atm getAFKDetector() {
        return this.afkDetector;
    }

    public C05118_dU getPetEmoteSettings() {
        return this.petEmoteSettings;
    }

    public BedwarsTweaks getBedwarsUI() {
        return this.bedwarsTweaks;
    }

    public C03635_aaV getDebugOverlayMod() {
        return this.debugOverlayMod;
    }

    public C06678_bC getReachDisplay() {
        return this.reachDisplay;
    }

    public C04865_axg getSpeedrunMod() {
        return this.speedrun;
    }
}

