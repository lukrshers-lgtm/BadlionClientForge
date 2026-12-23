/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  org.apache.commons.codec.binary.Base64
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02380_UW;
import net.badlion.a.C02381_UX;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02450_Vn;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C03786_adN;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04099_ajI;
import net.badlion.a.C04101_ajK;
import net.badlion.a.C04103_ajM;
import net.badlion.a.C04104_ajN;
import net.badlion.a.C04105_ajO;
import net.badlion.a.C04106_ajP;
import net.badlion.a.C04107_ajQ;
import net.badlion.a.C04108_ajR;
import net.badlion.a.C04109_ajS;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04171_akb;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04574_asG;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05717_ok;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06993_bZ;
import net.badlion.clientcommon.util.C06994_ba;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.commons.codec.binary.Base64;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class C04100_ajJ
extends C04054_aiQ {
    private static final Logger LOGGER = LogManager.getLogger(C04100_ajJ.class);
    private static final String bpi = "BLClient-Skyblock/auctions.json";
    private static final String[] bpj = new String[]{"I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X", "XI", "XII", "XIII", "XIV", "XV", "XVI", "XVII", "XIX", "XX"};
    private static final String[] bpk = new String[]{"sword", "fishingrod", "pickaxe", "axe", "shovel", "petitem", "travelscroll", "reforgestone", "bow"};
    private static final String[] bpl = new String[]{"COMMON", "UNCOMMON", "RARE", "EPIC", "LEGENDARY", "MYTHIC", "SPECIAL", "VERY SPECIAL"};
    private static final ExecutorService bpm = C02777_aBv.newFixedThreadPool(10, new ThreadFactoryBuilder().setNameFormat("Auction House Thread %d").build());
    private final Map<String, C04099_ajI> bpn = new ConcurrentHashMap<String, C04099_ajI>();
    public final Map<String, Set<String>> bpo = new HashMap<String, Set<String>>();
    private final Set<String> bpp = new HashSet<String>();
    private final Set<String> bpq = new HashSet<String>();
    private final Set<String> bpr = new HashSet<String>();
    private String bps = null;
    private final Map<String, C02444_Vh> bpt = new HashMap<String, C02444_Vh>();
    private final Map<Pattern, Long> bpu = new HashMap<Pattern, Long>();
    public final TreeMap<String, Map<Integer, Set<String>>> bpv = new TreeMap();
    private LinkedList<Integer> bpw = null;
    private final File bpx;
    private long bpy = 0L;
    private long bpz = 0L;
    private long bpA = 0L;
    private long bpB = 0L;
    private long bpC = 0L;
    private long bpD = 0L;
    private long bpE = 0L;
    private long bpF = 0L;
    public int bpG = 0;
    public int bpH = 0;
    public int bpI = 0;
    public int bpJ = 0;
    public int bpK = 0;
    public int bpL = 0;
    private Set<String> bpM = new HashSet<String>();
    private List<String> bpN = new ArrayList<String>();
    private boolean bpO = false;
    public boolean bpP = false;
    private boolean bpQ;
    private C02438_Vb bpR;
    public long bpS;
    private String bpT = "";
    private String bpU = "";
    private int bpV = -1;
    private final ExecutorService bpW = C02777_aBv.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Auction House Thread").build());
    public String bpX;
    @C04045_aiH
    private final C04170_aka.N05315_a bpY = new C04170_aka.N05315_a().aHX().b(Pattern.compile("Bid of (?<amount>([0-9.,]*)) coins placed for (?<item>(.+))!")).a((C04171_akb c04171_akb, Matcher matcher) -> {
        String string = matcher.group("item");
        if (Pattern.compile("[0-9]+x .+").matcher(string).matches()) {
            string = string.split(" ", 2)[1];
        }
        this.ho(c04171_akb.bqA);
        this.hn(string);
        this.fq(Integer.parseInt(matcher.group("amount").replaceAll(",", "")));
    });

    public C04100_ajJ() {
        this.bpx = new File(C05125_db.minecraft.UF(), bpi);
        this.aFG();
    }

    public void aFG() {
        if (this.bpx.isFile()) {
            C04109_ajS c04109_ajS = null;
            try (BufferedReader bufferedReader = C07072_x.w(this.bpx);){
                c04109_ajS = (C04109_ajS)C05125_db.iR.fromJson((Reader)bufferedReader, C04109_ajS.class);
            }
            catch (Exception exception) {
                LOGGER.error("Failed to auction values : " + exception.getMessage(), (Throwable)exception);
            }
            if (c04109_ajS != null && c04109_ajS.aHE() != null) {
                this.bpn.putAll(c04109_ajS.aHE());
                this.bpp.addAll(c04109_ajS.aHE().keySet());
            }
        }
    }

    public void aHm() {
        this.bpF = 0L;
        this.bpw = null;
        this.bpn.clear();
        this.bpo.clear();
        this.bpv.clear();
    }

    @C04049_aiL(aDU=5)
    public void tick() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!c04083_ait.isEnabled() || !c04083_ait.auctionHouse.getValue().booleanValue()) {
            return;
        }
        long l = System.currentTimeMillis();
        if (!C04617_asx.isOnSkyblock()) {
            if (l - this.bpC > 300000L) {
                this.aHm();
            }
            return;
        }
        if (l - this.bpy > 60000L) {
            this.bpy = l;
            this.aHp();
        }
        if (l - this.bpz > 10000L) {
            this.bpz = l;
            this.aHo();
            this.aHn();
        }
        if (l - this.bpB > 60000L) {
            this.bpB = l;
            this.cleanup();
        }
        if (l - this.bpA > 60000L) {
            this.bpA = l;
            this.aHq();
        }
        if (l - this.bpC > 300000L) {
            this.bpC = l - 240000L;
        }
        if (l - this.bpD > 300000L) {
            this.bpD = l;
        }
        if (l - this.bpE > 120000L) {
            this.bpE = l;
        }
    }

    public String hi(String string) {
        if (string.length() != 32) {
            return string;
        }
        return string.substring(0, 8) + "-" + string.substring(8, 12) + "-" + string.substring(12, 16) + "-" + string.substring(16, 20) + "-" + string.substring(20, 32);
    }

    private void aHn() {
        this.bpq.retainAll(this.bpp);
        this.bpr.retainAll(this.bpp);
        for (String string : this.bpp) {
            C04099_ajI c04099_ajI = this.bpn.get(string);
            String string2 = null;
            if (!this.bpq.contains(string) && c04099_ajI != null && c04099_ajI.end - System.currentTimeMillis() < 300000L) {
                string2 = (Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("The {0} you have bid on is ending soon! Click here to view.", c04099_ajI.la().getDisplayName() + (Object)((Object)C02489_WZ.YELLOW));
                this.bpq.add(string);
            }
            if (!this.bpr.contains(string) && c04099_ajI != null && c04099_ajI.end < System.currentTimeMillis()) {
                string2 = (Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("The {0} you have bid on (might) have ended! Click here to view.", c04099_ajI.la().getDisplayName() + (Object)((Object)C02489_WZ.YELLOW));
                this.bpr.add(string);
            }
            if (string2 == null) continue;
            C02555_Xm c02555_Xm = C06942_ab.mr(string2);
            C02564_Xv c02564_Xv = c02555_Xm.ajx();
            c02564_Xv.c(C02380_UW.N03246_a.RUN_COMMAND, "/viewauction " + this.hi(string));
            c02564_Xv.c(C02381_UX.N03248_a.SHOW_TEXT, C02489_WZ.getComponentWithFormattingCodesFromParagraph((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("View auction", new Object[0])));
            c02555_Xm.c(c02564_Xv);
            C05125_db.minecraft.UQ().f(c02555_Xm);
        }
    }

    private void cleanup() {
        this.bpW.submit(new C04101_ajK(this));
    }

    private void f(Set<String> set) {
        this.bpn.keySet().removeAll(set);
        for (Map<Integer, Set<String>> object : this.bpv.values()) {
            for (Set<String> set2 : object.values()) {
                set2.removeAll(set);
            }
        }
        for (Set set3 : this.bpo.values()) {
            set3.removeAll(set);
        }
    }

    private void aHo() {
        if (this.bpw == null || this.bpw.isEmpty()) {
            return;
        }
        if (this.bpF == 0L || (System.currentTimeMillis() - this.bpF) % 60000L > 15000L) {
            return;
        }
        while (!this.bpw.isEmpty()) {
            try {
                int n = this.bpw.pop();
                this.fp(n);
            }
            catch (NoSuchElementException noSuchElementException) {}
        }
    }

    private void aHp() {
        if (this.bpw == null) {
            this.fp(0);
        }
    }

    public void aHq() {
        try {
            this.bpH = this.bpo.size();
            HashSet<String> hashSet = new HashSet<String>();
            for (Set<String> object : this.bpo.values()) {
                hashSet.addAll(object);
            }
            this.bpJ = hashSet.size();
            this.bpI = this.bpv.size();
            hashSet = new HashSet();
            for (Map map : this.bpv.values()) {
                for (Set set : map.values()) {
                    hashSet.addAll(set);
                }
            }
            this.bpK = hashSet.size();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public int a(String string, boolean bl, String ... stringArray) {
        String[] stringArray2 = string.split("\n");
        for (int i = stringArray2.length - 1; i >= 0; --i) {
            String string2 = stringArray2[i].trim();
            for (String string3 : bpl) {
                for (int j = 0; j < stringArray.length; ++j) {
                    if (bl) {
                        if (string2.contains(string3 + " " + stringArray[j])) {
                            return j;
                        }
                        if (!string2.contains(string3 + " DUNGEON " + stringArray[j])) continue;
                        return j;
                    }
                    if (string2.endsWith(string3 + " " + stringArray[j])) {
                        return j;
                    }
                    if (!string2.endsWith(string3 + " DUNGEON " + stringArray[j])) continue;
                    return j;
                }
            }
        }
        return -1;
    }

    private void k(JsonObject jsonObject) {
        if (this.bps == null) {
            this.bps = C05125_db.minecraft.UQ().WM().toString().replaceAll("-", "");
        }
        String string = jsonObject.get("uuid").getAsString();
        String string2 = jsonObject.get("auctioneer").getAsString();
        long l = jsonObject.get("end").getAsLong();
        double d2 = jsonObject.get("starting_bid").getAsDouble();
        double d3 = jsonObject.get("highest_bid_amount").getAsDouble();
        int n = jsonObject.get("bids").getAsJsonArray().size();
        boolean bl = false;
        if (jsonObject.has("bin")) {
            bl = jsonObject.get("bin").getAsBoolean();
        }
        String string3 = jsonObject.get("category").getAsString();
        String string4 = jsonObject.get("extra").getAsString().toLowerCase(Locale.ROOT);
        String string5 = jsonObject.get("item_name").getAsString();
        String string6 = jsonObject.get("item_lore").getAsString();
        String string7 = jsonObject.get("item_bytes").getAsString();
        String string8 = jsonObject.get("tier").getAsString();
        if (string8.equals("SUPREME")) {
            string8 = "DIVINE";
        }
        JsonArray jsonArray = jsonObject.get("bids").getAsJsonArray();
        this.bpM.add(string);
        try {
            Object object;
            int n2;
            int n3;
            Object object3;
            Object object4;
            C02425_VO c02425_VO;
            try {
                c02425_VO = C05125_db.minecraft.Vq().f(new ByteArrayInputStream(Base64.decodeBase64((String)string7)));
            }
            catch (IOException iOException) {
                return;
            }
            C02425_VO c02425_VO2 = c02425_VO.n("i", 10).cY(0).en("tag");
            String string9 = this.p(c02425_VO2);
            C02425_VO c02425_VO3 = c02425_VO2.en("display");
            if (c02425_VO3.m("Lore", 9)) {
                object4 = C05125_db.minecraft.Vq().ady();
                object3 = string6.split("\n");
                n3 = ((String[])object3).length;
                for (n2 = 0; n2 < n3; ++n2) {
                    String object22 = object3[n2];
                    object = C05125_db.minecraft.Vq().adx();
                    object.setString("Value", object22);
                    object4.g((C02425_VO)object);
                }
                c02425_VO3.a("Lore", (C02426_VP)object4);
            }
            c02425_VO2.a("display", c02425_VO3);
            c02425_VO.n("i", 10).cY(0).a("tag", c02425_VO2);
            if (string5.equals("Attribute Shard") && string6.contains("\n")) {
                Object object5;
                object4 = C02489_WZ.getTextWithoutFormattingCodes(string6.split("\n")[0]);
                if (((String)object4).contains("\u2716")) {
                    object4 = ((String)object4).replace(" \u2716", "");
                }
                if (((Object)(object3 = ((String)object4).split(" "))).length >= 2 && !((String)(object5 = object3[((Object)object3).length - 1])).equals("the")) {
                    C02425_VO c02425_VO4 = C05125_db.minecraft.Vq().adx();
                    C02425_VO n6 = C05125_db.minecraft.Vq().adx();
                    object = new StringBuilder();
                    for (int i = 0; i < ((Object)object3).length - 1; ++i) {
                        ((StringBuilder)object).append((String)object3[i]);
                        ((StringBuilder)object).append(" ");
                    }
                    object4 = ((StringBuilder)object).substring(0, ((StringBuilder)object).lastIndexOf(" ")).toLowerCase(Locale.ROOT);
                    object5 = C06993_bZ.parseString((String)object3[((Object)object3).length - 1]);
                    try {
                        c02425_VO4.o((String)object4, Integer.parseInt((String)object5));
                        n6.a("enchantments", c02425_VO4);
                        c02425_VO2.a("ExtraAttributes", n6);
                    }
                    catch (NumberFormatException numberFormatException) {
                        LOGGER.error("Error parsing auction enchantment {} {} {}", (Object)string5, object, (Object)string6, (Object)numberFormatException);
                    }
                    string4 = string4 + " " + (String)object4;
                    c02425_VO2.a("ench", C05125_db.minecraft.Vq().ady());
                }
            }
            if (c02425_VO2.m("ExtraAttributes", 10) && (object4 = c02425_VO2.en("ExtraAttributes")).m("enchantments", 10)) {
                object3 = object4.en("enchantments");
                for (String string10 : object3.adz()) {
                    String string11 = string10.toLowerCase(Locale.ROOT).replace("ultimate_", "").replace("_", " ");
                    int n4 = object3.ek(string10);
                    String string12 = n4 >= 1 && n4 <= 20 ? bpj[n4 - 1] : String.valueOf(n4);
                    string4 = string4.replace(string11, string11 + " " + string12);
                }
            }
            int n5 = 0;
            for (String string13 : string4.split(" ")) {
                String string14 = C02489_WZ.stripColorCodesIncludingInvalid(string13).toLowerCase(Locale.ROOT);
                if (string14.length() > 0) {
                    Set<String> set;
                    Map<Integer, Set<String>> map = this.bpv.get(string14);
                    if (map == null) {
                        map = new HashMap<Integer, Set<String>>();
                        this.bpv.put(string14, map);
                    }
                    if ((set = map.get(n5)) == null) {
                        set = new HashSet<String>();
                        map.put(n5, set);
                    }
                    set.add(string);
                }
                ++n5;
            }
            object3 = new ArrayList();
            for (n3 = 0; n3 < jsonArray.size(); ++n3) {
                JsonObject jsonObject2 = jsonArray.get(n3).getAsJsonObject();
                C04108_ajR c04108_ajR = new C04108_ajR(jsonObject2.get("auction_id").getAsString(), jsonObject2.get("bidder").getAsString(), jsonObject2.get("amount").getAsLong(), jsonObject2.get("timestamp").getAsLong());
                if (c04108_ajR.aHB().equalsIgnoreCase(this.bps)) {
                    this.bpp.add(string);
                }
                object3.add(c04108_ajR);
            }
            n3 = -1;
            if (this.a(string6, true, "DUNGEON") >= 0) {
                int n6;
                n3 = 0;
                boolean bl2 = false;
                while ((n2 = string5.indexOf(10026, n6)) != -1) {
                    ++n3;
                    n6 = n2 + 1;
                }
            }
            String string12 = string3;
            int n7 = this.a(string6, true, "SWORD", "FISHING ROD", "PICKAXE", "AXE", "SHOVEL", "PET ITEM", "TRAVEL SCROLL", "REFORGE STONE", "BOW");
            if (n7 >= 0 && n7 < bpk.length) {
                string12 = bpk[n7];
            }
            if (string12.equals("consumables") && string4.contains("enchanted book")) {
                string12 = "ebook";
            }
            if (string12.equals("consumables") && string4.endsWith("potion")) {
                string12 = "potion";
            }
            if (string12.equals("misc") && string4.contains("rune")) {
                string12 = "rune";
            }
            if (string12.equals("misc") && string6.split("\n")[0].endsWith("Furniture")) {
                string12 = "furniture";
            }
            if (string6.split("\n")[0].endsWith("Pet") || string6.split("\n")[0].endsWith("Mount")) {
                string12 = "pet";
            }
            if (string7 == null) {
                return;
            }
            C04099_ajI c04099_ajI = new C04099_ajI(string2, l, d2, d3, n, bl, string12, string8, n3, string7, (List<C04108_ajR>)object3);
            if (c02425_VO2.ej("ench")) {
                C02425_VO c02425_VO4;
                int n8;
                c04099_ajI.enchLevel = 1;
                if (c02425_VO2.m("ExtraAttributes", 10) && (n8 = (c02425_VO4 = c02425_VO2.en("ExtraAttributes")).ek("hot_potato_count")) == 10) {
                    c04099_ajI.enchLevel = 2;
                }
            }
            this.bpn.put(string, c04099_ajI);
            if (!this.bpo.containsKey(string9)) {
                HashSet<String> hashSet = new HashSet<String>();
                hashSet.add(string);
                this.bpo.put(string9, hashSet);
            } else {
                this.bpo.get(string9).add(string);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void fp(int n) {
        this.a(null, "skyblock/auctions", Collections.singletonMap("page", Integer.toString(n)), new C04103_ajM(this, n), new C04104_ajN(this, n));
    }

    public JsonObject l(C02425_VO c02425_VO) {
        return this.m(c02425_VO.n("i", 10).cY(0));
    }

    /*
     * WARNING - void declaration
     */
    public JsonObject m(C02425_VO c02425_VO) {
        C02425_VO c02425_VO2;
        String string;
        if (c02425_VO.adz().size() == 0) {
            return null;
        }
        int n = c02425_VO.getShort("id");
        short s = c02425_VO.getShort("Damage");
        short s2 = c02425_VO.getShort("Count");
        c02425_VO = c02425_VO.en("tag");
        if (n == 141) {
            n = 391;
        }
        if ((string = this.p(c02425_VO)) == null) {
            return null;
        }
        C02425_VO c02425_VO3 = c02425_VO.en("display");
        String[] jsonObject = this.n(c02425_VO);
        C02442_Vf c02442_Vf = C05125_db.minecraft.UX().cO(n);
        String string2 = "null";
        if (c02442_Vf != null) {
            string2 = C05125_db.getInstance().fr().is1_14AndUp() ? "minecraft:" + C06994_ba.idToNewName(n, s) : C05125_db.minecraft.UX().cN(c02442_Vf.aaq());
        }
        String string3 = c02425_VO3.getString("Name");
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("internalname", string);
        jsonObject2.addProperty("itemid", string2);
        jsonObject2.addProperty("displayname", string3);
        if (c02425_VO.m("ExtraAttributes", 10)) {
            void var13_15;
            String string4;
            c02425_VO2 = c02425_VO.en("ExtraAttributes");
            Object object = null;
            Object object2 = c02425_VO2.adz().iterator();
            while (object2.hasNext()) {
                string4 = object2.next();
                if (!string4.endsWith("backpack_data") && !string4.equals("new_year_cake_bag_data")) continue;
                byte[] byArray = c02425_VO2.getByteArray(string4);
                break;
            }
            if (var13_15 != null) {
                object2 = new JsonArray();
                for (String string5 : var13_15) {
                    object2.add((JsonElement)new JsonPrimitive((Number)((byte)string5)));
                }
                jsonObject2.add("item_contents", (JsonElement)object2);
            }
            if (c02425_VO2.ej("dungeon_item_level")) {
                jsonObject2.addProperty("dungeon_item_level", (Number)c02425_VO2.ek("dungeon_item_level"));
            }
            if ((object2 = c02425_VO2.en("enchantments")) != null) {
                string4 = new JsonObject();
                for (String string6 : object2.adz()) {
                    string4.addProperty(string6, (Number)object2.ek(string6));
                }
                jsonObject2.add("enchantments", (JsonElement)string4);
            }
        }
        if (jsonObject != null && jsonObject.length > 0) {
            c02425_VO2 = new JsonArray();
            for (String string7 : jsonObject) {
                c02425_VO2.add((JsonElement)new JsonPrimitive(string7));
            }
            jsonObject2.add("lore", (JsonElement)c02425_VO2);
        }
        jsonObject2.addProperty("damage", (Number)s);
        if (s2 > 1) {
            jsonObject2.addProperty("count", (Number)s2);
        }
        if (c02425_VO.ej("SkullOwner")) {
            jsonObject2.addProperty("SkullOwnerId", c02425_VO.en("SkullOwner").getString("Id"));
            jsonObject2.addProperty("SkullOwnerProperties", c02425_VO.en("SkullOwner").en("Properties").n("textures", 10).cY(0).getString("Value"));
        }
        if (c02425_VO.en("display").ej("color")) {
            jsonObject2.addProperty("color", (Number)c02425_VO.en("display").ek("color"));
        }
        return jsonObject2;
    }

    public String[] n(C02425_VO c02425_VO) {
        String[] stringArray;
        block4: {
            C02425_VO c02425_VO2;
            block3: {
                stringArray = new String[]{};
                c02425_VO2 = c02425_VO.en("display");
                if (!c02425_VO2.m("Lore", 9)) break block3;
                C02426_VP c02426_VP = c02425_VO2.n("Lore", 8);
                if (c02426_VP.adB() == 0) {
                    c02426_VP = c02425_VO2.n("Lore", 10);
                }
                stringArray = new String[c02426_VP.adB()];
                for (int i = 0; i < c02426_VP.adB(); ++i) {
                    stringArray[i] = c02426_VP.cZ(i);
                }
                break block4;
            }
            if (!c02425_VO2.m("Lore", 10)) break block4;
            C02426_VP c02426_VP = c02425_VO2.n("Lore", 10);
            stringArray = new String[c02426_VP.adB()];
            for (int i = 0; i < c02426_VP.adB(); ++i) {
                stringArray[i] = c02426_VP.cZ(i);
            }
        }
        return stringArray;
    }

    public String o(C02425_VO c02425_VO) {
        StringBuilder stringBuilder;
        block6: {
            C02425_VO c02425_VO2;
            block7: {
                block5: {
                    stringBuilder = new StringBuilder();
                    c02425_VO2 = c02425_VO.en("display");
                    if (C05125_db.getInstance().fr().is1_20_6AndUp()) {
                        c02425_VO2 = c02425_VO.en("components");
                    }
                    if (!c02425_VO2.m("Lore", 9)) break block5;
                    C02426_VP c02426_VP = c02425_VO2.n("Lore", 8);
                    if (c02426_VP.adB() == 0) {
                        c02426_VP = c02425_VO2.n("Lore", 10);
                    }
                    for (int i = 0; i < c02426_VP.adB(); ++i) {
                        stringBuilder.append(c02426_VP.cZ(i)).append(" ");
                    }
                    break block6;
                }
                if (!c02425_VO2.m("Lore", 10)) break block7;
                C02426_VP c02426_VP = c02425_VO2.n("Lore", 10);
                for (int i = 0; i < c02426_VP.adB(); ++i) {
                    stringBuilder.append(c02426_VP.cZ(i)).append(" ");
                }
                break block6;
            }
            if (!c02425_VO2.ej("minecraft:lore")) break block6;
            C02426_VP c02426_VP = c02425_VO2.em("minecraft:lore");
            for (int i = 0; i < c02426_VP.adB(); ++i) {
                stringBuilder.append(c02426_VP.cZ(i)).append(" ");
            }
        }
        return stringBuilder.toString();
    }

    public String p(C02425_VO c02425_VO) {
        String string = null;
        if (c02425_VO != null && c02425_VO.m("ExtraAttributes", 10)) {
            String string2;
            Object object;
            Object object2;
            C02425_VO c02425_VO2 = c02425_VO.en("ExtraAttributes");
            if (c02425_VO2.m("id", 8)) {
                string = c02425_VO2.getString("id").replaceAll(":", "-");
            }
            if ("PET".equals(string) && ((String)(object2 = c02425_VO2.getString("petInfo"))).length() > 0) {
                object = (JsonObject)C05125_db.iR.fromJson((String)object2, JsonObject.class);
                string = object.get("type").getAsString();
                switch (string2 = object.get("tier").getAsString()) {
                    case "COMMON": {
                        string = string + ";0";
                        break;
                    }
                    case "UNCOMMON": {
                        string = string + ";1";
                        break;
                    }
                    case "RARE": {
                        string = string + ";2";
                        break;
                    }
                    case "EPIC": {
                        string = string + ";3";
                        break;
                    }
                    case "LEGENDARY": {
                        string = string + ";4";
                    }
                }
            }
            if ("ENCHANTED_BOOK".equals(string) && (object = (object2 = c02425_VO2.en("enchantments")).adz().iterator()).hasNext()) {
                string2 = (String)object.next();
                string = string2.toUpperCase(Locale.ROOT) + ";" + object2.ek(string2);
            }
            if (("RUNE".equals(string) || "UNIQUE_RUNE".equals(string)) && (object = (object2 = c02425_VO2.en("runes")).adz().iterator()).hasNext()) {
                string2 = (String)object.next();
                string = string + ":" + string2.toUpperCase(Locale.ROOT) + ":" + object2.ek(string2);
            }
            if (("PARTY_HAT_CRAB".equals(string) || "PARTY_HAT_CRAB_ANIMATED".equals(string)) && (object2 = c02425_VO2.getString("party_hat_color")) != null) {
                string = string + "_" + ((String)object2).toUpperCase(Locale.ROOT);
            }
            if ("PARTY_HAT_SLOTH".equals(string) && (object2 = c02425_VO2.getString("party_hat_emoji")) != null) {
                string = string + "_" + ((String)object2).toUpperCase(Locale.ROOT);
            }
        }
        return string;
    }

    @NotNull
    public C02444_Vh a(JsonObject jsonObject, boolean bl) {
        return this.a(jsonObject, bl, true, false);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @NotNull
    public C02444_Vh a(JsonObject jsonObject, boolean bl, boolean bl2, boolean bl3) {
        C02444_Vh c02444_Vh;
        if (jsonObject == null) {
            return C05125_db.minecraft.UX().a(C02449_Vm.PAINTING, 1, 10);
        }
        String string = jsonObject.get("internalname").getAsString();
        if (bl) {
            if (this.bpt.containsKey(string)) {
                c02444_Vh = this.bpt.get(string);
                if (!c02444_Vh.isEmpty()) return c02444_Vh.aaM();
                if (bl3) {
                    return C02450_Vn.aLm;
                }
            } else if (bl3) {
                this.bpt.put(string, null);
                bpm.submit(new C04105_ajO(this, jsonObject, bl2));
                return C02450_Vn.aLm;
            }
        }
        if (C05125_db.minecraft.UX().n(C05125_db.jd.dY(jsonObject.get("itemid").getAsString())) != null) {
            c02444_Vh = jsonObject.get("itemid") != null ? C05125_db.minecraft.UX().b(C05125_db.minecraft.UX().n(C05125_db.jd.dY(jsonObject.get("itemid").getAsString()))) : C02450_Vn.aLm;
        } else {
            C02444_Vh c02444_Vh2 = c02444_Vh = jsonObject.get("itemid") != null ? C05125_db.minecraft.UX().b(C05125_db.minecraft.UX().l(C05125_db.jd.dY(jsonObject.get("itemid").getAsString())).akE()) : C02450_Vn.aLm;
        }
        if (!c02444_Vh.isEmpty() && jsonObject.has("count")) {
            c02444_Vh.cQ(jsonObject.get("count").getAsInt());
        }
        if (!c02444_Vh.isEmpty() && c02444_Vh.kC() == null) {
            c02444_Vh = C05125_db.minecraft.UX().a(C02382_UY.STONE, 0, 255);
        } else if (!c02444_Vh.isEmpty()) {
            Object object;
            Object object22;
            HashMap<String, String> hashMap;
            if (jsonObject.has("damage")) {
                c02444_Vh.cP(jsonObject.get("damage").getAsInt());
            }
            C02425_VO c02425_VO = C05125_db.minecraft.Vq().adx();
            C02425_VO c02425_VO2 = C05125_db.minecraft.Vq().adx();
            boolean bl4 = false;
            boolean bl5 = false;
            if (jsonObject.has("dungeon_item_level")) {
                c02425_VO2.o("dungeon_item_level", jsonObject.get("dungeon_item_level").getAsInt());
                bl5 = true;
            }
            if (jsonObject.has("enchantments")) {
                hashMap = C05125_db.minecraft.Vq().adx();
                for (Object object22 : jsonObject.getAsJsonObject("enchantments").entrySet()) {
                    hashMap.o((String)object22.getKey(), ((JsonElement)object22.getValue()).getAsInt());
                }
                c02425_VO2.a("enchantments", (C02425_VO)((Object)hashMap));
                bl5 = true;
            }
            if (jsonObject.has("SkullOwnerId") && jsonObject.has("SkullOwnerProperties")) {
                hashMap = C05125_db.minecraft.Vq().adx();
                object = C05125_db.minecraft.Vq().adx();
                object22 = C05125_db.minecraft.Vq().ady();
                if (C05125_db.getInstance().fr().is1_16AndUp()) {
                    hashMap.b("Id", C04569_asB.kd(jsonObject.get("SkullOwnerId").getAsString()));
                } else {
                    hashMap.setString("Id", jsonObject.get("SkullOwnerId").getAsString());
                }
                hashMap.a("Properties", (C02425_VO)object);
                object.a("textures", (C02426_VP)object22);
                C02425_VO c02425_VO3 = C05125_db.minecraft.Vq().adx();
                c02425_VO3.setString("Value", jsonObject.get("SkullOwnerProperties").toString());
                object22.g(c02425_VO3);
                c02425_VO.a("SkullOwner", (C02425_VO)((Object)hashMap));
                bl4 = true;
            }
            if (bl5) {
                c02425_VO.a("ExtraAttributes", c02425_VO2);
                bl4 = true;
            }
            if (bl4) {
                c02444_Vh.e(c02425_VO);
            }
            hashMap = new HashMap();
            if (bl2) {
                hashMap = this.a(c02444_Vh.aaO(), -1);
                object = jsonObject.get("displayname").getAsString();
                for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                    object = ((String)object).replace("{" + entry.getKey() + "}", entry.getValue());
                }
                c02444_Vh.dR((String)object);
            }
            if (jsonObject.has("lore")) {
                object = new ArrayList();
                for (JsonElement jsonElement : jsonObject.get("lore").getAsJsonArray()) {
                    object.add(jsonElement.getAsString());
                }
                object22 = c02444_Vh.aaO() != null && c02444_Vh.aaO().ej("display") ? c02444_Vh.aaO().en("display") : C05125_db.minecraft.Vq().adx();
                object22.a("Lore", this.a(jsonObject.get("lore").getAsJsonArray(), hashMap));
                C02425_VO c02425_VO4 = c02444_Vh.aaO() != null ? c02444_Vh.aaO() : C05125_db.minecraft.Vq().adx();
                c02425_VO4.a("display", (C02425_VO)object22);
                c02444_Vh.e(c02425_VO4);
            }
            if (jsonObject.has("color")) {
                c02444_Vh.cR(jsonObject.get("color").getAsInt());
            }
        }
        if (!bl) return c02444_Vh;
        this.bpt.put(string, c02444_Vh);
        return c02444_Vh;
    }

    public C02426_VP a(JsonArray jsonArray, HashMap<String, String> hashMap) {
        C02426_VP c02426_VP = C05125_db.minecraft.Vq().ady();
        for (JsonElement jsonElement : jsonArray) {
            String string = jsonElement.getAsString();
            if (string.contains("Click to view recipes!") || string.contains("Click to view recipe!")) continue;
            for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                string = string.replace("{" + entry.getKey() + "}", entry.getValue());
            }
            C02425_VO c02425_VO = C05125_db.minecraft.Vq().adx();
            c02425_VO.setString("Value", string);
            c02426_VP.g(c02425_VO);
        }
        return c02426_VP;
    }

    public HashMap<String, String> a(C02425_VO c02425_VO, int n) {
        C02425_VO c02425_VO2;
        String string = null;
        String string2 = null;
        if (c02425_VO != null && c02425_VO.ej("ExtraAttributes") && (c02425_VO2 = c02425_VO.en("ExtraAttributes")).ej("petInfo")) {
            String string3;
            String string4 = c02425_VO2.getString("petInfo");
            JsonObject jsonObject = (JsonObject)C05125_db.iR.fromJson(string4, JsonObject.class);
            string = jsonObject.get("type").getAsString();
            string2 = jsonObject.get("tier").getAsString();
            if (jsonObject.has("heldItem") && (string3 = jsonObject.get("heldItem").getAsString()).equals("PET_ITEM_TIER_BOOST")) {
                switch (string2) {
                    case "COMMON": {
                        string2 = "UNCOMMON";
                        break;
                    }
                    case "UNCOMMON": {
                        string2 = "RARE";
                        break;
                    }
                    case "RARE": {
                        string2 = "EPIC";
                        break;
                    }
                    case "EPIC": {
                        string2 = "LEGENDARY";
                    }
                }
            }
        }
        return this.b(string, string2, n);
    }

    public HashMap<String, String> b(String string, String string2, int n) {
        HashMap<String, String> hashMap;
        block13: {
            Map<String, Map<C04574_asG, JsonObject>> map = null;
            if (string != null && string2 != null) {
                map = C04083_ait.bhy.aGh();
            }
            hashMap = new HashMap<String, String>();
            if (n < 1) {
                hashMap.put("LVL", "1\u27a1100");
            } else {
                hashMap.put("LVL", "" + n);
            }
            if (map == null || !map.containsKey(string)) break block13;
            Map<C04574_asG, JsonObject> map2 = map.get(string);
            C04574_asG c04574_asG = C04574_asG.COMMON;
            try {
                c04574_asG = C04574_asG.valueOf(string2);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                // empty catch block
            }
            if (map2.containsKey((Object)c04574_asG)) {
                JsonObject jsonObject = map2.get((Object)c04574_asG).getAsJsonObject();
                if (jsonObject == null || !jsonObject.has("1") || !jsonObject.has("100")) {
                    return hashMap;
                }
                JsonObject jsonObject2 = jsonObject.get("1").getAsJsonObject();
                JsonObject jsonObject3 = jsonObject.get("100").getAsJsonObject();
                if (n < 1) {
                    JsonArray jsonArray = jsonObject2.get("otherNums").getAsJsonArray();
                    JsonArray jsonArray2 = jsonObject3.get("otherNums").getAsJsonArray();
                    for (int i = 0; i < jsonArray2.size(); ++i) {
                        hashMap.put("" + i, this.G(Math.floor(jsonArray.get(i).getAsFloat() * 10.0f) / 10.0) + "\u27a1" + this.G(Math.floor(jsonArray2.get(i).getAsFloat() * 10.0f) / 10.0));
                    }
                    for (Map.Entry entry : jsonObject3.get("statNums").getAsJsonObject().entrySet()) {
                        int n2 = (int)Math.floor(((JsonElement)entry.getValue()).getAsFloat());
                        int n3 = (int)Math.floor(jsonObject2.get("statNums").getAsJsonObject().get((String)entry.getKey()).getAsFloat());
                        String string3 = (n3 > 0 ? "+" : "") + n3 + "\u27a1" + n2;
                        hashMap.put((String)entry.getKey(), string3);
                    }
                } else {
                    float f2 = (float)(100 - n) / 99.0f;
                    float f3 = (float)(n - 1) / 99.0f;
                    JsonArray jsonArray = jsonObject2.get("otherNums").getAsJsonArray();
                    JsonArray jsonArray3 = jsonObject3.get("otherNums").getAsJsonArray();
                    for (int i = 0; i < jsonArray3.size(); ++i) {
                        float f4 = jsonArray.get(i).getAsFloat() * f2 + jsonArray3.get(i).getAsFloat() * f3;
                        hashMap.put("" + i, this.G(Math.floor(f4 * 10.0f) / 10.0));
                    }
                    for (Map.Entry entry : jsonObject3.get("statNums").getAsJsonObject().entrySet()) {
                        float f5 = ((JsonElement)entry.getValue()).getAsFloat();
                        float f6 = jsonObject2.get("statNums").getAsJsonObject().get((String)entry.getKey()).getAsFloat();
                        float f7 = f6 * f2 + f5 * f3;
                        String string4 = (f6 > 0.0f ? "+" : "") + (int)Math.floor(f7);
                        hashMap.put((String)entry.getKey(), string4);
                    }
                }
            }
        }
        return hashMap;
    }

    public String G(double d2) {
        if (d2 % 1.0 == 0.0) {
            return String.valueOf((int)d2);
        }
        return String.valueOf(d2);
    }

    public void a(String string, String string2, Map<String, String> map, C03786_adN<JsonObject> c03786_adN, Runnable runnable) {
        this.a(this.a(string != null ? string.trim() : null, string2, map), c03786_adN, runnable);
    }

    public void a(String string, C03786_adN<JsonObject> c03786_adN, Runnable runnable) {
        this.bpW.submit(new C04106_ajP(this, c03786_adN, string, runnable));
    }

    public boolean aHr() {
        C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
        if (c02508_Ws == null || !c02508_Ws.afO()) {
            return false;
        }
        String string = c02508_Ws.afQ().ZR().trim();
        return string.contains("Auction View") || string.contains("BIN Auction View");
    }

    /*
     * Exception decompiling
     */
    public JsonObject hj(String var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public String a(String string, String string2, Map<String, String> map) {
        StringBuilder stringBuilder = new StringBuilder("https://api.hypixel.net/" + string2);
        boolean bl = true;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (bl && string == null) {
                stringBuilder.append("?");
                bl = false;
            } else {
                stringBuilder.append("&");
            }
            stringBuilder.append(entry.getKey()).append("=").append(entry.getValue());
        }
        return stringBuilder.toString();
    }

    public Map<String, C04099_ajI> aHs() {
        return this.bpn;
    }

    public Set<String> aHt() {
        return this.bpM;
    }

    public void g(Set<String> set) {
        this.bpM = set;
    }

    public List<String> aHu() {
        return this.bpN;
    }

    public void a(C05717_ok c05717_ok) {
        try {
            ArrayList<String> arrayList = new ArrayList<String>(this.bpM);
            Collections.sort(arrayList, new C04107_ajQ(this, c05717_ok));
            this.bpN = arrayList;
        }
        catch (Exception exception) {
            this.bpQ = true;
        }
    }

    public void fj(boolean bl) {
        this.bpO = bl;
    }

    public boolean aHv() {
        return this.bpO;
    }

    @NotNull
    public C02444_Vh hk(String string) {
        C02437_Va c02437_Va = C05125_db.minecraft.UT().afQ();
        List<C02444_Vh> list = c02437_Va.getContents();
        if (list.isEmpty()) {
            return C02450_Vn.aLm;
        }
        C02444_Vh c02444_Vh = c02437_Va.cJ(13);
        if (!c02444_Vh.isEmpty()) {
            C04099_ajI c04099_ajI;
            long l;
            if (C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()).equalsIgnoreCase("loading...")) {
                return C02450_Vn.aLm;
            }
            String string2 = this.M(c02444_Vh);
            if (string2 != null && (l = this.hm(string2)) > 0L && (c04099_ajI = this.bpn.get(string)) != null) {
                c04099_ajI.end = System.currentTimeMillis() + l;
            }
        }
        this.bpR = c02437_Va;
        return c02444_Vh;
    }

    @NotNull
    public C02444_Vh aHw() {
        C02437_Va c02437_Va = C05125_db.minecraft.UT().afQ();
        List<C02444_Vh> list = c02437_Va.getContents();
        if (list.isEmpty()) {
            return C02450_Vn.aLm;
        }
        C02444_Vh c02444_Vh = c02437_Va.cJ(33);
        C02444_Vh c02444_Vh2 = c02437_Va.cJ(31);
        if (c02444_Vh.isEmpty() || c02444_Vh.getDisplayName().equals(" ")) {
            if (c02444_Vh2.isEmpty() || c02444_Vh2.getDisplayName().equals(" ")) {
                return C02450_Vn.aLm;
            }
            c02444_Vh = c02444_Vh2;
        }
        if (C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()).equalsIgnoreCase("loading...")) {
            return C02450_Vn.aLm;
        }
        if (this.bpR != null && this.bpR.equals(c02437_Va)) {
            return C02450_Vn.aLm;
        }
        this.bpR = c02437_Va;
        return c02444_Vh;
    }

    public static String hl(String string) {
        return string.replaceAll("(?i)\\u00A7.", "");
    }

    public long hm(String string) {
        Object object;
        if (this.bpu.isEmpty()) {
            Pattern pattern = Pattern.compile("([0-9]+)d");
            Pattern pattern2 = Pattern.compile("([0-9]+)h");
            object = Pattern.compile("([0-9]+)m");
            Pattern pattern3 = Pattern.compile("([0-9]+)s");
            this.bpu.put(pattern, 86400000L);
            this.bpu.put(pattern2, 3600000L);
            this.bpu.put((Pattern)object, 60000L);
            this.bpu.put(pattern3, 1000L);
        }
        if (string != null) {
            long l = 0L;
            object = C04100_ajJ.hl(string);
            for (Map.Entry entry : this.bpu.entrySet()) {
                Matcher matcher = ((Pattern)entry.getKey()).matcher((CharSequence)object);
                if (!matcher.find()) continue;
                String string2 = matcher.group(1);
                l += Long.parseLong(string2) * (Long)entry.getValue();
            }
            return l;
        }
        return -1L;
    }

    public String a(C02444_Vh c02444_Vh, String string) {
        if (c02444_Vh.aaN()) {
            for (String string2 : this.n(c02444_Vh.aaO())) {
                if (!string2.trim().startsWith(string)) continue;
                return string2.substring(string.length());
            }
        }
        return null;
    }

    public void fq(int n) {
        this.bpV = n;
    }

    public int aHx() {
        return this.bpV;
    }

    public void hn(String string) {
        this.bpU = string;
    }

    public String aHy() {
        return this.bpU;
    }

    public void ho(String string) {
        this.bpT = string;
    }

    public String aHz() {
        return this.bpT;
    }

    public void fk(boolean bl) {
        this.bpQ = bl;
    }

    public boolean aHA() {
        return this.bpQ;
    }

    public String M(C02444_Vh c02444_Vh) {
        return this.a(c02444_Vh, (Object)((Object)C02489_WZ.GRAY) + "Ends in: ");
    }

    public String I(long l) {
        StringBuilder stringBuilder = new StringBuilder();
        int n = (int)(l / 1000L) % 60;
        int n2 = (int)(l / 60000L % 60L);
        int n3 = (int)(l / 3600000L % 24L);
        if (n3 >= 1) {
            stringBuilder.append(n3).append("h ");
        }
        if (n2 >= 1) {
            stringBuilder.append(n2).append("m ");
        }
        stringBuilder.append(n).append("s ");
        return stringBuilder.toString();
    }

    static /* synthetic */ Map a(C04100_ajJ c04100_ajJ) {
        return c04100_ajJ.bpn;
    }

    static /* synthetic */ Set b(C04100_ajJ c04100_ajJ) {
        return c04100_ajJ.bpp;
    }

    static /* synthetic */ void a(C04100_ajJ c04100_ajJ, Set set) {
        c04100_ajJ.f(set);
    }

    static /* synthetic */ LinkedList c(C04100_ajJ c04100_ajJ) {
        return c04100_ajJ.bpw;
    }

    static /* synthetic */ LinkedList a(C04100_ajJ c04100_ajJ, LinkedList linkedList) {
        c04100_ajJ.bpw = linkedList;
        return c04100_ajJ.bpw;
    }

    static /* synthetic */ long d(C04100_ajJ c04100_ajJ) {
        return c04100_ajJ.bpF;
    }

    static /* synthetic */ long a(C04100_ajJ c04100_ajJ, long l) {
        c04100_ajJ.bpF = l;
        return c04100_ajJ.bpF;
    }

    static /* synthetic */ void a(C04100_ajJ c04100_ajJ, JsonObject jsonObject) {
        c04100_ajJ.k(jsonObject);
    }
}

