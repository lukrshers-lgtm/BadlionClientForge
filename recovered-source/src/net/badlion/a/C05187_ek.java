/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  org.apache.commons.lang3.exception.ExceptionUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02879_aDr;
import net.badlion.a.C02880_aDs;
import net.badlion.a.C05125_db;
import net.badlion.a.C05156_eF;
import net.badlion.a.C05188_el;
import net.badlion.a.C05189_em;
import net.badlion.a.C05193_eq;
import net.badlion.a.C05195_es;
import net.badlion.a.C05196_et;
import net.badlion.a.C05198_ev;
import net.badlion.a.C05200_ex;
import net.badlion.a.C05201_ey;
import net.badlion.clientcommon.emotes.emotes.C06353_a;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05187_ek {
    private static final Logger LOGGER = LogManager.getLogger(C05187_ek.class);
    public static final int oO = 5;
    public C05188_el oP;
    public C05188_el oQ;
    public C05200_ex oR;
    public C05200_ex oS;
    public Set<String> oT = new HashSet<String>();
    private final Map<String, List<Integer>> oU = new HashMap<String, List<Integer>>();
    private final Map<Integer, Emote> oV = new HashMap<Integer, Emote>();
    private final Map<String, Integer> oW = new HashMap<String, Integer>();
    private final Set<String> oX = new HashSet<String>();
    private final Random random = new Random();

    public void load() {
        C05125_db.jp.a(() -> {
            try {
                C05200_ex c05200_ex;
                C02880_aDs c02880_aDs;
                Object object;
                Object object2;
                GsonBuilder gsonBuilder = new GsonBuilder();
                C02749_aBT c02749_aBT = C05125_db.getInstance().fr();
                gsonBuilder.registerTypeAdapter(C05193_eq.class, (Object)new C05195_es());
                gsonBuilder.registerTypeAdapter(C05200_ex.class, (Object)new C05196_et());
                gsonBuilder.registerTypeAdapter(C05201_ey.class, (Object)new C05198_ev());
                Gson gson = gsonBuilder.create();
                InputStream inputStream = C07072_x.getResourceAsStream("blc/cosmetics/emotes.json");
                try {
                    object2 = C07072_x.j(inputStream);
                    object = null;
                    try {
                        c02880_aDs = (C02880_aDs)C05125_db.iR.fromJson((Reader)object2, C02880_aDs.class);
                        LOGGER.info("Loaded Emotes JSON!");
                    }
                    catch (Throwable throwable) {
                        object = throwable;
                        throw throwable;
                    }
                    finally {
                        if (object2 != null) {
                            if (object != null) {
                                try {
                                    ((Reader)object2).close();
                                }
                                catch (Throwable throwable) {
                                    ((Throwable)object).addSuppressed(throwable);
                                }
                            } else {
                                ((Reader)object2).close();
                            }
                        }
                    }
                }
                catch (FileNotFoundException fileNotFoundException) {
                    LOGGER.info("ERROR: Unable to load emotes json file! " + fileNotFoundException.getMessage());
                    return;
                }
                catch (IOException iOException) {
                    LOGGER.info("ERROR: Unable to load emotes json file! " + iOException.getMessage());
                    LOGGER.catching((Throwable)iOException);
                    return;
                }
                object2 = C05187_ek.af("/assets/minecraft/common/models/actions.bobj");
                object = C05187_ek.af("/assets/minecraft/common/models/armor.bobj");
                C05156_eF.N06506_a n06506_a = C05187_ek.af("/assets/minecraft/common/models/" + (c02749_aBT == C02749_aBT.v1_7 ? "steve" : "default") + ".bobj");
                C05156_eF.N06506_a n06506_a2 = C05187_ek.af("/assets/minecraft/common/models/slim.bobj");
                List<C05156_eF.N06506_a> list = C05187_ek.a(c02880_aDs);
                InputStream inputStream2 = C07072_x.getResourceAsStream("/assets/minecraft/common/models/default.json");
                if (inputStream2 == null) {
                    C05125_db.jZ = "Failed to load steve config: stream is null";
                    throw new RuntimeException("Failed to load steve config: stream is null");
                }
                C05187_ek c05187_ek = this;
                Object object3 = C07072_x.j(inputStream2);
                Object object4 = null;
                try {
                    c05200_ex = (C05200_ex)gson.fromJson((Reader)object3, C05200_ex.class);
                }
                catch (Throwable throwable) {
                    object4 = throwable;
                    throw throwable;
                }
                finally {
                    if (object3 != null) {
                        if (object4 != null) {
                            try {
                                ((BufferedReader)object3).close();
                            }
                            catch (Throwable throwable) {
                                ((Throwable)object4).addSuppressed(throwable);
                            }
                        } else {
                            ((BufferedReader)object3).close();
                        }
                    }
                }
                inputStream2 = C07072_x.getResourceAsStream("/assets/minecraft/common/models/slim.json");
                if (inputStream2 == null) {
                    C05125_db.jZ = "Failed to load alex config: stream is null";
                    throw new RuntimeException("Failed to load alex config: stream is null");
                }
                object4 = C07072_x.j(inputStream2);
                Object object5 = null;
                try {
                    object3 = (C05200_ex)gson.fromJson((Reader)object4, C05200_ex.class);
                }
                catch (Throwable throwable) {
                    object5 = throwable;
                    throw throwable;
                }
                finally {
                    if (object4 != null) {
                        if (object5 != null) {
                            try {
                                ((BufferedReader)object4).close();
                            }
                            catch (Throwable throwable) {
                                ((Throwable)object5).addSuppressed(throwable);
                            }
                        } else {
                            ((BufferedReader)object4).close();
                        }
                    }
                }
                c05187_ek.oR = c05200_ex;
                c05187_ek.oS = object3;
                C05156_eF.a(n06506_a, Collections.singletonList(object));
                C05156_eF.a(n06506_a2, Collections.singletonList(object));
                object4 = list.iterator();
                while (object4.hasNext()) {
                    object5 = object4.next();
                    ((C05156_eF.N06506_a)object2).qa.putAll(((C05156_eF.N06506_a)object5).qa);
                }
                n06506_a.qa.putAll(((C05156_eF.N06506_a)object2).qa);
                n06506_a2.qa.putAll(((C05156_eF.N06506_a)object2).qa);
                c05187_ek.oP = object4 = new C05188_el("default", n06506_a);
                c05187_ek.oQ = object5 = new C05188_el("slim", n06506_a2);
                ((C05188_el)object4).b(n06506_a);
                ((C05188_el)object5).b(n06506_a2);
                C05188_el[] c05188_elArray = new C05188_el[]{object4, object5};
                ArrayList<Integer> arrayList = new ArrayList<Integer>();
                for (C05188_el object6 : c05188_elArray) {
                    int map;
                    arrayList.clear();
                    for (map = 0; map < object6.oZ.size(); ++map) {
                        C05189_em c05189_em = object6.oZ.get(map);
                        if (!c05189_em.name.endsWith("wear")) continue;
                        arrayList.add(map);
                    }
                    for (Integer n : arrayList) {
                        object6.oZ.add(object6.oZ.get(n));
                    }
                    for (map = arrayList.size() - 1; map > -1; --map) {
                        object6.oZ.remove((Integer)arrayList.get(map));
                    }
                }
                if (c02749_aBT.is1_14AndUp()) {
                    C02474_WK c02474_WK = C05125_db.jd.dY("blc/textures/water_still.png");
                    C02474_WK c02474_WK2 = C05125_db.jd.dY("textures/block/ice.png");
                    C02474_WK c02474_WK3 = C05125_db.jd.dY("textures/entity/snow_golem.png");
                    Map<String, C05193_eq> n = c05200_ex.meshes;
                    Map<String, C05193_eq> map = ((C05200_ex)object3).meshes;
                    n.get((Object)"prop_water").texture = c02474_WK;
                    map.get((Object)"prop_water").texture = c02474_WK;
                    n.get((Object)"prop_iceberg").texture = c02474_WK2;
                    map.get((Object)"prop_iceberg").texture = c02474_WK2;
                    n.get((Object)"prop_iceberg_2").texture = c02474_WK2;
                    map.get((Object)"prop_iceberg_2").texture = c02474_WK2;
                    n.get((Object)"prop_ice_outer").texture = c02474_WK2;
                    map.get((Object)"prop_ice_outer").texture = c02474_WK2;
                    n.get((Object)"prop_ice_inner").texture = c02474_WK2;
                    map.get((Object)"prop_ice_inner").texture = c02474_WK2;
                    n.get((Object)"prop_snowman_head").texture = c02474_WK3;
                    n.get((Object)"prop_snowman_body").texture = c02474_WK3;
                    n.get((Object)"prop_snowman_butt").texture = c02474_WK3;
                    map.get((Object)"prop_snowman_head").texture = c02474_WK3;
                    map.get((Object)"prop_snowman_body").texture = c02474_WK3;
                    map.get((Object)"prop_snowman_butt").texture = c02474_WK3;
                }
                ((C05188_el)object4).oY.qb.get((Object)"Armature").enabled = true;
                ((C05188_el)object5).oY.qb.get((Object)"Armature").enabled = true;
                for (String string2 : ((C05156_eF.N06506_a)object2).qa.keySet()) {
                    if (!string2.startsWith("emote_") || string2.endsWith("_IK")) continue;
                    String string3 = string2.substring(6);
                    int n = string3.indexOf(58);
                    if (n != -1) {
                        string3 = string3.substring(0, n);
                    }
                    c05187_ek.oT.add(string3);
                }
                for (C02879_aDr c02879_aDr : c02880_aDs.buG()) {
                    if (c05187_ek.oT.contains(c02879_aDr.bcj().id)) {
                        List list2 = c05187_ek.oU.computeIfAbsent(c02879_aDr.bcj().id, string -> new ArrayList());
                        list2.add(c02879_aDr.brv());
                        c05187_ek.a(c02879_aDr.bcj());
                        c05187_ek.oV.put(c02879_aDr.brv(), c02879_aDr.bcj());
                        c05187_ek.oW.put(c02879_aDr.bcj().id, c02879_aDr.bcj().looping);
                        continue;
                    }
                    LOGGER.info("No emote registered for '" + c02879_aDr.bcj().id + "' !");
                }
            }
            catch (Exception exception) {
                LOGGER.info("Error registering emotes: " + exception.getMessage());
                LOGGER.catching((Throwable)exception);
                C05125_db.jZ = "Error registering emotes: " + ExceptionUtils.getStackTrace((Throwable)exception);
            }
        }, "emote-model-manager");
    }

    public void fw() {
        C05125_db.jp.cU("emote-model-manager");
    }

    private void a(Emote emote) {
        emote.icon = new C06353_a(C05125_db.jd.dY("blc/textures/slideout/emotes/icons/" + emote.id + ".png"), 100, 100);
    }

    public String ab(String string) {
        Emote emote = this.ad(string);
        if (emote == null) {
            return string;
        }
        return emote.title;
    }

    public int ac(String string) {
        List<Integer> list = this.oU.get(string);
        if (list == null || list.isEmpty()) {
            return -1;
        }
        return list.size() > 1 ? list.get(this.random.nextInt(list.size())).intValue() : list.get(0).intValue();
    }

    public Emote Z(int n) {
        return this.oV.get(n);
    }

    public Emote ad(String string) {
        return this.Z(this.ac(string));
    }

    public List<Integer> ae(String string) {
        return this.oU.get(string);
    }

    public int b(Emote emote) {
        return this.oW.get(emote.id);
    }

    private static C05156_eF.N06506_a af(String string) {
        try (InputStream inputStream = C07072_x.getResourceAsStream(string);){
            C05156_eF.N06506_a n06506_a = C05156_eF.c(inputStream);
            return n06506_a;
        }
    }

    private static List<C05156_eF.N06506_a> a(C02880_aDs c02880_aDs) {
        C05156_eF.N06506_a n06506_a;
        ArrayList<C05156_eF.N06506_a> arrayList = new ArrayList<C05156_eF.N06506_a>();
        int n = 0;
        while ((n06506_a = C05187_ek.ag(Integer.toString(n))) != null) {
            arrayList.add(n06506_a);
            ++n;
        }
        c02880_aDs.buG().stream().map(c02879_aDr -> "emote_" + c02879_aDr.bcj().id).map(C05187_ek::ag).filter(Objects::nonNull).forEach(arrayList::add);
        return arrayList;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static C05156_eF.N06506_a ag(String string) {
        String string2 = "/assets/minecraft/common/models/emotes/";
        try (InputStream inputStream = C07072_x.getResourceAsStream(string2 + string + ".bobj");){
            if (inputStream == null) {
                C05156_eF.N06506_a n06506_a2 = null;
                return n06506_a2;
            }
            C05156_eF.N06506_a n06506_a = C05156_eF.c(inputStream);
            return n06506_a;
        }
        catch (Exception exception) {
            LOGGER.error("Failed to load new emote from path: {}", (Object)string2, (Object)exception);
            return null;
        }
    }

    public void ah(String string) {
        if (this.oX.contains(string)) {
            return;
        }
        LOGGER.info("Loading prop {}", (Object)string);
        try {
            C05156_eF.N06506_a n06506_a = C05187_ek.af("assets/minecraft/common/models/props_separated/" + string + ".bobj");
            for (C05156_eF.N06507_b n06507_b : n06506_a.oZ) {
                n06507_b.pc = this.oP.oY.qb.get(n06507_b.qd);
            }
            this.oP.b(n06506_a);
            for (C05156_eF.N06507_b n06507_b : n06506_a.oZ) {
                n06507_b.pc = this.oQ.oY.qb.get(n06507_b.qd);
            }
            this.oQ.b(n06506_a);
            this.oX.add(string);
            n06506_a.oZ.clear();
            n06506_a.release();
        }
        catch (Exception exception) {
            LOGGER.error("Error loading prop {}", (Object)string, (Object)exception);
        }
    }
}

