/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.badlion.a.C02641_ZS;
import net.badlion.a.C03673_abG;

public class C03640_aaa
implements C02641_ZS {
    @Override
    public JsonObject j(JsonObject jsonObject) {
        if (jsonObject.has("betterframesConfig")) {
            Gson gson;
            JsonObject jsonObject2;
            JsonObject jsonObject3 = jsonObject.get("betterframesConfig").getAsJsonObject();
            if (jsonObject.has("playerList")) {
                jsonObject2 = jsonObject.get("playerList").getAsJsonObject();
            } else {
                jsonObject2 = new JsonObject();
                jsonObject.add("playerList", (JsonElement)jsonObject2);
            }
            if (jsonObject3.has("tabIconPosition")) {
                gson = new Gson();
                C03673_abG.N04753_b n04753_b = (C03673_abG.N04753_b)((Object)gson.fromJson(jsonObject3.remove("tabIconPosition"), C03673_abG.N04753_b.class));
                if (jsonObject2.has("blcIconPosition")) {
                    jsonObject2.remove("blcIconPosition");
                }
                jsonObject2.add("blcIconPosition", gson.toJsonTree((Object)n04753_b));
            }
            if (jsonObject3.has("pingNumbers")) {
                gson = jsonObject3.remove("pingNumbers").getAsJsonObject();
                if (jsonObject2.has("showPingNumbers")) {
                    jsonObject2.remove("showPingNumbers");
                }
                jsonObject2.add("showPingNumbers", (JsonElement)gson);
            }
            if (jsonObject3.has("badlionIconsInTab")) {
                gson = jsonObject3.remove("badlionIconsInTab").getAsJsonObject();
                if (jsonObject2.has("showBlcIcons")) {
                    jsonObject2.remove("showBlcIcons");
                }
                jsonObject2.add("showBlcIcons", (JsonElement)gson);
            }
        }
        return jsonObject;
    }
}

