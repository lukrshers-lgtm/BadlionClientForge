/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.annotations.SerializedName
 */
package net.badlion.a;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C04375_aoT {
    private final String material;
    private final int durability;
    private final String skin;
    private final String name;
    private final String category;
    @SerializedName(value="npc_sell_price")
    private final float npcSellPrice;
    private final String furniture;
    private final String id;
    private N05554_a essence;

    public C04375_aoT(String string, int n, String string2, String string3, String string4, float f2, String string5, JsonArray jsonArray, String string6) {
        this.material = string;
        this.durability = n;
        this.skin = string2;
        this.name = string3;
        this.category = string4;
        this.npcSellPrice = f2;
        this.id = string5;
        this.furniture = string6;
        if (jsonArray != null) {
            HashMap<String, List<Integer>> hashMap = new HashMap<String, List<Integer>>();
            for (int i = 0; i < jsonArray.size(); ++i) {
                JsonArray jsonArray2 = jsonArray.get(i).getAsJsonArray();
                for (int j = 0; j < jsonArray2.size(); ++j) {
                    ArrayList<Integer> arrayList;
                    String string7 = "essence_type";
                    if (jsonArray2.get(j).getAsJsonObject().has("item_id")) {
                        string7 = "item_id";
                    }
                    if ((arrayList = (ArrayList<Integer>)hashMap.get(jsonArray2.get(j).getAsJsonObject().get(string7).getAsString())) == null) {
                        arrayList = new ArrayList<Integer>();
                        if (j > 0) {
                            for (int k = 0; k < j; ++k) {
                                arrayList.add(0);
                            }
                        }
                    }
                    arrayList.add(jsonArray2.get(j).getAsJsonObject().get("amount").getAsInt());
                    hashMap.put(jsonArray2.get(j).getAsJsonObject().get(string7).getAsString(), arrayList);
                }
            }
            this.essence = new N05554_a(hashMap);
        }
    }

    public static C04375_aoT m(JsonObject jsonObject) {
        JsonElement jsonElement;
        String string = jsonObject.get("name").getAsString();
        String string2 = jsonObject.has("material") ? jsonObject.get("material").getAsString() : null;
        int n = jsonObject.has("durability") ? jsonObject.get("durability").getAsNumber().intValue() : 0;
        String string3 = null;
        if (jsonObject.has("skin")) {
            jsonElement = jsonObject.get("skin");
            if (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isString()) {
                string3 = jsonElement.getAsString();
            } else if (jsonElement.isJsonObject() && jsonElement.getAsJsonObject().has("value") && jsonElement.getAsJsonObject().get("value").isJsonPrimitive() && jsonElement.getAsJsonObject().getAsJsonPrimitive("value").isString()) {
                string3 = jsonElement.getAsJsonObject().get("value").getAsString();
            }
        }
        jsonElement = jsonObject.has("category") ? jsonObject.get("category").getAsString() : null;
        float f2 = jsonObject.has("npc_sell_price") ? jsonObject.get("npc_sell_price").getAsNumber().floatValue() : 0.0f;
        String string4 = jsonObject.has("id") ? jsonObject.get("id").getAsString() : null;
        JsonArray jsonArray = jsonObject.has("upgrade_costs") ? jsonObject.get("upgrade_costs").getAsJsonArray() : null;
        String string5 = jsonObject.has("furniture") ? jsonObject.get("furniture").getAsString() : null;
        return new C04375_aoT(string2, n, string3, string, (String)jsonElement, f2, string4, jsonArray, string5);
    }

    public String getName() {
        return this.name;
    }

    public N05554_a aSj() {
        return this.essence;
    }

    public float aSk() {
        return this.npcSellPrice;
    }

    public int aSl() {
        return this.durability;
    }

    public String mq() {
        return this.category;
    }

    public String getId() {
        return this.id;
    }

    public String aSm() {
        return this.material;
    }

    public String aSn() {
        return this.skin;
    }

    public boolean aSo() {
        return this.furniture != null;
    }

    public static class N05554_a {
        private final Map<String, List<Integer>> bEz;

        public N05554_a(Map<String, List<Integer>> map) {
            this.bEz = map;
        }

        public Map<String, List<Integer>> aSp() {
            return this.bEz;
        }
    }
}

