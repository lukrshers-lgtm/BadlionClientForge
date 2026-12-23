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
import net.badlion.a.C02641_ZS;

public class C03641_aab
implements C02641_ZS {
    @Override
    public JsonObject j(JsonObject jsonObject) {
        String string = "showItemPickupInfo";
        if (!jsonObject.has(string)) {
            return jsonObject;
        }
        JsonObject jsonObject2 = jsonObject.getAsJsonObject(string);
        jsonObject.add("showItemInfo", (JsonElement)jsonObject2);
        return jsonObject;
    }
}

