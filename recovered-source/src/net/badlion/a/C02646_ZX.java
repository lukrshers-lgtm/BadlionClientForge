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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02641_ZS;
import net.badlion.a.C05125_db;

public class C02646_ZX
implements C02641_ZS {
    public static final Map<String, String> aSR = new HashMap<String, String>();
    private static final Map<String, String> aSS = new HashMap<String, String>();

    @Override
    public JsonObject j(JsonObject jsonObject) {
        JsonArray jsonArray;
        JsonObject jsonObject2 = jsonObject.getAsJsonObject("modCategories");
        if (jsonObject2 != null && (jsonArray = jsonObject2.getAsJsonArray("categories")) != null) {
            for (JsonElement jsonElement : jsonArray) {
                JsonArray jsonArray2 = jsonElement.getAsJsonObject().getAsJsonArray("mods");
                if (jsonArray2 == null) continue;
                ArrayList<String> arrayList = new ArrayList<String>();
                for (int i = 0; i < jsonArray2.size(); ++i) {
                    String string = jsonArray2.get(i).getAsString();
                    String string2 = aSR.get(string);
                    if (string2 != null) {
                        string = string2;
                    }
                    arrayList.add(string);
                }
                jsonElement.getAsJsonObject().add("mods", (JsonElement)C05125_db.iQ.toJsonTree(arrayList).getAsJsonArray());
            }
        }
        if ((jsonArray = jsonObject.getAsJsonArray("boxes")) == null) {
            return jsonObject;
        }
        this.b(jsonArray);
        return jsonObject;
    }

    private void b(JsonArray jsonArray) {
        for (JsonElement jsonElement : jsonArray) {
            String string;
            String string2;
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            if (jsonObject.has("boxes")) {
                this.b(jsonObject.get("boxes").getAsJsonArray());
            }
            if (!jsonObject.has("identifier") || (string2 = aSS.get(string = jsonObject.get("identifier").getAsString())) == null) continue;
            jsonObject.addProperty("identifier", string2);
        }
    }

    static {
        aSR.put("AutoFriend", "Auto Friend");
        aSR.put("BossBar", "Boss Bar");
        aSR.put("MumbleLink", "Mumble Link");
        aSR.put("TimeChanger", "Time Changer");
        aSR.put("WeatherChanger", "Weather Changer");
        aSR.put("JustEnoughItems", "Just Enough Items");
        aSR.put("NickHider", "Nick Hider");
        aSR.put("AutoText", "Auto Text");
        aSR.put("BlockInfo", "Block Info");
        aSR.put("ColorSaturation", "Color Saturation");
        aSR.put("InventoryBlur", "Inventory Blur");
        aSR.put("MotionBlur", "Motion Blur");
        aSR.put("PotionStatus", "Potion Status");
        aSR.put("ArmorStatus", "Armor Status");
        aSR.put("MiniMap", "Minimap");
        aSS.put("armorstatus", "armor status");
        aSS.put("blockinfo", "block info");
        aSS.put("bossbar", "boss bar");
        aSS.put("boxNames", "potion status");
    }
}

