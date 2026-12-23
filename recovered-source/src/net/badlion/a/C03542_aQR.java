/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import net.badlion.a.C03543_aQS;
import net.badlion.a.C03544_aQT;
import net.badlion.a.C03545_aQU;
import net.badlion.a.C03546_aQV;
import net.badlion.a.C03547_aQW;
import net.badlion.a.C03548_aQX;
import net.badlion.a.C03584_aRf;
import net.badlion.a.C03585_aRg;
import net.badlion.a.C03587_aRi;
import net.badlion.a.C03593_aRo;
import net.badlion.a.C03594_aRp;
import net.badlion.a.C03595_aRq;
import net.badlion.a.C03596_aRr;
import net.badlion.a.C03598_aRt;
import net.badlion.a.C03599_aRu;

public class C03542_aQR {
    private final C03544_aQT cXK;
    private final C03543_aQS cXL;
    private final C03546_aQV cXM;
    private final C03547_aQW cXN;
    private final C03548_aQX cXO;
    private final C03545_aQU cXP;
    private final ConcurrentMap<String, C03595_aRq> cXQ = new ConcurrentHashMap<String, C03595_aRq>();

    public C03542_aQR(C03544_aQT c03544_aQT, C03543_aQS c03543_aQS, JsonArray jsonArray) {
        this.cXK = c03544_aQT;
        this.cXL = c03543_aQS;
        this.cXM = new C03546_aQV(this);
        this.cXN = new C03547_aQW(this);
        this.cXO = new C03548_aQX(this);
        this.cXP = new C03545_aQU(this);
        this.c(jsonArray);
    }

    public void c(JsonArray jsonArray) {
        for (JsonElement jsonElement : jsonArray) {
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            C03595_aRq c03595_aRq = new C03595_aRq(jsonObject);
            this.cXQ.put(c03595_aRq.id, c03595_aRq);
        }
    }

    public C03585_aRg a(JsonElement jsonElement, JsonElement jsonElement2, double d2, C03584_aRf c03584_aRf) {
        C03585_aRg c03585_aRg = this.a(jsonElement, d2, c03584_aRf);
        if (jsonElement2 != null) {
            JsonObject jsonObject = jsonElement2.getAsJsonObject();
            this.a(c03584_aRf, jsonObject, c03585_aRg);
        }
        return c03585_aRg;
    }

    public C03585_aRg a(JsonElement jsonElement, double d2, C03584_aRf c03584_aRf) {
        JsonObject jsonObject;
        Object object;
        JsonObject jsonObject2 = jsonElement.getAsJsonObject();
        boolean bl = jsonObject2.has("inventory");
        double d3 = 0.0;
        if (jsonObject2.has("currencies") && (object = jsonObject2.get("currencies").getAsJsonObject()).has("coin_purse")) {
            d3 = object.get("coin_purse").getAsDouble();
        }
        object = new C03585_aRg(bl, d3, d2);
        if (bl) {
            jsonObject = jsonObject2.get("inventory").getAsJsonObject();
            JsonObject jsonObject3 = jsonObject2.has("shared_inventory") ? jsonObject2.get("shared_inventory").getAsJsonObject() : null;
            for (C03596_aRr c03596_aRr : C03596_aRr.values()) {
                if (c03596_aRr.getKey() == null && c03596_aRr != C03596_aRr.STORAGE || c03596_aRr.sharedInv() && jsonObject3 == null) continue;
                this.a(c03596_aRr, c03596_aRr.sharedInv() ? jsonObject3 : jsonObject, (C03585_aRg)object, c03584_aRf);
            }
            if (jsonObject.has("sacks_counts")) {
                this.b(jsonObject.get("sacks_counts").getAsJsonObject(), (C03585_aRg)object, c03584_aRf);
            }
        }
        if (jsonObject2.has("pets_data") && (jsonObject = jsonObject2.get("pets_data").getAsJsonObject()).has("pets")) {
            this.a(jsonObject.get("pets").getAsJsonArray(), (C03585_aRg)object, c03584_aRf);
        }
        if (jsonObject2.has("currencies") && (jsonObject = jsonObject2.get("currencies").getAsJsonObject()).has("essence")) {
            this.a(jsonObject.get("essence").getAsJsonObject(), (C03585_aRg)object, c03584_aRf);
        }
        return object;
    }

    public C03585_aRg a(JsonElement jsonElement, C03584_aRf c03584_aRf) {
        C03585_aRg c03585_aRg = new C03585_aRg(false, 0.0, 0.0);
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        this.a(c03584_aRf, jsonObject, c03585_aRg);
        return c03585_aRg;
    }

    private void a(C03584_aRf c03584_aRf, JsonObject jsonObject, C03585_aRg c03585_aRg) {
        JsonObject jsonObject2;
        JsonObject jsonObject3;
        if (jsonObject.has("items")) {
            jsonObject3 = jsonObject.get("items").getAsJsonObject();
            for (Map.Entry entry : jsonObject3.entrySet()) {
                jsonObject2 = ((JsonElement)entry.getValue()).getAsJsonObject();
                if (jsonObject2.has("borrowing") && jsonObject2.get("borrowing").getAsBoolean()) continue;
                this.a(C03596_aRr.MUSEUM, jsonObject2, c03585_aRg, c03584_aRf);
            }
        }
        if (jsonObject.has("special")) {
            jsonObject3 = jsonObject.get("special").getAsJsonArray();
            for (Map.Entry entry : jsonObject3) {
                jsonObject2 = entry.getAsJsonObject();
                if (jsonObject2.has("borrowing") && jsonObject2.get("borrowing").getAsBoolean()) continue;
                this.a(C03596_aRr.MUSEUM, jsonObject2, c03585_aRg, c03584_aRf);
            }
        }
    }

