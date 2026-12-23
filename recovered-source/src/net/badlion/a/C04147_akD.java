/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02380_UW;
import net.badlion.a.C02381_UX;
import net.badlion.a.C02417_VG;
import net.badlion.a.C02419_VI;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02464_WA;
import net.badlion.a.C02469_WF;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02513_Wx;
import net.badlion.a.C02514_Wy;
import net.badlion.a.C02515_Wz;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02790_aCH;
import net.badlion.a.C02791_aCI;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03117_aIQ;
import net.badlion.a.C03118_aIR;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04145_akB;
import net.badlion.a.C04146_akC;
import net.badlion.a.C04148_akE;
import net.badlion.a.C04149_akF;
import net.badlion.a.C04151_akH;
import net.badlion.a.C04157_akN;
import net.badlion.a.C04166_akW;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04171_akb;
import net.badlion.a.C04172_akc;
import net.badlion.a.C04175_akf;
import net.badlion.a.C04198_alB;
import net.badlion.a.C04202_alF;
import net.badlion.a.C04204_alH;
import net.badlion.a.C04233_alk;
import net.badlion.a.C04246_alx;
import net.badlion.a.C04279_amd;
import net.badlion.a.C04600_asg;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05244_fo;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06454_h;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07010_bq;
import net.badlion.clientcommon.util.C07034_ci;
import net.badlion.clientcommon.util.C07045_ct;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;

