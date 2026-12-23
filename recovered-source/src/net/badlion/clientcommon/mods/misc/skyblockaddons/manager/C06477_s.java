/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02381_UX;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03124_aIX;
import net.badlion.a.C03125_aIY;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04171_akb;
import net.badlion.a.C04175_akf;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06479_u;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06993_bZ;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06477_s
extends C04054_aiQ {
    private static final Logger LOGGER = LogManager.getLogger(C06477_s.class);
    private static final HashSet<String> blw = new HashSet();
    private static Pattern blx = Pattern.compile("^\u00a7r\u00a7r(?<name>[\\w \u00a7]+) (?<level>[IVX]+)\u00a7r\u00a7r\u00a7r(?: \u00a7r\u00a7f(?<time>\\d+ ?\\w+)\u00a7r)?$");
    private static ArrayList<N07945_a> bly = new ArrayList();
    private static HashMap<String, Integer> blz = new HashMap();
    private static HashMap<String, String> blA = new HashMap();
    private static ArrayList<N07945_a> blB = new ArrayList();
    private HashMap<String, ArrayList<N07945_a>> blC = new HashMap();
    private HashMap<String, ArrayList<N07945_a>> blD = new HashMap();
    private HashMap<String, HashSet<String>> blE = new HashMap();
    private boolean blF = false;
    private boolean blG = false;
    private boolean blH = false;
    private boolean blI = false;
    private boolean blJ = false;
    private String blK;
    @C04045_aiH
    private final C04170_aka.N05315_a blL = new C04170_aka.N05315_a().aHX().b(Pattern.compile("BUFF! You have gained (?<potion>[\\w ]+) (?<level>[IVX]+)! Press TAB or type \\/effects to view your active effects!")).a((C04171_akb c04171_akb, Matcher matcher) -> {
        List<C02555_Xm> list = c04171_akb.qE.ajs();
        if (list.size() == 2) {
            C02555_Xm c02555_Xm = list.get(0);
            C02381_UX c02381_UX = c02555_Xm.ajx().ajM();
            String string = c02381_UX.ZQ().ajs().get(0).ajp().trim();
            String string2 = matcher.group("level");
            String string3 = c02381_UX.ZQ().ajx().ajP() + matcher.group("potion");
            int n = C06993_bZ.mF(string2);
            this.a(string3, this.gN(string.replace("(", "").replace(")", "")), n, false);
        }
    });
    @C04045_aiH
    private final C04170_aka.N05315_a blM = new C04170_aka.N05315_a().aHX().b(Pattern.compile("SLURP! The God Potion grants you powers for (?<time>[\\d.]+) hours!")).a((C04171_akb c04171_akb, Matcher matcher) -> {
        String string = matcher.group("time");
        double d2 = Double.parseDouble(string);
        bly.forEach(n07945_a -> this.a(n07945_a.blS, (long)(d2 * 60.0 * 60.0 * 20.0), n07945_a.blR, false));
    });
    @C04045_aiH
    private final C04170_aka.N05315_a blN = new C04170_aka.N05315_a().aHX().a(C04175_akf.STARTS_WITH, "[NPC] King Yolkar: Well done, ").a((C04171_akb c04171_akb, Matcher matcher) -> this.a("\u00a76King's Scent", 24000L, 1, true));
    @C04045_aiH
    private final C04170_aka.N05315_a blO = new C04170_aka.N05315_a().aHX().hq("The Goblin King's foul stench has dissipated!").a((C04171_akb c04171_akb, Matcher matcher) -> this.a("\u00a76King's Scent", -1L, 1, true));

    public void aFj() {
        this.c(this.aFr());
        this.b(new ArrayList<N07945_a>());
    }

    public void aFk() {
        this.b(this.aFs());
        this.c(new ArrayList<N07945_a>());
    }

    private void aFl() {
        C05125_db.jp.l(() -> {
            try {
                String string = C05125_db.iR.toJson((Object)new C03124_aIX(C05125_db.minecraft.lT().getPlayerUUID()));
                LOGGER.info("Checking potion request: '" + string + "'");
                String string2 = C05125_db.getInstance().getWrapper().getHypixelData(string);
                LOGGER.info("Checking potion response: '" + string2 + "'");
                C03125_aIY c03125_aIY = (C03125_aIY)C05125_db.iR.fromJson(string2, C03125_aIY.class);
                if (!c03125_aIY.success) {
                    LOGGER.warn("Error loading skyblock potions data");
                } else {
                    this.a(c03125_aIY);
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        });
    }

    public void a(C03125_aIY c03125_aIY) {
        C05125_db.jp.b(() -> {
            this.blC.clear();
            for (C03125_aIY.N04141_d n04141_d : c03125_aIY.data.profiles) {
                N07945_a n07945_a;
                if (n04141_d.selected && C04083_ait.bhB.getProfileName() == null) {
                    C04083_ait.bhB.iz(n04141_d.cuteName);
                }
                String string = n04141_d.cuteName;
                for (C03125_aIY.N04139_b n04139_b : n04141_d.self.activePotionEffects) {
                    n07945_a = new N07945_a(n04139_b);
                    if (n07945_a.blS == null) continue;
                    this.gO(string).add(n07945_a);
                }
                for (C03125_aIY.N04139_b n04139_b : n04141_d.self.pausedPotionEffects) {
                    n07945_a = new N07945_a(n04139_b);
                    if (n07945_a.blS == null) continue;
                    this.gP(string).add(n07945_a);
                }
                for (C03125_aIY.N04139_b n04139_b : n04141_d.self.disabledPotionEffects) {
                    n07945_a = new N07945_a(n04139_b);
                    if (n07945_a.blS == null) continue;
                    this.gQ(string).add(n07945_a.blS);
                }
            }
        }, 0L);
    }

    public void gM(String string) {
        if (string.equals("fell into the void") && C04617_asx.getCurrentLocation() == C04617_asx.ISLAND) {
            return;
        }
        if (this.aFp()) {
            return;
        }
        for (N07945_a n07945_a : this.aFr()) {
            n07945_a.blP = -1L;
        }
    }

    public long gN(String string) {
        long l = 0L;
        try {
            String[] stringArray = string.split(":");
            int n = 20;
            for (int i = stringArray.length - 1; i >= 0; --i) {
                l += (long)(Integer.parseInt(stringArray[i]) * n);
                n *= 60;
            }
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        return l;
    }

    public long l(String string, boolean bl) {
        string = string.toLowerCase(Locale.ROOT);
        try {
            if (string.endsWith(" seconds")) {
                return ((bl ? 1 : 0) + Integer.parseInt(string.replace(" seconds", ""))) * 20;
            }
            if (string.endsWith(" second")) {
                return ((bl ? 1 : 0) + Integer.parseInt(string.replace(" second", ""))) * 20;
            }
            if (string.endsWith(" minutes")) {
                return ((bl ? 1 : 0) + Integer.parseInt(string.replace(" minutes", ""))) * 20 * 60;
            }
            if (string.endsWith(" minute")) {
                return ((bl ? 1 : 0) + Integer.parseInt(string.replace(" minute", ""))) * 20 * 60;
            }
            if (string.endsWith(" hours")) {
                return ((bl ? 1 : 0) + Integer.parseInt(string.replace(" hours", ""))) * 20 * 60 * 60;
            }
            if (string.endsWith(" hour")) {
                return ((bl ? 1 : 0) + Integer.parseInt(string.replace(" hour", ""))) * 20 * 60 * 60;
            }
            if (string.endsWith(" days")) {
                return ((bl ? 1 : 0) + Integer.parseInt(string.replace(" days", ""))) * 20 * 60 * 60 * 24;
            }
            if (string.endsWith(" day")) {
                return ((bl ? 1 : 0) + Integer.parseInt(string.replace(" day", ""))) * 20 * 60 * 60 * 24;
            }
            if (string.endsWith("s")) {
                return ((bl ? 1 : 0) + Integer.parseInt(string.replace("s", ""))) * 20;
            }
            if (string.endsWith("m")) {
                return ((bl ? 1 : 0) + Integer.parseInt(string.replace("m", ""))) * 20 * 60;
            }
            if (string.endsWith("h")) {
                return ((bl ? 1 : 0) + Integer.parseInt(string.replace("h", ""))) * 20 * 60 * 60;
            }
            if (string.endsWith("d")) {
                return ((bl ? 1 : 0) + Integer.parseInt(string.replace("d", ""))) * 20 * 60 * 60 * 24;
            }
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        return 0L;
    }

    private void a(String string, long l, int n, boolean bl) {
        boolean bl2 = false;
        for (N07945_a n07945_a : this.aFr()) {
            if (!n07945_a.gS(string)) continue;
            if (bl || n > n07945_a.blR || n07945_a.blR == n && n07945_a.blP < l) {
                n07945_a.G(l);
                n07945_a.setLevel(n);
            }
            bl2 = true;
        }
        if (!bl2) {
            N07945_a n07945_a = new N07945_a(l, false, n, string);
            this.aFr().add(n07945_a);
        }
    }

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        if (!this.blJ) {
            this.aFl();
            this.blJ = true;
        }
        boolean bl = C04617_asx.isInDungeon();
        boolean bl2 = C04617_asx.isInTheRift();
        if (bl != this.blF || bl2 != this.blG) {
            this.blF = bl;
            this.blG = bl2;
            if (bl || bl2) {
                this.aFj();
            } else {
                this.aFk();
            }
        }
        if (C04083_ait.aCw()) {
            this.aFo();
            this.aFn();
            this.aFm();
        }
        Iterator<N07945_a> iterator = this.aFr().iterator();
        while (iterator.hasNext()) {
            N07945_a n07945_a = iterator.next();
            n07945_a.tick();
            if (!n07945_a.aFx()) continue;
            iterator.remove();
        }
    }

    private void aFm() {
        C02555_Xm c02555_Xm = C05125_db.minecraft.UU().afw().afC();
        if (c02555_Xm == null) {
            return;
        }
        String[] stringArray = c02555_Xm.ajr().split("\n");
        boolean bl = false;
        for (String string : stringArray) {
            Matcher matcher;
            String string2 = C02489_WZ.getTextWithoutFormattingCodes(string);
            if (string2.trim().equals("\u00a7s")) {
                bl = false;
            }
            if (bl && (matcher = blx.matcher(string)).matches()) {
                String string3 = matcher.group("level");
                int n = C06993_bZ.mF(string3);
                String string4 = matcher.group("name");
                if (string4.charAt(2) == '\u00a7' && string4.charAt(3) == 'm') {
                    string4 = string4.replace("\u00a7m", "");
                    this.aFt().add(string4);
                } else {
                    this.aFt().remove(string4);
                }
                String string5 = matcher.group("time");
                long l = 1L;
                long l2 = 1L;
                boolean bl2 = false;
                if (string5 == null) {
                    bl2 = true;
                } else {
                    l = this.l(string5, false) + 1L;
                    l2 = this.l(string5, true) + 1L;
                }
                boolean bl3 = false;
                for (N07945_a n07945_a : this.aFr()) {
                    if (!n07945_a.gS(string4) || n07945_a.blQ != bl2 || n07945_a.blR != n || n07945_a.blP < l || n07945_a.blP > l2) continue;
                    bl3 = true;
                }
                if (bl3) {
                    return;
                }
                this.a(string4, l, n, true);
                if (bl2) {
                    for (N07945_a n07945_a : this.aFr()) {
                        if (!n07945_a.gS(string4)) continue;
                        n07945_a.blQ = true;
                    }
                }
            }
            if (!string2.equals("\"/effects\" to see them!")) continue;
            bl = true;
        }
    }

    private void aFn() {
        String string;
        C02437_Va c02437_Va;
        if (C05125_db.minecraft.UT() != null && C05125_db.minecraft.UT().afO() && (c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi()).ZR() != null && (string = C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR())).startsWith("Toggle Potion Effects")) {
            for (int i = 1; i <= 7; ++i) {
                for (int j = 1; j <= 4; ++j) {
                    C02444_Vh c02444_Vh = c02437_Va.cJ(i + j * 9);
                    if (c02444_Vh.isEmpty()) continue;
                    String string2 = c02444_Vh.getDisplayName();
                    List<String> list = c02444_Vh.dB(false);
                    for (String string3 : list) {
                        String string4 = C02489_WZ.getTextWithoutFormattingCodes(string3);
                        if (string4.equals("Currently: ENABLED")) {
                            this.aFt().remove(string2);
                        }
                        if (!string4.equals("Currently: DISABLED")) continue;
                        this.aFt().add(string2);
                    }
                }
            }
        }
    }

    private void aFo() {
        String string;
        C02437_Va c02437_Va;
        if (C05125_db.minecraft.UT() != null && C05125_db.minecraft.UT().afO() && (c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi()).ZR() != null && (string = C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR())).endsWith("Active Effects")) {
            for (int i = 1; i <= 7; ++i) {
                for (int j = 1; j <= 4; ++j) {
                    int n;
                    String string2;
                    String[] stringArray;
                    C02444_Vh c02444_Vh = c02437_Va.cJ(i + j * 9);
                    if (c02444_Vh.isEmpty() || (stringArray = (string2 = c02444_Vh.getDisplayName()).split(" ")).length <= 1) continue;
                    String string3 = stringArray[stringArray.length - 1];
                    int n2 = string2.length();
                    String string4 = string2.substring(0, n2 - (n = string3.length()) - 1).trim();
                    if (string4.charAt(2) == '\u00a7' && string4.charAt(3) == 'm') {
                        string4 = string4.replace("\u00a7m", "");
                        this.aFt().add(string4);
                    } else {
                        this.aFt().remove(string4);
                    }
                    int n3 = C06993_bZ.mF(string3);
                    List<String> list = c02444_Vh.dB(false);
                    long l = 1L;
                    boolean bl = false;
                    for (String string5 : list) {
                        String string6 = C02489_WZ.getTextWithoutFormattingCodes(string5);
                        if (string6.startsWith("Remaining: ")) {
                            String string7 = string6.replace("Remaining: ", "");
                            l = this.gN(string7);
                        }
                        if (!string6.trim().equals("Infinite")) continue;
                        bl = true;
                    }
                    this.a(string4, l, n3, true);
                    if (!bl) continue;
                    for (N07945_a n07945_a : this.aFr()) {
                        if (!n07945_a.gS(string4)) continue;
                        n07945_a.blQ = true;
                    }
                }
            }
        }
    }

    public List<String> fh(boolean bl) {
        boolean bl2;
        ArrayList<String> arrayList = new ArrayList<String>();
        boolean bl3 = bl2 = this.aFq() || bl;
        if (bl2) {
            arrayList.add((Object)((Object)C02489_WZ.RED) + "God Potion (?? effects)");
        }
        long l = 0L;
        int n = 0;
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        ArrayList<N07945_a> arrayList2 = this.aFr();
        if (bl) {
            arrayList2 = blB;
        }
        for (N07945_a n07945_a : arrayList2) {
            if (n07945_a.aFy() && bl2) {
                l = Math.max(l, n07945_a.blP);
                ++n;
                continue;
            }
            if (Objects.equals(n07945_a.blS, "\u00a75Night Vision") && C04617_asx.getCurrentLocation() != null && C04617_asx.getCurrentLocation().isInNether() || this.aFt().contains(n07945_a.blS) && c04083_ait.potionOverlayShowDisabled.isFalse()) continue;
            arrayList.add(n07945_a.b(this));
        }
        if (n > 0) {
            arrayList.set(0, (Object)((Object)C02489_WZ.RED) + "God Potion " + (Object)((Object)C02489_WZ.GRAY) + "(" + (Object)((Object)C02489_WZ.WHITE) + n + (Object)((Object)C02489_WZ.GRAY) + " effects) " + (Object)((Object)C02489_WZ.WHITE) + C04569_asB.an(l * 1000L / 20L));
        }
        if (arrayList.size() == 0) {
            arrayList.add((Object)((Object)C02489_WZ.RED) + "No Active Potion Effects!");
        }
        return arrayList;
    }

    private boolean aFp() {
        if (C04083_ait.aCw()) {
            C02555_Xm c02555_Xm = C05125_db.minecraft.UU().afw().afC();
            this.blI = c02555_Xm != null && !c02555_Xm.ajp().contains("Cookie Buff\nNot active");
        }
        return this.blI;
    }

    private boolean aFq() {
        if (C04617_asx.isInDungeon()) {
            return false;
        }
        if (C04083_ait.aCw()) {
            C02555_Xm c02555_Xm = C05125_db.minecraft.UU().afw().afC();
            this.blH = c02555_Xm != null && c02555_Xm.ajp().contains("You have a God Potion active!");
        }
        return this.blH;
    }

    private ArrayList<N07945_a> aFr() {
        return this.gO(this.blK);
    }

    private ArrayList<N07945_a> gO(String string) {
        ArrayList<N07945_a> arrayList = this.blC.get(string);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.blC.put(string, arrayList);
        }
        return arrayList;
    }

    private void b(ArrayList<N07945_a> arrayList) {
        this.blC.put(this.blK, arrayList);
    }

    private ArrayList<N07945_a> aFs() {
        return this.gP(this.blK);
    }

    private ArrayList<N07945_a> gP(String string) {
        ArrayList<N07945_a> arrayList = this.blD.get(string);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.blD.put(string, arrayList);
        }
        return arrayList;
    }

    private void c(ArrayList<N07945_a> arrayList) {
        this.blD.put(this.blK, arrayList);
    }

    private HashSet<String> aFt() {
        if (!this.aFp()) {
            blw.clear();
            return blw;
        }
        return this.gQ(this.blK);
    }

    private HashSet<String> gQ(String string) {
        HashSet<String> hashSet = this.blE.get(string);
        if (hashSet == null) {
            hashSet = new HashSet();
            this.blE.put(string, hashSet);
        }
        return hashSet;
    }

    public void gR(String string) {
        this.blK = string;
    }

    static {
        bly.add(new N07945_a(0L, false, 8, "\u00a76Absorption"));
        bly.add(new N07945_a(0L, false, 8, "\u00a7cAdrenaline"));
        bly.add(new N07945_a(0L, false, 4, "\u00a75Agility"));
        bly.add(new N07945_a(0L, false, 3, "\u00a7aAlchemy XP Boost"));
        bly.add(new N07945_a(0L, false, 4, "\u00a7bArchery"));
        bly.add(new N07945_a(0L, false, 4, "\u00a76Burning"));
        bly.add(new N07945_a(0L, false, 3, "\u00a7aCombat XP Boost"));
        bly.add(new N07945_a(0L, false, 4, "\u00a74Critical"));
        bly.add(new N07945_a(0L, false, 4, "\u00a79Dodge"));
        bly.add(new N07945_a(0L, false, 4, "\u00a7eHaste"));
        bly.add(new N07945_a(0L, false, 4, "\u00a7bPet Luck"));
        bly.add(new N07945_a(0L, false, 3, "\u00a7aEnchanting XP Boost"));
        bly.add(new N07945_a(0L, false, 1, "\u00a7aJerry Candy"));
        bly.add(new N07945_a(0L, false, 6, "\u00a7aRabbit"));
        bly.add(new N07945_a(0L, false, 4, "\u00a79Experience"));
        bly.add(new N07945_a(0L, false, 4, "\u00a7bJump Boost"));
        bly.add(new N07945_a(0L, false, 9, "\u00a74Regeneration"));
        bly.add(new N07945_a(0L, false, 3, "\u00a7aFarming XP Boost"));
        bly.add(new N07945_a(0L, false, 4, "\u00a7bMagic Find"));
        bly.add(new N07945_a(0L, false, 1, "\u00a7cFire Resistance"));
        bly.add(new N07945_a(0L, false, 8, "\u00a79Mana"));
        bly.add(new N07945_a(0L, false, 3, "\u00a7aFishing XP Boost"));
        bly.add(new N07945_a(0L, false, 3, "\u00a7aMining XP Boost"));
        bly.add(new N07945_a(0L, false, 1, "\u00a75Night Vision"));
        bly.add(new N07945_a(0L, false, 3, "\u00a7aForaging XP Boost"));
        bly.add(new N07945_a(0L, false, 8, "\u00a7aResistance"));
        bly.add(new N07945_a(0L, false, 8, "\u00a79Speed"));
        bly.add(new N07945_a(0L, false, 5, "\u00a7bSpelunker"));
        bly.add(new N07945_a(0L, false, 4, "\u00a7bSpirit"));
        bly.add(new N07945_a(0L, false, 8, "\u00a74Strength"));
        bly.add(new N07945_a(0L, false, 4, "\u00a78Stun"));
        bly.add(new N07945_a(0L, false, 4, "\u00a7fTrue Resistance"));
        bly.add(new N07945_a(0L, false, 6, "\u00a79Water Breathing"));
        for (N07945_a n07945_a : bly) {
            blz.put(n07945_a.blS, n07945_a.blR);
        }
        blA.put("cug", null);
        blA.put("mana", "\u00a79Mana");
        blA.put("stun", "\u00a78Stun");
        blA.put("dodge", "\u00a79Dodge");
        blA.put("haste", "\u00a7eHaste");
        blA.put("speed", "\u00a79Speed");
        blA.put("poison", "\u00a72Poison");
        blA.put("rabbit", "\u00a7aRabbit");
        blA.put("spirit", "\u00a7bSpirit");
        blA.put("wither", null);
        blA.put("agility", "\u00a75Agility");
        blA.put("archery", "\u00a7bArchery");
        blA.put("burning", "\u00a76Burning");
        blA.put("wounded", "\u00a74Wounded");
        blA.put("GABAGOEY", null);
        blA.put("WOLF_FUR", null);
        blA.put("critical", "\u00a74Critical");
        blA.put("pet_luck", "\u00a7bPet Luck");
        blA.put("strength", "\u00a74Strength");
        blA.put("weakness", "\u00a7xWeakness");
        blA.put("wisp_ice", "\u00a7bWisp's Ice-Flavored Water");
        blA.put("new_venom", null);
        blA.put("spelunker", "\u00a7bSpelunker");
        blA.put("DEEPTERROR", null);
        blA.put("SPIDER_EGG", null);
        blA.put("absorption", "\u00a76Absorption");
        blA.put("adrenaline", "\u00a7cAdrenaline");
        blA.put("coldfusion", null);
        blA.put("experience", "\u00a79Experience");
        blA.put("jump_boost", "\u00a7bJump Boost");
        blA.put("magic_find", "\u00a7bMagic Find");
        blA.put("resistance", "\u00a7aResistance");
        blA.put("jerry_candy", "\u00a7aJerry Candy");
        blA.put("ZOMBIE_BRAIN", null);
        blA.put("invisibility", "\u00a77Invisibility");
        blA.put("night_vision", "\u00a75Night Vision");
        blA.put("regeneration", "\u00a74Regeneration");
        blA.put("true_defense", "\u00a7fTrue Resistance");
        blA.put("combat_xp_boost", "\u00a7aCombat XP Boost");
        blA.put("fire_resistance", "\u00a7cFire Resistance");
        blA.put("mining_xp_boost", "\u00a7aMining XP Boost");
        blA.put("water_breathing", "\u00a79Water Breathing");
        blA.put("END_PORTAL_FUMES", null);
        blA.put("alchemy_xp_boost", "\u00a7aAlchemy XP Boost");
        blA.put("farming_xp_boost", "\u00a7aFarming XP Boost");
        blA.put("fishing_xp_boost", "\u00a7aFishing XP Boost");
        blA.put("foraging_xp_boost", "\u00a7aForaging XP Boost");
        blA.put("goblin_king_scent", "\u00a76King's Scent");
        blA.put("mushed_glowy_tonic", "\u00a7aMushed Glowy Tonic");
        blA.put("enchanting_xp_boost", "\u00a7aEnchanting XP Boost");
        blA.put("smoldering_polarization", "\u00a7aSmoldering Polarization");
        blB.add(new N07945_a(213123L, false, 3, "\u00a7eHaste"));
        blB.add(new N07945_a(213123L, true, 1, "\u00a77Invisibility"));
        blB.add(new N07945_a(12312312L, false, 8, "\u00a76Absorption"));
        blB.add(new N07945_a(12312312L, false, 8, "\u00a7cAdrenaline"));
        blB.add(new N07945_a(12312312L, false, 4, "\u00a75Agility"));
        blB.add(new N07945_a(12312312L, false, 3, "\u00a7aAlchemy XP Boost"));
        blB.add(new N07945_a(12312312L, false, 4, "\u00a7bArchery"));
        blB.add(new N07945_a(12312312L, false, 4, "\u00a76Burning"));
    }

    private static class N07945_a {
        public long blP;
        public boolean blQ;
        public int blR;
        public String blS = null;

        public N07945_a(long l, boolean bl, int n, String string) {
            this.blP = l;
            this.blQ = bl;
            this.blR = n;
            this.blS = string;
        }

        public N07945_a(C03125_aIY.N04139_b n04139_b) {
            this.blP = n04139_b.ticksRemaining == null ? 0L : (long)n04139_b.ticksRemaining.intValue();
            this.blQ = n04139_b.infinite == null ? false : n04139_b.infinite;
            this.blR = n04139_b.level == null ? 1 : n04139_b.level;
            String string = (String)blA.get(n04139_b.effect);
            if (string != null) {
                this.blS = string;
            }
        }

        public void tick() {
            if (this.aFx()) {
                return;
            }
            if (!this.blQ) {
                C02555_Xm c02555_Xm;
                String string;
                C04083_ait c04083_ait;
                --this.blP;
                if (this.blP == 1L) {
                    c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
                    if (c04083_ait.warningWhenPotionsEnding.isTrue()) {
                        C04083_ait.bhb.a(C06479_u.N07949_b.POTION_RAN_OUT, System.currentTimeMillis());
                        string = this.blS + (Object)((Object)C02489_WZ.GOLD) + " has run out!";
                        C04083_ait.bhb.gV(string);
                        c02555_Xm = C06942_ab.a(C01883_LC.b((Object)((Object)C02489_WZ.AQUA) + "[BLC] " + string, new Object[0]), C02489_WZ.WHITE);
                        C05125_db.minecraft.UQ().f(c02555_Xm);
                    }
                }
                if (this.blP == 1200L) {
                    c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
                    if (c04083_ait.warningWhenPotionsEnding.isTrue()) {
                        C04083_ait.bhb.a(C06479_u.N07949_b.POTION_RAN_OUT, System.currentTimeMillis());
                        string = this.blS + (Object)((Object)C02489_WZ.GOLD) + " ends in 60s!";
                        C04083_ait.bhb.gV(string);
                        c02555_Xm = C06942_ab.a(C01883_LC.b((Object)((Object)C02489_WZ.AQUA) + "[BLC] " + string, new Object[0]), C02489_WZ.WHITE);
                        C05125_db.minecraft.UQ().f(c02555_Xm);
                    }
                }
            }
        }

        public String b(C06477_s c06477_s) {
            String string;
            Object object;
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "";
            if (c06477_s.aFt().contains(this.blS)) {
                object = C02489_WZ.getTextWithoutFormattingCodes(this.blS);
                string = this.blS.replace((CharSequence)object, "");
                stringBuilder.append(string).append((Object)C02489_WZ.STRIKETHROUGH).append((String)object);
                string2 = C02489_WZ.STRIKETHROUGH.toString();
            } else {
                stringBuilder.append(this.blS);
            }
            object = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
            if (((C04083_ait)object).potionOverlayRomanNumerals.isTrue()) {
                string = C06993_bZ.iD(this.blR);
                stringBuilder.append(" ").append(string);
            } else {
                stringBuilder.append(" ").append(this.blR);
            }
            stringBuilder.append((Object)C02489_WZ.WHITE);
            stringBuilder.append(string2);
            if (!this.blQ) {
                stringBuilder.append(" ").append(C04569_asB.an(this.blP * 1000L / 20L));
            } else {
                stringBuilder.append(" (Infinite!)");
            }
            return stringBuilder.toString();
        }

        public void G(long l) {
            this.blP = l;
        }

        public boolean aFx() {
            return this.blP < 0L;
        }

        public boolean gS(String string) {
            return C02489_WZ.getTextWithoutFormattingCodes(this.blS).equals(C02489_WZ.getTextWithoutFormattingCodes(string));
        }

        public void setLevel(int n) {
            this.blR = n;
        }

        public boolean aFy() {
            Integer n = (Integer)blz.get(this.blS);
            return n != null && n == this.blR;
        }
    }
}