    private void a(JsonObject jsonObject, C03585_aRg c03585_aRg, C03584_aRf c03584_aRf) {
        for (Map.Entry entry : jsonObject.entrySet()) {
            if (!((JsonElement)entry.getValue()).getAsJsonObject().has("current")) continue;
            C03587_aRi c03587_aRi = this.cXP.a("ESSENCE_" + (String)entry.getKey(), ((JsonElement)entry.getValue()).getAsJsonObject().get("current").getAsInt(), c03584_aRf);
            c03585_aRg.a(C03596_aRr.ESSENCE, c03587_aRi);
        }
    }

    private void b(JsonObject jsonObject, C03585_aRg c03585_aRg, C03584_aRf c03584_aRf) {
        for (Map.Entry entry : jsonObject.entrySet()) {
            C03587_aRi c03587_aRi = this.cXO.b((String)entry.getKey(), ((JsonElement)entry.getValue()).getAsInt(), c03584_aRf);
            c03585_aRg.a(C03596_aRr.SACK, c03587_aRi);
        }
    }

    private void a(JsonArray jsonArray, C03585_aRg c03585_aRg, C03584_aRf c03584_aRf) {
        for (JsonElement jsonElement : jsonArray) {
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            C03594_aRp c03594_aRp = new C03594_aRp((JsonElement)jsonObject);
            C03587_aRi c03587_aRi = this.cXN.a(c03594_aRp, c03584_aRf);
            c03585_aRg.a(C03596_aRr.PET, c03587_aRi);
        }
    }

    private void a(C03596_aRr c03596_aRr, JsonObject jsonObject, C03585_aRg c03585_aRg, C03584_aRf c03584_aRf) {
        if (c03596_aRr == C03596_aRr.STORAGE) {
            this.a("backpack_contents", c03596_aRr, jsonObject, c03585_aRg, c03584_aRf);
            this.a("backpack_icons", c03596_aRr, jsonObject, c03585_aRg, c03584_aRf);
            return;
        }
        String string = c03596_aRr.getKey();
        if (string.startsWith("bag_contents/")) {
            string = string.replace("bag_contents/", "");
            if (jsonObject.has("bag_contents")) {
                jsonObject = jsonObject.get("bag_contents").getAsJsonObject();
            }
        }
        if (jsonObject.has(string)) {
            String string2 = jsonObject.get(string).getAsJsonObject().get("data").getAsString();
            Object object = this.cXL.ia(string2);
            if (object == null) {
                return;
            }
            C03599_aRu c03599_aRu = new C03599_aRu(object, this.cXL);
            List<C03598_aRt> list = c03599_aRu.nt("i");
            for (C03598_aRt c03598_aRt : list) {
                C03587_aRi c03587_aRi = this.a(c03598_aRt, c03584_aRf);
                if (c03587_aRi == null) continue;
                c03585_aRg.a(c03596_aRr, c03587_aRi);
            }
        }
    }

    private void a(String string, C03596_aRr c03596_aRr, JsonObject jsonObject, C03585_aRg c03585_aRg, C03584_aRf c03584_aRf) {
        if (jsonObject.has(string)) {
            JsonObject jsonObject2 = jsonObject.get(string).getAsJsonObject();
            for (Map.Entry entry : jsonObject2.entrySet()) {
                String string2 = ((JsonElement)entry.getValue()).getAsJsonObject().get("data").getAsString();
                Object object = this.cXL.ia(string2);
                if (object == null) continue;
                C03599_aRu c03599_aRu = new C03599_aRu(object, this.cXL);
                List<C03598_aRt> list = c03599_aRu.nt("i");
                for (C03598_aRt c03598_aRt : list) {
                    C03587_aRi c03587_aRi = this.a(c03598_aRt, c03584_aRf);
                    if (c03587_aRi == null) continue;
                    c03585_aRg.a(c03596_aRr, c03587_aRi);
                }
            }
        }
    }

    public C03587_aRi a(Object object, C03584_aRf c03584_aRf) {
        if (object == null) {
            return null;
        }
        C03599_aRu c03599_aRu = new C03599_aRu(object, this.cXL);
        return this.a(c03599_aRu, c03584_aRf);
    }

    private C03587_aRi a(C03598_aRt c03598_aRt, C03584_aRf c03584_aRf) {
        C03593_aRo c03593_aRo;
        try {
            c03593_aRo = new C03593_aRo(c03598_aRt, this.cXL);
        }
        catch (IllegalStateException illegalStateException) {
            return null;
        }
        C03587_aRi c03587_aRi = this.cXM.a(c03593_aRo, c03584_aRf);
        return c03587_aRi;
    }

    public C03544_aQT bJR() {
        return this.cXK;
    }

    public C03546_aQV bJS() {
        return this.cXM;
    }

    public C03547_aQW bJT() {
        return this.cXN;
    }

    public C03548_aQX bJU() {
        return this.cXO;
    }

    public C03545_aQU bJV() {
        return this.cXP;
    }

    public C03595_aRq nq(String string) {
        return (C03595_aRq)this.cXQ.get(string);
    }
}