public class C04147_akD
extends C04054_aiQ {
    private static final Logger LOGGER = LogManager.getLogger(C04147_akD.class);
    private static final Pattern brV = Pattern.compile("^.+(Healer|Tank|Mage|Archer|Berserk) Milestone .+([\u2776-\u277f]).+?([0-9,.]+)\u00a7");
    private static final Pattern brW = Pattern.compile("\u00a77([0-9]+)/([0-9]+) Secrets");
    private static final Pattern brX = Pattern.compile("^(?:\u00a7.)*\\[(?<classLetter>.)] (?<name>[\\w\u00a7]+) (?:\u00a7.)*?\u00a7(?<healthColor>.)(?<health>[\\w]+)(\u00a7r)?(?:\u00a7c\u2764)?(\u00a7r)?");
    private static final Pattern brY = Pattern.compile("Team Deaths: (?<deaths>\\d+)");
    private static final Pattern brZ = Pattern.compile(". Livid ([0-9.]+[kKM]?)\u2764 .");
    private static final Pattern bsa = Pattern.compile("The Catacombs\\s(\\w+)$");
    private static final Pattern bsb = Pattern.compile("Puzzles: \\((?<count>\\d+)\\)");
    private static final Pattern bsc = Pattern.compile("(?<puzzle>.+): \\[\u2716].*");
    private static final Pattern bsd = Pattern.compile("(?<puzzle>.+): \\[\u2714]");
    private static final Pattern bse = Pattern.compile("(?<puzzle>.+): \\[\u2726]");
    public static final Pattern bsf = Pattern.compile("(.*?) opened a WITHER door!");
    public static final Pattern bsg = Pattern.compile("PUZZLE FAIL! (.*?)\\W");
    public static final Pattern bsh = Pattern.compile(".*Oruo the Omniscient: (.*?) chose the wrong answer!.*");
    private static final Pattern bsi = Pattern.compile("A (Wither|Blood) Key was picked up!");
    private static final Pattern bsj = Pattern.compile("(\\[[\\w\\+]+\\] )?\\w+ has obtained (Wither|Blood) Key!");
    private static final Map<Integer, String> bsk = new HashMap<Integer, String>();
    private static final Map<Integer, C02489_WZ> bsl = new HashMap<Integer, C02489_WZ>();
    public static final ConcurrentHashMap<Long, C02541_XY> bsm = new ConcurrentHashMap();
    private static final C02797_aCO brp = new C02797_aCO(-65536);
    private static final C02797_aCO brq = new C02797_aCO(-16711936);
    private final List<C04198_alB> bsn = new ArrayList<C04198_alB>();
    private String bso;
    private C04148_akE bsp;
    private final Map<String, C04149_akF> bsq = new HashMap<String, C04149_akF>();
    private int bsr = -1;
    private int bss;
    private int bst;
    private int bsu;
    private int bsv;
    private int bsw;
    private int bsx;
    private int totalSecrets;
    private double bsy;
    private double bsz;
    private int deaths;
    private int bsA;
    private int bsB;
    private C04246_alx bsC = null;
    private final C04166_akW bsD = new C04166_akW();
    private C04146_akC bsE;
    private boolean bsF;
    private long bsG = -1L;
    private long bsH = -1L;
    private long bsI = -1L;
    private long bsJ = -1L;
    private int witherDoorsOpened = 0;
    private long bsK = 0L;
    private long bsL = 0L;
    private int bsM = 0;
    private int puzzleFails = 0;
    private int bsN = 0;
    private int bsO = 0;
    private double coinsSpent = 0.0;
    private boolean bsP = false;
    private long bsQ = 0L;
    private long bsR = 0L;
    private boolean bsS = false;
    private long bsT = -1L;
    private boolean bsU = false;
    private boolean bsV;
    public boolean bsW = false;
    public final C04157_akN bsX = new C04157_akN();
    private C02374_UQ bsY = null;
    private C02797_aCO bsZ = null;
    private String bta = null;
    private boolean btb = false;
    private Vector3d btc = null;
    private int btd = 0;
    private int bte = 0;
    private String btf = null;
    private boolean btg;
    @C04045_aiH
    private final C04170_aka.N05315_a bth = new C04170_aka.N05315_a().aHX().b(Pattern.compile("Party Finder > ([a-zA-Z_0-9]+) joined the dungeon group! \\([a-zA-Z]+ Level [0-9]+\\)")).a(() -> C04054_aiQ.getSkyblockAddons().dungeonPartyMembersStats.isTrue()).a((C04171_akb c04171_akb, Matcher matcher) -> {
        if (c04171_akb.bqA.startsWith("Party Finder")) {
            String string = matcher.group(1);
            String[] stringArray = c04171_akb.qE.ajr().split(" ");
            this.G(string, stringArray.length > 3 ? stringArray[3] : null);
        }
    });
    @C04045_aiH
    private final C04170_aka.N05315_a bti = new C04170_aka.N05315_a().aHX().b(Pattern.compile(" \u2763 (?<revivedPlayer>\\w+) was revived(?: by (?<reviver>\\w+))*!")).a(C04172_akc.bqF).a((C04171_akb c04171_akb, Matcher matcher) -> {
        String string = matcher.group("revivedPlayer");
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        C02374_UQ c02374_UQ = c02599_Yd.eU(string);
        if (c02374_UQ == C05125_db.minecraft.UQ()) {
            this.bsR = System.currentTimeMillis();
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.itemPickupLog.isTrue()) {
            C04083_ait.bhc.aFU();
        }
    });
    @C04045_aiH
    private final C04170_aka.N05315_a btj = new C04170_aka.N05315_a().aHX().a(C04175_akf.EQUALS, "That chest is locked!").a((C04171_akb c04171_akb, Matcher matcher) -> C04279_amd.aMs());

    @C04045_aiH
    private void f(C05165_eO c05165_eO) {
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        if (C04617_asx.isInDungeon()) {
            Object object;
            C04146_akC c04146_akC;
            Object object2;
            Object object3;
            Object object4;
            C02555_Xm c02555_Xm = c05165_eO.kE();
            String string = c02555_Xm.ajr();
            String string2 = c02555_Xm.ajp();
            Matcher matcher = bsf.matcher(string2);
            if (string.contains("\u00a78\u00a7lWITHER") && matcher.matches()) {
                object4 = C05125_db.minecraft.kA().eU(matcher.group(1));
                this.i((C02374_UQ)object4);
            }
            object4 = bsg.matcher(string2);
            boolean bl = ((Matcher)object4).matches();
            if (string.contains("\u00a7c\u00a7lPUZZLE FAIL!") && bl) {
                object3 = C05125_db.minecraft.kA().eU(((Matcher)object4).group(1));
                this.j((C02374_UQ)object3);
            } else if (string2.startsWith("[STATUE] Oruo the Omniscient:") && string2.contains("I shall never forget this moment of misrememberance") && ((Matcher)(object3 = bsh.matcher(string2))).matches()) {
                object2 = C05125_db.minecraft.kA().eU(((Matcher)object3).group(1));
                this.j((C02374_UQ)object2);
            }
            if (string.contains("\u00a7lBLOOD DOOR") && string2.equals("The BLOOD DOOR has been opened!")) {
                this.aIZ();
            }
            if (string2.equals("[BOSS] The Watcher: That will be enough for now.")) {
                this.aJB().ifPresent(C04246_alx::aKX);
            }
            if (((Matcher)(object3 = bsi.matcher(string2))).matches()) {
                this.aJa();
            }
            if (((Matcher)(object3 = bsj.matcher(string2))).matches()) {
                this.aJa();
            }
            if (((String)(object2 = C02489_WZ.getTextWithoutFormattingCodes(string2))).trim().equals("> EXTRA STATS <")) {
                this.aJB().ifPresent(C04246_alx::aKZ);
            }
            if (((String)object2).trim().equals("[NPC] Mort: Here, I found this map when I first entered the dungeon.")) {
                this.aJB().ifPresent(C04246_alx::aLe);
            }
            if (string2.toLowerCase(Locale.ROOT).startsWith("[BOSS] The Watcher: You have proven yourself. You may pass.".toLowerCase(Locale.ROOT))) {
                this.J(System.currentTimeMillis());
            }
            if ((c04146_akC = this.aJf()) != null) {
                object = c04146_akC.getBossRoomEnterMessage().toLowerCase(Locale.ROOT);
                if (!((String)object).isEmpty() && C02489_WZ.getTextWithoutFormattingCodes(string2).toLowerCase(Locale.ROOT).startsWith((String)object)) {
                    this.aJj();
                } else {
                    List<String> list = c04146_akC.getBossCompletedMessage();
                    if (this.aJz() && c04146_akC.getMasterBossCompletedMessage() != null) {
                        list = c04146_akC.getMasterBossCompletedMessage();
                    }
                    for (String string3 : list) {
                        if (string3.isEmpty()) continue;
                        String string4 = C02489_WZ.getTextWithoutFormattingCodes(string2).toLowerCase(Locale.ROOT);
                        if (string4.startsWith("[boss] ")) {
                            if (!string4.contains(string3.toLowerCase(Locale.ROOT))) continue;
                            this.aJl();
                            break;
                        }
                        if (!string4.startsWith(string3.toLowerCase(Locale.ROOT)) && (!string4.startsWith("[crowd]") || !string4.contains(string3.toLowerCase(Locale.ROOT)))) continue;
                        this.aJl();
                        break;
                    }
                }
            }
            if (c04083_ait.showDungeonMilestoneDisplay.isTrue() && (object = this.ht(string)) != null) {
                this.a((C04148_akE)object);
            }
        }
    }

    @C04049_aiL(aDU=5)
    private void tick() {
        Object object;
        boolean bl;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C03255_aKw.N04287_b n04287_b = C05125_db.getInstance().getActiveModProfile().getHypixelDetector().bEc();
        boolean bl2 = bl = this.bsE != null;
        if (bl && this.bsC == null) {
            this.bsC = new C04246_alx(this.bsE, true);
            if (n04287_b != null && "SKYBLOCK".equals(n04287_b.bEl())) {
                this.btf = n04287_b.getServer();
                object = new C02790_aCH(n04287_b.getServer());
                C06454_h.g("BETTERMAP_JOINED_SERVER", object);
            }
        }
        if (bl && n04287_b != null && !Objects.equals(this.btf, n04287_b.getServer())) {
            this.btf = n04287_b.getServer();
            if ("SKYBLOCK".equals(n04287_b.bEl())) {
                object = new C02790_aCH(n04287_b.getServer());
                C06454_h.g("BETTERMAP_JOINED_SERVER", object);
            } else {
                object = new C02791_aCI();
                C06454_h.g("BETTERMAP_LEFT_SERVER", object);
            }
        }
        if (!bl && this.bsC != null) {
            this.bsC.destroy();
            this.bsC = null;
            this.btf = null;
            object = new C02791_aCI();
            C06454_h.g("BETTERMAP_LEFT_SERVER", object);
        }
        boolean bl3 = false;
        if (c02374_UQ != null) {
            String string;
            int n;
            boolean bl4 = false;
            Object object2 = c02374_UQ.Zc().agk().iterator();
            while (object2.hasNext()) {
                String string2 = object2.next();
                if (!string2.contains("livid")) continue;
                bl4 = true;
                break;
            }
            this.btb = bl4;
            if (bl4 && (n = (object2 = c02374_UQ.kA().k(C05125_db.minecraft.Vs().T(5, 108, 30))).amh()) != -1 && (string = bsk.get(n)) != null) {
                string = string + " Livid";
                boolean bl5 = false;
                for (String object3 : c02374_UQ.Zc().agk()) {
                    if (!object3.contains("(M5)")) continue;
                    bl5 = true;
                    break;
                }
                for (C02374_UQ c02374_UQ2 : c02374_UQ.kA().anh()) {
                    if (!c02374_UQ2.getName().equals(string)) continue;
                    C02489_WZ c02489_WZ = bsl.get(n);
                    this.bsY = c02374_UQ2;
                    this.bsZ = c02489_WZ.getModColor().brl();
                    this.bsZ.dL(1.0f);
                    C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
                    if (c04083_ait.lividTrackerOverwriteColor.isTrue()) {
                        this.bsZ = c04083_ait.lividTrackerOverwriteColorColor;
                    }
                    this.bta = bl5 ? "600M" : "7M";
                    bl3 = true;
                    List<C02367_UJ> list = c02374_UQ.kA().e(c02374_UQ2.lO() - 1.0, c02374_UQ2.lP() - 1.0, c02374_UQ2.lQ() - 1.0, c02374_UQ2.lO() + 1.0, c02374_UQ2.lP() + 3.0, c02374_UQ2.lQ() + 1.0);
                    if (list.isEmpty() && this.btc != null) {
                        list = c02374_UQ.kA().e(this.btc.x - 5.0, this.btc.y - 5.0, this.btc.z - 5.0, this.btc.x + 5.0, this.btc.y + 5.0, this.btc.z + 5.0);
                    }
                    for (C02367_UJ c02367_UJ : list) {
                        Matcher matcher;
                        String string2;
                        if (!c02367_UJ.WP() || !c02367_UJ.WQ() || !(string2 = c02367_UJ.WR()).contains("Livid") || !string2.startsWith(c02489_WZ.toString()) || !(matcher = brZ.matcher(C02489_WZ.getTextWithoutFormattingCodes(string2))).matches()) continue;
                        this.bta = matcher.group(1);
                        if (this.bta.equals("0")) continue;
                        this.btc = new Vector3d(c02367_UJ.lO(), c02367_UJ.lP(), c02367_UJ.lQ());
                    }
                    break;
                }
            }
        } else {
            this.btb = false;
        }
        if (!bl3) {
            this.bsY = null;
            this.bsZ = null;
        }
        this.aJB().ifPresent(C04246_alx::aKL);
    }

    @C04045_aiH
    private void h(C05223_fT c05223_fT) {
        this.aJB().ifPresent(C04246_alx::KO);
    }

    @C04045_aiH
    private void b(C05244_fo c05244_fo) {
        if (c05244_fo.lb() && this.bsC != null) {
            this.bsC.destroy();
            this.bsC = null;
        }
        C04279_amd.d(c05244_fo);
    }

    @C04045_aiH
    private void i(C05223_fT c05223_fT) {
        C02515_Wz c02515_Wz;
        C02514_Wy c02514_Wy;
        boolean bl;
        if (!C04617_asx.isInDungeon()) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        boolean bl2 = bl = C05125_db.getInstance().fr().ordinal() >= C02749_aBT.v1_14.ordinal();
        if (c02374_UQ != null && (c02514_Wy = (c02515_Wz = c02374_UQ.Zc()).dr(1)) != null) {
            List<C02513_Wx> list = c02515_Wz.a(c02514_Wy);
            for (C02513_Wx c02513_Wx : list) {
                C02464_WA c02464_WA;
                String string;
                String string2 = c02513_Wx.getPlayerName();
                if (string2 == null || string2.startsWith("#") || !(string = C02489_WZ.getTextWithoutFormattingCodes((c02464_WA = c02515_Wz.eq(string2)) == null ? string2 : c02464_WA.bd(bl ? "" : c02513_Wx.agi()))).contains("Time Elapsed: ")) continue;
                this.hv(string);
            }
        }
    }

    public int aIF() {
        return this.bsY == null ? -1 : this.bsY.WC();
    }

    public int aIG() {
        return this.bsZ == null ? -1 : this.bsZ.brd() & 0xFFFFFF;
    }

    public String aIH() {
        return this.bta;
    }

    public boolean aII() {
        return this.btb;
    }

    public void aIJ() {
        this.bsG = -1L;
        this.bsH = -1L;
        this.bsI = -1L;
        this.bsJ = -1L;
        this.bsT = -1L;
        this.bsS = false;
        this.witherDoorsOpened = 0;
        this.bsU = false;
        if (this.bsK > 0L && this.bsE != null) {
            C04151_akH.N05290_a n05290_a = C04600_asg.aRU().aRP().a(this.bsE);
            n05290_a.K(n05290_a.aJN() + this.bsK);
            C04083_ait.bhr.save();
            if (C04600_asg.bat()) {
                C04151_akH.N05290_a n05290_a2 = C04600_asg.aRU().fJ(true).a(this.bsE);
                n05290_a2.K(n05290_a2.aJN() + this.bsK);
            }
        }
        this.bsE = null;
        this.bsF = false;
        this.bsK = 0L;
        this.bsL = 0L;
        this.bsM = 0;
        this.puzzleFails = 0;
        this.bsN = 0;
        this.bsO = 0;
        this.bsn.clear();
        this.coinsSpent = 0.0;
        this.bsw = 0;
        this.bsx = 0;
        this.totalSecrets = 0;
        this.bsy = 0.0;
        this.bsz = 0.0;
        this.bst = 0;
        this.bsu = 0;
        this.bsv = 0;
        this.btd = 0;
        this.bsW = false;
        this.bte = 0;
        C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aDj().aXn();
        this.aEP();
    }

    public void aEP() {
        this.bsp = null;
        this.bsq.clear();
        this.deaths = 0;
        this.bsA = 0;
        this.bsB = 0;
        this.bte = 0;
        C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCO().aTl();
    }

    public C04149_akF hs(String string) {
        return this.bsq.get(string);
    }

    public C04148_akE ht(String string) {
        Matcher matcher = brV.matcher(string);
        if (!matcher.lookingAt()) {
            return null;
        }
        C04145_akB c04145_akB = C04145_akB.fromDisplayName(matcher.group(1));
        return new C04148_akE(c04145_akB, matcher.group(2), matcher.group(3).replaceAll("[,.]", ""));
    }

    public void hu(String string) {
        String string2 = string.split(" ")[1];
        try {
            this.bsz = (double)Integer.parseInt(string2) / 100.0;
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
    }

    public void hv(String string) {
        if (string.contains(": ")) {
            String[] stringArray;
            String[] stringArray2 = string.split(": ");
            if (stringArray2.length == 1) {
                return;
            }
            String string2 = stringArray2[1];
            long l = 0L;
            if (!string2.contains(" ")) {
                if (string2.endsWith("s") && !this.bsS) {
                    int n = Integer.parseInt(string2.replaceAll("[^\\d]", ""));
                    this.a(true, System.currentTimeMillis() - (l += 1000L * (long)n));
                }
                return;
            }
            for (String string3 : stringArray = string2.split(" ")) {
                int n;
                try {
                    n = Integer.parseInt(string3.replaceAll("[^\\d]", ""));
                }
                catch (NumberFormatException numberFormatException) {
                    continue;
                }
                if (string3.endsWith("h")) {
                    l += 3600000L * (long)n;
                    continue;
                }
                if (string3.endsWith("m")) {
                    l += 60000L * (long)n;
                    continue;
                }
                if (!string3.endsWith("s")) continue;
                l += 1000L * (long)n;
            }
            this.bsL = l;
            if (l >= 0L && !this.bsS) {
                this.a(true, System.currentTimeMillis() - l);
            }
        }
    }

    public void hw(String string) {
        Matcher matcher = bsa.matcher(string);
        if (!matcher.lookingAt()) {
            this.bsE = null;
        }
        try {
            String string2 = matcher.group(1);
            if (string2 != null) {
                C04146_akC c04146_akC = string2.equals("E") ? C04146_akC.FLOOR_0 : C04146_akC.valueOf(Integer.parseInt(string2.replaceAll("[^\\d.]", "")));
                if (c04146_akC != null) {
                    this.bsE = c04146_akC;
                    this.bsF = string2.startsWith("M");
                    if (!this.bsV && C04617_asx.isInDungeon()) {
                        this.bsV = true;
                        this.aIP();
                        C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCS().b(c04146_akC);
                    }
                } else {
                    this.bsE = null;
                }
            } else {
                this.bsE = null;
            }
        }
        catch (Exception exception) {
            this.bsE = null;
        }
    }

    public String hx(String string) {
        Matcher matcher = brW.matcher(string);
        if (!matcher.find()) {
            return string;
        }
        return matcher.replaceAll("");
    }

    public void hy(String string) {
        Matcher matcher = brW.matcher(string);
        if (!matcher.find()) {
            this.bsr = -1;
            return;
        }
        this.bsr = Integer.parseInt(matcher.group(1));
        this.bss = Integer.parseInt(matcher.group(2));
    }

    public void hz(String string) {
        Matcher matcher = brX.matcher(string);
        if (matcher.matches()) {
            String string2 = C02489_WZ.getTextWithoutFormattingCodes(matcher.group("name"));
            if (string2.equals(C05125_db.minecraft.UQ().getName())) {
                return;
            }
            C04145_akB c04145_akB = C04145_akB.fromFirstLetter(matcher.group("classLetter").charAt(0));
            C02489_WZ c02489_WZ = C02489_WZ.getValueByCode(matcher.group("healthColor").charAt(0));
            String string3 = matcher.group("health");
            int n = string3.equals("DEAD") ? 0 : Integer.parseInt(string3);
            for (C04149_akF object : this.bsq.values()) {
                if (!object.getName().startsWith(string2)) continue;
                object.I(c02489_WZ);
                if (object.aEx() > 0 && n == 0) {
                    this.aIM();
                }
                object.fv(n);
                return;
            }
            for (C02419_VI c02419_VI : C05125_db.minecraft.UZ().acU()) {
                String string4 = c02419_VI.getName();
                if (!string4.startsWith(string2)) continue;
                this.bsq.put(string4, new C04149_akF(string4, c04145_akB, c02489_WZ, n));
            }
        }
    }

    public int aIK() {
        if (!this.btg && this.aIO() && this.bsB > 0) {
            return this.bsB;
        }
        return Math.max(this.deaths, this.bsA);
    }

    public void aIL() {
        ++this.deaths;
    }

    public void aIM() {
        ++this.bsA;
    }

    @C04049_aiL(aDU=20)
    private void aIN() {
        String string;
        Matcher matcher;
        C02555_Xm c02555_Xm;
        if (!(C04054_aiQ.getSkyblockAddons().dungeonDeathCounter.isEnabled() && C04617_asx.isInDungeon() && this.aIO())) {
            return;
        }
        C02417_VG c02417_VG = C05125_db.minecraft.UZ();
        if (c02417_VG == null) {
            return;
        }
        C02419_VI c02419_VI = c02417_VG.eb("!B-f");
        if (c02419_VI != null && (c02555_Xm = c02419_VI.Zb()) != null && (matcher = brY.matcher(string = C02489_WZ.getTextWithoutFormattingCodes(c02555_Xm.ajr()))).matches()) {
            this.bsB = Integer.parseInt(matcher.group("deaths"));
        }
    }

    public boolean aIO() {
        C02417_VG c02417_VG = C05125_db.minecraft.UZ();
        if (c02417_VG == null) {
            return false;
        }
        int n = 0;
        for (C02419_VI c02419_VI : c02417_VG.acU()) {
            if (c02419_VI.getName().startsWith("!")) {
                return true;
            }
            if (++n < 10) continue;
            break;
        }
        return false;
    }

    public void aIP() {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().dungeonBlockColors.isTrue()) {
            C05125_db.minecraft.Vh();
            bsm.clear();
        }
    }

    private void aIQ() {
        if (this.bsC == null) {
            return;
        }
        C02417_VG c02417_VG = C05125_db.minecraft.UZ();
        List<Object> list = c02417_VG == null ? Collections.emptyList() : c02417_VG.acV();
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        this.bsP = false;
        for (C02419_VI c02419_VI : list) {
            Object object;
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            String string;
            C02555_Xm c02555_Xm;
            if (c02419_VI == null || (c02555_Xm = c02419_VI.Zb()) == null || c02555_Xm.aju() == null || (string = c02555_Xm.ajp()) == null) continue;
            if ((string = string.trim()).startsWith("Crypts: ")) {
                this.bsw = Integer.parseInt(string.split(": ")[1]);
            } else if (string.startsWith("Opened Rooms: ")) {
                this.bst = Integer.parseInt(string.split(": ")[1]);
            } else if (string.startsWith("Completed Rooms: ")) {
                this.bsu = Integer.parseInt(string.split(": ")[1]);
                if (this.bsz > 0.0) {
                    this.bsv = (int)Math.round((double)this.bsu / (this.bsz * 100.0) * 100.0);
                }
            } else if (string.startsWith("Secrets Found: ")) {
                object5 = string.split(": ")[1];
                if (((String)object5).contains("%")) {
                    double d2;
                    this.bsy = d2 = Double.parseDouble(((String)object5).substring(0, ((String)object5).length() - 1));
                    if (d2 > 0.0) {
                        this.totalSecrets = (int)Math.round((double)this.bsx / d2 * 100.0);
                    }
                } else {
                    this.bsx = Integer.parseInt(string.split(": ")[1]);
                }
            }
            object5 = bsc.matcher(string.trim());
            int n4 = n + n2 + n3;
            if (((Matcher)object5).matches()) {
                if (this.bsn.size() <= n4) {
                    this.bsn.add(new C04198_alB(this.bsC, ((Matcher)object5).group("puzzle"), C04202_alF.FAILED));
                } else {
                    object4 = this.bsn.get(n4);
                    ((C04198_alB)object4).a(((Matcher)object5).group("puzzle"), C04202_alF.FAILED);
                }
                ++n;
                continue;
            }
            object4 = bsd.matcher(string.trim());
            if (((Matcher)object4).matches()) {
                if (this.bsn.size() <= n4) {
                    this.bsn.add(new C04198_alB(this.bsC, ((Matcher)object4).group("puzzle"), C04202_alF.COMPLETED));
                } else {
                    object3 = this.bsn.get(n4);
                    ((C04198_alB)object3).a(((Matcher)object4).group("puzzle"), C04202_alF.COMPLETED);
                }
                ++n2;
                continue;
            }
            object3 = bse.matcher(string.trim());
            if (((Matcher)object3).matches()) {
                if (this.bsn.size() <= n4) {
                    this.bsn.add(new C04198_alB(this.bsC, ((Matcher)object3).group("puzzle"), C04202_alF.OPENED));
                } else {
                    object2 = this.bsn.get(n4);
                    ((C04198_alB)object2).a(((Matcher)object3).group("puzzle"), C04202_alF.OPENED);
                }
                ++n3;
                if (!string.contains("Higher Or Lower")) continue;
                this.bsP = true;
                continue;
            }
            object2 = bsb.matcher(string);
            if (((Matcher)object2).matches()) {
                object = ((Matcher)object2).group(1);
                this.bsM = object == null ? 0 : Integer.parseInt(((String)object).trim());
                continue;
            }
            object = brY.matcher(string);
            if (!((Matcher)object).matches()) continue;
            this.bsB = Integer.parseInt(((Matcher)object).group("deaths"));
        }
        this.puzzleFails = n;
        this.bsN = n2;
        this.bsO = n3;
    }

    public Map<String, C04149_akF> aIR() {
        return this.bsq;
    }

    public int aIS() {
        return this.bsr;
    }

    public int aIT() {
        return this.bss;
    }

    public int aIU() {
        return this.bsx;
    }

    public int aIV() {
        return this.totalSecrets;
    }

    public double aIW() {
        return this.bsy;
    }

    public double aIX() {
        return this.bsz;
    }

    public C04148_akE aIY() {
        return this.bsp;
    }

    public void a(C02374_UQ c02374_UQ, String string) {
        this.bsQ = System.currentTimeMillis();
        if (c02374_UQ != null && c02374_UQ.lb()) {
            C04600_asg.aRU().aRP().aJL();
            C04083_ait.bhr.save();
            if (C04600_asg.bat()) {
                C04600_asg.aRU().fJ(true).aJL();
            }
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.itemPickupLog.isTrue() && C05125_db.minecraft.UQ().equals(c02374_UQ) && C04617_asx.isInDungeon()) {
            C04083_ait.bhc.aFU();
        }
        if (C04617_asx.isInDungeon()) {
            String string2 = c02374_UQ.getName();
            C04149_akF c04149_akF = this.hs(string2);
            if (c04149_akF != null) {
                if (string.equals("disconnected") && c04149_akF.aJG()) {
                    return;
                }
                this.aIL();
            } else if (c02374_UQ.lb()) {
                if (string.equals("disconnected") && c02374_UQ.YT()) {
                    return;
                }
                this.aIL();
            } else {
                LOGGER.warn("Could not record death for " + string2 + ". This dungeon player isn't in the registry.");
            }
        }
    }

    public void i(C02374_UQ c02374_UQ) {
        ++this.witherDoorsOpened;
        --this.bte;
        if (c02374_UQ != null && c02374_UQ.lb()) {
            C04600_asg.aRU().aRP().aJH();
            C04083_ait.bhr.save();
            if (C04600_asg.bat()) {
                C04600_asg.aRU().fJ(true).aJH();
            }
        }
    }

    public void aIZ() {
        this.bsG = System.currentTimeMillis();
        --this.bte;
        C04600_asg.aRU().aRP().aJJ();
        C04083_ait.bhr.save();
        if (C04600_asg.bat()) {
            C04600_asg.aRU().fJ(true).aJJ();
        }
        C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCS().aXB();
    }

    public void aJa() {
        ++this.bte;
    }

    public void j(C02374_UQ c02374_UQ) {
        if (c02374_UQ != null && c02374_UQ.lb()) {
            C04600_asg.aRU().aRP().aJM();
            C04083_ait.bhr.save();
            if (C04600_asg.bat()) {
                C04600_asg.aRU().fJ(true).aJM();
            }
        }
    }

    @C04049_aiL(aDU=20)
    private void aJb() {
        this.aIQ();
        ++this.btd;
        if (this.btd > 60) {
            this.btd = 1;
        }
        if (this.isStarted() && !this.aJu()) {
            this.bsK += 1000L;
        }
        boolean bl = false;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ != null) {
            C02444_Vh c02444_Vh = c02374_UQ.YN().cJ(0);
            bl = !c02444_Vh.isEmpty() && C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()).startsWith("Haunt");
        }
        this.btg = bl;
    }

    public void a(C04148_akE c04148_akE) {
        this.bsp = c04148_akE;
    }

    public void hA(String string) {
        this.bso = string;
    }

    public String aJc() {
        return this.bso;
    }

    public long aJd() {
        return this.bsQ;
    }

    public long aJe() {
        return this.bsR;
    }

    public C04146_akC aJf() {
        return this.bsE;
    }

    public long aJg() {
        return this.bsG;
    }

    public long aJh() {
        return this.bsH;
    }

    public void J(long l) {
        this.bsH = l;
        C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCS().aXC();
    }

    public long aJi() {
        return this.bsI;
    }

    private void aJj() {
        this.bsI = System.currentTimeMillis();
        C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCS().aXD();
    }

    public long aJk() {
        return this.bsJ;
    }

    private void aJl() {
        this.bsJ = System.currentTimeMillis();
        this.bsU = true;
        this.aJB().ifPresent(C04246_alx::aKZ);
    }

    public long aJm() {
        return this.bsK;
    }

    public long aJn() {
        return this.bsL;
    }

    public int aJo() {
        return this.witherDoorsOpened;
    }

    public int aJp() {
        return this.puzzleFails;
    }

    public int aJq() {
        return this.bsN;
    }

    public int fm(boolean bl) {
        int n = 0;
        if (this.bsW && this.bsP && bl) {
            ++n;
        }
        return this.bsO + n;
    }

    public int aJr() {
        return this.bsM;
    }

    public double aJs() {
        return this.coinsSpent;
    }

    public void I(double d2) {
        this.coinsSpent = d2;
    }

    public void a(boolean bl, long l) {
        this.bsS = bl;
        this.bsT = l;
        C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCS().aXz();
    }

    public boolean isStarted() {
        return this.bsS;
    }

    public long aJt() {
        return this.bsT;
    }

    public boolean aJu() {
        return this.bsU;
    }

    public boolean aJv() {
        return this.bsV;
    }

    public void fn(boolean bl) {
        this.bsV = bl;
    }

    public int aJw() {
        return this.bsw;
    }

    public int aJx() {
        return this.bst;
    }

    public int fo(boolean bl) {
        int n = this.bsu;
        if (bl) {
            n += 2;
            if (this.bsH != -1L) {
                --n;
            }
            if (this.bsI != -1L) {
                --n;
            }
            if (n > this.bsv) {
                return this.bsv;
            }
        }
        return n;
    }

    public int aJy() {
        return this.bsv;
    }

    public boolean aJz() {
        return this.bsF;
    }

    public static Map<Long, C02541_XY> aJA() {
        return bsm;
    }

    public Optional<C04246_alx> aJB() {
        return Optional.ofNullable(this.bsC);
    }

    public void a(double d2, double d3, double d4, double d5, double d6, int n) {
        if (this.bsC == null) {
            return;
        }
        C04233_alk c04233_alk = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().aCK().fx(n);
        c04233_alk.tickColors();
        this.bsD.a(c04233_alk, this.bsC, d2, d3, d4 / 100.0, d5, d6);
    }

    public void a(double d2, double d3, double d4, double d5, double d6, int n, int n2) {
        if (this.bsC == null) {
            return;
        }
        C04233_alk c04233_alk = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().aCK().fx(n2);
        this.bsD.a(c04233_alk, this.bsC, d2, d3, d4 / 100.0, d5, d6, n);
    }

    @C04045_aiH
    private void c(C05228_fY c05228_fY) {
        float f2 = C05125_db.minecraft.US().akf();
        this.cY(f2);
        if (this.bsC == null || !C04617_asx.isInDungeon()) {
            return;
        }
        if (C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().aCK().boxWitherDoors.isFalse()) {
            return;
        }
        if (this.aJg() > 0L) {
            return;
        }
        for (C04204_alH c04204_alH : this.bsC.aKO()) {
            int n;
            int n2;
            int n3 = 69;
            if (c04204_alH.aLC().aMd() == c04204_alH.aLD().aMd()) {
                n2 = (int)(c04204_alH.aLC().aMb() + 14.0);
                n = (int)(c04204_alH.aLC().aMc() + 30.0);
            } else {
                n2 = (int)(c04204_alH.aLC().aMb() + 30.0);
                n = (int)(c04204_alH.aLC().aMc() + 14.0);
            }
            C07034_ci.a((double)n2, (double)n3, (double)n, 3.0, 4.0, 3.0, this.bte >= 1 ? brq : brp, false, 2.0f, false, f2);
        }
    }

    public void cY(float f2) {
        C02469_WF c02469_WF;
        if (this.bsY == null) {
            return;
        }
        boolean bl = true;
        if (C05125_db.iV.isPresent() && ((c02469_WF = C05125_db.iV.get().Wh()).aid() || c02469_WF.aig() || c02469_WF.aif())) {
            bl = false;
        }
        if (bl) {
            return;
        }
        C07034_ci.a(this.bsY, 1.0, 2.0, this.bsZ, false, false, f2);
    }

    public void aJC() {
        this.bsW = true;
        if (this.bsC != null) {
            this.bsC.aLb();
        }
    }

    public C04166_akW aJD() {
        return this.bsD;
    }

    private void a(C03118_aIR.N04096_a n04096_a, List<C02555_Xm> list) {
        if (n04096_a != null && n04096_a.name != null) {
            C02555_Xm c02555_Xm = C06942_ab.mp(n04096_a.name);
            if (n04096_a.lore != null) {
                C02555_Xm c02555_Xm2 = C06942_ab.a(C06942_ab.bBa(), C06942_ab.mr(n04096_a.name), C06942_ab.aO(n04096_a.lore));
                c02555_Xm.b(C02381_UX.N03248_a.SHOW_TEXT, c02555_Xm2);
            }
            list.add(c02555_Xm);
        } else {
            list.add(C06942_ab.mp(C01883_LC.b("None", new Object[0])));
        }
    }

    private void G(String string, String string2) {
        C05125_db.jp.l(() -> {
            Optional<Pair<String, UUID>> optional = C07010_bq.mz(string);
            optional.ifPresent(pair -> {
                C02374_UQ c02374_UQ;
                UUID uUID = (UUID)pair.getB();
                LOGGER.debug("Checking Dungeons profile for player: " + uUID);
                C03117_aIQ c03117_aIQ = new C03117_aIQ();
                c03117_aIQ.uuid = uUID;
                String string3 = C05125_db.iR.toJson((Object)c03117_aIQ);
                LOGGER.debug("Checking Dungeons profile request : '" + string3 + "'");
                String string4 = C05125_db.getInstance().getWrapper().getHypixelData(string3);
                LOGGER.debug("Checking Dungeons profile response : '" + string4 + "'");
                C03118_aIR c03118_aIR = (C03118_aIR)C05125_db.iR.fromJson(string4, C03118_aIR.class);
                if (c03118_aIR.success && (c02374_UQ = C05125_db.minecraft.UQ()) != null) {
                    Object object;
                    Object object2;
                    Object object3;
                    Object object4;
                    C02555_Xm c02555_Xm;
                    C02555_Xm c02555_Xm2;
                    int n;
                    String string5 = "";
                    if (string2 != null && string2.length() > 4 && string2.charAt(0) == '\u00a7' && (n = string2.indexOf(string)) != -1) {
                        string5 = string2.substring(0, n);
                    }
                    C03118_aIR.N04096_a n04096_a = c03118_aIR.data.currentArmor.size() < 4 ? null : c03118_aIR.data.currentArmor.get(3);
                    C03118_aIR.N04096_a n04096_a2 = c03118_aIR.data.currentArmor.size() < 3 ? null : c03118_aIR.data.currentArmor.get(2);
                    C03118_aIR.N04096_a n04096_a3 = c03118_aIR.data.currentArmor.size() < 2 ? null : c03118_aIR.data.currentArmor.get(1);
                    C03118_aIR.N04096_a n04096_a4 = c03118_aIR.data.currentArmor.isEmpty() ? null : c03118_aIR.data.currentArmor.get(0);
                    ArrayList<C02555_Xm> arrayList = new ArrayList<C02555_Xm>();
                    C02555_Xm c02555_Xm3 = C06942_ab.mp("------------------------------").a(C02489_WZ.RED, 16);
                    arrayList.add(c02555_Xm3);
                    C02555_Xm c02555_Xm4 = C02489_WZ.getComponentWithFormattingCodesFromParagraph((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Data For: {0}", string5 + string));
                    arrayList.add(c02555_Xm4);
                    C02555_Xm c02555_Xm5 = C06942_ab.a(C01883_LC.b("Cata Level: {0}", String.valueOf(c03118_aIR.data.currentLevel)), C02489_WZ.GREEN);
                    arrayList.add(c02555_Xm5);
                    C02555_Xm c02555_Xm6 = C06942_ab.a(C01883_LC.b("Total Secrets Found: {0}", String.valueOf(c03118_aIR.data.totalSecrets)), C02489_WZ.GREEN);
                    arrayList.add(c02555_Xm6);
                    arrayList.add(C06942_ab.mp(" "));
                    this.a(n04096_a, arrayList);
                    this.a(n04096_a2, arrayList);
                    this.a(n04096_a3, arrayList);
                    this.a(n04096_a4, arrayList);
                    C02555_Xm c02555_Xm7 = C06942_ab.mr((Object)((Object)C02489_WZ.LIGHT_PURPLE) + (c03118_aIR.data.hasWitherSword ? c03118_aIR.data.witherSword + ": " + (Object)((Object)C02489_WZ.GREEN) + "\u2713" : C01883_LC.b("Hyperion: {0}", (Object)((Object)C02489_WZ.RED) + "\u2716")));
                    if (!c03118_aIR.data.witherSwordLore.isEmpty()) {
                        c02555_Xm2 = C06942_ab.a(C06942_ab.bBa(), C06942_ab.aO(c03118_aIR.data.witherSwordLore));
                        c02555_Xm7.b(C02381_UX.N03248_a.SHOW_TEXT, c02555_Xm2);
                    }
                    arrayList.add(c02555_Xm7);
                    c02555_Xm2 = C06942_ab.mr((Object)((Object)C02489_WZ.LIGHT_PURPLE) + C01883_LC.b("Juju Shortbow: {0}", c03118_aIR.data.hasJuju ? (Object)((Object)C02489_WZ.GREEN) + "\u2713" : (Object)((Object)C02489_WZ.RED) + "\u2716"));
                    if (!c03118_aIR.data.jujuLore.isEmpty()) {
                        c02555_Xm = C06942_ab.a(C06942_ab.bBa(), C06942_ab.aO(c03118_aIR.data.jujuLore));
                        c02555_Xm2.b(C02381_UX.N03248_a.SHOW_TEXT, c02555_Xm);
                    }
                    arrayList.add(c02555_Xm2);
                    c02555_Xm = C06942_ab.mr((Object)((Object)C02489_WZ.LIGHT_PURPLE) + C01883_LC.b("Terminator Bow: {0}", c03118_aIR.data.hasTerminator ? (Object)((Object)C02489_WZ.GREEN) + "\u2713" : (Object)((Object)C02489_WZ.RED) + "\u2716"));
                    if (!c03118_aIR.data.terminatorLore.isEmpty()) {
                        object4 = C06942_ab.a(C06942_ab.bBa(), C06942_ab.aO(c03118_aIR.data.terminatorLore));
                        c02555_Xm.b(C02381_UX.N03248_a.SHOW_TEXT, (C02555_Xm)object4);
                    }
                    arrayList.add(c02555_Xm);
                    arrayList.add(C06942_ab.mp(" "));
                    object4 = new StringBuilder();
                    StringBuilder stringBuilder = new StringBuilder();
                    for (int i = 0; i < 15; ++i) {
                        object3 = i < 8 ? String.valueOf(i) : "M" + (i - 7);
                        object2 = c03118_aIR.data.floorCompletions.get(object3);
                        object = c03118_aIR.data.fastestTimes.get(object3);
                        if (i != 0) {
                            ((StringBuilder)object4).append("\n");
                            stringBuilder.append("\n");
                        }
                        if (i == 8) {
                            ((StringBuilder)object4).append("\n");
                            stringBuilder.append("\n");
                        }
                        String string6 = i == 0 ? C01883_LC.b("Entrance Floor", new Object[0]) : C01883_LC.b("Floor {0}", object3);
                        ((StringBuilder)object4).append(string6).append(": ").append(object2 == null ? "0" : String.valueOf(C02524_XH.w((Double)object2)));
                        stringBuilder.append(string6).append(": ").append(object == null ? "N/A" : C07045_ct.formatTime(((Double)object).longValue()));
                    }
                    C02555_Xm c02555_Xm8 = C06942_ab.mp(C01883_LC.b("Floor Completions: {0}(Hover)", new Object[]{C02489_WZ.GRAY}));
                    c02555_Xm8.c(c02555_Xm8.ajx().f(C02489_WZ.AQUA).c(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mp(((StringBuilder)object4).toString())));
                    arrayList.add(c02555_Xm8);
                    object3 = C06942_ab.mp(C01883_LC.b("Fastest {0}S+ {1}Completions: {2}(Hover)", new Object[]{C02489_WZ.GOLD, C02489_WZ.AQUA, C02489_WZ.GRAY}));
                    ((C02555_Xm)object3).c(((C02555_Xm)object3).ajx().f(C02489_WZ.AQUA).c(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mp(stringBuilder.toString())));
                    arrayList.add((C02555_Xm)object3);
                    object2 = C06942_ab.mp("[CLICK HERE TO REMOVE FROM PARTY]");
                    object = C06942_ab.a("/p kick " + string, C02489_WZ.RED);
                    ((C02555_Xm)object2).c(((C02555_Xm)object2).ajx().f(C02489_WZ.RED).c(C02381_UX.N03248_a.SHOW_TEXT, (C02555_Xm)object).c(C02380_UW.N03246_a.RUN_COMMAND, "/p kick " + string));
                    arrayList.add((C02555_Xm)object2);
                    arrayList.add(C06942_ab.mp(C02489_WZ.RED.toString() + (Object)((Object)C02489_WZ.STRIKETHROUGH) + "------------------------------"));
                    C05125_db.minecraft.q(() -> {
                        for (C02555_Xm c02555_Xm : arrayList) {
                            c02374_UQ.f(c02555_Xm);
                        }
                    });
                }
            });
        });
    }

    static {
        bsk.put(0, "Vendetta");
        bsk.put(2, "Crossed");
        bsk.put(14, "Hockey");
        bsk.put(7, "Doctor");
        bsk.put(13, "Frog");
        bsk.put(5, "Smile");
        bsk.put(11, "Scream");
        bsk.put(10, "Purple");
        bsk.put(4, "Arcade");
        bsl.put(0, C02489_WZ.WHITE);
        bsl.put(2, C02489_WZ.LIGHT_PURPLE);
        bsl.put(14, C02489_WZ.RED);
        bsl.put(7, C02489_WZ.GRAY);
        bsl.put(13, C02489_WZ.DARK_GREEN);
        bsl.put(5, C02489_WZ.GREEN);
        bsl.put(11, C02489_WZ.BLUE);
        bsl.put(10, C02489_WZ.DARK_PURPLE);
        bsl.put(4, C02489_WZ.YELLOW);
    }
}

