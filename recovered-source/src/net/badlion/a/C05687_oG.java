/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.common.annotations.VisibleForTesting
 *  com.google.common.base.Function
 *  com.google.common.base.Joiner
 *  com.google.common.collect.HashBiMap
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  org.apache.commons.lang3.text.WordUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.collect.HashBiMap;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01508_Dz;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01519_EJ;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01754_Ig;
import net.badlion.a.C01755_Ih;
import net.badlion.a.C01756_Ii;
import net.badlion.a.C01758_Ik;
import net.badlion.a.C01760_Im;
import net.badlion.a.C01761_In;
import net.badlion.a.C01762_Io;
import net.badlion.a.C01763_Ip;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02450_Vn;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C03126_aIZ;
import net.badlion.a.C03180_aJa;
import net.badlion.a.C03207_aKA;
import net.badlion.a.C03584_aRf;
import net.badlion.a.C04038_aiA;
import net.badlion.a.C04039_aiB;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04087_aix;
import net.badlion.a.C04098_ajH;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C04426_apR;
import net.badlion.a.C04491_aqd;
import net.badlion.a.C04574_asG;
import net.badlion.a.C04610_asq;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05688_oH;
import net.badlion.a.C05689_oI;
import net.badlion.a.C05690_oJ;
import net.badlion.a.C05760_pa;
import net.badlion.a.C05765_pf;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06272_zI;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06500_O;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.DwarvenMinesScoreboard;
import net.badlion.clientcommon.util.C06993_bZ;
import net.badlion.clientcommon.util.C06994_ba;
import net.badlion.clientcommon.util.C07010_bq;
import net.badlion.clientcommon.util.C07015_bv;
import net.badlion.clientcommon.util.C07045_ct;
import net.badlion.clientcommon.util.C07072_x;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.text.WordUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class C05687_oG
extends C06223_yM {
    private static final Logger LOGGER = LogManager.getLogger(C05687_oG.class);
    private static final Map<String, Object> Ih = new C05688_oH();
    private static final String[] Ii = new String[]{C01883_LC.cW("January"), C01883_LC.cW("February"), C01883_LC.cW("March"), C01883_LC.cW("April"), C01883_LC.cW("May"), C01883_LC.cW("June"), C01883_LC.cW("July"), C01883_LC.cW("August"), C01883_LC.cW("September"), C01883_LC.cW("October"), C01883_LC.cW("November"), C01883_LC.cW("December")};
    private static final String Ij = "blc/skyblock/museum-categories.json";
    private static final C04098_ajH Ik = C05687_oG.tR();
    private static final C03584_aRf Il = new C03584_aRf();
    private static final Cache<UUID, C04039_aiB> Im = Caffeine.newBuilder().expireAfterWrite(10L, TimeUnit.MINUTES).build();
    private final Cache<UUID, Boolean> In = Caffeine.newBuilder().expireAfterWrite(10L, TimeUnit.MINUTES).build();
    private final C06310_zu<?> Io;
    private final C06310_zu<?> Ip;
    private final C06310_zu<?> AP;
    private C01508_Dz<String> Iq;
    private final C06310_zu<?> Ir;
    private N07065_c Is = N07065_c.LOADING;
    private String It = "";
    private N07064_b Iu = N07064_b.WEAPONS;
    private int Iv = 0;
    private List<C03119_aIS> profiles;
    private C03119_aIS Iw;
    private C03180_aJa.N04200_a bingoStats;
    private String Ix;
    private UUID Iy;
    private String Iz;
    private long IA = -1L;
    private List<Pair<String, C01760_Im>> IB;
    private List<Pair<String, C01760_Im>> IC;
    private String ID = null;
    private long IE = -1L;
    private C01519_EJ IF;
    private C01519_EJ IG;
    private C01519_EJ IH;
    private C01519_EJ IJ;
    private C01519_EJ IK;
    private C01519_EJ IL;
    private C03119_aIS.N04114_l IM;
    private List<C03119_aIS.N04114_l> IN;
    private C06310_zu<?> IO;
    private C06310_zu<?> IP;
    private C06310_zu<?> IQ;
    private C06310_zu<?> IR;

    public C05687_oG() {
        this(C05125_db.minecraft.lT().getPlayerUUID(), C05125_db.minecraft.lT().getUsername());
    }

    public C05687_oG(UUID uUID, String string) {
        this.aO(false);
        if (C05125_db.minecraft.kA() == null) {
            this.aN(true);
            this.g(C06227_yQ.Aj());
        } else {
            this.aM(true);
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[16];
        c06310_zuArray2[0] = ((C01762_Io)((C01762_Io)((C01762_Io)new C01762_Io(C02449_Vm.PAPER, "-header").bT("sba-profile-viewer-item-button-left")).f(() -> this.a(N07065_c.PLAYER_STATS, false))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Player Stats & Skills", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN)})).r(() -> this.Is == N07065_c.PLAYER_STATS);
        c06310_zuArray2[1] = ((C01762_Io)((C01762_Io)((C01762_Io)new C01762_Io(C02449_Vm.ENCHANTED_BOOK, "-header").bT("sba-profile-viewer-item-button-middle")).f(() -> this.a(N07065_c.LEVEL_STATS, false))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Skyblock Level Stats", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN)})).r(() -> this.Is == N07065_c.LEVEL_STATS);
        c06310_zuArray2[2] = ((C01762_Io)((C01762_Io)((C01762_Io)new C01762_Io(C02449_Vm.IRON_SWORD, "-header").bT("sba-profile-viewer-item-button-middle")).f(() -> this.a(N07065_c.SLAYER_STATS, false))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Slayer Stats", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN)})).r(() -> this.Is == N07065_c.SLAYER_STATS);
        c06310_zuArray2[3] = ((C01762_Io)((C01762_Io)((C01762_Io)new C01762_Io(C02449_Vm.GLOWSTONE_DUST, "-header").bT("sba-profile-viewer-item-button-middle")).f(() -> this.a(N07065_c.HOTM_STATS, false))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("HOTM Stats", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN)})).r(() -> this.Is == N07065_c.HOTM_STATS);
        c06310_zuArray2[4] = ((C01762_Io)((C01762_Io)((C01762_Io)new C01762_Io(C05125_db.getInstance().fr().is1_14AndUp() ? C02382_UY.DEAD_BUSH : C02382_UY.DEADBUSH, "-header").bT("sba-profile-viewer-item-button-middle")).f(() -> this.a(N07065_c.DUNGEON_STATS, false))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Catacombs Stats", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN)})).r(() -> this.Is == N07065_c.DUNGEON_STATS);
        c06310_zuArray2[5] = ((C01762_Io)((C01762_Io)((C01762_Io)new C01762_Io(C02449_Vm.BOOK, "-header").bT("sba-profile-viewer-item-button-middle")).f(() -> this.a(N07065_c.OVERALL_STATS, false))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Overall Stats", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN)})).r(() -> this.Is == N07065_c.OVERALL_STATS);
        c06310_zuArray2[6] = ((C01762_Io)((C01762_Io)((C01762_Io)new C01762_Io(C02382_UY.ENDER_CHEST, "-header").bT("sba-profile-viewer-item-button-middle")).f(() -> this.a(N07065_c.INVENTORY_VIEW, false))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Inventory View", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN)})).r(() -> this.Is == N07065_c.INVENTORY_VIEW);
        c06310_zuArray2[7] = ((C01762_Io)((C01762_Io)((C01762_Io)new C01762_Io(C02449_Vm.PAINTING, "-header").bT("sba-profile-viewer-item-button-middle")).f(() -> this.a(N07065_c.COLLECTION_INFO, false))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Collections & Minions", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN)})).r(() -> this.Is == N07065_c.COLLECTION_INFO);
        c06310_zuArray2[8] = ((C01762_Io)((C01762_Io)((C01762_Io)new C01762_Io(C02449_Vm.BONE, "-header").bT("sba-profile-viewer-item-button-middle")).f(() -> this.a(N07065_c.PETS, false))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Pets", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN)})).r(() -> this.Is == N07065_c.PETS);
        c06310_zuArray2[9] = ((C01762_Io)((C01762_Io)((C01762_Io)new C01762_Io(C02449_Vm.GOLDEN_APPLE, "-header").bT("sba-profile-viewer-item-button-middle")).f(() -> this.a(N07065_c.BINGO, false))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Bingo", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN)})).r(() -> this.Is == N07065_c.BINGO);
        c06310_zuArray2[10] = ((C01762_Io)((C01762_Io)((C01762_Io)new C01762_Io(C02449_Vm.ARMOR_STAND, "-header").bT("sba-profile-viewer-item-button-middle")).f(() -> this.a(N07065_c.MUSEUM, false))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Museum", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN)})).r(() -> this.Is == N07065_c.MUSEUM);
        c06310_zuArray2[11] = ((C01762_Io)((C01762_Io)((C01762_Io)new C01762_Io(C04610_asq.i("", UUID.randomUUID().toString(), "c3687e25c632bce8aa61e0d64c24e694c3eea629ea944f4cf30dcfb4fbce071"), "-header").bT("sba-profile-viewer-item-button-middle")).f(() -> this.a(N07065_c.CRIMSON_ISLE, false))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Crimson Isle", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN)})).r(() -> this.Is == N07065_c.CRIMSON_ISLE);
        c06310_zuArray2[12] = ((C01762_Io)((C01762_Io)((C01762_Io)new C01762_Io(C04610_asq.i("", "c7c2dffa-ec33-40eb-8f93-784ed14462d1", "961a918c0c49ba8d053e522cb91abc74689367b4d8aa06bfc1ba9154730985ff"), "-header").bT("sba-profile-viewer-item-button-middle")).f(() -> this.a(N07065_c.THAUMATURGY, false))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Thaumaturgy", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN)})).r(() -> this.Is == N07065_c.THAUMATURGY);
        c06310_zuArray2[13] = ((C01762_Io)((C01762_Io)((C01762_Io)new C01762_Io(C02449_Vm.LEATHER, "-header").bT("sba-profile-viewer-item-button-right")).f(() -> this.a(N07065_c.BESTIARY, false))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Bestiary", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN)})).r(() -> this.Is == N07065_c.BESTIARY);
        this.Ir = ((C01762_Io)((C01762_Io)new C01762_Io(C02382_UY.REDSTONE_TORCH, "-header").bT("sba-profile-viewer-item-button-notice")).bj(true)).d(new C06310_zu[]{new C01730_II("", "sba-profile-viewer").a(C01731_IJ.N02504_a.UP)});
        c06310_zuArray2[14] = this.Ir;
        c06310_zuArray2[15] = new C01299_AB("sba-profile-viewer").f(this::close);
        this.Ip = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-header")).d(c06310_zuArray2);
        c06310_zuArray[0] = this.Ip;
        this.AP = ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container")).l(N07065_c.LOADING.elementProvider.getElements(this));
        c06310_zuArray[1] = this.AP;
        this.Io = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-main-container")).d(c06310_zuArray);
        this.p(this.Io);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.Iy = uUID;
        this.Ix = string;
        this.a(uUID, this.Ix, this.Io);
    }

    private void a(UUID uUID, String string, C06310_zu<?> c06310_zu) {
        C05125_db.jp.l(() -> {
            List<Object> list;
            LOGGER.debug("Checking Skyblock profile for player: " + uUID);
            C03126_aIZ c03126_aIZ = new C03126_aIZ();
            c03126_aIZ.uuid = uUID;
            String string2 = C05125_db.iR.toJson((Object)c03126_aIZ);
            LOGGER.debug("Checking Skyblock profile request : '" + string2 + "'");
            String string3 = C05125_db.getInstance().getWrapper().getHypixelData(string2);
            LOGGER.debug("Checking Skyblock profile response : '" + string3 + "'");
            C03180_aJa c03180_aJa = (C03180_aJa)C05125_db.iR.fromJson(string3, C03180_aJa.class);
            if (c03180_aJa.success) {
                list = c03180_aJa.data.profiles;
            } else {
                list = Collections.emptyList();
                LOGGER.warn("Failed to fetch Skyblock profile info: " + string3);
            }
            C05125_db.minecraft.q(() -> {
                this.profiles = list;
                this.bingoStats = c03180_aJa.data.bingoStats;
                if (list.isEmpty()) {
                    this.a(N07065_c.NO_DATA, true);
                    return;
                }
                this.Iw = (C03119_aIS)list.get(0);
                String[] stringArray = new String[list.size()];
                int n = list.size();
                for (int i = 0; i < n; ++i) {
                    C03119_aIS c03119_aIS = (C03119_aIS)list.get(i);
                    c03119_aIS.uuid = uUID;
                    stringArray[i] = c03119_aIS.name;
                }
                if (this.Iq == null) {
                    C06310_zu[] c06310_zuArray = new C06310_zu[1];
                    C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
                    this.Iq = (C01508_Dz)new C01508_Dz<String>(this.Iw.name, stringArray, string -> {
                        if (this.Iw == null) {
                            return;
                        }
                        if (!string.equals(this.Iw.name)) {
                            for (C03119_aIS c03119_aIS : this.profiles) {
                                if (!string.equals(c03119_aIS.name)) continue;
                                this.Iw = c03119_aIS;
                                this.tP();
                                this.a(this.Is, true);
                                return;
                            }
                        }
                    }).bT("sba-profile-viewer-profile-dropdown");
                    c06310_zuArray2[0] = this.Iq;
                    c06310_zuArray2[1] = new C01518_EI(string, string -> {
                        this.Iz = string;
                        this.IA = System.currentTimeMillis();
                    }).bT("sba-profile-viewer-profile-input");
                    C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT("sba-profile-viewer-profile-wrapper")).d(c06310_zuArray2);
                    c06310_zuArray[0] = c06309_zt;
                    c06310_zu.d(c06310_zuArray);
                    c06309_zt.k(this);
                } else {
                    this.Iq.b((T[])stringArray);
                    this.Iq.i(this.Iw.name);
                }
                this.tP();
                this.a(N07065_c.PLAYER_STATS, true);
            });
        });
    }

    private List<? extends C06310_zu<?>> tz() {
        return Collections.singletonList(new C01331_Ah(C01883_LC.b("Loading...", new Object[0])).bT("sba-profile-viewer-loading-text"));
    }

    private List<? extends C06310_zu<?>> tA() {
        return Collections.singletonList(new C01331_Ah(C01883_LC.b("No Data found.", new Object[0])).bT("sba-profile-viewer-loading-text"));
    }

    private List<? extends C06310_zu<?>> tB() {
        Optional<C04039_aiB.N05161_b> optional;
        long l;
        boolean bl;
        int n;
        Object object;
        C02444_Vh[] c02444_VhArray = C02450_Vn.cT(4);
        if (this.Iw.inventoryStats.armor != null && this.Iw.inventoryStats.armor.bzD() != null && this.Iw.inventoryStats.armor.bzD().ej("i")) {
            object = this.Iw.inventoryStats.armor.bzD().n("i", 10);
            int n2 = object.adB();
            for (n = 0; n < n2 && n <= 3; ++n) {
                C02425_VO c02425_VO = object.cY(n);
                c02444_VhArray[3 - n] = C05687_oG.a(c02425_VO);
            }
        }
        n = this.Iw.generalStats.online;
        long l2 = System.currentTimeMillis();
        long l3 = this.Iw.generalStats.lastLogin;
        long l4 = this.Iw.generalStats.lastLogout;
        boolean bl2 = bl = n != 0 && l3 != 0L || n == 0 && l4 != 0L;
        if (n != 0) {
            object = this.Iw.generalStats.location != null ? (Object)((Object)C02489_WZ.GREEN) + this.Iw.generalStats.location : (Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("On Hypixel", new Object[0]);
            l = l2 - l3;
            if (l2 > l) {
                object = (String)object + (Object)((Object)C02489_WZ.GRAY) + C01883_LC.b("{0}Online For {1}", "\n", C07045_ct.aO(l));
            }
        } else {
            object = (Object)((Object)C02489_WZ.RED) + C01883_LC.b("Offline", new Object[0]);
            l = l2 - l4;
            if (l2 > l) {
                object = (String)object + (Object)((Object)C02489_WZ.GRAY) + C01883_LC.b("{0}Offline For {1}", "\n", C07045_ct.aO(l));
            }
        }
        double d2 = 0.0;
        double d3 = 0.0;
        double d4 = 0.0;
        if (this.Iw.profileId != null && (optional = this.a(UUID.fromString(this.Iw.profileId), this.Iy)).isPresent()) {
            d2 = optional.get().skyhelperMuseumNw;
            d3 = optional.get().averageMuseumNw;
            d4 = optional.get().binMuseumNw;
        }
        return Arrays.asList((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-25")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah((Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Net Worth:", new Object[0]) + " " + (Object)((Object)C02489_WZ.GOLD) + C07015_bv.ax(this.Iw.generalStats.skyhelperSkyhelperNetworth + d2)).bT("sba-profile-viewer-subtitle")).d(new C01730_II(C01883_LC.b("Using Skyhelper Prices: {0}", C07015_bv.ax(this.Iw.generalStats.skyhelperSkyhelperNetworth + d2)) + "\n" + C01883_LC.b("Using Average Prices: {0}", C07015_bv.ax(this.Iw.generalStats.skyhelperAverageNetworth + d3)) + "\n" + C01883_LC.b("Using Lowest Bin: {0}", C07015_bv.ax(this.Iw.generalStats.skyhelperLowestBinNetworth + d4)), "sba-profile-viewer"))}), ((C01328_Ae)new C01328_Ae(C05272_gP.xR).bT("sba-profile-viewer-pet-3d-wrapper")).d(new C06310_zu[]{new C01761_In(c02444_VhArray, this.Iw.uuid, this.Iw.name).bT("sba-profile-viewer-pet-3d-item")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-online-status-text-wrapper")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah((String)object).bT("sba-profile-viewer-subtitle")).d(bl ? new C01730_II(n != 0 ? C01883_LC.b("Last Login: {0}", C07045_ct.aP(l3)) : C01883_LC.b("Last Logout: {0}", C07045_ct.aP(l4)), "sba-profile-viewer") : null)})}), (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-25")).l(C05765_pf.b(this.Iw, false)), (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-50")).l(C05765_pf.a(this.Iw, false)));
    }

    private List<? extends C06310_zu<?>> tC() {
        double d2 = Math.max(0.0, this.Iw.playerSkills.catacombs.requiredExperience - this.Iw.playerSkills.catacombs.currentExperience);
        C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper");
        C06309_zt c06309_zt2 = (C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper");
        C06309_zt c06309_zt3 = (C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper");
        C01325_Ab[] c01325_AbArray = new C01325_Ab[3];
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[4];
        c06310_zuArray2[0] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.RED) + C01883_LC.b("Catacombs", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.playerSkills.catacombs.level)).bT("sba-profile-viewer-text-right")});
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01754_Ig(this.Iw.playerSkills.catacombs).bT("sba-profile-viewer-exp-bar")});
        C06310_zu[] c06310_zuArray3 = new C06310_zu[3];
        C01331_Ah c01331_Ah = (C01331_Ah)new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Until Cata {0}", Math.min(this.Iw.playerSkills.catacombs.level + 1, 50))).bT("sba-profile-viewer-text");
        c06310_zuArray3[0] = c01331_Ah;
        C01331_Ah c01331_Ah2 = (C01331_Ah)new C01331_Ah(C07015_bv.ax(d2)).bT("sba-profile-viewer-text-right");
        c06310_zuArray3[1] = c01331_Ah2;
        C01730_II c01730_II = new C01730_II("", "sba-profile-viewer");
        c06310_zuArray3[2] = c01730_II;
        c06310_zuArray2[2] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(c06310_zuArray3);
        C06310_zu[] c06310_zuArray4 = new C06310_zu[1];
        this.IF = (C01519_EJ)new C01519_EJ(null, "sba-player-viewer-calculator", n -> {
            int n2;
            List<Integer> list = this.Iw.dungeonStats.catacombsExperienceTable;
            try {
                n2 = this.IF.getValue();
            }
            catch (NumberFormatException numberFormatException) {
                return;
            }
            int n3 = this.Iw.playerSkills.catacombs.level;
            if (n2 >= 0 && !list.isEmpty() && list.size() > n3) {
                if (n2 >= list.size()) {
                    n2 = list.size() - 1;
                    this.IF.cl(Integer.toString(n2));
                }
                int n4 = list.get(n2);
                int n5 = list.get(n3);
                double d2 = Math.max(0.0, (double)(n4 - n5) - this.Iw.playerSkills.catacombs.currentExperience);
                c01331_Ah.ca((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Until Cata {0}", n2));
                c01331_Ah2.ca(C07015_bv.ax(d2));
                this.a(c01730_II, d2);
                this.AP.Bl();
            }
        }).cl(Integer.toString(Math.min(this.Iw.playerSkills.catacombs.level + 1, 50))).bT("sba-profile-viewer-calculator-input");
        c06310_zuArray4[0] = this.IF;
        c06310_zuArray2[3] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-big-cata")).d(c06310_zuArray4);
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-vert-33")).d(c06310_zuArray2);
        c06310_zuArray[1] = ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-vert-33")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Total Runs", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.dungeonStats.totalRuns)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Total Runs (F5-7)", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.dungeonStats.totalHighRuns)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Secrets (Total)", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.dungeonStats.totalSecrets)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Secrets (/Run)", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.af(this.Iw.dungeonStats.secretsPerRun)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Mob Kills (Total)", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.dungeonStats.totalMobKills)).bT("sba-profile-viewer-text-right")})});
        c06310_zuArray[2] = ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-vert-33")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-navigator-wrapper")).d(new C06310_zu[]{new C01758_Ik(Arrays.asList(Arrays.asList(((C01312_AO)new C01312_AO("1").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(c06309_zt, c06309_zt2, c06309_zt3, 1, true)), ((C01312_AO)new C01312_AO("2").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(c06309_zt, c06309_zt2, c06309_zt3, 2, true)), ((C01312_AO)new C01312_AO("3").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(c06309_zt, c06309_zt2, c06309_zt3, 3, true)), ((C01312_AO)new C01312_AO("4").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(c06309_zt, c06309_zt2, c06309_zt3, 4, true)), ((C01312_AO)new C01312_AO("5").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(c06309_zt, c06309_zt2, c06309_zt3, 5, true)), ((C01312_AO)new C01312_AO("6").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(c06309_zt, c06309_zt2, c06309_zt3, 6, true)), ((C01312_AO)new C01312_AO("7").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(c06309_zt, c06309_zt2, c06309_zt3, 7, true))), Arrays.asList(((C01312_AO)new C01312_AO((Object)((Object)C02489_WZ.RED) + "1").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(c06309_zt, c06309_zt2, c06309_zt3, 8, true)), ((C01312_AO)new C01312_AO((Object)((Object)C02489_WZ.RED) + "2").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(c06309_zt, c06309_zt2, c06309_zt3, 9, true)), ((C01312_AO)new C01312_AO((Object)((Object)C02489_WZ.RED) + "3").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(c06309_zt, c06309_zt2, c06309_zt3, 10, true)), ((C01312_AO)new C01312_AO((Object)((Object)C02489_WZ.RED) + "4").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(c06309_zt, c06309_zt2, c06309_zt3, 11, true)), ((C01312_AO)new C01312_AO((Object)((Object)C02489_WZ.RED) + "5").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(c06309_zt, c06309_zt2, c06309_zt3, 12, true)), ((C01312_AO)new C01312_AO((Object)((Object)C02489_WZ.RED) + "6").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(c06309_zt, c06309_zt2, c06309_zt3, 13, true)), ((C01312_AO)new C01312_AO((Object)((Object)C02489_WZ.RED) + "7").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(c06309_zt, c06309_zt2, c06309_zt3, 14, true)))), n -> {
            int n2;
            switch (n) {
                case 0: {
                    n2 = 1;
                    break;
                }
                case 1: {
                    n2 = 8;
                    break;
                }
                default: {
                    return;
                }
            }
            this.a(c06309_zt, c06309_zt2, c06309_zt3, n2, true);
        }).bT("sba-profile-viewer-page-navigator")}), c06309_zt, c06309_zt2, c06309_zt3});
        c01325_AbArray[0] = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-33-wrapper-between")).d(c06310_zuArray);
        c01325_AbArray[1] = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-33")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Boss Collections", new Object[0])).bT("sba-profile-viewer-title")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Bonzo (F1)", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.dungeonStats.bonzoKills)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Scarf (F2)", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.dungeonStats.scarfKills)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Professor (F3)", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.dungeonStats.professorKills)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Thorn (F4)", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.dungeonStats.thornKills)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Livid (F5)", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.dungeonStats.lividKills)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Sadan (F6)", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.dungeonStats.sadanKills)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Necron (F7)", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.dungeonStats.necronKills)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Bonzo (M1)", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.dungeonStats.bonzoMKills)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Scarf (M2)", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.dungeonStats.scarfMKills)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Professor (M3)", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.dungeonStats.professorMKills)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Thorn (M4)", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.dungeonStats.thornMKills)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Livid (M5)", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.dungeonStats.lividMKills)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Sadan (M6)", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.dungeonStats.sadanMKills)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Necron (M7)", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.dungeonStats.necronMKills)).bT("sba-profile-viewer-text-right")})});
        c01325_AbArray[2] = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-33")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Class Levels", new Object[0])).bT("sba-profile-viewer-title")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)(this.Iw.dungeonStats.healer.selected ? C02489_WZ.GREEN : C02489_WZ.WHITE)) + C01883_LC.b("Healer", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.dungeonStats.healer.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01754_Ig(this.Iw.dungeonStats.healer).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)(this.Iw.dungeonStats.mage.selected ? C02489_WZ.GREEN : C02489_WZ.WHITE)) + C01883_LC.b("Mage", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.dungeonStats.mage.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01754_Ig(this.Iw.dungeonStats.mage).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)(this.Iw.dungeonStats.berserk.selected ? C02489_WZ.GREEN : C02489_WZ.WHITE)) + C01883_LC.b("Berserk", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.dungeonStats.berserk.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01754_Ig(this.Iw.dungeonStats.berserk).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)(this.Iw.dungeonStats.archer.selected ? C02489_WZ.GREEN : C02489_WZ.WHITE)) + C01883_LC.b("Archer", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.dungeonStats.archer.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01754_Ig(this.Iw.dungeonStats.archer).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)(this.Iw.dungeonStats.tank.selected ? C02489_WZ.GREEN : C02489_WZ.WHITE)) + C01883_LC.b("Tank", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.dungeonStats.tank.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01754_Ig(this.Iw.dungeonStats.tank).bT("sba-profile-viewer-exp-bar")})});
        List<C01325_Ab> list = Arrays.asList(c01325_AbArray);
        this.a(c01730_II, d2);
        this.a(c06309_zt, c06309_zt2, c06309_zt3, 9, false);
        return list;
    }

    private void a(C01730_II c01730_II, double d2) {
        double d3 = 2000.0;
        double d4 = 4000.0;
        double d5 = 40000.0;
        long l = C02524_XH.ceil(d2 / d3);
        long l2 = C02524_XH.ceil(d2 / d4);
        long l3 = C02524_XH.ceil(d2 / d5);
        int n = this.Iw.dungeonStats.floorStats[4].bestSSTime;
        int n2 = this.Iw.dungeonStats.floorStats[5].bestSSTime;
        int n3 = this.Iw.dungeonStats.floorStats[6].bestSSTime;
        if (n3 != 0) {
            n3 = Math.max(n3, 570000);
        }
        StringBuilder stringBuilder = new StringBuilder().append(C01883_LC.b("Floor 5 runs ({0} xp): {1}", C07015_bv.ax(d3), Long.toString(l))).append("\n").append(C01883_LC.b("Floor 6 runs ({0} xp): {1}", C07015_bv.ax(d4), Long.toString(l2))).append("\n").append(C01883_LC.b("Floor 7 runs ({0} xp): {1}", C07015_bv.ax(d5), Long.toString(l3)));
        if (n != 0 || n2 != 0 || n3 != 0) {
            stringBuilder.append("\n");
        }
        if (n != 0) {
            stringBuilder.append("\n").append(C01883_LC.b("Expected Time (F5): {0}", C07045_ct.formatTime((long)((double)l * ((double)n * 1.2))), false));
        }
        if (n2 != 0) {
            stringBuilder.append("\n").append(C01883_LC.b("Expected Time (F6): {0}", C07045_ct.formatTime((long)((double)l2 * ((double)n2 * 1.2))), false));
        }
        if (n3 != 0) {
            stringBuilder.append("\n").append(C01883_LC.b("Expected Time (F7): {0}", C07045_ct.formatTime((long)((double)l3 * ((double)n3 * 1.2))), false));
        }
        c01730_II.cA(stringBuilder.toString());
    }

    private void a(C06310_zu<?> c06310_zu, C06310_zu<?> c06310_zu2, C06310_zu<?> c06310_zu3, int n, boolean bl) {
        C06310_zu<?> c06310_zu42;
        if (bl) {
            for (C06310_zu<?> c06310_zu42 : c06310_zu.getChildren()) {
                c06310_zu42.rE();
            }
            for (C06310_zu<?> c06310_zu42 : c06310_zu2.getChildren()) {
                c06310_zu42.rE();
            }
            for (C06310_zu<?> c06310_zu42 : c06310_zu3.getChildren()) {
                c06310_zu42.rE();
            }
            c06310_zu.getChildren().clear();
            c06310_zu2.getChildren().clear();
            c06310_zu3.getChildren().clear();
        }
        Iterator<C06310_zu<?>> iterator = this.Iw.dungeonStats.floorStats[n - 1];
        c06310_zu42 = n > 7 ? "M" + (n - 7) : Integer.toString(n);
        c06310_zu.d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Floor {0}", c06310_zu42)).bT("sba-profile-viewer-text"), new C01331_Ah(C07045_ct.formatTime(((C03119_aIS.N04112_j)((Object)iterator)).bestTime)).bT("sba-profile-viewer-text-right")});
        c06310_zu2.d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Floor {0} S", c06310_zu42)).bT("sba-profile-viewer-text"), new C01331_Ah(C07045_ct.formatTime(((C03119_aIS.N04112_j)((Object)iterator)).bestSTime)).bT("sba-profile-viewer-text-right")});
        c06310_zu3.d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Floor {0} S+", c06310_zu42)).bT("sba-profile-viewer-text"), new C01331_Ah(C07045_ct.formatTime(((C03119_aIS.N04112_j)((Object)iterator)).bestSSTime)).bT("sba-profile-viewer-text-right")});
        if (bl) {
            for (C06310_zu<?> c06310_zu5 : c06310_zu.getChildren()) {
                c06310_zu5.k(this);
            }
            for (C06310_zu<?> c06310_zu5 : c06310_zu2.getChildren()) {
                c06310_zu5.k(this);
            }
            for (C06310_zu<?> c06310_zu5 : c06310_zu3.getChildren()) {
                c06310_zu5.k(this);
            }
            this.AP.Bl();
        }
    }

    private List<? extends C06310_zu<?>> tD() {
        double d2 = Math.max(0.0, this.Iw.playerSkills.zombieSlayer.requiredExperience - this.Iw.playerSkills.zombieSlayer.currentExperience);
        double d3 = Math.max(0.0, this.Iw.playerSkills.spiderSlayer.requiredExperience - this.Iw.playerSkills.spiderSlayer.currentExperience);
        double d4 = Math.max(0.0, this.Iw.playerSkills.wolfSlayer.requiredExperience - this.Iw.playerSkills.wolfSlayer.currentExperience);
        double d5 = Math.max(0.0, this.Iw.playerSkills.endermanSlayer.requiredExperience - this.Iw.playerSkills.endermanSlayer.currentExperience);
        double d6 = Math.max(0.0, this.Iw.playerSkills.blazeSlayer.requiredExperience - this.Iw.playerSkills.blazeSlayer.currentExperience);
        C01325_Ab[] c01325_AbArray = new C01325_Ab[3];
        c01325_AbArray[0] = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-slayer-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-slayer-50")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Revenant Slayer", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.playerSkills.zombieSlayer.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01754_Ig(this.Iw.playerSkills.zombieSlayer).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier 1", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.slayerStats.zombieKilled1)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier 2", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.slayerStats.zombieKilled2)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier 3", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.slayerStats.zombieKilled3)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier 4", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.slayerStats.zombieKilled4)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier 5", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.slayerStats.zombieKilled5)).bT("sba-profile-viewer-text-right")})}), ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-slayer-50")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Tarantula Slayer", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.playerSkills.spiderSlayer.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01754_Ig(this.Iw.playerSkills.spiderSlayer).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier 1", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.slayerStats.spiderKilled1)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier 2", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.slayerStats.spiderKilled2)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier 3", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.slayerStats.spiderKilled3)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier 4", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.slayerStats.spiderKilled4)).bT("sba-profile-viewer-text-right")})})});
        c01325_AbArray[1] = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-slayer-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-slayer-50")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Sven Slayer", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.playerSkills.wolfSlayer.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01754_Ig(this.Iw.playerSkills.wolfSlayer).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-slayer-half-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-slayer-half")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier 1", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.slayerStats.wolfKilled1)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier 2", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.slayerStats.wolfKilled2)).bT("sba-profile-viewer-text-right")})}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-slayer-half")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier 3", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.slayerStats.wolfKilled3)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier 4", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.slayerStats.wolfKilled4)).bT("sba-profile-viewer-text-right")})})})}), ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-slayer-50")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Enderman Slayer", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.playerSkills.endermanSlayer.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01754_Ig(this.Iw.playerSkills.endermanSlayer).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-slayer-half-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-slayer-half")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier 1", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.slayerStats.endermanKilled1)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier 2", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.slayerStats.endermanKilled2)).bT("sba-profile-viewer-text-right")})}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-slayer-half")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier 3", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.slayerStats.endermanKilled3)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier 4", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.slayerStats.endermanKilled4)).bT("sba-profile-viewer-text-right")})})})}), ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-slayer-50")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Blaze Slayer", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.playerSkills.blazeSlayer.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01754_Ig(this.Iw.playerSkills.blazeSlayer).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-slayer-half-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-slayer-half")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier 1", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.slayerStats.blazeKilled1)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier 2", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.slayerStats.blazeKilled2)).bT("sba-profile-viewer-text-right")})}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-slayer-half")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier 3", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.slayerStats.blazeKilled3)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier 4", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.slayerStats.blazeKilled4)).bT("sba-profile-viewer-text-right")})})})})});
        C06310_zu[] c06310_zuArray = new C06310_zu[10];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        C01331_Ah c01331_Ah = (C01331_Ah)new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Until Revenant {0}", this.Iw.playerSkills.zombieSlayer.level + 1)).bT("sba-profile-viewer-text");
        c06310_zuArray2[0] = c01331_Ah;
        C01331_Ah c01331_Ah2 = (C01331_Ah)new C01331_Ah(C07015_bv.ax(d2)).bT("sba-profile-viewer-text-right");
        c06310_zuArray2[1] = c01331_Ah2;
        C01730_II c01730_II = new C01730_II("", "sba-profile-viewer");
        c06310_zuArray2[2] = c01730_II;
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(c06310_zuArray2);
        C06310_zu[] c06310_zuArray3 = new C06310_zu[1];
        this.IG = (C01519_EJ)new C01519_EJ(null, "sba-player-viewer-calculator", n -> {
            List<Integer> list = this.Iw.slayerStats.zombieSlayerExperienceTable;
            c01331_Ah.ca((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Until Revenant {0}", n));
            int n2 = this.Iw.playerSkills.zombieSlayer.level;
            if (n >= 0 && !list.isEmpty() && list.size() > n2) {
                if (n >= list.size()) {
                    n = list.size() - 1;
                    this.IG.cl(Integer.toString(n));
                }
                int n3 = list.get((int)n);
                int n4 = list.get(n2);
                double d2 = Math.max(0.0, (double)(n3 - n4) - this.Iw.playerSkills.zombieSlayer.currentExperience);
                c01331_Ah2.ca(C07015_bv.ax(d2));
                C05687_oG.a(c01730_II, d2, true);
                this.AP.Bl();
            }
        }).cl(Integer.toString(Math.min(this.Iw.playerSkills.zombieSlayer.level + 1, 9))).g(this.Iw.playerSkills.zombieSlayer.level).h(9).bT("sba-profile-viewer-calculator-input-extra-space");
        c06310_zuArray3[0] = this.IG;
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-big")).d(c06310_zuArray3);
        C06310_zu[] c06310_zuArray4 = new C06310_zu[3];
        C01331_Ah c01331_Ah3 = (C01331_Ah)new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Until Tarantula {0}", this.Iw.playerSkills.spiderSlayer.level + 1)).bT("sba-profile-viewer-text");
        c06310_zuArray4[0] = c01331_Ah3;
        C01331_Ah c01331_Ah4 = (C01331_Ah)new C01331_Ah(C07015_bv.ax(d3)).bT("sba-profile-viewer-text-right");
        c06310_zuArray4[1] = c01331_Ah4;
        C01730_II c01730_II2 = new C01730_II("", "sba-profile-viewer");
        c06310_zuArray4[2] = c01730_II2;
        c06310_zuArray[2] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(c06310_zuArray4);
        C06310_zu[] c06310_zuArray5 = new C06310_zu[1];
        this.IH = (C01519_EJ)new C01519_EJ(null, "sba-player-viewer-calculator", n -> {
            List<Integer> list = this.Iw.slayerStats.spiderSlayerExperienceTable;
            c01331_Ah3.ca((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Until Tarantula {0}", n));
            int n2 = this.Iw.playerSkills.spiderSlayer.level;
            if (n >= 0 && !list.isEmpty() && list.size() > n2) {
                if (n >= list.size()) {
                    n = list.size() - 1;
                    this.IH.cl(Integer.toString(n));
                }
                int n3 = list.get((int)n);
                int n4 = list.get(n2);
                double d2 = Math.max(0.0, (double)(n3 - n4) - this.Iw.playerSkills.spiderSlayer.currentExperience);
                c01331_Ah4.ca(C07015_bv.ax(d2));
                C05687_oG.a(c01730_II2, d2, false);
                this.AP.Bl();
            }
        }).cl(Integer.toString(Math.min(this.Iw.playerSkills.spiderSlayer.level + 1, 9))).g(this.Iw.playerSkills.spiderSlayer.level).h(9).bT("sba-profile-viewer-calculator-input-extra-space");
        c06310_zuArray5[0] = this.IH;
        c06310_zuArray[3] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-big")).d(c06310_zuArray5);
        C06310_zu[] c06310_zuArray6 = new C06310_zu[3];
        C01331_Ah c01331_Ah5 = (C01331_Ah)new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Until Sven {0}", this.Iw.playerSkills.wolfSlayer.level + 1, 9)).bT("sba-profile-viewer-text");
        c06310_zuArray6[0] = c01331_Ah5;
        C01331_Ah c01331_Ah6 = (C01331_Ah)new C01331_Ah(C07015_bv.ax(d4)).bT("sba-profile-viewer-text-right");
        c06310_zuArray6[1] = c01331_Ah6;
        C01730_II c01730_II3 = new C01730_II("", "sba-profile-viewer");
        c06310_zuArray6[2] = c01730_II3;
        c06310_zuArray[4] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(c06310_zuArray6);
        C06310_zu[] c06310_zuArray7 = new C06310_zu[1];
        this.IJ = (C01519_EJ)new C01519_EJ(null, "sba-player-viewer-calculator", n -> {
            List<Integer> list = this.Iw.slayerStats.svenSlayerExperienceTable;
            c01331_Ah5.ca((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Until Sven {0}", n));
            int n2 = this.Iw.playerSkills.wolfSlayer.level;
            if (n >= 0 && !list.isEmpty() && list.size() > n2) {
                if (n >= list.size()) {
                    n = list.size() - 1;
                    this.IJ.cl(Integer.toString(n));
                }
                int n3 = list.get((int)n);
                int n4 = list.get(n2);
                double d2 = Math.max(0.0, (double)(n3 - n4) - this.Iw.playerSkills.wolfSlayer.currentExperience);
                c01331_Ah6.ca(C07015_bv.ax(d2));
                C05687_oG.a(c01730_II3, d2, false);
                this.AP.Bl();
            }
        }).cl(Integer.toString(Math.min(this.Iw.playerSkills.wolfSlayer.level + 1, 9))).g(this.Iw.playerSkills.wolfSlayer.level).h(9).bT("sba-profile-viewer-calculator-input-extra-space");
        c06310_zuArray7[0] = this.IJ;
        c06310_zuArray[5] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-big")).d(c06310_zuArray7);
        C06310_zu[] c06310_zuArray8 = new C06310_zu[3];
        C01331_Ah c01331_Ah7 = (C01331_Ah)new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Until Enderman {0}", this.Iw.playerSkills.endermanSlayer.level + 1, 9)).bT("sba-profile-viewer-text");
        c06310_zuArray8[0] = c01331_Ah7;
        C01331_Ah c01331_Ah8 = (C01331_Ah)new C01331_Ah(C07015_bv.ax(d5)).bT("sba-profile-viewer-text-right");
        c06310_zuArray8[1] = c01331_Ah8;
        C01730_II c01730_II4 = new C01730_II("", "sba-profile-viewer");
        c06310_zuArray8[2] = c01730_II4;
        c06310_zuArray[6] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(c06310_zuArray8);
        C06310_zu[] c06310_zuArray9 = new C06310_zu[1];
        this.IK = (C01519_EJ)new C01519_EJ(null, "sba-player-viewer-calculator", n -> {
            List<Integer> list = this.Iw.slayerStats.svenSlayerExperienceTable;
            c01331_Ah7.ca((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Until Enderman {0}", n));
            int n2 = this.Iw.playerSkills.endermanSlayer.level;
            if (n >= 0 && !list.isEmpty() && list.size() > n2) {
                if (n >= list.size()) {
                    n = list.size() - 1;
                    this.IK.cl(Integer.toString(n));
                }
                int n3 = list.get((int)n);
                int n4 = list.get(n2);
                double d2 = Math.max(0.0, (double)(n3 - n4) - this.Iw.playerSkills.endermanSlayer.currentExperience);
                c01331_Ah8.ca(C07015_bv.ax(d2));
                C05687_oG.a(c01730_II4, d2, false);
                this.AP.Bl();
            }
        }).cl(Integer.toString(Math.min(this.Iw.playerSkills.endermanSlayer.level + 1, 9))).g(this.Iw.playerSkills.endermanSlayer.level).h(9).bT("sba-profile-viewer-calculator-input-extra-space");
        c06310_zuArray9[0] = this.IK;
        c06310_zuArray[7] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-big")).d(c06310_zuArray9);
        C06310_zu[] c06310_zuArray10 = new C06310_zu[3];
        C01331_Ah c01331_Ah9 = (C01331_Ah)new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Until Blaze {0}", this.Iw.playerSkills.blazeSlayer.level + 1, 9)).bT("sba-profile-viewer-text");
        c06310_zuArray10[0] = c01331_Ah9;
        C01331_Ah c01331_Ah10 = (C01331_Ah)new C01331_Ah(C07015_bv.ax(d6)).bT("sba-profile-viewer-text-right");
        c06310_zuArray10[1] = c01331_Ah10;
        C01730_II c01730_II5 = new C01730_II("", "sba-profile-viewer");
        c06310_zuArray10[2] = c01730_II5;
        c06310_zuArray[8] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(c06310_zuArray10);
        C06310_zu[] c06310_zuArray11 = new C06310_zu[1];
        this.IL = (C01519_EJ)new C01519_EJ(null, "sba-player-viewer-calculator", n -> {
            List<Integer> list = this.Iw.slayerStats.svenSlayerExperienceTable;
            c01331_Ah9.ca((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Until Blaze {0}", n));
            int n2 = this.Iw.playerSkills.blazeSlayer.level;
            if (n >= 0 && !list.isEmpty() && list.size() > n2) {
                if (n >= list.size()) {
                    n = list.size() - 1;
                    this.IL.cl(Integer.toString(n));
                }
                int n3 = list.get((int)n);
                int n4 = list.get(n2);
                double d2 = Math.max(0.0, (double)(n3 - n4) - this.Iw.playerSkills.blazeSlayer.currentExperience);
                c01331_Ah10.ca(C07015_bv.ax(d2));
                C05687_oG.a(c01730_II5, d2, false);
                this.AP.Bl();
            }
        }).cl(Integer.toString(Math.min(this.Iw.playerSkills.blazeSlayer.level + 1, 9))).g(this.Iw.playerSkills.blazeSlayer.level).h(9).bT("sba-profile-viewer-calculator-input-extra-space");
        c06310_zuArray11[0] = this.IL;
        c06310_zuArray[9] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-big")).d(c06310_zuArray11);
        c01325_AbArray[2] = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-33-wrapper")).d(c06310_zuArray);
        List<C01325_Ab> list = Arrays.asList(c01325_AbArray);
        C05687_oG.a(c01730_II, d2, true);
        C05687_oG.a(c01730_II2, d3, false);
        C05687_oG.a(c01730_II3, d4, false);
        C05687_oG.a(c01730_II4, d5, false);
        C05687_oG.a(c01730_II5, d6, false);
        return list;
    }

    private List<? extends C06310_zu<?>> tE() {
        Object object;
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-33-wrapper")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Level", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.miningStats.heartOfTheMountain.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01754_Ig(this.Iw.miningStats.heartOfTheMountain).bT("sba-profile-viewer-exp-bar")})});
        if (this.Iw.miningStats.treePerks != null) {
            int n = 0;
            for (C06500_O.N07977_c n07977_c : C06500_O.N07977_c.values()) {
                object = this.Iw.miningStats.treePerks.get(n07977_c.getId());
                if (object == null) continue;
                c01325_Ab.d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.translate(n07977_c.getName(), new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ((int)((Double)object).doubleValue())).bT("sba-profile-viewer-text-right")})});
                if (n++ >= 15) break;
            }
        }
        C01325_Ab c01325_Ab2 = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-hotm-50")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.LIGHT_PURPLE) + C01883_LC.b("Crystal Collection", new Object[0])).bT("sba-profile-viewer-text")})});
        for (C06500_O.N07975_a n07975_a : C06500_O.N07975_a.values()) {
            object = this.Iw.miningStats.crystals.get(n07975_a.toString().toLowerCase());
            if (object == null) continue;
            JsonObject jsonObject = object.getAsJsonObject();
            C02444_Vh c02444_Vh = C04610_asq.i(n07975_a.getSkinName(), n07975_a.getSkullID(), n07975_a.getTextureURL());
            String string = (Object)((Object)C02489_WZ.RED) + "X";
            if (jsonObject != null && jsonObject.has("state") && "FOUND".equals(jsonObject.get("state").getAsString())) {
                string = (Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Found", new Object[0]);
            }
            c01325_Ab2.d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-inventory-item-row")).d(new C06310_zu[]{new C06272_zI(c02444_Vh).bT("sba-profile-viewer-inventory-item-category"), new C01331_Ah(n07975_a.getColor() + C01883_LC.translate(n07975_a.getName(), new Object[0])).bT("sba-profile-viewer-inventory-category-label"), ((C01331_Ah)new C01331_Ah(string).bT("sba-profile-viewer-inventory-category-label-right")).d(jsonObject == null || n07975_a == C06500_O.N07975_a.JADE_CRYSTAL || n07975_a == C06500_O.N07975_a.RUBY_CRYSTAL ? null : new C01730_II(C01883_LC.b("Placed {0} times", jsonObject.has("totalPlaced") ? jsonObject.get("totalPlaced").getAsInt() : 0), new String[0]))})});
        }
        C01325_Ab c01325_Ab3 = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-slayer-50")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Powder Collection", new Object[0])).bT("sba-profile-viewer-text")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.DARK_GREEN) + C01883_LC.b("Mithril", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.ax(this.Iw.miningStats.mithrilPowder) + " / " + C07015_bv.ax(this.Iw.miningStats.totalMithrilPowder)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01754_Ig(this.Iw.miningStats.mithrilPowder / Math.max(1.0, this.Iw.miningStats.totalMithrilPowder), this.Iw.miningStats.mithrilPowder, this.Iw.miningStats.totalMithrilPowder, false).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.LIGHT_PURPLE) + C01883_LC.b("Gemstone", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.ax(this.Iw.miningStats.gemstonePowder) + " / " + C07015_bv.ax(this.Iw.miningStats.totalGemstonePowder)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01754_Ig(this.Iw.miningStats.gemstonePowder / Math.max(1.0, this.Iw.miningStats.totalGemstonePowder), this.Iw.miningStats.gemstonePowder, this.Iw.miningStats.totalGemstonePowder, false).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.BLUE) + C01883_LC.b("Glacite", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.ax(this.Iw.miningStats.glacitePowder) + " / " + C07015_bv.ax(this.Iw.miningStats.totalGlacitePowder)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01754_Ig(this.Iw.miningStats.glacitePowder / Math.max(1.0, this.Iw.miningStats.totalGlacitePowder), this.Iw.miningStats.glacitePowder, this.Iw.miningStats.totalGlacitePowder, false).bT("sba-profile-viewer-exp-bar")})});
        return Arrays.asList((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-slayer-container")).d(new C06310_zu[]{c01325_Ab}), (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-slayer-container")).d(new C06310_zu[]{c01325_Ab2}), (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-slayer-container")).d(new C06310_zu[]{c01325_Ab3}));
    }

    public static void a(C01730_II c01730_II, double d2, boolean bl) {
        double d3 = 5.0;
        double d4 = 25.0;
        double d5 = 100.0;
        double d6 = 500.0;
        double d7 = 1500.0;
        long l = C02524_XH.ceil(d2 / d3);
        long l2 = C02524_XH.ceil(d2 / d4);
        long l3 = C02524_XH.ceil(d2 / d5);
        long l4 = C02524_XH.ceil(d2 / d6);
        long l5 = C02524_XH.ceil(d2 / d7);
        double d8 = 360000.0;
        StringBuilder stringBuilder = new StringBuilder().append(C01883_LC.b("Tier 1 kills ({0} xp): {1}", C07015_bv.ax(d3), Long.toString(l))).append("\n").append(C01883_LC.b("Tier 2 kills ({0} xp): {1}", C07015_bv.ax(d4), Long.toString(l2))).append("\n").append(C01883_LC.b("Tier 3 kills ({0} xp): {1}", C07015_bv.ax(d5), Long.toString(l3))).append("\n").append(C01883_LC.b("Tier 4 kills ({0} xp): {1}", C07015_bv.ax(d6), Long.toString(l4))).append("\n");
        if (bl) {
            stringBuilder.append(C01883_LC.b("Tier 5 kills ({0} xp): {1}", C07015_bv.ax(d7), l5)).append("\n");
        }
        stringBuilder.append("\n").append(C01883_LC.b("Expected Time (T1): {0}", C07045_ct.a((long)((double)l * d8), false))).append("\n").append(C01883_LC.b("Expected Time (T2): {0}", C07045_ct.a((long)((double)l2 * d8), false))).append("\n").append(C01883_LC.b("Expected Time (T3): {0}", C07045_ct.a((long)((double)l3 * d8), false))).append("\n").append(C01883_LC.b("Expected Time (T4): {0}", C07045_ct.a((long)((double)l4 * d8), false))).append("\n");
        if (bl) {
            stringBuilder.append(C01883_LC.b("Expected Time (T5): {0}", C07045_ct.formatTime((long)((double)l5 * d8)))).append("\n");
        }
        stringBuilder.append("\n").append(C01883_LC.b("Expected Price (T1): {0}", C07015_bv.aJ(l * 2000L))).append("\n").append(C01883_LC.b("Expected Price (T2): {0}", C07015_bv.aJ(l2 * 7500L))).append("\n").append(C01883_LC.b("Expected Price (T3): {0}", C07015_bv.aJ(l3 * 20000L))).append("\n").append(C01883_LC.b("Expected Price (T4): {0}", C07015_bv.aJ(l4 * 50000L)));
        if (bl) {
            stringBuilder.append("\n").append(C01883_LC.b("Expected Price (T5): {0}", C07015_bv.aJ(l5 * 100000L)));
        }
        c01730_II.cA(stringBuilder.toString());
    }

    private List<? extends C06310_zu<?>> tF() {
        C01325_Ab[] c01325_AbArray = new C01325_Ab[4];
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        c06310_zuArray2[0] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Banking", new Object[0])).bT("sba-profile-viewer-title")});
        Object t = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Bank Balance", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.ax(this.Iw.overallStats.bankBalance)).bT("sba-profile-viewer-text-right")});
        c06310_zuArray2[1] = t;
        c06310_zuArray2[2] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Purse", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.ax(this.Iw.overallStats.coinPurse)).bT("sba-profile-viewer-text-right")});
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-overall-stats-container")).d(c06310_zuArray2);
        Object t2 = ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-overall-stats-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Top Crops", new Object[0])).bT("sba-profile-viewer-title")})});
        c06310_zuArray[1] = t2;
        c01325_AbArray[0] = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-overall-stats-column")).d(c06310_zuArray);
        c01325_AbArray[1] = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-overall-stats-column")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-overall-stats-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Auctions", new Object[0])).bT("sba-profile-viewer-title")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Auction Bids", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.overallStats.auctionBids)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Highest Bid", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.ax(this.Iw.overallStats.highestBid)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Auctions Won", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.overallStats.auctionsWon)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Auctions Made", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.overallStats.auctionsCreated)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Gold Spent", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.ax(this.Iw.overallStats.goldSpent)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Gold Earned", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.ax(this.Iw.overallStats.goldEarned)).bT("sba-profile-viewer-text-right")})}), ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-overall-stats-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Mining & Fishing", new Object[0])).bT("sba-profile-viewer-title")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Ores Mined", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.overallStats.oresMined)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Sea Creatures", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.overallStats.seaCreaturesKilled)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Items Fished", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.overallStats.itemsFished)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Treasures", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.overallStats.treasureFished)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Large Treasures", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.overallStats.largeTreasures)).bT("sba-profile-viewer-text-right")})})});
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        Object t3 = ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-overall-stats-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Top Kills", new Object[0])).bT("sba-profile-viewer-title")})});
        c06310_zuArray3[0] = t3;
        c06310_zuArray3[1] = ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-overall-stats-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Jacob", new Object[0])).bT("sba-profile-viewer-title")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Jacob's Contests", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.overallStats.jacobContests)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Unique Golds", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.overallStats.uniqueGoldMedals)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Current Gold", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.overallStats.currentGold)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Current Silver", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.overallStats.currentSilver)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Current Bronze", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.overallStats.currentBronze)).bT("sba-profile-viewer-text-right")})});
        c01325_AbArray[2] = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-overall-stats-column")).d(c06310_zuArray3);
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        Object t4 = ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-overall-stats-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Top Deaths", new Object[0])).bT("sba-profile-viewer-title")})});
        c06310_zuArray4[0] = t4;
        C06310_zu[] c06310_zuArray5 = new C06310_zu[4];
        c06310_zuArray5[0] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Other", new Object[0])).bT("sba-profile-viewer-title")});
        c06310_zuArray5[1] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Fairy Souls", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(this.Iw.overallStats.fairySouls)).bT("sba-profile-viewer-text-right")});
        Object t5 = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("AVG Skill Level", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.ax(this.Iw.overallStats.averageSkillLevel)).bT("sba-profile-viewer-text-right")});
        c06310_zuArray5[2] = t5;
        c06310_zuArray5[3] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("AVG Slayer Level", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.ax(this.Iw.overallStats.averageSlayerLevel)).bT("sba-profile-viewer-text-right")});
        c06310_zuArray4[1] = ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-overall-stats-container")).d(c06310_zuArray5);
        c01325_AbArray[3] = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-overall-stats-column")).d(c06310_zuArray4);
        List<C01325_Ab> list = Arrays.asList(c01325_AbArray);
        if (this.Iw.missingData.contains("BANKING")) {
            ((C06310_zu)t).y(new C01730_II((Object)((Object)C02489_WZ.RED) + C01883_LC.b("Missing data.", new Object[0]), "sba-profile-viewer"));
        }
        if (this.Iw.missingData.contains("SKILLS")) {
            ((C06310_zu)t5).y(new C01730_II((Object)((Object)C02489_WZ.RED) + C01883_LC.b("Missing data.", new Object[0]), "sba-profile-viewer"));
        }
        for (Map.Entry<String, Double> entry : this.Iw.overallStats.topKills.entrySet()) {
            ((C06310_zu)t3).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + entry.getKey()).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(entry.getValue().longValue())).bT("sba-profile-viewer-text-right")})});
        }
        for (Map.Entry<String, Double> entry : this.Iw.overallStats.topDeaths.entrySet()) {
            ((C06310_zu)t4).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + entry.getKey()).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(entry.getValue().longValue())).bT("sba-profile-viewer-text-right")})});
        }
        for (Map.Entry<String, Number> entry : this.Iw.overallStats.topCrops.entrySet()) {
            ((C06310_zu)t2).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + entry.getKey()).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(((Integer)entry.getValue()).longValue())).bT("sba-profile-viewer-text-right")})});
        }
        return list;
    }

    private List<? extends C06310_zu<?>> tG() {
        Object object;
        this.ID = null;
        this.IE = -1L;
        C01325_Ab[] c01325_AbArray = new C01325_Ab[3];
        C06310_zu[] c06310_zuArray = new C06310_zu[10];
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-inventory-small-label-container")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Weapons", new Object[0])).bT("sba-profile-viewer-inventory-small-label")});
        Object t = new C01325_Ab().bT("sba-profile-viewer-inventory-small");
        c06310_zuArray[1] = t;
        c06310_zuArray[2] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-inventory-small-label-container")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Armor", new Object[0])).bT("sba-profile-viewer-inventory-small-label")});
        Object t2 = new C01325_Ab().bT("sba-profile-viewer-inventory-small");
        c06310_zuArray[3] = t2;
        c06310_zuArray[4] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-inventory-small-label-container")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Equipment", new Object[0])).bT("sba-profile-viewer-inventory-small-label")});
        Object t3 = new C01325_Ab().bT("sba-profile-viewer-inventory-small");
        c06310_zuArray[5] = t3;
        c06310_zuArray[6] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-inventory-small-label-container")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Rods", new Object[0])).bT("sba-profile-viewer-inventory-small-label")});
        Object t4 = new C01325_Ab().bT("sba-profile-viewer-inventory-small");
        c06310_zuArray[7] = t4;
        c06310_zuArray[8] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-inventory-small-label-container")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Misc", new Object[0])).bT("sba-profile-viewer-inventory-small-label")});
        Object t5 = new C01325_Ab().bT("sba-profile-viewer-inventory-small");
        c06310_zuArray[9] = t5;
        c01325_AbArray[0] = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-25-wrapper")).d(c06310_zuArray);
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        c06310_zuArray2[0] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Storage", new Object[0])).bT("sba-profile-viewer-title")});
        C06310_zu[] c06310_zuArray3 = new C06310_zu[7];
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        C01762_Io c01762_Io = ((C01762_Io)new C01762_Io(C02382_UY.CHEST).bT("sba-profile-viewer-inventory-item-category")).r(() -> this.IM != null && this.IM.equals(this.Iw.inventoryStats.inventory));
        c06310_zuArray4[0] = c01762_Io;
        c06310_zuArray4[1] = new C01331_Ah(C01883_LC.b("Inventory", new Object[0])).bT("sba-profile-viewer-inventory-category-label");
        c06310_zuArray3[0] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-inventory-item-row")).d(c06310_zuArray4);
        C06310_zu[] c06310_zuArray5 = new C06310_zu[2];
        C01762_Io c01762_Io2 = ((C01762_Io)new C01762_Io(C02382_UY.ENDER_CHEST).bT("sba-profile-viewer-inventory-item-category")).r(() -> this.IM != null && this.IM.equals(this.Iw.inventoryStats.enderChest));
        c06310_zuArray5[0] = c01762_Io2;
        c06310_zuArray5[1] = new C01331_Ah(C01883_LC.b("Ender Chest", new Object[0])).bT("sba-profile-viewer-inventory-category-label");
        c06310_zuArray3[1] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-inventory-item-row")).d(c06310_zuArray5);
        C06310_zu[] c06310_zuArray6 = new C06310_zu[2];
        C01762_Io c01762_Io3 = ((C01762_Io)new C01762_Io(C04610_asq.i(null, UUID.randomUUID().toString(), "62f3b3a05481cde77240005c0ddcee1c069e5504a62ce0977879f55a39396146")).bT("sba-profile-viewer-inventory-item-category")).r(() -> this.IN != null && this.IN.equals(this.Iw.inventoryStats.backpacks));
        c06310_zuArray6[0] = c01762_Io3;
        c06310_zuArray6[1] = new C01331_Ah(C01883_LC.b("Backpacks", new Object[0])).bT("sba-profile-viewer-inventory-category-label");
        c06310_zuArray3[2] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-inventory-item-row")).d(c06310_zuArray6);
        C06310_zu[] c06310_zuArray7 = new C06310_zu[2];
        C01762_Io c01762_Io4 = ((C01762_Io)new C01762_Io(C02449_Vm.GOLDEN_APPLE).bT("sba-profile-viewer-inventory-item-category")).r(() -> this.IM != null && this.IM.equals(this.Iw.inventoryStats.accessory));
        c06310_zuArray7[0] = c01762_Io4;
        c06310_zuArray7[1] = new C01331_Ah(C01883_LC.b("Accessory Bag", new Object[0])).bT("sba-profile-viewer-inventory-category-label");
        c06310_zuArray3[3] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-inventory-item-row")).d(c06310_zuArray7);
        C06310_zu[] c06310_zuArray8 = new C06310_zu[2];
        C01762_Io c01762_Io5 = ((C01762_Io)new C01762_Io(C02449_Vm.LEATHER_CHESTPLATE).bT("sba-profile-viewer-inventory-item-category")).r(() -> this.IM != null && this.IM.equals(this.Iw.inventoryStats.wardrobe));
        c06310_zuArray8[0] = c01762_Io5;
        c06310_zuArray8[1] = new C01331_Ah(C01883_LC.b("Wardrobe", new Object[0])).bT("sba-profile-viewer-inventory-category-label");
        c06310_zuArray3[4] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-inventory-item-row")).d(c06310_zuArray8);
        C06310_zu[] c06310_zuArray9 = new C06310_zu[2];
        C01762_Io c01762_Io6 = ((C01762_Io)new C01762_Io(C05125_db.getInstance().fr().is1_14AndUp() ? C02449_Vm.COD : C02449_Vm.FISH).bT("sba-profile-viewer-inventory-item-category")).r(() -> this.IM != null && this.IM.equals(this.Iw.inventoryStats.fishingBag));
        c06310_zuArray9[0] = c01762_Io6;
        c06310_zuArray9[1] = new C01331_Ah(C01883_LC.b("Fishing Bag", new Object[0])).bT("sba-profile-viewer-inventory-category-label");
        c06310_zuArray3[5] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-inventory-item-row")).d(c06310_zuArray9);
        C06310_zu[] c06310_zuArray10 = new C06310_zu[2];
        C01762_Io c01762_Io7 = ((C01762_Io)new C01762_Io(C02449_Vm.POTION).bT("sba-profile-viewer-inventory-item-category")).r(() -> this.IM != null && this.IM.equals(this.Iw.inventoryStats.potionBag));
        c06310_zuArray10[0] = c01762_Io7;
        c06310_zuArray10[1] = new C01331_Ah(C01883_LC.b("Potion Bag", new Object[0])).bT("sba-profile-viewer-inventory-category-label");
        c06310_zuArray3[6] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-inventory-item-row")).d(c06310_zuArray10);
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-container-vert-50")).d(c06310_zuArray3);
        c01325_AbArray[1] = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-categories")).d(c06310_zuArray2);
        C06310_zu[] c06310_zuArray11 = new C06310_zu[3];
        c06310_zuArray11[0] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Player's Inventory", new Object[0])).bT("sba-profile-viewer-title")});
        Object t6 = new C01325_Ab().bT("sba-profile-viewer-container-wrapper");
        c06310_zuArray11[1] = t6;
        c06310_zuArray11[2] = ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-storageoverlay-bottom-container")).d(new C06310_zu[]{((C01312_AO)new C01312_AO("Open In Storage Overlay").bT("sba-profile-viewer-storageoverlay-button")).f(() -> C04491_aqd.bNk.a(this.Iw.inventoryStats.backpacks, this.Iw.inventoryStats.inventory, this.Iw.inventoryStats.enderChest)), ((C01523_EN)new C01523_EN().bT("sba-profile-viewer-inputfield")).B(string -> {
            this.ID = string;
            this.IE = System.currentTimeMillis();
        })});
        c01325_AbArray[2] = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-50-row-offset")).d(c06310_zuArray11);
        List<C01325_Ab> list = Arrays.asList(c01325_AbArray);
        if (this.Iw.missingData.contains("INVENTORY")) {
            ((C06310_zu)t6).y((C06310_zu<?>)new C01331_Ah((Object)((Object)C02489_WZ.RED) + C01883_LC.b("Missing data.", new Object[0])).bT("sba-profile-viewer-collection-title"));
        } else {
            c01762_Io.f(() -> this.a(this.Iw.inventoryStats.inventory, (C06310_zu<?>)t6, 36, true));
            c01762_Io2.f(() -> this.a(this.Iw.inventoryStats.enderChest, (C06310_zu<?>)t6, 45, true));
            c01762_Io4.f(() -> this.a(this.Iw.inventoryStats.accessory, (C06310_zu<?>)t6, 45, true));
            c01762_Io5.f(() -> this.a(this.Iw.inventoryStats.wardrobe, (C06310_zu<?>)t6, 36, true));
            c01762_Io6.f(() -> this.a(this.Iw.inventoryStats.fishingBag, (C06310_zu<?>)t6, 45, true));
            c01762_Io7.f(() -> this.a(this.Iw.inventoryStats.potionBag, (C06310_zu<?>)t6, 45, true));
            c01762_Io3.f(() -> this.a(this.Iw.inventoryStats.backpacks, (C06310_zu<?>)t6));
            this.a(this.Iw.inventoryStats.inventory, (C06310_zu<?>)t6, 36, false);
        }
        C05689_oI c05689_oI = new C05689_oI(this, (C06310_zu)t, (C06310_zu)t4, (C06310_zu)t2, (C06310_zu)t3);
        this.IC = new ArrayList<Pair<String, C01760_Im>>();
        for (Map.Entry object22 : c05689_oI.entrySet()) {
            int n;
            object = (C06310_zu)object22.getKey();
            int c01760_Im = (Integer)((Pair)object22.getValue()).getA();
            C03119_aIS.N04114_l n04114_l = (C03119_aIS.N04114_l)((Pair)object22.getValue()).getB();
            if (n04114_l == null || n04114_l.bzD() == null || !n04114_l.bzD().ej("i")) continue;
            C02426_VP c02426_VP = n04114_l.bzD().n("i", 10);
            c01760_Im = c02426_VP.adB();
            for (n = 0; n < c01760_Im && n < c01760_Im; ++n) {
                C01760_Im c01760_Im2;
                C02425_VO c02425_VO;
                C02444_Vh c02444_Vh;
                int c06272_zI = n;
                if (n04114_l == this.Iw.inventoryStats.armor) {
                    c06272_zI = 3 - n;
                }
                if ((c02444_Vh = C05687_oG.a(c02425_VO = c02426_VP.cY(c06272_zI))).isEmpty()) {
                    c01760_Im2 = new C01760_Im(C02450_Vn.aLm);
                    c01760_Im2.bT("sba-profile-viewer-inventory-item");
                    ((C06310_zu)object).d(c01760_Im2);
                    this.IC.add(Pair.of("", c01760_Im2));
                    continue;
                }
                c01760_Im2 = new C01760_Im(c02444_Vh);
                c01760_Im2.bT("sba-profile-viewer-inventory-item");
                C06272_zI c06272_zI2 = c01760_Im2.BC();
                if (c06272_zI2 != null) {
                    ((C06272_zI)c06272_zI2.bq(true)).br(true);
                }
                ((C06310_zu)object).d(c01760_Im2);
                this.IC.add(Pair.of(c02444_Vh.getDisplayName(), c01760_Im2));
            }
            for (n = c02426_VP.adB(); n < c01760_Im; ++n) {
                C01760_Im c01760_Im3 = new C01760_Im(C02450_Vn.aLm);
                c01760_Im3.bT("sba-profile-viewer-inventory-item");
                C06272_zI c06272_zI = c01760_Im3.BC();
                if (c06272_zI != null) {
                    ((C06272_zI)c06272_zI.bq(true)).br(true);
                }
                ((C06310_zu)object).d(c01760_Im3);
                this.IC.add(Pair.of("", c01760_Im3));
            }
        }
        C02444_Vh c02444_Vh = C05125_db.minecraft.UX().a(C02449_Vm.ARROW, Math.max(1, this.Iw.inventoryStats.arrows));
        C02444_Vh c02444_Vh2 = C04610_asq.i("Green Candy", UUID.randomUUID().toString(), "ce0622d01cfdae386cc7dd83427674b422f46d0a57e67a20607e6ca4b9af3b01");
        object = C04610_asq.i("Purple Candy", UUID.randomUUID().toString(), "95d7aee4e97ad84095f55405ee1305d1fc8554c309edb12a1db863cde9c1ec80");
        c02444_Vh2.cQ(Math.max(1, this.Iw.inventoryStats.greenCandies));
        object.cQ(Math.max(1, this.Iw.inventoryStats.purpleCandies));
        C01760_Im c01760_Im = new C01760_Im(c02444_Vh);
        ((C01760_Im)c01760_Im.bT("sba-profile-viewer-inventory-item")).q(() -> {
            StringBuilder stringBuilder = new StringBuilder();
            for (Map.Entry<String, Integer> entry : this.Iw.inventoryStats.arrowTypes.entrySet()) {
                if (stringBuilder.length() != 0) {
                    stringBuilder.append('\n');
                }
                stringBuilder.append(entry.getKey()).append(" x").append(entry.getValue());
            }
            return stringBuilder.length() == 0 ? C01883_LC.b("Arrows", new Object[0]) + (Object)((Object)C02489_WZ.GRAY) + " x0" : stringBuilder.toString();
        });
        ((C06310_zu)t5).d(c01760_Im);
        this.IC.add(Pair.of("Arrow", c01760_Im));
        c01760_Im = new C01760_Im(c02444_Vh2);
        ((C01760_Im)c01760_Im.bT("sba-profile-viewer-inventory-item")).q(() -> (Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Green Candy", new Object[0]) + (Object)((Object)C02489_WZ.GRAY) + " x" + this.Iw.inventoryStats.greenCandies);
        ((C06310_zu)t5).d(c01760_Im);
        this.IC.add(Pair.of("Green Candy", c01760_Im));
        c01760_Im = new C01760_Im((C02444_Vh)object);
        ((C01760_Im)c01760_Im.bT("sba-profile-viewer-inventory-item")).q(() -> (Object)((Object)C02489_WZ.DARK_PURPLE) + C01883_LC.b("Purple Candy", new Object[0]) + (Object)((Object)C02489_WZ.GRAY) + " x" + this.Iw.inventoryStats.purpleCandies);
        ((C06310_zu)t5).d(c01760_Im);
        this.IC.add(Pair.of("Purple Candy", c01760_Im));
        return list;
    }

    /*
     * WARNING - void declaration
     */
    private void a(C03119_aIS.N04114_l n04114_l, C06310_zu<?> c06310_zu, int n, boolean bl) {
        void var6_9;
        this.IM = n04114_l;
        this.IN = null;
        if (bl) {
            for (C06310_zu<?> c01756_Ii2 : c06310_zu.getChildren()) {
                c01756_Ii2.rE();
            }
            c06310_zu.getChildren().clear();
        }
        Object object = null;
        Object var6_7 = null;
        if (n04114_l != null && n04114_l.bzD() != null && n04114_l.bzD().ej("i")) {
            object = n04114_l.bzD().n("i", 10);
            if (object.adB() > n) {
                C01756_Ii c01756_Ii = (C01756_Ii)new C01756_Ii(C01756_Ii.N02539_a.BELOW, null, n, "-inventory").bT("sba-profile-viewer-page-inventory");
                n = object.adB();
            } else {
                n = Math.min(n, object.adB());
            }
        }
        this.IB = new ArrayList<Pair<String, C01760_Im>>();
        for (int i = 0; i < n; ++i) {
            void var8_12;
            Object object2;
            C02444_Vh c02444_Vh = C02450_Vn.aLm;
            int n2 = i;
            if (n04114_l == this.Iw.inventoryStats.inventory) {
                n2 = n2 < 27 ? (n2 += 9) : (n2 -= 27);
            }
            if (object != null && n2 < object.adB()) {
                object2 = object.cY(n2);
                C02444_Vh c02444_Vh2 = C05687_oG.a((C02425_VO)object2);
            }
            if (var8_12.isEmpty()) {
                object2 = new C01760_Im(C02450_Vn.aLm);
                ((C06310_zu)object2).bT("sba-profile-viewer-inventory-item");
                if (var6_9 == null) {
                    c06310_zu.d(new C06310_zu[]{object2});
                } else {
                    var6_9.p((C06310_zu<?>)object2);
                }
                this.IB.add(Pair.of("", object2));
                continue;
            }
            object2 = new C01760_Im((C02444_Vh)var8_12);
            ((C06310_zu)object2).bT("sba-profile-viewer-inventory-item");
            C06272_zI c06272_zI = ((C01760_Im)object2).BC();
            if (c06272_zI != null) {
                ((C06272_zI)c06272_zI.bq(true)).br(true);
            }
            if (var6_9 == null) {
                c06310_zu.d(new C06310_zu[]{object2});
            } else {
                var6_9.p((C06310_zu<?>)object2);
            }
            this.IB.add(Pair.of(var8_12.getDisplayName(), object2));
        }
        if (var6_9 != null) {
            c06310_zu.d(new C06310_zu[]{var6_9});
        }
        if (bl) {
            for (C06310_zu<?> c06310_zu2 : c06310_zu.getChildren()) {
                c06310_zu2.k(this);
            }
            this.AP.Bl();
        }
        this.tQ();
    }

    private void a(List<C03119_aIS.N04114_l> list, C06310_zu<?> c06310_zu) {
        this.IM = null;
        this.IN = list;
        for (C06310_zu<?> iterator : c06310_zu.getChildren()) {
            iterator.rE();
        }
        c06310_zu.getChildren().clear();
        C01756_Ii c01756_Ii = (C01756_Ii)new C01756_Ii(C01756_Ii.N02539_a.BELOW, null, 45, "-inventory").bT("sba-profile-viewer-page-inventory");
        this.IB = new ArrayList<Pair<String, C01760_Im>>();
        for (C03119_aIS.N04114_l n04114_l : list) {
            C02426_VP c02426_VP = null;
            int n = 45;
            if (n04114_l != null && n04114_l.bzD() != null && n04114_l.bzD().ej("i")) {
                c02426_VP = n04114_l.bzD().n("i", 10);
                n = c02426_VP.adB() > n ? c02426_VP.adB() : Math.min(n, c02426_VP.adB());
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < n; ++i) {
                Object object;
                C02444_Vh c02444_Vh = null;
                if (c02426_VP != null && i < c02426_VP.adB()) {
                    object = c02426_VP.cY(i);
                    c02444_Vh = C05687_oG.a((C02425_VO)object);
                }
                if (c02444_Vh == null || c02444_Vh.isEmpty()) {
                    object = new C01760_Im(C02450_Vn.aLm);
                    ((C06310_zu)object).bT("sba-profile-viewer-inventory-item");
                    arrayList.add((C06310_zu<?>)object);
                    this.IB.add(Pair.of("", object));
                    continue;
                }
                object = new C01760_Im(c02444_Vh);
                ((C06310_zu)object).bT("sba-profile-viewer-inventory-item");
                C06272_zI c06272_zI = ((C01760_Im)object).BC();
                if (c06272_zI != null) {
                    ((C06272_zI)c06272_zI.bq(true)).br(true);
                }
                arrayList.add((C06310_zu<?>)object);
                this.IB.add(Pair.of(c02444_Vh.getDisplayName(), object));
            }
            c01756_Ii.r(arrayList);
        }
        c06310_zu.d(c01756_Ii);
        for (C06310_zu<?> c06310_zu2 : c06310_zu.getChildren()) {
            c06310_zu2.k(this);
        }
        this.AP.Bl();
        this.tQ();
    }

    private List<? extends C06310_zu<?>> tH() {
        if (this.Iw.missingData.contains("COLLECTIONS")) {
            return N07065_c.NO_DATA.elementProvider.getElements(this);
        }
        String string = C05125_db.eX() ? "lite-" : "";
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        Object t = new C01325_Ab().bT("sba-profile-viewer-container-10");
        c06310_zuArray[0] = t;
        Object t2 = new C01325_Ab().bT(string + "sba-profile-viewer-container-50-row");
        c06310_zuArray[1] = t2;
        Object t3 = new C01325_Ab().bT("sba-profile-viewer-container-50-row");
        c06310_zuArray[2] = t3;
        List<C06310_zu> list = Arrays.asList(c06310_zuArray);
        if (!this.Iw.collectionStats.categories.isEmpty()) {
            this.a(this.Iw.collectionStats.categories.get(0), (C06310_zu<?>)t2, (C06310_zu<?>)t3);
            for (C03119_aIS.N04106_d n04106_d : this.Iw.collectionStats.categories) {
                Object object = Ih.get(n04106_d.item);
                C02444_Vh c02444_Vh = C02450_Vn.aLm;
                if (object instanceof C02449_Vm) {
                    c02444_Vh = C05125_db.minecraft.UX().b((C02449_Vm)((Object)object));
                } else if (object instanceof C02382_UY) {
                    C02382_UY c02382_UY = (C02382_UY)((Object)object);
                    c02444_Vh = C05125_db.getInstance().fr().ordinal() < C02749_aBT.v1_14_4.ordinal() && c02382_UY == C02382_UY.OAK_SAPLING ? C05125_db.minecraft.UX().b(C02382_UY.SAPLING) : C05125_db.minecraft.UX().b((C02382_UY)((Object)object));
                }
                if (c02444_Vh.isEmpty()) {
                    c02444_Vh = C05125_db.minecraft.UX().b(C02382_UY.STONE);
                }
                ((C06310_zu)t).d(((C01762_Io)((C01762_Io)((C01762_Io)new C01762_Io(c02444_Vh, "-category").bT("sba-profile-viewer-collection-category-item")).f(() -> {
                    this.a(n04106_d, (C06310_zu<?>)t2, (C06310_zu<?>)t3);
                    for (C06310_zu c06310_zu4 : Arrays.asList(t, t2, t3)) {
                        for (C06310_zu<?> c06310_zu5 : c06310_zu4.getChildren()) {
                            c06310_zu5.k(this);
                        }
                    }
                    this.AP.Bl();
                })).d(new C06310_zu[]{new C01730_II(C01883_LC.translate(n04106_d.name, new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN)})).r(() -> this.It.equals(n04106_d.name)));
            }
        }
        return list;
    }

    private void a(C03119_aIS.N04106_d n04106_d, C06310_zu<?> c06310_zu, C06310_zu<?> c06310_zu2) {
        Object object;
        this.It = n04106_d.name;
        for (C06310_zu<?> object2 : c06310_zu.getChildren()) {
            object2.rE();
        }
        c06310_zu.Bi();
        for (C06310_zu<?> c06310_zu3 : c06310_zu2.getChildren()) {
            c06310_zu3.rE();
        }
        c06310_zu2.Bi();
        c06310_zu.d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("{0} Collections", C01883_LC.translate(n04106_d.name, new Object[0]))).bT("sba-profile-viewer-collection-title")});
        c06310_zu2.d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("{0} Minions", C01883_LC.translate(n04106_d.name, new Object[0]))).bT("sba-profile-viewer-collection-title")});
        for (C03119_aIS.N04105_c n04105_c : n04106_d.collections) {
            Object object2;
            object = Ih.get(n04105_c.item);
            C02444_Vh c02444_Vh = C02450_Vn.aLm;
            if (object instanceof C02449_Vm) {
                object2 = (C02449_Vm)((Object)object);
                if (C05125_db.getInstance().fr().ordinal() < C02749_aBT.v1_14_4.ordinal()) {
                    switch (C05690_oJ.IY[((Enum)object2).ordinal()]) {
                        case 1: {
                            c02444_Vh = C05125_db.minecraft.UX().a(C02449_Vm.DYE, 1, 0);
                            break;
                        }
                        case 2: {
                            c02444_Vh = C05125_db.minecraft.UX().a(C02449_Vm.DYE, 1, 3);
                            break;
                        }
                        case 3: {
                            c02444_Vh = C05125_db.minecraft.UX().a(C02449_Vm.DYE, 1, 4);
                            break;
                        }
                        case 4: {
                            c02444_Vh = C05125_db.minecraft.UX().a(C02449_Vm.FISH, 1, 1);
                            break;
                        }
                        case 5: {
                            c02444_Vh = C05125_db.minecraft.UX().a(C02449_Vm.FISH, 1, 2);
                            break;
                        }
                        case 6: {
                            c02444_Vh = C05125_db.minecraft.UX().a(C02449_Vm.FISH, 1, 3);
                            break;
                        }
                        default: {
                            c02444_Vh = C05125_db.minecraft.UX().b((C02449_Vm)((Object)object2));
                            break;
                        }
                    }
                } else {
                    c02444_Vh = C05125_db.minecraft.UX().b((C02449_Vm)((Object)object2));
                }
            } else if (object instanceof C02382_UY) {
                object2 = (C02382_UY)((Object)object);
                if (C05125_db.getInstance().fr().ordinal() < C02749_aBT.v1_14_4.ordinal()) {
                    switch (C05690_oJ.IZ[((Enum)object2).ordinal()]) {
                        case 1: {
                            c02444_Vh = C05125_db.minecraft.UX().a(C02382_UY.LOG, 1, 0);
                            break;
                        }
                        case 2: {
                            c02444_Vh = C05125_db.minecraft.UX().a(C02382_UY.LOG, 1, 1);
                            break;
                        }
                        case 3: {
                            c02444_Vh = C05125_db.minecraft.UX().a(C02382_UY.LOG, 1, 2);
                            break;
                        }
                        case 4: {
                            c02444_Vh = C05125_db.minecraft.UX().a(C02382_UY.LOG, 1, 3);
                            break;
                        }
                        case 5: {
                            c02444_Vh = C05125_db.minecraft.UX().a(C02382_UY.LOG2, 1, 0);
                            break;
                        }
                        case 6: {
                            c02444_Vh = C05125_db.minecraft.UX().a(C02382_UY.LOG2, 1, 1);
                            break;
                        }
                        case 7: {
                            c02444_Vh = C05125_db.minecraft.UX().a(C02382_UY.SAND, 1, 1);
                            break;
                        }
                        case 8: {
                            c02444_Vh = C05125_db.minecraft.UX().a(C02382_UY.DOUBLE_PLANT, 1, 4);
                            break;
                        }
                        case 9: {
                            c02444_Vh = C05125_db.minecraft.UX().b(C02382_UY.DEADBUSH);
                            break;
                        }
                        default: {
                            c02444_Vh = C05125_db.minecraft.UX().b((C02382_UY)((Object)object2));
                            break;
                        }
                    }
                } else {
                    c02444_Vh = C05125_db.minecraft.UX().b((C02382_UY)((Object)object2));
                }
            } else if (object instanceof String) {
                c02444_Vh = C04610_asq.i(null, UUID.randomUUID().toString(), (String)object);
                c02444_Vh.dR(DwarvenMinesScoreboard.jJ(n04105_c.item.toLowerCase(Locale.ROOT).replaceAll("_", " ")));
            }
            if (c02444_Vh.isEmpty()) {
                c02444_Vh = C05125_db.minecraft.UX().b(C02382_UY.STONE);
            }
            object2 = null;
            switch (n04105_c.item) {
                case "HARD_STONE": {
                    object2 = "Hard Stone";
                    break;
                }
                case "SULPHUR_ORE": {
                    object2 = "Sulphur";
                    break;
                }
                case "MAGMA_FISH": {
                    object2 = "Magma Fish";
                    break;
                }
                case "MITHRIL_ORE": {
                    object2 = "Mithril";
                    break;
                }
                case "CADUCOUS_STEM": {
                    object2 = "Caducous Stem";
                    break;
                }
                case "HALF_EATEN_CARROT": {
                    object2 = "Half-Eaten Carrot";
                    break;
                }
                case "HEMOVIBE": {
                    object2 = "Hemovibe";
                    break;
                }
                case "WILTED_BERBERIS": {
                    object2 = "Wilted Berberis";
                    break;
                }
            }
            if (object2 != null) {
                c02444_Vh.dR((String)object2);
            }
            c06310_zu.d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("lite-sba-profile-viewer-collection-wrapper")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().y((C06310_zu<?>)new C01331_Ah((Object)((Object)(n04105_c.maxed ? C02489_WZ.GOLD : C02489_WZ.GRAY)) + C05687_oG.au(n04105_c.level)).bT("sba-profile-viewer-collection-text"))).bT("sba-profile-viewer-text-header"), ((C01763_Ip)new C01763_Ip((float)n04105_c.progress).bT("sba-profile-viewer-collection-item")).d(new C06310_zu[]{((C06272_zI)new C06272_zI(c02444_Vh).bT("sba-profile-viewer-collection-item")).d(new C06310_zu[]{new C01730_II(c02444_Vh.getDisplayName(), new String[0]).a(C01731_IJ.N02504_a.UP)})}), ((C06309_zt)new C06309_zt().y((C06310_zu<?>)new C01331_Ah((Object)((Object)C02489_WZ.GRAY) + C07015_bv.aJ(n04105_c.amount)).bT("sba-profile-viewer-collection-text"))).bT("sba-profile-viewer-text-footer")})});
        }
        for (C03119_aIS.N04120_r n04120_r : n04106_d.minions) {
            object = C04610_asq.i(null, UUID.randomUUID().toString(), n04120_r.skin);
            c06310_zu2.d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("lite-sba-profile-viewer-collection-wrapper")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().y((C06310_zu<?>)new C01331_Ah((Object)((Object)(n04120_r.maxed ? C02489_WZ.GOLD : C02489_WZ.GRAY)) + C05687_oG.au(n04120_r.level)).bT("sba-profile-viewer-collection-text"))).bT("sba-profile-viewer-text-header"), ((C01763_Ip)new C01763_Ip((float)n04120_r.progress).bT("sba-profile-viewer-collection-item")).d(new C06310_zu[]{((C06272_zI)new C06272_zI((C02444_Vh)object).bT("sba-profile-viewer-collection-item")).d(new C06310_zu[]{new C01730_II(n04120_r.name, new String[0]).a(C01731_IJ.N02504_a.UP)})})})});
        }
    }

    private List<? extends C06310_zu<?>> tI() {
        if (this.Iw.petsStats.pets.isEmpty()) {
            return N07065_c.NO_PETS.elementProvider.getElements(this);
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        Object t = new C01325_Ab().bT("sba-profile-viewer-container-50-row");
        c06310_zuArray[0] = t;
        Object t2 = new C01325_Ab().bT("sba-profile-viewer-container-25");
        c06310_zuArray[1] = t2;
        Object t3 = new C01325_Ab().bT("sba-profile-viewer-container-25");
        c06310_zuArray[2] = t3;
        List<C06310_zu> list = Arrays.asList(c06310_zuArray);
        boolean bl = false;
        C01756_Ii c01756_Ii = (C01756_Ii)new C01756_Ii(C01756_Ii.N02539_a.ABOVE, (Object)((Object)C02489_WZ.DARK_PURPLE) + C01883_LC.b("Pets", new Object[0]), 20).bT("sba-profile-viewer-page");
        for (C03119_aIS.N04123_u n04123_u : this.Iw.petsStats.pets) {
            C01760_Im c01760_Im = ((C01760_Im)new C01760_Im(C04610_asq.i(n04123_u.display, UUID.randomUUID().toString(), n04123_u.texture)).bT("sba-profile-viewer-pet-item")).m(() -> {
                for (C06310_zu c06310_zu3 : Arrays.asList(t2, t3)) {
                    for (C06310_zu<?> c06310_zu4 : c06310_zu3.getChildren()) {
                        c06310_zu4.rE();
                    }
                }
                t2.Bi();
                t3.Bi();
                this.a(n04123_u, (C06310_zu<?>)t2, (C06310_zu<?>)t3);
                for (C06310_zu c06310_zu3 : Arrays.asList(t2, t3)) {
                    for (C06310_zu<?> c06310_zu4 : c06310_zu3.getChildren()) {
                        c06310_zu4.k(this);
                    }
                }
                t2.bm(true);
                t3.bm(true);
            }).q(() -> n04123_u.name + "\n" + n04123_u.lore);
            ((C06272_zI)((C06272_zI)c01760_Im.getChildren().get(0)).a(C04574_asG.values()[n04123_u.rarity])).br(true);
            c01756_Ii.p(c01760_Im);
            if (!n04123_u.active || bl) continue;
            bl = true;
            this.a(n04123_u, (C06310_zu<?>)t2, (C06310_zu<?>)t3);
        }
        ((C06310_zu)t).y(c01756_Ii);
        if (!bl && !this.Iw.petsStats.pets.isEmpty()) {
            this.a(this.Iw.petsStats.pets.get(0), (C06310_zu<?>)t2, (C06310_zu<?>)t3);
        }
        return list;
    }

    private void a(C03119_aIS.N04123_u n04123_u, C06310_zu<?> c06310_zu, C06310_zu<?> c06310_zu2) {
        int n = n04123_u.name.startsWith("\u00a76Golden Dragon") ? 200 : 100;
        double d2 = n == 200 ? 199.0 : 99.0;
        c06310_zu2.d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah(n04123_u.name).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(n04123_u.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01754_Ig((double)(n04123_u.level - 1) / d2, n04123_u.level, n04123_u.level == n).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("To next level", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah((int)(n04123_u.nextLevelProgress * 100.0) + "%").bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01754_Ig(n04123_u.nextLevelProgress, n04123_u.currentLevelExperience, n04123_u.requiredLevelExperience, n04123_u.level == n).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("To max level", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah((int)(n04123_u.maxLevelProgress * 100.0) + "%").bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01754_Ig(n04123_u.maxLevelProgress, n04123_u.totalExperience, n04123_u.requiredMaxExperience, n04123_u.level == n).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Total XP", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.ax(n04123_u.totalExperience)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Current Lvl XP", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.ax(n04123_u.currentLevelExperience)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Required Lvl XP", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.ax(n04123_u.requiredLevelExperience)).bT("sba-profile-viewer-text-right")})});
        c06310_zu.d(new C06310_zu[]{((C01328_Ae)new C01328_Ae(C05272_gP.xR).bT("sba-profile-viewer-pet-3d-wrapper")).d(new C06310_zu[]{((C06310_zu)new C01755_Ih(C04610_asq.i(n04123_u.display, UUID.randomUUID().toString(), n04123_u.texture)).bq(false)).bT("sba-profile-viewer-pet-3d-item")})});
    }

    private List<? extends C06310_zu<?>> tJ() {
        return Collections.singletonList(new C01331_Ah(C01883_LC.b("No Pets found.", new Object[0])).bT("sba-profile-viewer-loading-text"));
    }

    private List<? extends C06310_zu<?>> tK() {
        if (this.bingoStats == null || this.bingoStats.grids.isEmpty()) {
            return Collections.singletonList(new C01331_Ah(C01883_LC.b("No Data found.", new Object[0])).bT("sba-profile-viewer-loading-text"));
        }
        int n = 0;
        int n2 = 0;
        for (C04087_aix.N05221_b object2 : this.bingoStats.grids) {
            n += object2.points;
            for (C04087_aix.N05222_c n05222_c : object2.goals) {
                if (!n05222_c.unlocked) continue;
                ++n2;
            }
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        Iterator<C04087_aix.N05221_b> iterator = new C01325_Ab().bT("sba-profile-viewer-container-50-row");
        c06310_zuArray[0] = iterator;
        c06310_zuArray[1] = ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-50")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Bingo Stats", new Object[0])).bT("sba-profile-viewer-title")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Completed Goals", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(n2)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Bingo Points", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(n)).bT("sba-profile-viewer-text-right")})});
        List<C06310_zu> list = Arrays.asList(c06310_zuArray);
        C01756_Ii c01756_Ii = (C01756_Ii)new C01756_Ii(C01756_Ii.N02539_a.ABOVE, null, 2).bT("sba-profile-viewer-page");
        for (C04087_aix.N05221_b n05221_b : this.bingoStats.grids) {
            int n3 = n05221_b.id == 0 ? 11 : (n05221_b.id - 1) % 12;
            int n4 = n05221_b.id == 0 ? 2021 : 2022 + (n05221_b.id - 1) / 12;
            c01756_Ii.p((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.translate(Ii[n3], new Object[0]) + " " + n4).bT("sba-profile-viewer-title")}));
            C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT("sba-profile-viewer-bingo-container");
            for (C04087_aix.N05222_c n05222_c : n05221_b.goals) {
                C02444_Vh c02444_Vh = n05222_c.tiers != null && !n05222_c.tiers.isEmpty() ? (n05222_c.unlocked ? C04426_apR.bMK : C04426_apR.bMJ) : (n05222_c.unlocked ? C04426_apR.bML : C04426_apR.bMI);
                C01760_Im c01760_Im = (C01760_Im)((C01760_Im)new C01760_Im(c02444_Vh).bT("sba-profile-viewer-bingo-item")).a(C06312_zw.N07717_c.FLEX_START, C06312_zw.N07718_d.VISIBLE, C06312_zw.N07718_d.VISIBLE);
                C06272_zI c06272_zI = c01760_Im.BC();
                if (c06272_zI != null) {
                    ((C06272_zI)c06272_zI.bq(true)).br(true);
                }
                List<String> list2 = C04426_apR.a(n05222_c);
                String string = Joiner.on((String)"\n").join(list2);
                c01760_Im.q(() -> string);
                c06309_zt.d(c01760_Im);
            }
            c01756_Ii.p(c06309_zt);
        }
        c01756_Ii.bq(c01756_Ii.Gl() - 1);
        ((C06310_zu)((Object)iterator)).y(c01756_Ii);
        return list;
    }

    /*
     * WARNING - void declaration
     */
    private List<C06310_zu<?>> tL() {
        void var10_11;
        Object object2;
        C04039_aiB.N05161_b n05161_b = this.a(UUID.fromString(this.Iw.profileId), this.Iy).orElse(null);
        if (n05161_b == null) {
            return Collections.singletonList(new C01331_Ah("Loading..."));
        }
        long l = 56L;
        if (this.Iu == N07064_b.ARMOR) {
            l = 5L;
        }
        long l2 = this.Iu.getItemsInCategory().size();
        if (this.Iu == N07064_b.SPECIAL) {
            l2 = n05161_b.special.size();
        }
        int n = Math.max((int)((l2 - 1L) / l), 0);
        this.Iv = C02524_XH.O(this.Iv, 0, n);
        Stream<Pair> stream = this.Iu.getItemsInCategory().stream().map(string -> Pair.of(string, n05161_b.items.get(string)));
        if (this.Iu == N07064_b.SPECIAL) {
            stream = n05161_b.special.stream().map(n05160_a -> Pair.of(null, n05160_a));
        }
        stream = stream.skip((long)this.Iv * l).limit(l);
        List list = stream.map(pair -> {
            C01325_Ab c01325_Ab = (C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-inventory-small");
            if (pair.getB() == null) {
                Object object;
                C02444_Vh c02444_Vh = C05125_db.minecraft.UX().b(C02449_Vm.DYE);
                c02444_Vh.cP(8);
                if (pair.getA() != null) {
                    C04364_aoI c04364_aoI;
                    object = C05687_oG.Ik.armorToId.get(pair.getA());
                    if (object == null) {
                        object = (String)pair.getA();
                    }
                    if ((c04364_aoI = C04083_ait.bhy.aFL().get(object)) != null) {
                        c02444_Vh.dR(c04364_aoI.BB().getDisplayName());
                    } else {
                        c02444_Vh.dR((String)object);
                    }
                    HashBiMap hashBiMap = C05687_oG.Ik.parent;
                    if (hashBiMap == null) {
                        hashBiMap = C05687_oG.Ik.parent = HashBiMap.create(C05687_oG.Ik.children);
                    }
                    String string = (String)hashBiMap.inverse().get(pair.getA());
                    while (string != null) {
                        if (n05161_b.items.containsKey(string)) {
                            c02444_Vh.cP(10);
                            break;
                        }
                        string = (String)hashBiMap.inverse().get((Object)string);
                    }
                }
                object = (C01760_Im)new C01760_Im(c02444_Vh).bT("sba-profile-viewer-inventory-item");
                if (this.Iu != N07064_b.ARMOR) {
                    return object;
                }
                return (C01325_Ab)c01325_Ab.y((C06310_zu<?>)object);
            }
            C02426_VP c02426_VP = ((C04039_aiB.N05160_a)pair.getB()).items.bzD().n("i", 10);
            for (int i = 0; i < c02426_VP.adB(); ++i) {
                C06272_zI c06272_zI;
                Object object;
                C02425_VO c02425_VO = c02426_VP.cY(i);
                C02444_Vh c02444_Vh = C05687_oG.a(c02425_VO);
                if (((C04039_aiB.N05160_a)pair.getB()).borrowing) {
                    object = c02444_Vh.aaO();
                    c02444_Vh = C05125_db.minecraft.UX().b(C02449_Vm.DYE);
                    c02444_Vh.e((C02425_VO)object);
                    c02444_Vh.cP(10);
                }
                if ((c06272_zI = ((C01760_Im)(object = (C01760_Im)new C01760_Im(c02444_Vh).bT("sba-profile-viewer-inventory-item"))).BC()) != null) {
                    ((C06272_zI)c06272_zI.bq(true)).br(true);
                }
                if (this.Iu != N07064_b.ARMOR) {
                    return object;
                }
                c01325_Ab.d(new C06310_zu[]{object});
            }
            return c01325_Ab;
        }).collect(Collectors.toList());
        ArrayList arrayList = new ArrayList();
        for (Object object2 : N07064_b.values()) {
            arrayList.add(((C06309_zt)new C06309_zt().bT("sba-profile-viewer-inventory-item-row")).d(new C06310_zu[]{((C01762_Io)((C01762_Io)new C01762_Io(object2.getIcon(), "-category").bT("sba-profile-viewer-inventory-item-category")).f(() -> this.b((N07064_b)((Object)object2)))).r(() -> this.a((N07064_b)((Object)object2))), new C01331_Ah(object2.getDisplayName()).bT("sba-profile-viewer-inventory-category-label")}));
        }
        String string2 = (Object)((Object)C02489_WZ.RED) + "Not Appraised!";
        if (n05161_b.appraisal) {
            String string3 = C07015_bv.aJ(n05161_b.value);
        }
        String string4 = C02489_WZ.WHITE.toString() + N07064_b.WEAPONS.getItemsInCategory().stream().filter(string -> n05161_b.items.containsKey(string)).count() + (Object)((Object)C02489_WZ.GRAY) + "/" + (Object)((Object)C02489_WZ.WHITE) + N07064_b.WEAPONS.getItemsInCategory().size();
        String string5 = C02489_WZ.WHITE.toString() + N07064_b.ARMOR.getItemsInCategory().stream().filter(string -> n05161_b.items.containsKey(string)).count() + (Object)((Object)C02489_WZ.GRAY) + "/" + (Object)((Object)C02489_WZ.WHITE) + N07064_b.ARMOR.getItemsInCategory().size();
        object2 = C02489_WZ.WHITE.toString() + N07064_b.RARITIES.getItemsInCategory().stream().filter(string -> n05161_b.items.containsKey(string)).count() + (Object)((Object)C02489_WZ.GRAY) + "/" + (Object)((Object)C02489_WZ.WHITE) + N07064_b.RARITIES.getItemsInCategory().size();
        String string6 = String.valueOf(n05161_b.special.size());
        String string7 = C02489_WZ.WHITE.toString() + n05161_b.items.size() + (Object)((Object)C02489_WZ.GRAY) + "/" + (Object)((Object)C02489_WZ.WHITE) + (N07064_b.WEAPONS.getItemsInCategory().size() + N07064_b.WEAPONS.getItemsInCategory().size() + N07064_b.RARITIES.getItemsInCategory().size());
        return Arrays.asList(((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-25")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Museum Stats", new Object[0])).bT("sba-profile-viewer-title")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Worth: ", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah((String)var10_11).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Overall: ", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(string7).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Weapons: ", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(string4).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Armor: ", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(string5).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Rarities: ", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah((String)object2).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Special: ", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(string6).bT("sba-profile-viewer-text-right")})}), ((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-categories")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Categories", new Object[0])).bT("sba-profile-viewer-title")})})).l(arrayList), ((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-50-row-offset")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vg).bT("sba-profile-viewer-page-arrow")).bj(this.Iv == 0)).f(() -> {
            --this.Iv;
            this.a(this.Is, true);
        }), new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + this.Iu.getDisplayName() + " (" + (this.Iv + 1) + "/" + (n + 1) + ")").bT("sba-profile-viewer-title"), ((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vh).bT("sba-profile-viewer-page-arrow")).bj(this.Iv == n)).f(() -> {
            ++this.Iv;
            this.a(this.Is, true);
        })})})).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-wrapper")).l(list)}));
    }

    private List<? extends C06310_zu<?>> tM() {
        Map.Entry<String, Boolean> entry22;
        C01325_Ab[] c01325_AbArray = new C01325_Ab[3];
        c01325_AbArray[0] = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-33-wrapper")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Stats", new Object[0])).bT("sba-profile-viewer-title")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Active Power", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C05687_oG.bd(this.Iw.thaumaturgyStats.selectedPower)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Magical Power", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.playerStats.magicalPower.total)).bT("sba-profile-viewer-text-right"), new C01730_II(C01883_LC.b("Common: {0}", Integer.toString(this.Iw.playerStats.magicalPower.common)) + "\n" + C01883_LC.b("Uncommon: {0}", Integer.toString(this.Iw.playerStats.magicalPower.uncommon)) + "\n" + C01883_LC.b("Rare: {0}", Integer.toString(this.Iw.playerStats.magicalPower.rare)) + "\n" + C01883_LC.b("Epic: {0}", Integer.toString(this.Iw.playerStats.magicalPower.epic)) + "\n" + C01883_LC.b("Legendary: {0}", Integer.toString(this.Iw.playerStats.magicalPower.legendary)) + "\n" + C01883_LC.b("Mythic: {0}", Integer.toString(this.Iw.playerStats.magicalPower.mythic)) + "\n" + C01883_LC.b("Special: {0}", Integer.toString(this.Iw.playerStats.magicalPower.special)) + "\n" + C01883_LC.b("Rift Prism: {0}", Integer.toString(this.Iw.playerStats.magicalPower.riftPrism)) + "\n" + C01883_LC.b("Total: {0}", Integer.toString(this.Iw.playerStats.magicalPower.total)), "sba-profile-viewer")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Bag Upgrades", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(this.Iw.thaumaturgyStats.bagUpgradesPurchased)).bT("sba-profile-viewer-text-right")})});
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Unlocked Powers", new Object[0])).bT("sba-profile-viewer-title")});
        Object t = new C06309_zt().bT("sba-profile-viewer-thaumaturgy-powers");
        c06310_zuArray[1] = t;
        c01325_AbArray[1] = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-33-wrapper")).d(c06310_zuArray);
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        c06310_zuArray2[0] = ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Tuning", new Object[0])).bT("sba-profile-viewer-title")});
        C01756_Ii c01756_Ii = (C01756_Ii)new C01756_Ii(C01756_Ii.N02539_a.ABOVE, C01883_LC.b("Default slot", new Object[0]), 1, "-tuning", (Function<Integer, String>)((Function)n -> {
            if (n == 0) {
                return C01883_LC.b("Default slot", new Object[0]);
            }
            return C01883_LC.b("Slot #{0}", n);
        })).bT("sba-profile-viewer-page-tuning");
        c06310_zuArray2[1] = c01756_Ii;
        c01325_AbArray[2] = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-33-wrapper")).d(c06310_zuArray2);
        List<C01325_Ab> list = Arrays.asList(c01325_AbArray);
        ArrayList<Pair<Pair<String, String>, Object>> arrayList = new ArrayList<Pair<Pair<String, String>, Object>>();
        for (Map.Entry<String, Boolean> entry22 : this.Iw.thaumaturgyStats.unlockedPowers.entrySet()) {
            Pair pair;
            C02489_WZ c02489_WZ = entry22.getValue() != false ? C02489_WZ.GREEN : C02489_WZ.RED;
            String object = entry22.getValue() != false ? (Object)((Object)C02489_WZ.GREEN) + "\u2713" : (Object)((Object)C02489_WZ.RED) + "X";
            String string = C05687_oG.bd(entry22.getKey());
            if (!arrayList.isEmpty() && (pair = (Pair)arrayList.get(arrayList.size() - 1)).getB() == null) {
                pair.setB(c02489_WZ + string + "  " + object);
                continue;
            }
            arrayList.add(Pair.of(Pair.of(c02489_WZ + string, c02489_WZ + object), null));
        }
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        Iterator<Map.Entry<String, Boolean>> iterator = new C06309_zt().bT("sba-profile-viewer-text-wrapper-thaumaturgy");
        c06310_zuArray3[0] = iterator;
        entry22 = new C06309_zt().bT("sba-profile-viewer-text-wrapper-thaumaturgy");
        c06310_zuArray3[1] = entry22;
        ((C06310_zu)t).d(c06310_zuArray3);
        for (Pair pair : arrayList) {
            ((C06310_zu)((Object)iterator)).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((String)((Pair)pair.getA()).getA()).bT("sba-profile-viewer-text"), new C01331_Ah((String)((Pair)pair.getA()).getB()).bT("sba-profile-viewer-text-right")})});
            if (pair.getB() == null) continue;
            ((C06310_zu)((Object)entry22)).d(new C06310_zu[]{new C01331_Ah((String)pair.getB()).bT("sba-profile-viewer-text-right")});
        }
        for (C03119_aIS.N04102_D n04102_D : this.Iw.thaumaturgyStats.tuning) {
            c01756_Ii.r(Arrays.asList(((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.RED) + "\u2764").bT("sba-profile-viewer-text-prefix"), new C01331_Ah((Object)((Object)C02489_WZ.RED) + C01883_LC.b("Health", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(C02524_XH.w(n04102_D.health))).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GREEN) + "\u2748").bT("sba-profile-viewer-text-prefix"), new C01331_Ah((Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Defence", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(C02524_XH.w(n04102_D.defense))).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.WHITE) + "\u2726").bT("sba-profile-viewer-text-prefix"), new C01331_Ah((Object)((Object)C02489_WZ.WHITE) + C01883_LC.b("Speed", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(C02524_XH.w(n04102_D.walkSpeed))).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.RED) + "\u2741").bT("sba-profile-viewer-text-prefix"), new C01331_Ah((Object)((Object)C02489_WZ.RED) + C01883_LC.b("Strength", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(C02524_XH.w(n04102_D.strength))).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.DARK_BLUE) + "\u2620").bT("sba-profile-viewer-text-prefix"), new C01331_Ah((Object)((Object)C02489_WZ.DARK_BLUE) + C01883_LC.b("Crit Damage", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(C02524_XH.w(n04102_D.criticalDamage))).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.DARK_BLUE) + "\u2623").bT("sba-profile-viewer-text-prefix"), new C01331_Ah((Object)((Object)C02489_WZ.DARK_BLUE) + C01883_LC.b("Crit Chance", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(C02524_XH.w(n04102_D.criticalChance))).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + "\u2694").bT("sba-profile-viewer-text-prefix"), new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Attack Speed", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(C02524_XH.w(n04102_D.attackSpeed))).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + "\u270e").bT("sba-profile-viewer-text-prefix"), new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Intelligence", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(C02524_XH.w(n04102_D.intelligence))).bT("sba-profile-viewer-text-right")})));
        }
        return list;
    }

    private List<? extends C06310_zu<?>> tN() {
        C03119_aIS.N04104_b n04104_b = this.Iw.bestiaryStats;
        ArrayList arrayList = new ArrayList();
        int n2 = 5;
        Object var4_4 = null;
        if (!n04104_b.entries.isEmpty()) {
            int n3 = n04104_b.entries.keySet().size();
            int n4 = n3 / 5 + (n3 % 5 != 0 ? 1 : 0);
            for (int i = 0; i < n4; ++i) {
                ArrayList arrayList2 = new ArrayList();
                int n5 = 5 * i;
                int n6 = i + 1 == n4 ? n3 : n5 + 5;
                for (int j = n5; j < n6; ++j) {
                    int n7 = j + 1;
                    arrayList2.add(((C01312_AO)new C01312_AO("" + n7).bT("sba-profile-viewer-bestiary-button")).f(() -> this.aq(n7)));
                }
                arrayList.add(i, arrayList2);
            }
            var4_4 = new C01758_Ik(arrayList, n -> this.aq(n * 5 + 1), "-bestiary").bT("sba-profile-viewer-page-navigator");
        }
        long l = 0L;
        long l2 = 0L;
        for (List<C03119_aIS.N04103_a> list : n04104_b.entries.values()) {
            for (C03119_aIS.N04103_a n04103_a : list) {
                l += n04103_a.totalKills;
                l2 += n04103_a.level;
            }
        }
        double d2 = (double)l2 / (double)n04104_b.entries.size();
        double d3 = (double)l / (double)n04104_b.entries.size();
        Pair<String, C06310_zu<?>> pair = this.ar(1);
        String string = pair == null ? C01883_LC.b("No Data Found", new Object[0]) : C01883_LC.b("{0} Entries", pair.getA());
        C06310_zu<?> c06310_zu = pair == null ? null : pair.getB();
        C01325_Ab[] c01325_AbArray = new C01325_Ab[2];
        c01325_AbArray[0] = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-bestiary-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-bestiary-15")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Global Bestiary Stats", new Object[0])).bT("sba-profile-viewer-title")})}), ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-slayer-50")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Bestiary Level", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString((int)n04104_b.totalLevel)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Current Milestone", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString((int)n04104_b.milestone)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Total Entry Kills", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.ax(l)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Average Entry Kills", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.ax(d3)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Average Entry Level", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.ax(d2)).bT("sba-profile-viewer-text-right")})})});
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        this.IO = ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-bestiary-15")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + string).bT("sba-profile-viewer-title")})});
        c06310_zuArray[0] = this.IO;
        this.IP = ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-bestiary-50")).d(c06310_zu);
        c06310_zuArray[1] = this.IP;
        c06310_zuArray[2] = ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-bestiary-15")).d(new C06310_zu[]{var4_4});
        c01325_AbArray[1] = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-bestiary-container")).d(c06310_zuArray);
        return Arrays.asList(c01325_AbArray);
    }

    private void aq(int n) {
        for (C06310_zu<?> object2 : this.IP.getChildren()) {
            object2.rE();
        }
        for (C06310_zu<?> c06310_zu : this.IO.getChildren()) {
            c06310_zu.rE();
        }
        this.IP.Bi();
        this.IO.Bi();
        Pair<String, ? extends C06310_zu<?>> pair = this.ar(n);
        String string = pair == null ? C01883_LC.b("No Data Found", new Object[0]) : C01883_LC.b("{0} Entries", pair.getA());
        C06310_zu c06310_zu = pair == null ? null : (C06310_zu)pair.getB();
        this.IP.y(c06310_zu);
        this.IO.d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + string).bT("sba-profile-viewer-title")})});
        this.IP.Bl();
        this.IO.Bl();
    }

    private Pair<String, ? extends C06310_zu<?>> ar(int n) {
        C03119_aIS.N04104_b n04104_b = this.Iw.bestiaryStats;
        Object t = new C06309_zt().bT("sba-profile-viewer-container-sub-50-scroll");
        ArrayList<String> arrayList = new ArrayList<String>(n04104_b.entries.keySet());
        if (arrayList.isEmpty()) {
            return null;
        }
        if (n < 1) {
            n = 1;
        }
        String string = (String)arrayList.get(n - 1);
        List<C03119_aIS.N04103_a> list = n04104_b.entries.get(string);
        for (int i = 1; i < list.size() + 1; i += 2) {
            ArrayList<C03119_aIS.N04103_a> arrayList2 = new ArrayList<C03119_aIS.N04103_a>();
            arrayList2.add(list.get(i - 1));
            if (i < list.size()) {
                arrayList2.add(list.get(i));
            }
            Object t2 = new C06309_zt().bT("sba-profile-viewer-container-sub-50-sub");
            for (C03119_aIS.N04103_a n04103_a : arrayList2) {
                ((C06310_zu)t2).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-50")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + n04103_a.name).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString((int)n04103_a.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp-50")).d(new C06310_zu[]{new C01754_Ig(n04103_a).bT("sba-profile-viewer-exp-bar")})});
            }
            ((C06310_zu)t).y((C06310_zu<?>)t2);
        }
        return new Pair(string, t);
    }

    private List<? extends C06310_zu<?>> tO() {
        Pair<String, C06310_zu<?>> pair;
        C03119_aIS.N04117_o n04117_o = this.Iw.levelingStats;
        ArrayList arrayList = new ArrayList();
        int n2 = 11;
        int n3 = 5;
        Object var5_5 = null;
        if (!n04117_o.tasks.isEmpty()) {
            int n4 = n04117_o.tasks.size() / n2 + (n04117_o.tasks.size() % n2 != 0 ? 1 : 0);
            int n5 = n4 / 5 + (n4 % 5 != 0 ? 1 : 0);
            for (int i = 0; i < n5; ++i) {
                ArrayList arrayList2 = new ArrayList();
                int n6 = 5 * i;
                int n7 = i + 1 == n5 ? n4 : n6 + 5;
                for (int j = n6; j < n7; ++j) {
                    int n8 = j + 1;
                    arrayList2.add(((C01312_AO)new C01312_AO("" + n8).bT("sba-profile-viewer-bestiary-button")).f(() -> this.as(n8)));
                }
                arrayList.add(i, arrayList2);
            }
            var5_5 = new C01758_Ik(arrayList, n -> this.as(n * 5 + 1), "-bestiary").bT("sba-profile-viewer-page-navigator");
        }
        String string = (pair = this.at(1)) == null ? C01883_LC.b("No Data Found", new Object[0]) : C01883_LC.b("Leveling Tasks {0}", pair.getA());
        C06310_zu<?> c06310_zu = pair == null ? null : pair.getB();
        C01325_Ab[] c01325_AbArray = new C01325_Ab[2];
        c01325_AbArray[0] = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-bestiary-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-bestiary-15")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Global Level Stats", new Object[0])).bT("sba-profile-viewer-title")})}), ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-slayer-50")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Skyblock Level", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString((int)n04117_o.totalLevel)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01754_Ig(this.Iw.levelingStats).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Total Experience", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString((int)n04117_o.totalExperience)).bT("sba-profile-viewer-text-right")})})});
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        this.IQ = ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-bestiary-15")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + string).bT("sba-profile-viewer-title")})});
        c06310_zuArray[0] = this.IQ;
        this.IR = ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-slayer-50")).y(c06310_zu);
        c06310_zuArray[1] = this.IR;
        c06310_zuArray[2] = ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-bestiary-15")).d(new C06310_zu[]{var5_5});
        c01325_AbArray[1] = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-bestiary-container")).d(c06310_zuArray);
        return Arrays.asList(c01325_AbArray);
    }

    private void as(int n) {
        for (C06310_zu<?> object2 : this.IR.getChildren()) {
            object2.rE();
        }
        for (C06310_zu<?> c06310_zu : this.IQ.getChildren()) {
            c06310_zu.rE();
        }
        this.IR.Bi();
        this.IQ.Bi();
        Pair<String, ? extends C06310_zu<?>> pair = this.at(n);
        String string = pair == null ? C01883_LC.b("No Data Found", new Object[0]) : C01883_LC.b("Leveling Tasks {0}", pair.getA());
        C06310_zu c06310_zu = pair == null ? null : (C06310_zu)pair.getB();
        this.IR.y(c06310_zu);
        this.IQ.d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + string).bT("sba-profile-viewer-title")})});
        this.IR.Bl();
        this.IQ.Bl();
    }

    private Pair<String, ? extends C06310_zu<?>> at(int n) {
        C03119_aIS.N04117_o n04117_o = this.Iw.levelingStats;
        Object t = new C06309_zt().bT("sba-profile-viewer-container-sub-50");
        LinkedHashMap<String, Long> linkedHashMap = n04117_o.tasks;
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<String>(linkedHashMap.keySet());
        int n2 = 11;
        int n3 = linkedHashMap.size() / n2 + (linkedHashMap.size() % n2 != 0 ? 1 : 0);
        int n4 = n2 * (n - 1);
        int n5 = n == n3 ? linkedHashMap.size() : n4 + n2;
        for (int i = n4; i < n5; ++i) {
            String string = (String)arrayList.get(i);
            long l = linkedHashMap.get(string);
            String string2 = C07015_bv.aJ(l == -1L ? 0L : l);
            ((C06310_zu)t).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + string).bT("sba-profile-viewer-text"), new C01331_Ah(string2).bT("sba-profile-viewer-text-right")})});
        }
        return new Pair("(" + n + "/" + n3 + ")", t);
    }

    private void tP() {
        boolean bl;
        boolean bl2 = bl = !this.Iw.missingData.isEmpty();
        if (bl) {
            StringBuilder stringBuilder = new StringBuilder((Object)((Object)C02489_WZ.RED) + C01883_LC.b("Missing Data:", new Object[0]));
            block12: for (String string : this.Iw.missingData) {
                stringBuilder.append("\n").append((Object)C02489_WZ.RED).append("- ");
                switch (string) {
                    case "SKILLS": {
                        stringBuilder.append(C01883_LC.b("Skills", new Object[0]));
                        continue block12;
                    }
                    case "COLLECTIONS": {
                        stringBuilder.append(C01883_LC.b("Collections", new Object[0]));
                        continue block12;
                    }
                    case "BANKING": {
                        stringBuilder.append(C01883_LC.b("Banking", new Object[0]));
                        continue block12;
                    }
                    case "INVENTORY": {
                        stringBuilder.append(C01883_LC.b("Inventory", new Object[0]));
                        continue block12;
                    }
                }
                stringBuilder.append(C01883_LC.b("Unknown", new Object[0]));
            }
            if (this.Ir != null && this.Ir.getChildren().size() >= 2 && this.Ir.getChildren().get(1) instanceof C01730_II) {
                ((C01730_II)this.Ir.getChildren().get(1)).cA((Object)((Object)C02489_WZ.RED) + C01883_LC.b("This user has disabled some API features in their Skyblock profiles.{0}Information might be inaccurate or limited.", "\n" + (Object)((Object)C02489_WZ.RED)) + "\n\n" + stringBuilder);
                this.Ir.bj(false);
            }
        } else {
            this.Ir.bj(true);
        }
        this.Ip.Bl();
    }

    @NotNull
    public static C02444_Vh a(C02425_VO c02425_VO) {
        Object object;
        Object object2;
        int n;
        if ((c02425_VO = c02425_VO.adA()).m("id", 2)) {
            n = c02425_VO.getShort("id");
            short s = c02425_VO.m("Damage", 2) ? c02425_VO.getShort("Damage") : (short)0;
            if (n == 141) {
                n = 391;
            }
            if (n == 373 && C05125_db.getInstance().fr().is1_12()) {
                s = 0;
                c02425_VO.setShort("Damage", (short)0);
            }
            c02425_VO.eo("id");
            object2 = C05125_db.minecraft.UX().cO(n);
            object = "null";
            if (object2 != null) {
                object = C05125_db.getInstance().fr().is1_14AndUp() ? "minecraft:" + C06994_ba.idToNewName(n, s) : C05125_db.minecraft.UX().cN(object2.aaq());
            }
            c02425_VO.setString("id", (String)object);
        }
        if ((n = (int)(c02425_VO.m("tag", 10) ? 1 : 0)) != 0 && C05125_db.getInstance().fr().is1_12AndUp()) {
            C02425_VO c02425_VO2 = c02425_VO.en("tag");
            object2 = c02425_VO2.em("ench");
            if (object2 != null && object2.adB() == 0) {
                object = C05125_db.jd.dX("{Enchantments:[{lvl:1s,id:\"minecraft:protection\"}]}");
                c02425_VO2.eo("ench");
                c02425_VO2.a(C05125_db.getInstance().fr().is1_16AndUp() ? "Enchantments" : "ench", object.em("Enchantments"));
            } else if (object2 != null) {
                C03207_aKA.b((C02426_VP)object2);
                if (C05125_db.getInstance().fr().is1_16AndUp()) {
                    c02425_VO2.eo("ench");
                    c02425_VO2.a("Enchantments", (C02426_VP)object2);
                }
            }
        }
        if (C05125_db.getInstance().fr().is1_14AndUp() && n != 0) {
            C02425_VO c02425_VO3 = c02425_VO.en("tag");
            if (c02425_VO3.m("display", 10)) {
                object2 = c02425_VO3.en("display");
                if (object2.m("Name", 8)) {
                    object = object2.getString("Name");
                    if (((String)object).isEmpty()) {
                        if (C05125_db.getInstance().fr().is1_21_5AndUp()) {
                            object2.a("Name", C05125_db.jd.dX("{\"text\":\"\"}"));
                        } else {
                            object2.setString("Name", C05687_oG.bc(""));
                        }
                    } else {
                        try {
                            C05125_db.iR.fromJson((String)object, JsonObject.class);
                        }
                        catch (Exception exception) {
                            String string = C05687_oG.bc((String)object);
                            if (C05125_db.getInstance().fr().is1_21_5AndUp()) {
                                object2.a("Name", C05125_db.jd.dX(string));
                            }
                            object2.setString("Name", string);
                        }
                    }
                }
                if (object2.m("Lore", 9)) {
                    object = object2.n("Lore", 8);
                    int n2 = object.adB();
                    for (int i = 0; i < n2; ++i) {
                        String string = object.cZ(i);
                        if (string.isEmpty()) {
                            if (C05125_db.getInstance().fr().is1_21_5AndUp()) {
                                object.a(i, C05125_db.jd.dX("{\"text\":\"\"}"));
                                continue;
                            }
                            object.f(i, C05687_oG.bc(""));
                            continue;
                        }
                        try {
                            C05125_db.iR.fromJson(string, JsonObject.class);
                            continue;
                        }
                        catch (Exception exception) {
                            String string2 = C05687_oG.bc(string);
                            if (C05125_db.getInstance().fr().is1_21_5AndUp()) {
                                object.a(i, C05125_db.jd.dX(string2));
                                continue;
                            }
                            object.f(i, string2);
                        }
                    }
                }
            }
            if (C05125_db.getInstance().fr().is1_16AndUp() && c02425_VO3.m("SkullOwner", 10) && (object2 = c02425_VO3.en("SkullOwner")).m("Id", 8)) {
                object = object2.getString("Id");
                int[] nArray = C04610_asq.ka((String)object);
                object2.b("Id", nArray);
            }
        }
        return C05125_db.minecraft.UX().a(c02425_VO);
    }

    private static String bc(String string) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("text", (JsonElement)new JsonPrimitive(string));
        return jsonObject.toString();
    }

    @VisibleForTesting
    public static String au(int n) {
        if (n < 0 || n > 30) {
            return Integer.toString(n);
        }
        return C06993_bZ.iD(n);
    }

    private static String bd(String string) {
        if (string == null) {
            return "None";
        }
        return WordUtils.capitalizeFully((String)string.replace('_', ' '));
    }

    private void a(N07065_c n07065_c, boolean bl) {
        if (n07065_c != N07065_c.LOADING && (this.Iw == null || !bl && this.Is == n07065_c)) {
            return;
        }
        this.Is = n07065_c;
        List<Object> list = n07065_c.elementProvider == null ? Collections.emptyList() : n07065_c.elementProvider.getElements(this);
        for (C06310_zu<?> c06310_zu : this.AP.getChildren()) {
            c06310_zu.rE();
        }
        this.AP.Bi();
        this.AP.l(list);
        for (C06310_zu c06310_zu : list) {
            c06310_zu.k(this);
        }
        this.Io.Bl();
    }

    @Override
    public void tick() {
        super.tick();
        if (this.IE != -1L && this.ID != null && System.currentTimeMillis() - this.IE > 400L) {
            this.tQ();
            this.IE = -1L;
        }
        if (this.IA != -1L && this.Iz != null && System.currentTimeMillis() - this.IA > 750L) {
            String string = this.Iz;
            if (string.length() > 1 && !string.equals(this.Ix)) {
                this.Ix = string;
                if (this.Iq != null) {
                    this.Iq.b((T[])new String[0]);
                    this.Iq.i("");
                }
                this.a(N07065_c.LOADING, true);
                this.profiles = null;
                this.Iw = null;
                C05125_db.jp.l(() -> {
                    UUID uUID;
                    Optional<Pair<String, UUID>> optional = C07010_bq.mz(string);
                    if (!optional.isPresent()) {
                        C05125_db.minecraft.q(() -> this.a(N07065_c.NO_DATA, true));
                        return;
                    }
                    this.Iy = uUID = optional.get().getB();
                    C05125_db.getInstance().fo().l(uUID, string);
                    this.a(uUID, null, this.Io);
                });
            }
            this.IA = -1L;
        }
    }

    private void tQ() {
        if (this.ID == null) {
            return;
        }
        if (this.IB != null || this.IC != null) {
            String string = this.ID.toLowerCase(Locale.ROOT);
            if (this.IB != null) {
                for (Pair<String, C01760_Im> pair : this.IB) {
                    if (pair.getB() == null) continue;
                    pair.getB().cy(!pair.getA().toLowerCase(Locale.ROOT).contains(string));
                }
            }
            if (this.IC != null) {
                for (Pair<String, C01760_Im> pair : this.IC) {
                    if (pair.getB() == null) continue;
                    pair.getB().cy(!pair.getA().toLowerCase(Locale.ROOT).contains(string));
                }
            }
        }
    }

    private Optional<C04039_aiB.N05161_b> a(UUID uUID, UUID uUID2) {
        C04039_aiB c04039_aiB = (C04039_aiB)Im.getIfPresent((Object)uUID);
        if (c04039_aiB != null) {
            if (!c04039_aiB.success) {
                return Optional.empty();
            }
            return Optional.ofNullable(c04039_aiB.members.getOrDefault(uUID2.toString().replace("-", ""), null));
        }
        Boolean bl = (Boolean)this.In.getIfPresent((Object)uUID);
        if (bl != null && bl.booleanValue()) {
            return Optional.empty();
        }
        this.In.put((Object)uUID, (Object)true);
        C05125_db.jp.l(() -> {
            C05687_oG.b(uUID, uUID2);
            C05125_db.jp.b(() -> this.a(this.Is, true), 0L);
        });
        return Optional.empty();
    }

    public static Optional<C04039_aiB.N05161_b> b(UUID uUID, UUID uUID3) {
        C04039_aiB c04039_aiB = (C04039_aiB)Im.get((Object)uUID, uUID2 -> {
            C04038_aiA c04038_aiA = new C04038_aiA(uUID);
            String string2 = C05125_db.iR.toJson((Object)c04038_aiA);
            LOGGER.debug("Checking Skyblock museum request : '" + string2 + "'");
            String string3 = C05125_db.getInstance().getWrapper().getHypixelData(string2);
            LOGGER.debug("Checking Skyblock museum response : '" + string3 + "'");
            C04039_aiB c04039_aiB = (C04039_aiB)C05125_db.iR.fromJson(string3, C04039_aiB.class);
            c04039_aiB.members.forEach((string, n05161_b) -> {
                n05161_b.skyhelperMuseumNw = C04083_ait.bgY.a((JsonElement)C05125_db.iR.toJsonTree((Object)n05161_b), (C03584_aRf)C05687_oG.Il).cYY;
                n05161_b.averageMuseumNw = C04083_ait.bgZ.a((JsonElement)C05125_db.iR.toJsonTree((Object)n05161_b), (C03584_aRf)C05687_oG.Il).cYY;
                n05161_b.binMuseumNw = C04083_ait.bha.a((JsonElement)C05125_db.iR.toJsonTree((Object)n05161_b), (C03584_aRf)C05687_oG.Il).cYY;
            });
            return c04039_aiB;
        });
        if (c04039_aiB == null || !c04039_aiB.success) {
            LOGGER.warn("Failed to fetch Skyblock museum info");
            return Optional.empty();
        }
        return Optional.ofNullable(c04039_aiB.members.getOrDefault(uUID3.toString().replace("-", ""), null));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static C04098_ajH tR() {
        InputStream inputStream = C07072_x.getResourceAsStream(Ij);
        if (inputStream == null) {
            LOGGER.error("Unable to load the skyblock museum data file!");
            return new C04098_ajH();
        }
        try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
            C04098_ajH c04098_ajH = (C04098_ajH)C05125_db.iR.fromJson((Reader)bufferedReader, C04098_ajH.class);
            return c04098_ajH;
        }
        catch (Exception exception) {
            LOGGER.error("An error occurred while trying to load the skyblock museum data file!", (Throwable)exception);
            return new C04098_ajH();
        }
    }

    private /* synthetic */ Boolean a(N07064_b n07064_b) {
        return this.Iu.equals((Object)n07064_b);
    }

    private /* synthetic */ void b(N07064_b n07064_b) {
        if (this.Iu == n07064_b) {
            return;
        }
        this.Iu = n07064_b;
        this.Iv = 0;
        this.a(this.Is, true);
    }

    private static enum N07064_b {
        WEAPONS(C01883_LC.cW("Weapons"), C02449_Vm.DIAMOND_SWORD),
        ARMOR(C01883_LC.cW("Armor"), C02449_Vm.DIAMOND_CHESTPLATE),
        RARITIES(C01883_LC.cW("Rarities"), C04610_asq.i(null, UUID.randomUUID().toString(), "86addbd5dedad40999473be4a7f48f6236a79a0dce971b5dbd7372014ae394d")),
        SPECIAL(C01883_LC.cW("Special"), C02449_Vm.CAKE);

        private final String displayName;
        private final C02444_Vh itemStack;

        private N07064_b(String string2, C02449_Vm c02449_Vm) {
            this.displayName = string2;
            this.itemStack = C05125_db.minecraft.UX().b(c02449_Vm);
        }

        private N07064_b(String string2, C02444_Vh c02444_Vh) {
            this.displayName = string2;
            this.itemStack = c02444_Vh;
        }

        public String getDisplayName() {
            return C01883_LC.translate(this.displayName, new Object[0]);
        }

        public C02444_Vh getIcon() {
            return this.itemStack;
        }

        public List<String> getItemsInCategory() {
            switch (this) {
                case WEAPONS: {
                    return Ik.weapons;
                }
                case ARMOR: {
                    return Ik.armor;
                }
                case RARITIES: {
                    return Ik.rarities;
                }
                case SPECIAL: {
                    return Ik.special;
                }
            }
            return new ArrayList<String>();
        }
    }

    private static interface N07063_a {
        public List<? extends C06310_zu<?>> getElements(C05687_oG var1);
    }

    private static enum N07065_c {
        LOADING(c05687_oG -> C05687_oG.q(c05687_oG)),
        NO_DATA(c05687_oG -> C05687_oG.p(c05687_oG)),
        PLAYER_STATS(c05687_oG -> C05687_oG.o(c05687_oG)),
        LEVEL_STATS(c05687_oG -> C05687_oG.n(c05687_oG)),
        SLAYER_STATS(c05687_oG -> C05687_oG.m(c05687_oG)),
        HOTM_STATS(c05687_oG -> C05687_oG.l(c05687_oG)),
        DUNGEON_STATS(c05687_oG -> C05687_oG.k(c05687_oG)),
        OVERALL_STATS(c05687_oG -> C05687_oG.j(c05687_oG)),
        INVENTORY_VIEW(c05687_oG -> C05687_oG.i(c05687_oG)),
        COLLECTION_INFO(c05687_oG -> C05687_oG.h(c05687_oG)),
        PETS(c05687_oG -> C05687_oG.g(c05687_oG)),
        NO_PETS(c05687_oG -> C05687_oG.f(c05687_oG)),
        BINGO(c05687_oG -> C05687_oG.e(c05687_oG)),
        MUSEUM(c05687_oG -> C05687_oG.d(c05687_oG)),
        CRIMSON_ISLE(c05687_oG -> C05760_pa.b(c05687_oG.Iw)),
        THAUMATURGY(c05687_oG -> C05687_oG.c(c05687_oG)),
        BESTIARY(c05687_oG -> C05687_oG.b(c05687_oG));

        private final N07063_a elementProvider;

        private N07065_c(N07063_a n07063_a) {
            this.elementProvider = n07063_a;
        }
    }
}

