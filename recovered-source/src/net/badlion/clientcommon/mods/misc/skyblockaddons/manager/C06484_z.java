/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.common.collect.ArrayListMultimap
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Multimap
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Multimap;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02446_Vj;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02501_Wl;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C03120_aIT;
import net.badlion.a.C03121_aIU;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04116_ajZ;
import net.badlion.a.C04267_amR;
import net.badlion.a.C04268_amS;
import net.badlion.a.C04269_amT;
import net.badlion.a.C04314_anL;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C04366_aoK;
import net.badlion.a.C04531_arQ;
import net.badlion.a.C04574_asG;
import net.badlion.a.C04610_asq;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05244_fo;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05648_nU;
import net.badlion.a.C05650_nW;
import net.badlion.a.C05651_nX;
import net.badlion.a.C05685_oE;
import net.badlion.a.C05687_oG;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06429_A;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06430_B;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06431_C;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06501_P;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06484_z
extends C04054_aiQ {
    private static final Logger LOGGER = LogManager.getLogger(C06431_C.class);
    private static final Pattern bmY = Pattern.compile("Next Upgrade: \\+([0-9]+\u2748) \\(([0-9,]+)/([0-9,]+)\\)");
    public static final String bmZ = "TOXIC_ARROW_POISON";
    public static final String bna = "SKELETON_HELMET";
    public static final Pattern Ct = Pattern.compile("\u00a77\\[Lvl [0-9]+] \u00a7(?<colorCode>.)(?<name>[A-Za-z ]+)");
    private final Multimap<String, C04268_amS> bnb;
    private final Cache<String, C03121_aIU> bnc = Caffeine.newBuilder().expireAfterWrite(5L, TimeUnit.MINUTES).build();
    private List<C02444_Vh> bnd;
    private boolean bne = false;
    private final C04269_amT[] bnf = new C04269_amT[4];
    private final List<N07955_a> bng = new ArrayList<N07955_a>();
    private boolean bnh = false;
    private boolean bni;
    private final List<UUID> bnj = new ArrayList<UUID>();

    public C06484_z() {
        this.bnb = ArrayListMultimap.create();
    }

    public Map<C04267_amR, C03119_aIS.N04122_t> a(C04267_amR ... c04267_amRArray) {
        C03121_aIU c03121_aIU2 = (C03121_aIU)this.bnc.getIfPresent((Object)C05125_db.minecraft.UQ().WM().toString());
        if (c03121_aIU2 == null || !c03121_aIU2.success) {
            UUID uUID = C05125_db.minecraft.UQ().WM();
            if (this.bnj.contains(uUID)) {
                return null;
            }
            this.a(uUID, (List<C04267_amR>)ImmutableList.copyOf((Object[])C04267_amR.values()), (C03121_aIU c03121_aIU) -> this.bnc.put((Object)uUID.toString(), c03121_aIU));
            return null;
        }
        List<C04267_amR> list = Arrays.asList(c04267_amRArray);
        HashMap<C04267_amR, C03119_aIS.N04122_t> hashMap = new HashMap<C04267_amR, C03119_aIS.N04122_t>();
        JsonObject jsonObject = c03121_aIU2.data.get("profiles").getAsJsonObject();
        for (Map.Entry entry : jsonObject.entrySet()) {
            String string = (String)entry.getKey();
            if (!string.equals(C04083_ait.bhB.getProfileName())) continue;
            for (Map.Entry entry2 : ((JsonElement)entry.getValue()).getAsJsonObject().entrySet()) {
                Object object;
                C04267_amR c04267_amR = C04267_amR.valueOf((String)entry2.getKey());
                if (!list.contains((Object)c04267_amR)) continue;
                JsonObject jsonObject2 = ((JsonElement)entry2.getValue()).getAsJsonObject();
                if (jsonObject2.has("type") || jsonObject2.has("data")) {
                    object = new C03119_aIS.N04122_t((C03119_aIS.N04114_l)C05125_db.iR.fromJson((JsonElement)jsonObject2, C03119_aIS.N04114_l.class));
                    hashMap.put(c04267_amR, (C03119_aIS.N04122_t)object);
                    continue;
                }
                object = (Map)C05125_db.iR.fromJson((JsonElement)jsonObject2, new C06429_A(this).getType());
                C03119_aIS.N04122_t n04122_t = new C03119_aIS.N04122_t();
                n04122_t.inventories.putAll((Map<Integer, C03119_aIS.N04114_l>)object);
                hashMap.put(c04267_amR, n04122_t);
            }
        }
        return hashMap;
    }

    public void a(C07049_cx<Map<C04267_amR, C03119_aIS.N04122_t>> c07049_cx, C04267_amR ... c04267_amRArray) {
        this.a(C05125_db.minecraft.UQ().WM(), C04083_ait.bhB.getProfileName(), c07049_cx, Arrays.asList(c04267_amRArray));
    }

    public void a(UUID uUID, String string, C07049_cx<Map<C04267_amR, C03119_aIS.N04122_t>> c07049_cx, List<C04267_amR> list) {
        C03121_aIU c03121_aIU2 = (C03121_aIU)this.bnc.getIfPresent((Object)uUID.toString());
        if (c03121_aIU2 != null) {
            C05125_db.jp.l(() -> this.a(c03121_aIU2, string, list, c07049_cx));
            return;
        }
        this.a(uUID, (List<C04267_amR>)ImmutableList.copyOf((Object[])C04267_amR.values()), (C03121_aIU c03121_aIU) -> {
            this.bnc.put((Object)uUID.toString(), c03121_aIU);
            this.a((C03121_aIU)c03121_aIU, string, list, c07049_cx);
        });
    }

    private void a(C03121_aIU c03121_aIU, String string, List<C04267_amR> list, C07049_cx<Map<C04267_amR, C03119_aIS.N04122_t>> c07049_cx) {
        if (!c03121_aIU.success) {
            c07049_cx.update(null);
            return;
        }
        JsonObject jsonObject = c03121_aIU.data.get("profiles").getAsJsonObject();
        HashMap<C04267_amR, Object> hashMap = new HashMap<C04267_amR, Object>();
        for (Map.Entry entry : jsonObject.entrySet()) {
            String string2 = (String)entry.getKey();
            if (!string2.equals(string)) continue;
            for (Map.Entry entry2 : ((JsonElement)entry.getValue()).getAsJsonObject().entrySet()) {
                Object object;
                JsonArray jsonArray;
                C04267_amR c04267_amR = C04267_amR.valueOf((String)entry2.getKey());
                if (!list.contains((Object)c04267_amR)) continue;
                if (c04267_amR == C04267_amR.THAUMATURGY) {
                    C04083_ait.bhk.gI(((JsonElement)entry2.getValue()).getAsJsonObject().get("selectedPower").toString().replace("\"", ""));
                    continue;
                }
                if (c04267_amR == C04267_amR.PETS) {
                    jsonArray = ((JsonElement)entry2.getValue()).getAsJsonArray();
                    object = new ArrayList<C03119_aIS.N04123_u>();
                    for (int i = 0; i < jsonArray.size(); ++i) {
                        C03119_aIS.N04123_u n04123_u = (C03119_aIS.N04123_u)C05125_db.iR.fromJson(jsonArray.get(i), C03119_aIS.N04123_u.class);
                        object.add(n04123_u);
                    }
                    C04314_anL.bBR.pets = object;
                    continue;
                }
                jsonArray = ((JsonElement)entry2.getValue()).getAsJsonObject();
                if (jsonArray.has("type") || jsonArray.has("data")) {
                    object = new C03119_aIS.N04122_t((C03119_aIS.N04114_l)C05125_db.iR.fromJson((JsonElement)jsonArray, C03119_aIS.N04114_l.class));
                    hashMap.put(c04267_amR, object);
                    continue;
                }
                object = (Map)C05125_db.iR.fromJson((JsonElement)jsonArray, new C06430_B(this).getType());
                C03119_aIS.N04122_t n04122_t = new C03119_aIS.N04122_t();
                n04122_t.inventories.putAll((Map<Integer, C03119_aIS.N04114_l>)object);
                hashMap.put(c04267_amR, n04122_t);
            }
        }
        c07049_cx.update(hashMap);
    }

    private void a(UUID uUID, List<C04267_amR> list, C07049_cx<C03121_aIU> c07049_cx) {
        this.bnj.add(uUID);
        C05125_db.jp.l(() -> {
            LOGGER.debug("Requesting inventory types: " + StringUtils.join((Iterable)list, (String)", ") + " from: " + uUID.toString());
            C03120_aIT c03120_aIT = new C03120_aIT();
            c03120_aIT.uuid = uUID;
            c03120_aIT.inventories = list;
            String string = C05125_db.getInstance().getWrapper().getHypixelData(C05125_db.iR.toJson((Object)c03120_aIT));
            LOGGER.debug("Received inventory response: \"" + string + "\"");
            c07049_cx.update((C03121_aIU)C05125_db.iR.fromJson(string, C03121_aIU.class));
            C05125_db.minecraft.q(() -> this.bnj.remove(uUID));
        });
    }

    @C04045_aiH(aDR=C04045_aiH.N05172_a.HIGH)
    private void d(C05246_fq c05246_fq) {
        C06501_P.aUh();
        C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().enableItemsUi.isTrue()) {
            boolean bl = C05125_db.getInstance().fI().p(C05685_oE.class);
            if (!(c02508_Ws == null || c02508_Ws.afK() != C02501_Wl.CONTAINER && c02508_Ws.afK() != C02501_Wl.CHEST && !c02508_Ws.afK().isInventoryType() || bl || C05125_db.getInstance().fI().p(C05648_nU.class))) {
                if (C04531_arQ.c(c02508_Ws.afQ())) {
                    return;
                }
                if (!C04083_ait.bib.C(C05650_nW.class)) {
                    return;
                }
                C05125_db.getInstance().fI().k(C05648_nU.class);
            }
        }
        if (c02508_Ws == null && !C05125_db.getInstance().fI().p(C05651_nX.class) && C05125_db.getInstance().fI().p(C05648_nU.class) || !C04083_ait.bib.C(C05650_nW.class)) {
            C05125_db.getInstance().fI().o(C05648_nU.class);
        }
    }

    @C04049_aiL(aDU=5)
    private void aFO() {
        C02444_Vh c02444_Vh;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ != null && !(c02444_Vh = c02374_UQ.cI(4)).isEmpty() && bna.equals(C04610_asq.ad(c02444_Vh))) {
            this.bne = true;
            return;
        }
        this.bne = false;
    }

    @C04049_aiL(aDU=5)
    private void aFP() {
        if (C05125_db.minecraft.UT() != null || !C04083_ait.aCw() || C04617_asx.isInDungeon() && (System.currentTimeMillis() - C04083_ait.bhE.aJd() <= 1000L || System.currentTimeMillis() - C04083_ait.bhE.aJe() <= 1000L)) {
            return;
        }
        C02444_Vh[] c02444_VhArray = C05125_db.minecraft.UQ().YN().getContents().toArray(new C02444_Vh[0]);
        List<C02444_Vh> list = this.b(c02444_VhArray);
        HashMap<String, Pair<Integer, Object>> hashMap = new HashMap<String, Pair<Integer, Object>>();
        HashMap<String, Pair<Integer, Object>> hashMap2 = new HashMap<String, Pair<Integer, Object>>();
        Pair<Integer, Object> pair = new Pair<Integer, Object>(0, null);
        if (this.bnd != null) {
            int n;
            Object object;
            Object object3;
            Object object4;
            for (int i = 0; i < list.size(); ++i) {
                int n2;
                if (i == 8) continue;
                object4 = this.bnd.get(i);
                object3 = list.get(i);
                if (object4 != null && !object4.isEmpty()) {
                    n2 = this.a(hashMap, object4.getDisplayName(), pair).getA() + object4.getStackSize();
                    Optional<C02425_VO> optional = object4.aaP();
                    hashMap.put(object4.getDisplayName(), new Pair<Integer, Object>(n2, optional.orElse(null)));
                }
                if (object3 == null || object3.isEmpty()) continue;
                if (object3.getDisplayName().contains(" " + (Object)((Object)C02489_WZ.DARK_GRAY) + "x")) {
                    String string = object3.getDisplayName().substring(0, object3.getDisplayName().lastIndexOf(" "));
                    object3.dR(string);
                }
                n2 = this.a(hashMap2, object3.getDisplayName(), pair).getA() + object3.getStackSize();
                Optional<C02425_VO> optional = object3.aaP();
                hashMap2.put(object3.getDisplayName(), new Pair<Integer, Object>(n2, optional.orElse(null)));
            }
            LinkedList<C04268_amS> linkedList = new LinkedList<C04268_amS>();
            object4 = new HashSet(hashMap.keySet());
            object4.addAll(hashMap2.keySet());
            object3 = object4.iterator();
            while (object3.hasNext()) {
                String string = (String)object3.next();
                Pair<Integer, Object> pair2 = this.a(hashMap, string, pair);
                object = this.a(hashMap2, string, pair);
                n = ((Pair)object).getA() - pair2.getA();
                if (n == 0) continue;
                linkedList.add(new C04268_amS(string, ((Pair)object).getB() != null ? (C02425_VO)((Pair)object).getB() : (C02425_VO)pair2.getB(), n));
            }
            C04083_ait.bhG.W(linkedList);
            C04083_ait.bhI.ac(linkedList);
            C04083_ait.bhN.W(linkedList);
            object3 = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            C04083_ait.bhR.a((C04083_ait)object3, linkedList);
            for (C04268_amS c04268_amS : linkedList) {
                object = this.bnb.get((Object)c04268_amS.getDisplayName());
                if (object.size() <= 0) {
                    this.bnb.put((Object)c04268_amS.getDisplayName(), (Object)c04268_amS);
                    continue;
                }
                n = 0;
                Iterator iterator = object.iterator();
                while (iterator.hasNext()) {
                    C04268_amS c04268_amS2 = (C04268_amS)iterator.next();
                    if ((c04268_amS.aOz() >= 0 || c04268_amS2.aOz() >= 0) && (c04268_amS.aOz() <= 0 || c04268_amS2.aOz() <= 0)) continue;
                    c04268_amS2.add(c04268_amS.aOz());
                    n = 1;
                }
                if (n != 0) continue;
                this.bnb.put((Object)c04268_amS.getDisplayName(), (Object)c04268_amS);
            }
        }
        this.bnd = list;
    }

    @C04045_aiH
    private void c(C05244_fo c05244_fo) {
        if (c05244_fo.lb()) {
            this.aFU();
        }
    }

    @C04045_aiH(aDR=C04045_aiH.N05172_a.LOW)
    private void e(C05246_fq c05246_fq) {
        this.bnb.entries().removeIf(entry -> ((C04268_amS)entry.getValue()).aOA() > 5000L);
    }

    @C04049_aiL(aDU=5)
    private void aFQ() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ != null && C04054_aiQ.getSkyblockAddons().slayerIndicator.isTrue()) {
            for (int i = 3; i >= 0; --i) {
                C02444_Vh c02444_Vh = c02374_UQ.YN().cS(i);
                String string = C04610_asq.ad(c02444_Vh);
                if (string != null && (string.startsWith("REVENANT") || string.startsWith("TARANTULA") || string.startsWith("FINAL_DESTINATION"))) {
                    String string2 = null;
                    List<String> list = c02444_Vh.dB(false);
                    for (String string3 : list) {
                        Matcher matcher = bmY.matcher(C02489_WZ.getTextWithoutFormattingCodes(string3));
                        if (!matcher.matches()) continue;
                        try {
                            float f2 = Float.parseFloat(matcher.group(2).replace(",", "")) / (float)Integer.parseInt(matcher.group(3).replace(",", "")) * 100.0f;
                            BigDecimal bigDecimal = new BigDecimal(f2).setScale(0, RoundingMode.HALF_UP);
                            string2 = (Object)((Object)C02489_WZ.AQUA) + bigDecimal.toString() + "% (" + (Object)((Object)C02489_WZ.GREEN) + matcher.group(1) + (Object)((Object)C02489_WZ.AQUA) + ")";
                            break;
                        }
                        catch (NumberFormatException numberFormatException) {
                        }
                    }
                    if (string2 == null) continue;
                    if (this.bnf[i] == null) {
                        this.bnf[i] = new C04269_amT(c02444_Vh, string2);
                    }
                    this.bnf[i].hS(string2);
                    continue;
                }
                this.bnf[i] = null;
            }
        }
    }

    @C04045_aiH
    private void a(C05246_fq c05246_fq) {
        String string = C04083_ait.bhB.getProfileName();
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (string != null && c02374_UQ != null) {
            Set<C04116_ajZ> set = C04054_aiQ.getSkyblockAddons().profileEnabledChallenges.get(string);
            C02438_Vb c02438_Vb = c02374_UQ.Zi();
            if (set != null && c02438_Vb instanceof C02437_Va && ((C02437_Va)c02438_Vb).ZR() != null) {
                C02555_Xm c02555_Xm;
                String string2 = C02489_WZ.getTextWithoutFormattingCodes(((C02437_Va)c02438_Vb).ZR());
                if ((set.contains((Object)C04116_ajZ.IRONMAN) || set.contains((Object)C04116_ajZ.IRONMAN_PLUS) || set.contains((Object)C04116_ajZ.ULTIMATE_IRONMAN) || set.contains((Object)C04116_ajZ.ULTIMATE_IRONMAN_PLUS)) && (string2.startsWith("You ") || string2.contains("Auction House"))) {
                    C02555_Xm c02555_Xm2 = C06942_ab.a(C01883_LC.b("You cannot trade or use the auction house because of your currently enabled SkyblockAddons challenges!", new Object[0]), C02489_WZ.RED);
                    C05125_db.minecraft.UQ().f(c02555_Xm2);
                    c02374_UQ.Zp();
                    return;
                }
                if ((set.contains((Object)C04116_ajZ.IRONMAN_PLUS) || set.contains((Object)C04116_ajZ.ULTIMATE_IRONMAN_PLUS)) && string2.startsWith("Bazaar")) {
                    C02555_Xm c02555_Xm3 = C06942_ab.a(C01883_LC.b("You cannot use the bazaar because of your currently enabled SkyblockAddons challenges!", new Object[0]), C02489_WZ.RED);
                    C05125_db.minecraft.UQ().f(c02555_Xm3);
                    c02374_UQ.Zp();
                    return;
                }
                if ((set.contains((Object)C04116_ajZ.ULTIMATE_IRONMAN) || set.contains((Object)C04116_ajZ.ULTIMATE_IRONMAN_PLUS)) && (string2.startsWith("Ender Chest") || string2.startsWith("Wardrobe") || string2.contains("Backpack") || string2.equals("Large Chest") || string2.equals("Chest") || string2.startsWith("Fishing Bag") || string2.startsWith("Quiver") || string2.startsWith("Sack of Sacks") || string2.startsWith("Potion Bag") || string2.startsWith("Accessory Bag"))) {
                    C02555_Xm c02555_Xm4 = C06942_ab.a(C01883_LC.b("You cannot use this container because of your currently enabled SkyblockAddons challenges!", new Object[0]), C02489_WZ.RED);
                    C05125_db.minecraft.UQ().f(c02555_Xm4);
                    c02374_UQ.Zp();
                    return;
                }
                if (set.contains((Object)C04116_ajZ.NO_BANK) && string2.startsWith("Bank")) {
                    c02555_Xm = C06942_ab.mp(C01883_LC.b("You cannot use the bank because of your currently enabled SkyblockAddons challenges!", new Object[0]));
                    c02555_Xm.c(c02555_Xm.ajx().f(C02489_WZ.RED));
                    C05125_db.minecraft.UQ().f(c02555_Xm);
                    c02374_UQ.Zp();
                }
                if (set.contains((Object)C04116_ajZ.DEVILISH) && string2.equals("Fairy")) {
                    c02555_Xm = C06942_ab.mp(C01883_LC.b("You cannot redeem your fairy souls because of your currently enabled SkyblockAddons challenges!", new Object[0]));
                    c02555_Xm.c(c02555_Xm.ajx().f(C02489_WZ.RED));
                    C05125_db.minecraft.UQ().f(c02555_Xm);
                    c02374_UQ.Zp();
                }
            }
        }
    }

    @C04049_aiL(aDU=5)
    private void aFR() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            this.bni = false;
            return;
        }
        if (C04054_aiQ.getSkyblockAddons().turnBowGreenToxicArrowPoison.isTrue()) {
            for (C02444_Vh c02444_Vh : c02374_UQ.YN().getContents()) {
                if (c02444_Vh.isEmpty() || !bmZ.equals(C04610_asq.ad(c02444_Vh))) continue;
                this.bni = true;
                return;
            }
            this.bni = false;
        }
    }

    boolean aFS() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return false;
        }
        C02446_Vj c02446_Vj = c02374_UQ.YN();
        for (C02444_Vh c02444_Vh : c02446_Vj.getContents()) {
            if (!c02444_Vh.isEmpty()) continue;
            return false;
        }
        return true;
    }

    public boolean aFT() {
        return this.bne;
    }

    private <T> T a(Map<String, T> map, String string, T t) {
        T t2 = map.get(string);
        return t2 == null ? t : t2;
    }

    public void aFU() {
        this.bnd = null;
    }

    public Collection<C04268_amS> aFV() {
        return this.bnb.values();
    }

    private List<C02444_Vh> b(C02444_Vh[] c02444_VhArray) {
        ArrayList<C02444_Vh> arrayList = new ArrayList<C02444_Vh>(c02444_VhArray.length);
        for (C02444_Vh c02444_Vh : c02444_VhArray) {
            if (c02444_Vh != null) {
                arrayList.add(c02444_Vh.aaM());
                continue;
            }
            arrayList.add(null);
        }
        return arrayList;
    }

    private void T(List<C02444_Vh> list) {
        for (C02444_Vh c02444_Vh : list) {
            if (c02444_Vh.isEmpty()) continue;
            C04083_ait.bhy.J(c02444_Vh);
        }
    }

    private void U(List<C02444_Vh> list) {
        for (C02444_Vh c02444_Vh : list) {
            C04574_asG c04574_asG;
            Matcher matcher;
            if (c02444_Vh.isEmpty() || !(matcher = Ct.matcher(c02444_Vh.getDisplayName())).matches()) continue;
            char c2 = matcher.group("colorCode").toCharArray()[0];
            String string = matcher.group("name");
            C02489_WZ c02489_WZ = C02489_WZ.fromFormattingCode(c2);
            if (c02489_WZ == null || (c04574_asG = C04574_asG.fromColorCode(c02489_WZ)) == null) continue;
            for (Map.Entry<String, C04364_aoI> entry : C04083_ait.bhy.aFL().entrySet()) {
                C04364_aoI c04364_aoI = entry.getValue();
                if (!c04364_aoI.aSf().contains((Object)C04366_aoK.PET) || c04574_asG != c04364_aoI.getItemRarity() || !c04364_aoI.BB().aaH() || !c04364_aoI.BB().getDisplayName().contains(string)) continue;
                C04083_ait.bhy.ha(entry.getKey());
            }
        }
    }

    public C04269_amT[] aFW() {
        return this.bnf;
    }

    public boolean aFX() {
        return this.bni;
    }

    public void e(C04364_aoI c04364_aoI) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        boolean bl = false;
        for (C02444_Vh c02444_Vh : c02374_UQ.YN().getContents()) {
            String string;
            if (c02444_Vh.isEmpty() || (string = C04083_ait.bhy.K(c02444_Vh)) == null || !c04364_aoI.getInternalName().startsWith(string)) continue;
            this.bng.add(new N07955_a(c04364_aoI, System.currentTimeMillis()));
            bl = true;
        }
        if (!bl) {
            this.a((Map<C04267_amR, C03119_aIS.N04122_t> map) -> {
                Pair pair = null;
                block0: for (Map.Entry entry : map.entrySet()) {
                    int n = 0;
                    for (Map.Entry<Integer, C03119_aIS.N04114_l> entry2 : ((C03119_aIS.N04122_t)entry.getValue()).inventories.entrySet()) {
                        ++n;
                        C03119_aIS.N04114_l n04114_l = entry2.getValue();
                        if (n04114_l.bzD() == null || !n04114_l.bzD().ej("i")) continue;
                        C02426_VP c02426_VP = n04114_l.bzD().n("i", 10);
                        int n2 = c02426_VP.adB();
                        for (int i = 0; i < n2; ++i) {
                            String string;
                            C02425_VO c02425_VO = c02426_VP.cY(i);
                            C02444_Vh c02444_Vh = C05687_oG.a(c02425_VO);
                            if (c02444_Vh.isEmpty() || (string = C04610_asq.ad(c02444_Vh)) == null || !string.startsWith(c04364_aoI.getInternalName())) continue;
                            pair = Pair.of(entry.getKey(), n);
                            break block0;
                        }
                    }
                }
                if (pair == null) {
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.INFO).lM(C01883_LC.b("Skyblock", new Object[0])).lN(C01883_LC.b("This item is not in your inventory.", new Object[0])).hw(true).aC(3000L).byT());
                } else {
                    String string = (Integer)pair.getB() > 1 ? C01883_LC.b("The item was found in your {0}, on page {1}.", ((C04267_amR)((Object)((Object)pair.getA()))).getName(), pair.getB()) : C01883_LC.b("The item was found in your {0}.", ((C04267_amR)((Object)((Object)pair.getA()))).getName());
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.INFO).lM(C01883_LC.b("Skyblock", new Object[0])).lN(string).hw(true).aC(3000L).byT());
                }
            }, C04267_amR.ENDERCHEST, C04267_amR.BACKPACK);
        }
    }

    public void b(List<C04364_aoI> list, boolean bl) {
        if (this.bnh) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        this.bnh = true;
        boolean bl2 = false;
        for (C04364_aoI c04364_aoI : list) {
            for (C02444_Vh c02444_Vh : c02374_UQ.YN().getContents()) {
                if (c02444_Vh.isEmpty() || c04364_aoI.getInternalName() == null || !c04364_aoI.getInternalName().startsWith(C04083_ait.bhy.K(c02444_Vh))) continue;
                this.bng.add(new N07955_a(c04364_aoI, System.currentTimeMillis()));
                bl2 = true;
            }
        }
        if (!bl && !bl2) {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.INFO).lM(C01883_LC.b("Skyblock", new Object[0])).lN(C01883_LC.b("None of the current filtered items are in your inventory.", new Object[0])).hw(true).aC(3000L).byT());
            this.bnh = false;
            return;
        }
        if (bl) {
            HashSet hashSet = new HashSet();
            boolean bl3 = bl2;
            this.a((Map<C04267_amR, C03119_aIS.N04122_t> map) -> {
                block0: for (Object object : list) {
                    for (Map.Entry entry : map.entrySet()) {
                        for (Map.Entry<Integer, C03119_aIS.N04114_l> entry2 : ((C03119_aIS.N04122_t)entry.getValue()).inventories.entrySet()) {
                            C03119_aIS.N04114_l n04114_l = entry2.getValue();
                            if (n04114_l.bzD() == null || !n04114_l.bzD().ej("i")) continue;
                            C02426_VP c02426_VP = n04114_l.bzD().n("i", 10);
                            int n = c02426_VP.adB();
                            for (int i = 0; i < n; ++i) {
                                C02425_VO c02425_VO = c02426_VP.cY(i);
                                C02444_Vh c02444_Vh = C05687_oG.a(c02425_VO);
                                if (c02444_Vh.isEmpty() || !((C04364_aoI)object).getInternalName().startsWith(C04083_ait.bhy.K(c02444_Vh))) continue;
                                hashSet.add(entry.getKey());
                                continue block0;
                            }
                        }
                    }
                }
                if (hashSet.isEmpty()) {
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.INFO).lM(C01883_LC.b("Skyblock", new Object[0])).lN(C01883_LC.b("None of the current filtered items are in your inventory, Enderchest or Backpack!", new Object[0])).hw(true).aC(3000L).byT());
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Object object : hashSet) {
                        arrayList.add(((C04267_amR)((Object)((Object)object))).getName());
                    }
                    if (bl3) {
                        arrayList.add(C01883_LC.b("Player Inventory", new Object[0]));
                    }
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.INFO).lM(C01883_LC.b("Skyblock", new Object[0])).lN(C01883_LC.b("Found some of the filtered items in: {0}", StringUtils.join((Iterable)arrayList, (String)", "))).hw(true).aC(3000L).byT());
                }
                this.bnh = false;
            }, C04267_amR.BACKPACK, C04267_amR.ENDERCHEST);
        }
    }

    public List<N07955_a> aFY() {
        return this.bng;
    }

    public static class N07955_a {
        private final C04364_aoI Hw;
        private final long time;

        public N07955_a(C04364_aoI c04364_aoI, long l) {
            this.Hw = c04364_aoI;
            this.time = l;
        }

        public C04364_aoI sW() {
            return this.Hw;
        }

        public long getTime() {
            return this.time;
        }
    }
}

