/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C03590_aRl;

public class C03595_aRq {
    public final String id;
    public final String name;
    public final C03590_aRl dac;
    public final Double dad;
    public final List<List<N04651_b>> dae;
    public final N04652_c daf;
    public final String category;
    public final Map<String, N04650_a> dag;

    public C03595_aRq(JsonObject jsonObject) {
        Object object;
        JsonElement jsonElement2;
        Object object2;
        Object object3;
        this.id = jsonObject.get("id").getAsString();
        this.name = jsonObject.get("name").getAsString();
        this.dac = jsonObject.has("tier") ? C03590_aRl.valueOf(jsonObject.get("tier").getAsString()) : null;
        this.dad = jsonObject.has("npc_sell_price") ? Double.valueOf(jsonObject.get("npc_sell_price").getAsDouble()) : null;
        if (jsonObject.has("prestige")) {
            object3 = jsonObject.get("prestige").getAsJsonObject();
            object2 = object3.get("item_id").getAsString();
            jsonElement2 = new ArrayList();
            for (Object object4 : object3.get("costs").getAsJsonArray()) {
                jsonElement2.add(new N04651_b(object4.getAsJsonObject()));
            }
            this.daf = new N04652_c((List<N04651_b>)jsonElement2, (String)object2);
        } else {
            this.daf = null;
        }
        if (jsonObject.has("upgrade_costs")) {
            this.dae = new ArrayList<List<N04651_b>>();
            object3 = jsonObject.get("upgrade_costs").getAsJsonArray();
            object2 = object3.iterator();
            while (object2.hasNext()) {
                jsonElement2 = (JsonElement)object2.next();
                object = new ArrayList();
                for (Object object5 : jsonElement2.getAsJsonArray()) {
                    object.add(new N04651_b(object5.getAsJsonObject()));
                }
                this.dae.add((List<N04651_b>)object);
            }
        } else {
            this.dae = null;
        }
        this.category = jsonObject.has("category") ? jsonObject.get("category").getAsString() : null;
        if (jsonObject.has("gemstone_slots")) {
            this.dag = new HashMap<String, N04650_a>();
            object3 = new HashMap();
            for (JsonElement jsonElement2 : jsonObject.get("gemstone_slots").getAsJsonArray()) {
                Object object5;
                Object object4;
                object = jsonElement2.getAsJsonObject();
                object4 = object.get("slot_type").getAsString();
                object5 = (Integer)object3.get(object4);
                if (object5 == null) {
                    object5 = 0;
                }
                ArrayList<N04651_b> arrayList = new ArrayList<N04651_b>();
                if (object.has("costs")) {
                    for (JsonElement jsonElement3 : object.get("costs").getAsJsonArray()) {
                        JsonObject jsonObject2 = jsonElement3.getAsJsonObject();
                        arrayList.add(new N04651_b(jsonObject2));
                    }
                }
                N04650_a n04650_a = new N04650_a(arrayList, (String)object4);
                object3.put(object4, (Integer)object5 + 1);
                this.dag.put((String)object4 + "_" + object5, n04650_a);
            }
        } else {
            this.dag = null;
        }
    }

    public static class N04650_a {
        public final List<N04651_b> dah;
        public final String dai;

        public N04650_a(List<N04651_b> list, String string) {
            this.dah = list;
            this.dai = string;
        }
    }

    public static class N04652_c {
        public final List<N04651_b> dah;
        public final String rA;

        public N04652_c(List<N04651_b> list, String string) {
            this.dah = list;
            this.rA = string;
        }
    }

    public static class N04651_b {
        public final double amount;
        public final String rA;

        public N04651_b(JsonObject jsonObject) {
            this.amount = jsonObject.has("amount") ? jsonObject.get("amount").getAsDouble() : jsonObject.get("coins").getAsDouble();
            String string = jsonObject.get("type").getAsString();
            this.rA = string.equals("ESSENCE") ? "ESSENCE_" + jsonObject.get("essence_type").getAsString() : (string.equals("ITEM") ? jsonObject.get("item_id").getAsString() : null);
        }
    }
}

