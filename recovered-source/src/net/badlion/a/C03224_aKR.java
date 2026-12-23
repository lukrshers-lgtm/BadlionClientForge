/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03209_aKC;
import net.badlion.a.C03223_aKQ;
import net.badlion.a.C03225_aKS;
import net.badlion.a.C03226_aKT;
import net.badlion.a.C03227_aKU;
import net.badlion.a.C03341_aMc;
import net.badlion.a.C03343_aMe;
import net.badlion.a.C03361_aMw;
import net.badlion.a.C03363_aMy;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class C03224_aKR {
    private static final Logger LOGGER = LogManager.getLogger(C03224_aKR.class);
    private static final Comparator<C03223_aKQ> COMPARATOR = new C03225_aKS();
    private volatile boolean active = false;
    private volatile Map<String, List<C03223_aKQ>> properties = new HashMap<String, List<C03223_aKQ>>();
    private volatile boolean cLT = true;

    public void update(boolean bl) {
        this.active = bl;
        this.clearCaches();
    }

    public void bEO() {
        ArrayList<Object> arrayList;
        Object object;
        Object object2;
        Object object3;
        Object object4;
        this.cLT = false;
        this.clearCaches();
        if (!this.active) {
            this.hF(false);
            this.properties.clear();
            return;
        }
        HashMap<String, List<C03223_aKQ>> hashMap = new HashMap<String, List<C03223_aKQ>>();
        for (C03341_aMc.N04384_a object5 : C03341_aMc.a("cit", true, null)) {
            object4 = C03341_aMc.a(object5, C03223_aKQ.class);
            if (object4 == null) {
                LOGGER.warn("Null CIT wrapper {}", (Object)object5.toString());
                continue;
            }
            if (((C03223_aKQ)object4).cLD.get() == C03227_aKU.ENCHANTMENT) continue;
            object3 = ((C03223_aKQ)object4).cLE.get();
            if (object3 != null) {
                object2 = ((C03361_aMw)object3).names.iterator();
                while (object2.hasNext()) {
                    object = (String)object2.next();
                    arrayList = (ArrayList<Object>)hashMap.get(object);
                    if (arrayList == null) {
                        arrayList = new ArrayList<Object>();
                        hashMap.put((String)object, arrayList);
                    }
                    arrayList.add(object4);
                }
                continue;
            }
            object2 = (List)hashMap.get(null);
            if (object2 == null) {
                object2 = new ArrayList<Object>();
                hashMap.put((String)null, (List<C03223_aKQ>)object2);
            }
            object2.add(object4);
        }
        for (Pair pair : C03341_aMc.mW("cit")) {
            List<String> list;
            object4 = (Path)pair.getB();
            if (!object4.toString().endsWith(".png") || !((String)(object3 = object4.toString().toLowerCase(Locale.ROOT).replace(File.separator, "/"))).contains("/cit/potion/")) continue;
            Object object5 = ((String)(object3 = ((String)object3).substring(((String)object3).indexOf("/minecraft/optifine/") + "/minecraft/optifine/".length()))).contains("/normal/") ? "potion" : (((String)object3).contains("/splash/") ? "splash_potion" : (object2 = ((String)object3).contains("/linger/") ? "lingering_potion" : null));
            if (object2 == null) continue;
            object = C03341_aMc.ak("minecraft/optifine", (String)object3);
            arrayList = new C03223_aKQ();
            ((C03343_aMe)((Object)arrayList)).c(C03341_aMc.N04384_a.mZ(((String)object3).replace(".png", ".properties")));
            ((C03223_aKQ)((Object)arrayList)).bED();
            ((C03223_aKQ)((Object)arrayList)).cLG.Y((C02474_WK)object);
            try {
                if (((String)object3).endsWith("/empty.png")) {
                    object2 = "glass_bottle";
                } else {
                    ArrayList<C03363_aMy> arrayList2;
                    list = new ArrayList();
                    if (((String)object3).endsWith("/other.png")) {
                        ((C03223_aKQ)((Object)arrayList)).cLS.Y(-1);
                        for (String string : C05125_db.minecraft.Vf().acr()) {
                            if (C05125_db.minecraft.Vf().ea(string)) continue;
                            list.add(string);
                        }
                    } else {
                        arrayList2 = ((String)object3).substring(((String)object3).lastIndexOf("/") + 1).replace(".png", "");
                        list.add((String)((Object)arrayList2));
                    }
                    arrayList2 = new ArrayList<C03363_aMy>();
                    for (String string : list) {
                        HashMap<String, String> hashMap2 = new HashMap<String, String>();
                        hashMap2.put("Potion", "minecraft:" + string);
                        arrayList2.add(new C03363_aMy(hashMap2));
                    }
                    ((C03223_aKQ)((Object)arrayList)).cLR.Y(arrayList2);
                }
            }
            catch (Exception exception) {
                LOGGER.error("Failed to load potion CIT {}", object3, (Object)exception);
                continue;
            }
            list = (List)hashMap.get(object2);
            if (list == null) {
                list = new ArrayList();
                hashMap.put((String)object2, list);
            }
            list.add((String)((Object)arrayList));
        }
        for (List list : hashMap.values()) {
            Collections.sort(list, COMPARATOR);
        }
        this.properties = hashMap;
        this.hF(true);
    }

    public void bEP() {
        this.cLT = true;
        C05125_db.minecraft.q(new C03226_aKT(this));
    }

    private void clearCaches() {
        for (List<C03223_aKQ> list : this.properties.values()) {
            for (C03223_aKQ c03223_aKQ : list) {
                c03223_aKQ.bEL();
            }
        }
    }

    private void hF(boolean bl) {
        for (String string : this.properties.keySet()) {
            List<C03223_aKQ> list = this.properties.get(string);
            for (C03223_aKQ c03223_aKQ : list) {
                Iterator<C02474_WK> iterator;
                JsonObject jsonObject;
                Map<String, C02474_WK> map;
                C02474_WK c02474_WK = c03223_aKQ.cLG.get();
                if (c02474_WK != null) {
                    if (bl) {
                        C03209_aKC.z(c02474_WK);
                    } else {
                        C03209_aKC.A(c02474_WK);
                    }
                }
                if ((map = c03223_aKQ.cLI.get()) != null) {
                    jsonObject = map.values().iterator();
                    while (jsonObject.hasNext()) {
                        iterator = (C02474_WK)jsonObject.next();
                        if (bl) {
                            C03209_aKC.z(iterator);
                            continue;
                        }
                        C03209_aKC.A(iterator);
                    }
                }
                if ((jsonObject = c03223_aKQ.cLH.get()) != null) {
                    iterator = this.a(jsonObject, c03223_aKQ).iterator();
                    while (iterator.hasNext()) {
                        C02474_WK c02474_WK2 = iterator.next();
                        if (bl) {
                            C03209_aKC.z(c02474_WK2);
                            continue;
                        }
                        C03209_aKC.A(c02474_WK2);
                    }
                }
                if ((iterator = c03223_aKQ.cLJ.get()) == null) continue;
                for (JsonObject jsonObject2 : iterator.values()) {
                    for (C02474_WK c02474_WK3 : this.a(jsonObject2, c03223_aKQ)) {
                        if (bl) {
                            C03209_aKC.z(c02474_WK3);
                            continue;
                        }
                        C03209_aKC.A(c02474_WK3);
                    }
                }
            }
        }
    }

    private Set<C02474_WK> a(JsonObject jsonObject, C03223_aKQ c03223_aKQ) {
        try {
            HashSet<C02474_WK> hashSet = new HashSet<C02474_WK>();
            JsonObject jsonObject2 = jsonObject.getAsJsonObject("textures");
            for (Map.Entry entry : jsonObject2.entrySet()) {
                String string = ((JsonElement)entry.getValue()).getAsString();
                if (!string.endsWith(".png")) continue;
                hashSet.add(C05125_db.jd.dY(string));
            }
            return hashSet;
        }
        catch (Exception exception) {
            LOGGER.error("Failed to get textures from model {}", (Object)c03223_aKQ.bGs().toString(), (Object)exception);
            return Collections.emptySet();
        }
    }

    @Nullable
    public C03223_aKQ b(C03227_aKU c03227_aKU, @NotNull C02444_Vh c02444_Vh, boolean bl) {
        if (!this.isActive() || !this.cLT) {
            return null;
        }
        List<C03223_aKQ> list = this.properties.get(c02444_Vh.aaG());
        if (list != null) {
            for (C03223_aKQ c03223_aKQ : list) {
                if (!c03223_aKQ.a(c03227_aKU, c02444_Vh, bl)) continue;
                return c03223_aKQ;
            }
        }
        if ((list = this.properties.get(null)) != null) {
            for (C03223_aKQ c03223_aKQ : list) {
                if (!c03223_aKQ.a(c03227_aKU, c02444_Vh, bl)) continue;
                return c03223_aKQ;
            }
        }
        return null;
    }

    @Nullable
    public C02474_WK a(C02444_Vh c02444_Vh, String string, boolean bl, @Nullable String string2) {
        C03223_aKQ c03223_aKQ = this.b(C03227_aKU.ARMOR, c02444_Vh, false);
        if (c03223_aKQ == null) {
            return null;
        }
        Map<String, C02474_WK> map = c03223_aKQ.cLI.get();
        if (map == null) {
            return c03223_aKQ.cLG.get();
        }
        if (string2 == null) {
            string2 = "";
        } else if (!string2.isEmpty()) {
            string2 = "_" + string2;
        }
        String string3 = string + "_layer_" + (bl ? "2" : "1") + string2;
        C02474_WK c02474_WK = map.get(string3);
        if (c02474_WK == null) {
            return c03223_aKQ.cLG.get();
        }
        return c02474_WK;
    }

    public boolean isActive() {
        return this.active;
    }

    static /* synthetic */ void a(C03224_aKR c03224_aKR) {
        c03224_aKR.clearCaches();
    }
}

