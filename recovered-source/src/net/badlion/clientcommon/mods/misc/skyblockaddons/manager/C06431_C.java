/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.common.collect.Lists
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import net.badlion.a.C01931_Ly;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03207_aKA;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04088_aiy;
import net.badlion.a.C04089_aiz;
import net.badlion.a.C04362_aoG;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C04366_aoK;
import net.badlion.a.C04375_aoT;
import net.badlion.a.C04376_aoU;
import net.badlion.a.C04489_aqb;
import net.badlion.a.C04574_asG;
import net.badlion.a.C04610_asq;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05246_fq;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06432_D;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06982_bO;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06431_C
extends C04054_aiQ {
    private static final Logger LOGGER = LogManager.getLogger(C06431_C.class);
    public static final List<Character> bnl = new ArrayList<Character>();
    private static final int bnm = 30;
    private static final NavigableMap<Double, String> bnn = new TreeMap<Double, String>();
    private static final String bno = "blc/skyblock/ExtraItemData.json";
    private static final String bmv = "blc/skyblock/items.json";
    private static final String bnp = "blc/skyblock/petnums.json";
    private static final String bnq = "BLClient-Skyblock/favorite-items.json";
    private static final Pattern bnr;
    private static volatile boolean bns;
    private final Map<String, C04375_aoT> bnt = new HashMap<String, C04375_aoT>();
    private final Map<String, C04364_aoI> bmx = new HashMap<String, C04364_aoI>();
    private final HashMap<String, String> bnu = new HashMap();
    private final TreeMap<String, C04364_aoI> bnv = new TreeMap();
    private Map<String, String> bnw = new HashMap<String, String>();
    private Map<String, Map<C04574_asG, JsonObject>> bnx = new HashMap<String, Map<C04574_asG, JsonObject>>();
    private volatile boolean bny = false;
    private volatile boolean bmA = false;
    private Map<String, N07862_a> bnz = new HashMap<String, N07862_a>();
    private Set<String> bnA = new HashSet<String>();
    private File bnB;
    private final transient Cache<String, C04364_aoI> bnC = Caffeine.newBuilder().expireAfterWrite(1L, TimeUnit.MINUTES).build();
    private long bnD;
    private int bnE = 0;

    public void aFZ() {
        this.f((C05246_fq)null);
    }

    @C04045_aiH
    private void f(C05246_fq c05246_fq) {
        if (this.bny || this.bmA) {
            return;
        }
        this.bny = true;
        C05125_db.jp.l(() -> {
            this.aGa();
            this.bmA = true;
            this.bny = false;
        });
    }

    private void aGa() {
        Object object;
        Object object3;
        Object object4;
        this.aGd();
        this.aGb();
        LOGGER.info("Loading skyblock pet numbers file!");
        InputStream inputStream = C07072_x.getResourceAsStream(bnp);
        if (inputStream != null) {
            try {
                object4 = C07072_x.j(inputStream);
                object3 = null;
                try {
                    this.bnx = (Map)C05125_db.iR.fromJson((Reader)object4, (Type)C06982_bO.a(HashMap.class, new Type[]{String.class, C06982_bO.a(HashMap.class, new Type[]{C04574_asG.class, JsonObject.class})}));
                }
                catch (Throwable throwable) {
                    object3 = throwable;
                    throw throwable;
                }
                finally {
                    if (object4 != null) {
                        if (object3 != null) {
                            try {
                                ((Reader)object4).close();
                            }
                            catch (Throwable throwable) {
                                ((Throwable)object3).addSuppressed(throwable);
                            }
                        } else {
                            ((Reader)object4).close();
                        }
                    }
                }
            }
            catch (Exception exception) {
                LOGGER.error("An error occurred while trying to load the skyblock pet numbers file!", (Throwable)exception);
            }
        } else {
            LOGGER.error("Unable to load the skyblock pet numbers file!");
        }
        object4 = new ConcurrentHashMap(1024, 0.75f, C01931_Ly.arN);
        LOGGER.info("Loading skyblock items file!");
        inputStream = C07072_x.getResourceAsStream(bmv);
        object3 = Executors.newSingleThreadExecutor();
        if (inputStream != null) {
            long l = System.currentTimeMillis();
            try {
                Throwable object22 = null;
                try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
                    Map<String, C04362_aoG> map = ((C04376_aoU)C05125_db.iR.fromJson((Reader)bufferedReader, C04376_aoU.class)).aHE();
                    object = new ArrayList(Lists.partition(new ArrayList<C04362_aoG>(map.values()), (int)(map.size() / C01931_Ly.arN)));
                    CountDownLatch countDownLatch = new CountDownLatch(object.size());
                    Iterator iterator = object.iterator();
                    while (iterator.hasNext()) {
                        Collection collection = (Collection)iterator.next();
                        object3.execute(() -> this.a(collection, (Map)object4, countDownLatch));
                    }
                    if (!countDownLatch.await(2L, TimeUnit.MINUTES)) {
                        LOGGER.error("Could not load skyblock items within 2 minutes");
                    }
                }
                catch (Throwable throwable) {
                    Throwable throwable2 = throwable;
                    throw throwable;
                }
            }
            catch (Exception exception) {
                LOGGER.error("An error occurred while trying to load the skyblock items file! " + exception.getMessage());
                LOGGER.catching((Throwable)exception);
            }
            LOGGER.error("Loading sb items took: " + (System.currentTimeMillis() - l) + " ms");
        } else {
            LOGGER.error("Unable to load the skyblock items file!");
        }
        object3.shutdown();
        Map.Entry[] entryArray = object4.entrySet().toArray(new Map.Entry[0]);
        Arrays.sort(entryArray, (entry, entry2) -> {
            String string;
            N07865_d n07865_d = (N07865_d)entry.getValue();
            N07865_d n07865_d2 = (N07865_d)entry2.getValue();
            String string2 = n07865_d.getName((String)entry.getKey());
            int n = string2.compareTo(string = n07865_d2.getName((String)entry2.getKey()));
            if (n == 0) {
                return n07865_d.Hw.getItemRarity().compareTo(n07865_d2.Hw.getItemRarity());
            }
            return n;
        });
        this.bmx.clear();
        for (Map.Entry entry3 : entryArray) {
            this.bmx.put((String)entry3.getKey(), ((N07865_d)entry3.getValue()).Hw);
        }
        this.bnu.clear();
        for (C04364_aoI c04364_aoI : this.bmx.values()) {
            String string = c04364_aoI.getInternalName();
            if (string != null && (string.endsWith("_MINIBOSS") || string.endsWith("_SC") || string.endsWith("_MONSTER") || string.endsWith("_BOSS") || string.endsWith("_ANIMAL")) || c04364_aoI.BB().isEmpty() || !c04364_aoI.BB().aaH()) continue;
            String string2 = C02489_WZ.getTextWithoutFormattingCodes(c04364_aoI.BB().getDisplayName());
            if (string2.equals("Enchanted Book")) {
                object = c04364_aoI.BB().dB(false).get(1);
                if (object == null) continue;
                object = C02489_WZ.getTextWithoutFormattingCodes((String)object);
                this.bnu.put("Enchanted Book;" + (String)object, string);
                continue;
            }
            this.bnu.put(string2, string);
        }
    }

    private void aGb() {
        try {
            URL uRL = new URL("https://api.hypixel.net/resources/skyblock/items");
            URLConnection uRLConnection = uRL.openConnection();
            try (InputStream inputStream = uRLConnection.getInputStream();){
                LOGGER.info("Loading dungeonize items from hypixel api!");
                this.h(inputStream);
            }
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            LOGGER.info("Loading dungeonize items file!");
            try (InputStream inputStream = C07072_x.getResourceAsStream(bno);){
                this.h(inputStream);
            }
            catch (Throwable throwable2) {
                throwable2.printStackTrace();
            }
            return;
        }
    }

    public Map<String, String> aGc() {
        this.aFZ();
        return this.bnw;
    }

    private void h(InputStream inputStream) {
        JsonObject jsonObject = new JsonParser().parse((Reader)new InputStreamReader(inputStream)).getAsJsonObject();
        if (jsonObject.has("success") && jsonObject.get("success").getAsBoolean()) {
            JsonArray jsonArray = jsonObject.get("items").getAsJsonArray();
            C04083_ait.bgY.c(jsonArray);
            C04083_ait.bgZ.c(jsonArray);
            C04083_ait.bha.c(jsonArray);
            HashMap<String, String> hashMap = new HashMap<String, String>();
            for (JsonElement jsonElement : jsonArray) {
                JsonObject jsonObject2 = jsonElement.getAsJsonObject();
                C04375_aoT c04375_aoT = C04375_aoT.m(jsonObject2);
                this.bnt.put(c04375_aoT.getId(), c04375_aoT);
                if (c04375_aoT.aSo()) continue;
                hashMap.put(c04375_aoT.getName(), c04375_aoT.getId());
            }
            C04489_aqb.addSackNames(hashMap);
            this.bnw = hashMap;
        }
    }

    private void aGd() {
        this.bnB = new File(C05125_db.minecraft.UF(), bnq);
        C05125_db.jp.l(this::aGe);
    }

    private void aGe() {
        if (this.bnB.isFile()) {
            try (BufferedReader bufferedReader = C07072_x.w(this.bnB);){
                Set set = (Set)C05125_db.iR.fromJson((Reader)bufferedReader, (Type)C06982_bO.a(Set.class, new Type[]{String.class}));
                if (set != null) {
                    this.bnA = set;
                }
            }
            catch (IOException iOException) {
                LOGGER.warn("Failed to load the favorite items file!", (Throwable)iOException);
            }
        } else {
            this.aGf();
        }
    }

    public void aGf() {
        File file = this.bnB.getParentFile();
        if (!file.isDirectory() && !file.mkdirs()) {
            LOGGER.warn("Couldn't create the favorite items file at " + this.bnB.getAbsolutePath());
            return;
        }
        try (BufferedWriter bufferedWriter = C07072_x.v(this.bnB);){
            C05125_db.iR.toJson(this.bnA, (Appendable)bufferedWriter);
        }
        catch (Exception exception) {
            LOGGER.error("Failed to write favorite items file: " + exception.getMessage(), (Throwable)exception);
        }
    }

    public void J(C02444_Vh c02444_Vh) {
        String string = this.K(c02444_Vh);
        if (string != null) {
            this.ha(string);
        }
    }

    public void ha(String string) {
        if (!this.bmx.containsKey(string)) {
            return;
        }
        String string2 = C04083_ait.bhB.getProfileName();
        if (string2 != null) {
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (!c04083_ait.profileUnlockedItems.containsKey(string2)) {
                c04083_ait.profileUnlockedItems.put(string2, new HashSet());
            }
            c04083_ait.profileUnlockedItems.get(string2).add(string);
        }
    }

    public JsonObject a(String string, C04574_asG c04574_asG) {
        Map<C04574_asG, JsonObject> map;
        String string2 = string;
        int n = string2.indexOf(59);
        if (n != -1) {
            string2 = string2.substring(0, n);
        }
        if ((map = this.bnx.get(string2)) != null) {
            return map.get((Object)c04574_asG);
        }
        return null;
    }

    public String K(C02444_Vh c02444_Vh) {
        String string = C04610_asq.ad(c02444_Vh);
        Optional<C02425_VO> optional = c02444_Vh.aaP();
        if (optional.isPresent()) {
            C02425_VO c02425_VO;
            Set<String> set;
            C02425_VO c02425_VO2 = optional.get();
            if ("PET".equals(string)) {
                String string2;
                JsonObject jsonObject;
                if (c02425_VO2.ej("petInfo") && (jsonObject = (JsonObject)C05125_db.iQ.fromJson(string2 = c02425_VO2.getString("petInfo"), JsonObject.class)) != null && jsonObject.has("type") && jsonObject.get("type").isJsonPrimitive() && jsonObject.getAsJsonPrimitive("type").isString()) {
                    String string3 = jsonObject.get("type").getAsString();
                    C04574_asG c04574_asG = C04574_asG.fromItem(c02444_Vh);
                    if (c04574_asG != null) {
                        return string3 + ";" + c04574_asG.ordinal();
                    }
                }
            } else if ("ENCHANTED_BOOK".equals(string) && c02425_VO2.ej("enchantments") && !(set = (c02425_VO = c02425_VO2.en("enchantments")).adz()).isEmpty()) {
                String string4 = set.iterator().next();
                return string4.toUpperCase(Locale.ROOT) + ";" + c02425_VO.ek(string4);
            }
        }
        return string;
    }

    public String hb(String string) {
        return this.bnu.get(string);
    }

    public C04364_aoI hc(String string) {
        C04364_aoI c04364_aoI = (C04364_aoI)this.bnC.getIfPresent((Object)(string = C02489_WZ.getTextWithoutFormattingCodes(string)));
        if (c04364_aoI != null) {
            return c04364_aoI;
        }
        for (C04364_aoI c04364_aoI2 : this.aFL().values()) {
            C02444_Vh c02444_Vh;
            String string2 = c04364_aoI2.getInternalName();
            if (string2 != null && (string2.endsWith("_MINIBOSS") || string2.endsWith("_SC") || string2.endsWith("_MONSTER") || string2.endsWith("_BOSS") || string2.endsWith("_ANIMAL")) || (c02444_Vh = c04364_aoI2.BB()).isEmpty() || !c02444_Vh.aaH() || !C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()).equalsIgnoreCase(string)) continue;
            this.bnC.put((Object)string, (Object)c04364_aoI2);
            return c04364_aoI2;
        }
        return null;
    }

    public Map<String, C04364_aoI> aFL() {
        if (!this.bmA) {
            return Collections.emptyMap();
        }
        return this.bmx;
    }

    public List<C04364_aoI> m(String string, boolean bl) {
        ArrayList<C04364_aoI> arrayList = new ArrayList<C04364_aoI>();
        HashSet<String> hashSet = new HashSet<String>();
        int n = 0;
        for (C04364_aoI c04364_aoI : this.aFL().values()) {
            List<String> list;
            String string2;
            String string3;
            boolean bl2;
            N07862_a n07862_a;
            String string4 = c04364_aoI.getInternalName();
            if (string4 != null && (string4.endsWith("_ARROW") || string4.startsWith("STARRED_") || string4.endsWith("_MINIBOSS") || string4.endsWith("_SC") || string4.endsWith("_MONSTER") || string4.endsWith("_BOSS") || string4.endsWith("_ANIMAL")) || c04364_aoI.BB().isEmpty() || !c04364_aoI.BB().aaH() || (n07862_a = this.aGl().get(c04364_aoI.getInternalName())) == null || bl && n07862_a.bazaar || !bl && !n07862_a.bazaar) continue;
            boolean bl3 = bl2 = n07862_a.average <= 0.0;
            if (n07862_a.bazaar) {
                bl2 &= n07862_a.lowestBin <= 0.0;
            }
            if (bl2 || !hashSet.add(string3 = C02489_WZ.getTextWithoutFormattingCodes(c04364_aoI.ix(string2 = (list = c04364_aoI.BB().dB(false)).size() >= 2 ? list.get(1) : c04364_aoI.getInternalName()))) || !string3.toLowerCase(Locale.ROOT).contains(string.toLowerCase(Locale.ROOT))) continue;
            arrayList.add(c04364_aoI);
            if (++n != 10) continue;
            break;
        }
        return arrayList;
    }

    public TreeMap<String, C04364_aoI> aGg() {
        if (this.bnv.isEmpty()) {
            this.bnv.putAll(this.bmx);
        }
        return this.bnv;
    }

    public Map<String, Map<C04574_asG, JsonObject>> aGh() {
        return this.bnx;
    }

    public boolean aGi() {
        return this.bmA;
    }

    public boolean aGj() {
        return bns;
    }

    public Map<String, C04375_aoT> aGk() {
        return this.bnt;
    }

    public Map<String, N07862_a> aGl() {
        return this.bnz;
    }

    @C04045_aiH
    private void f(C05223_fT c05223_fT) {
        long l = System.currentTimeMillis();
        if (l - this.bnD > 120000L) {
            this.bnD = l;
            if (this.bnE <= 0) {
                this.aGn();
                this.bnE = 15;
            } else {
                this.aGm();
                --this.bnE;
            }
        }
    }

    public boolean f(C04364_aoI c04364_aoI) {
        return this.bnA.contains(c04364_aoI.getInternalName());
    }

    public void g(C04364_aoI c04364_aoI) {
        this.bnA.add(c04364_aoI.getInternalName());
        this.aGf();
    }

    public void h(C04364_aoI c04364_aoI) {
        this.bnA.remove(c04364_aoI.getInternalName());
        this.aGf();
    }

    private static String j(JsonElement jsonElement) {
        String string = jsonElement.getAsString();
        int n = string.indexOf(46);
        if (n != -1) {
            String string2 = string.substring(0, Math.min(n + 2, string.length()));
            if ((n = string2.indexOf(".0")) != -1) {
                string2 = string2.substring(0, n);
            }
            return string2;
        }
        return string;
    }

    public static double e(double d2, int n) {
        double d3 = Math.pow(10.0, n);
        int n2 = (int)(d2 * d3);
        return (double)n2 / d3;
    }

    private static String f(double d2, int n) {
        if (Double.isNaN(d2)) {
            return "0";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(C06431_C.e(d2, n));
        int n2 = stringBuilder.indexOf(".");
        if (n2 == -1) {
            n2 = stringBuilder.indexOf(",");
        }
        if (n2 == -1) {
            return stringBuilder.toString();
        }
        int n3 = stringBuilder.length() - 1 - n2;
        for (int i = 0; i < n - n3; ++i) {
            stringBuilder.append('0');
        }
        return stringBuilder.toString();
    }

    public static String format(double d2) {
        return C06431_C.g(d2, 2);
    }

    public static String g(double d2, int n) {
        boolean bl;
        if (d2 == Double.MIN_VALUE) {
            return C06431_C.g(-9.223372036854776E18, n);
        }
        if (d2 < 0.0) {
            return "-" + C06431_C.g(-d2, n);
        }
        if (d2 < 1000.0) {
            return C06431_C.f(d2, n);
        }
        Map.Entry<Double, String> entry = bnn.floorEntry(d2);
        Double d3 = entry.getKey();
        String string = entry.getValue();
        double d4 = d2 / (d3 / 10.0);
        boolean bl2 = bl = d4 < 100.0 && d4 / 10.0 != d4 / 10.0;
        d4 = bl ? (d4 /= 10.0) : (d4 /= 10.0);
        String string2 = C06431_C.f(d4, n);
        return string2 + string;
    }

    private void aGm() {
        C05125_db.jp.l(() -> {
            try {
                String string = C05125_db.iR.toJson((Object)new C04088_aiy());
                LOGGER.debug("Sending skyblock bins request: {}", (Object)string);
                String string2 = C05125_db.getInstance().getWrapper().getHypixelData(string);
                LOGGER.debug("Got skyblock bins response: {}", (Object)string2);
                C04089_aiz c04089_aiz = (C04089_aiz)C05125_db.iR.fromJson(string2, C04089_aiz.class);
                if (c04089_aiz.success) {
                    for (Map.Entry<String, Double> entry : c04089_aiz.data.entrySet()) {
                        N07862_a n07862_a = this.bnz.get(entry.getKey());
                        if (n07862_a == null) continue;
                        n07862_a.currentLowestBin = entry.getValue();
                    }
                }
            }
            catch (Throwable throwable) {
                LOGGER.error("An error occurred during a skyblock api request", throwable);
            }
        });
    }

    private void aGn() {
        C05125_db.jp.l(() -> {
            try {
                Object object;
                String string = C05125_db.iR.toJson((Object)new N07864_c(null));
                LOGGER.debug("Checking Item Prices request: '{}'", (Object)string);
                N07863_b n07863_b = null;
                if (n07863_b == null) {
                    object = C05125_db.getInstance().getWrapper().getHypixelData(string);
                    LOGGER.debug("Checking Item Prices response: '{}'", object);
                    n07863_b = (N07863_b)C05125_db.iR.fromJson((String)object, N07863_b.class);
                }
                if (!n07863_b.success) {
                    LOGGER.warn("Error checking skyblock item prices");
                } else {
                    object = n07863_b.data.entrySet().stream().collect(Collectors.toMap(entry -> ((String)entry.getKey()).toUpperCase(Locale.ROOT), Map.Entry::getValue, (n07862_a, n07862_a2) -> n07862_a));
                    n07863_b.data.clear();
                    n07863_b.data.putAll(object);
                    this.bnz = n07863_b.data;
                }
                bns = true;
            }
            catch (Throwable throwable) {
                LOGGER.error("An error occurred during a skyblock api request", throwable);
            }
        });
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    private /* synthetic */ void a(Collection var1_1, Map var2_2, CountDownLatch var3_3) {
        try {
            for (C04362_aoG var5_6 : var1_1) {
                var6_7 = var5_6.aRY();
                if (var6_7 != null && var6_7.endsWith("_NPC")) continue;
                var7_8 = C03207_aKA.k(var5_6.aRW(), var5_6.aRX(), 1);
                if (var7_8.isEmpty()) {
                    C06431_C.LOGGER.error("Failed to load item with internal name " + var6_7 + ", 1.8 item ID " + var5_6.aRW() + ", and damage " + var5_6.aRX());
                    continue;
                }
                if (var5_6.aRZ() == null) continue;
                var8_9 = 1 << C04366_aoK.ALL.ordinal();
                var9_10 = C04574_asG.COMMON;
                try {
                    var10_11 = var5_6.aRZ();
                    var11_13 = null;
                    if (var10_11 != null) {
                        if (var5_6.aKm() != null && !var5_6.aKm().isEmpty() && (var12_15 = var10_11.indexOf("display:{}")) != -1) {
                            var13_16 = new StringBuilder("Lore:[");
                            var14_18 = 0;
                            for (String var16_20 : var5_6.aKm()) {
                                if (var14_18 > 0) {
                                    var13_16.append(',');
                                }
                                var13_16.append(var14_18).append(":\"").append(var16_20.replace("\"", "\\\"")).append("\"");
                                ++var14_18;
                            }
                            var13_16.append(']');
                            var10_11 = var10_11.substring(0, var12_15 + 9) + var13_16 + var10_11.substring(var12_15 + 9);
                        }
                        var10_11 = C03207_aKA.mO((String)var10_11);
                        var12_14 = null;
                        if (var7_8.aaN() && var7_8.aaO().ej("Potion")) {
                            var12_14 = var7_8.aaO().getString("Potion");
                        }
                        if ((var11_13 = C05125_db.jd.dX((String)var10_11)) != null) {
                            if (var12_14 != null) {
                                var11_13.setString("Potion", var12_14);
                            }
                            var7_8.e(var11_13);
                            if (C05125_db.getInstance().fr().is1_14AndUp() && "minecraft:skull".equals(var5_6.aRW())) {
                                C03207_aKA.ay(var7_8);
                            }
                        } else {
                            C06431_C.LOGGER.error("Failed to load item NBT tag for item " + var5_6.aRY());
                        }
                    }
                    var12_14 = null;
                    var13_16 = null;
                    var14_17 = null;
                    if (var5_6.aKm() != null) {
                        var8_9 = C04366_aoK.fromLore(var5_6.aKm());
                        var9_10 = C04574_asG.fromLore(var5_6.aKm());
                        if (var9_10 == null) {
                            var9_10 = C04574_asG.COMMON;
                        }
                        if (C04366_aoK.has(var8_9, C04366_aoK.PET)) {
                            var9_10 = C04574_asG.getRarityColorFromString(var5_6.aSc());
                            var15_19 = this.a(var6_7, var9_10);
                            if (var15_19 != null) {
                                var12_14 = var15_19.has("1") != false ? var15_19.get("1").getAsJsonObject() : null;
                                var13_16 = var15_19.has("100") != false ? var15_19.get("100").getAsJsonObject() : null;
                                v0 = var14_17 = var15_19.has("200") != false ? var15_19.get("200").getAsJsonObject() : null;
                                if (var13_16 == null && var14_17 != null) {
                                    var13_16 = var14_17;
                                }
                            }
                            ** if (var12_14 == null || var13_16 == null) goto lbl84
                            for (var16_21 = 0; var16_21 < var5_6.aKm().size(); ++var16_21) {
                                var17_22 = var5_6.aKm().get(var16_21);
                                var18_23 = C06431_C.bnr.matcher(var17_22);
                                while (var18_23.find()) {
                                    var19_24 = var18_23.group("fullVariable");
                                    var20_25 = var18_23.group("variableName");
                                    var21_26 = -1;
                                    try {
                                        var21_26 = Integer.parseInt(var20_25);
                                    }
                                    catch (NumberFormatException var22_28) {
                                        // empty catch block
                                    }
                                    var22_27 = null;
                                    if (var21_26 != -1) {
                                        if (var12_14.has("otherNums") && var12_14.get("otherNums").getAsJsonArray().size() > var21_26) {
                                            var22_27 = C06431_C.j(var12_14.get("otherNums").getAsJsonArray().get(var21_26)) + " \u27a1 " + C06431_C.j(var13_16.get("otherNums").getAsJsonArray().get(var21_26));
                                        }
                                    } else if (var12_14.has("statNums") && var12_14.get("statNums").getAsJsonObject().has(var20_25)) {
                                        var22_27 = C06431_C.j(var12_14.get("statNums").getAsJsonObject().get(var20_25)) + " \u27a1 " + C06431_C.j(var13_16.get("statNums").getAsJsonObject().get(var20_25));
                                    }
                                    if (var22_27 == null) continue;
                                    var5_6.aKm().set(var16_21, var17_22.replace((CharSequence)var19_24, var22_27));
                                }
lbl-1000:
                                // 2 sources

                                {
                                    continue;
                                }
                            }
                        }
                    }
lbl84:
                    // 6 sources

                    if (var5_6.aSc() != null && C04366_aoK.has(var8_9, C04366_aoK.PET) && var12_14 != null && var13_16 != null) {
                        var5_6.iu(var5_6.aSc().replace("{LVL}", var14_17 == null ? "1 \u27a1 100" : "101 \u27a1 200"));
                    }
                    if (var11_13 == null) {
                        var11_13 = C05125_db.jd.abP();
                        var7_8.e(var11_13);
                    }
                    if (var5_6.aSc() != null) {
                        var7_8.dR(var5_6.aSc());
                    }
                    if (!var11_13.ej("display")) {
                        var15_19 = C05125_db.jd.abP();
                        var11_13.a("display", (C02425_VO)var15_19);
                    }
                    if (var5_6.aKm() != null) {
                        var15_19 = C05125_db.minecraft.Vq().ady();
                        for (var16_21 = 0; var16_21 < var5_6.aKm().size(); ++var16_21) {
                            var17_22 = var5_6.aKm().get(var16_21);
                            if (C05125_db.getInstance().fr().is1_14AndUp()) {
                                var18_23 = C06942_ab.mr(var17_22);
                                var19_24 = var18_23.ajx();
                                if (!var19_24.isItalic()) {
                                    var18_23.c(var19_24.es(false));
                                }
                                var20_25 = var18_23.ajB();
                                var15_19.f(var16_21, var20_25);
                                continue;
                            }
                            var15_19.f(var16_21, var17_22);
                        }
                        var11_13.en("display").a("Lore", (C02426_VP)var15_19);
                    }
                }
                catch (Exception var10_12) {
                    C06431_C.LOGGER.info("ERROR: Unable to replace in lore and name for item " + var6_7 + "! " + var10_12.getClass().getSimpleName() + " " + var10_12.getMessage());
                }
                var10_11 = new C04364_aoI(var7_8, var9_10, var8_9, var6_7, var5_6.aRV(), var5_6.aSd());
                var2_2.put(var6_7, new N07865_d((C04364_aoI)var10_11));
                if (!"WIKI_URL".equals(var5_6.aSa()) || var5_6.aSb().isEmpty()) continue;
                var10_11.iw(var5_6.aSb().get(0));
            }
        }
        catch (Exception var4_5) {
            C06431_C.LOGGER.error("An error occurred while trying to parse the skyblock items file!", (Throwable)var4_5);
        }
        finally {
            var3_3.countDown();
        }
    }

    static {
        bnn.put(1000.0, "k");
        bnn.put(1000000.0, "M");
        bnn.put(1.0E9, "B");
        bnn.put(1.0E12, "T");
        bnn.put(1.0E15, "P");
        bnn.put(1.0E18, "E");
        bnl.add(Character.valueOf('k'));
        bnl.add(Character.valueOf('M'));
        bnl.add(Character.valueOf('B'));
        bnl.add(Character.valueOf('T'));
        bnl.add(Character.valueOf('P'));
        bnl.add(Character.valueOf('E'));
        bnr = Pattern.compile("(?<fullVariable>\\{(?<variableName>[A-Z0-9_]*)})");
        bns = false;
    }

    private static final class N07865_d {
        final C04364_aoI Hw;
        String name;

        N07865_d(C04364_aoI c04364_aoI) {
            this.Hw = c04364_aoI;
        }

        String getName(String string) {
            String string2 = this.name;
            if (string2 == null) {
                this.name = C02489_WZ.getTextWithoutFormattingCodes(this.Hw.ix(string).toLowerCase(Locale.US).trim());
                return this.name;
            }
            return string2;
        }
    }

    @C02744_aBO
    public static class N07862_a {
        public double average;
        public double lowestBin;
        public double currentLowestBin;
        public double lowestBinAverage;
        public int salesPerDay;
        public double cleanAverage;
        public double cleanLowestBin;
        public int cleanSalesPerDay;
        public boolean bazaar;
        public double estimatedPrice;

        public N07862_a(double d2, double d3, double d4, double d5, int n, double d6, double d7, int n2, boolean bl, double d8) {
            this.average = d2;
            this.lowestBin = d3;
            this.currentLowestBin = d4;
            this.lowestBinAverage = d5;
            this.salesPerDay = n;
            this.cleanAverage = d6;
            this.cleanLowestBin = d7;
            this.cleanSalesPerDay = n2;
            this.bazaar = bl;
            this.estimatedPrice = d8;
        }
    }

    @C02744_aBO
    public static class N07863_b {
        private final boolean success;
        private final Map<String, N07862_a> data;

        public N07863_b(boolean bl, Map<String, N07862_a> map) {
            this.success = bl;
            this.data = map;
        }
    }

    @C02744_aBO
    public static class N07864_c {
        private final String type = "AUCTIONS_AVERAGE";

        private N07864_c() {
        }

        /* synthetic */ N07864_c(C06432_D c06432_D) {
            this();
        }
    }
}

