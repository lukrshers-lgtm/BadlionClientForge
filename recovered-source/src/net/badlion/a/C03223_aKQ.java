/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02473_WJ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03222_aKP;
import net.badlion.a.C03227_aKU;
import net.badlion.a.C03343_aMe;
import net.badlion.a.C03344_aMf;
import net.badlion.a.C03349_aMk;
import net.badlion.a.C03352_aMn;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03355_aMq;
import net.badlion.a.C03361_aMw;
import net.badlion.a.C03363_aMy;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class C03223_aKQ
extends C03343_aMe {
    private static final Logger LOGGER = LogManager.getLogger(C03223_aKQ.class);
    private static final C03354_aMp<C02474_WK> cLB = (string, n04384_a) -> {
        if (!string.endsWith(".png")) {
            string = string + ".png";
        }
        if (!string.startsWith("./") && string.contains("/")) {
            if (!string.startsWith("textures/")) {
                string = "textures/" + string;
            }
            return C03355_aMq.cQt.parse(string, n04384_a);
        }
        return C03355_aMq.cQu.parse(string, n04384_a);
    };
    private static final C03354_aMp<JsonObject> cLC = (string, n04384_a) -> {
        if (!string.endsWith(".json")) {
            string = string + ".json";
        }
        C02474_WK c02474_WK = string.startsWith("./") ? C03355_aMq.cQu.parse(string, n04384_a) : (string.contains("/") ? C03355_aMq.cQt.parse("models/" + string, n04384_a) : C03355_aMq.cQu.parse(string, n04384_a));
        C02473_WJ c02473_WJ = C05125_db.minecraft.UO().o(c02474_WK);
        if (c02473_WJ == null) {
            LOGGER.warn("Null resource {}", (Object)c02474_WK);
            return null;
        }
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(c02473_WJ.getInputStream()));){
            JsonObject jsonObject = new JsonParser().parse(bufferedReader.lines().collect(Collectors.joining(""))).getAsJsonObject();
            JsonObject jsonObject2 = jsonObject.getAsJsonObject("textures");
            JsonObject jsonObject3 = new JsonObject();
            for (Map.Entry entry : jsonObject2.entrySet()) {
                String string2 = (String)entry.getKey();
                String string3 = ((JsonElement)entry.getValue()).getAsString();
                if ((string3.startsWith("item/") || string3.startsWith("block/")) && !string3.endsWith(".png")) {
                    jsonObject3.addProperty(string2, string3);
                    continue;
                }
                jsonObject3.addProperty(string2, cLB.parse(string3, n04384_a).toString());
            }
            jsonObject.remove("textures");
            jsonObject.add("textures", (JsonElement)jsonObject3);
            JsonObject jsonObject4 = jsonObject;
            return jsonObject4;
        }
    };
    final C03344_aMf<C03227_aKU> cLD = new C03344_aMf<C03227_aKU>().Y(C03227_aKU.ITEM);
    final C03344_aMf<C03361_aMw> cLE = new C03344_aMf();
    private final C03344_aMf<C03361_aMw> cLF = new C03344_aMf();
    public final C03344_aMf<C02474_WK> cLG = new C03344_aMf();
    public final C03344_aMf<JsonObject> cLH = new C03344_aMf();
    public final C03344_aMf<Map<String, C02474_WK>> cLI = new C03344_aMf();
    public final C03344_aMf<Map<String, JsonObject>> cLJ = new C03344_aMf();
    private final C03344_aMf<C03352_aMn> cLK = new C03344_aMf();
    private final C03344_aMf<Integer> cLL = new C03344_aMf();
    private final C03344_aMf<C03349_aMk> cLM = new C03344_aMf();
    private final C03344_aMf<List<String>> cLN = new C03344_aMf();
    private final C03344_aMf<List<String>> cLO = new C03344_aMf();
    private final C03344_aMf<C03349_aMk> cLP = new C03344_aMf();
    private final C03344_aMf<C03222_aKP> cLQ = new C03344_aMf<C03222_aKP>().Y(C03222_aKP.ANY);
    final C03344_aMf<List<C03363_aMy>> cLR = new C03344_aMf();
    final C03344_aMf<Integer> cLS = new C03344_aMf<Integer>().Y(0);
    private Map<String, Object> cLy = new HashMap<String, Object>();

    @Override
    protected void bED() {
        this.a("type", this.cLD, C03355_aMq.q(C03227_aKU.values()));
        this.cLE.w(this.cLF::get);
        this.a("items", this.cLE, C03355_aMq.cQy);
        this.a("matchItems", this.cLF, C03355_aMq.cQy);
        this.cLG.w(() -> {
            try {
                return C03355_aMq.cQu.parse(this.bGs().getFileName() + ".png", this.bGs());
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return null;
            }
        });
        this.a("texture", this.cLG, cLB);
        this.a("model", this.cLH, cLC);
        this.a("texture.", this.cLI, C03355_aMq.c(cLB));
        this.a("model.", this.cLJ, C03355_aMq.c(cLC));
        this.a("damage", this.cLK, C03355_aMq.cQw);
        this.a("damageMask", this.cLL, C03355_aMq.cQp);
        this.a("stackSize", this.cLM, C03355_aMq.cQv);
        this.cLN.w(() -> this.cLO.get());
        this.a("enchantments", this.cLN, C03355_aMq.a(C03355_aMq.cQA));
        this.a("enchantmentIDs", this.cLO, C03355_aMq.a(C03355_aMq.cQA));
        this.a("enchantmentLevels", this.cLP, C03355_aMq.cQv);
        this.a("hand", this.cLQ, C03355_aMq.q(C03222_aKP.values()));
        this.a("nbt.", this.cLR, (string, n04384_a) -> Collections.singletonList(C03355_aMq.cQB.parse(string, n04384_a)));
        this.a("weight", this.cLS, C03355_aMq.cQp);
    }

    public boolean a(C03227_aKU c03227_aKU, @NotNull C02444_Vh c02444_Vh, boolean bl) {
        List<C03363_aMy> list;
        boolean bl2;
        C03349_aMk c03349_aMk;
        Object object;
        if (this.cLD.get() != c03227_aKU) {
            return false;
        }
        C03222_aKP c03222_aKP = this.cLQ.get();
        if (c03222_aKP == C03222_aKP.OFF_HAND && !bl || c03222_aKP == C03222_aKP.MAIN_HAND && bl) {
            return false;
        }
        C03352_aMn c03352_aMn = this.cLK.get();
        if (c03352_aMn != null) {
            int n = c02444_Vh.aaJ();
            object = this.cLL.get();
            if (object != null) {
                n &= ((Integer)object).intValue();
            }
            if (!c03352_aMn.ai(n, c02444_Vh.aaI())) {
                return false;
            }
        }
        if ((c03349_aMk = this.cLM.get()) != null && !c03349_aMk.aa(c02444_Vh.getStackSize())) {
            return false;
        }
        object = this.cLN.get();
        C03349_aMk c03349_aMk2 = this.cLP.get();
        if (object != null || c03349_aMk2 != null) {
            c02444_Vh.dC(false);
        }
        Map<String, Integer> map = c02444_Vh.abe();
        if (object != null) {
            bl2 = false;
            if (map != null) {
                Iterator<Object> iterator = object.iterator();
                while (iterator.hasNext()) {
                    String object2 = (String)iterator.next();
                    if (!map.containsKey(object2)) continue;
                    bl2 = true;
                    break;
                }
            }
            if (!bl2) {
                return false;
            }
        }
        if (c03349_aMk2 != null) {
            bl2 = false;
            if (map != null) {
                for (Integer n : map.values()) {
                    if (!c03349_aMk2.aa(n)) continue;
                    bl2 = true;
                    break;
                }
            }
            if (!bl2) {
                return false;
            }
        }
        if ((list = this.cLR.get()) != null) {
            boolean bl3 = false;
            for (C03363_aMy c03363_aMy : list) {
                if (!c03363_aMy.az(c02444_Vh)) continue;
                bl3 = true;
                break;
            }
            if (!bl3) {
                return false;
            }
        }
        return true;
    }

    public Object mQ(String string) {
        return this.cLy.get(string);
    }

    public void m(String string, Object object) {
        this.cLy.put(string, object);
    }

    public void bEL() {
        this.cLy = new HashMap<String, Object>();
    }
}

