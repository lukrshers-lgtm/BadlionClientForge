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

public class C02648_ZZ
implements C02641_ZS {
    @Override
    public JsonObject j(JsonObject jsonObject) {
        JsonObject jsonObject2;
        JsonObject jsonObject3;
        JsonObject jsonObject4;
        String string = "betterframesConfig";
        if (!jsonObject.has(string)) {
            return jsonObject;
        }
        JsonObject jsonObject5 = jsonObject.getAsJsonObject(string);
        JsonObject jsonObject6 = new JsonObject();
        JsonObject jsonObject7 = jsonObject5.getAsJsonObject("badlionFontNameTags");
        if (jsonObject7 != null) {
            jsonObject6.add("badlionFont", (JsonElement)jsonObject7);
        }
        if ((jsonObject4 = jsonObject5.getAsJsonObject("nametagBorders")) != null) {
            jsonObject6.add("nameTagBorders", (JsonElement)jsonObject4);
        }
        if ((jsonObject3 = jsonObject5.getAsJsonObject("showF5NameTags")) != null) {
            jsonObject6.add("showInF5", (JsonElement)jsonObject3);
        }
        if ((jsonObject2 = jsonObject5.getAsJsonObject("nametagsTextShadow")) != null) {
            jsonObject6.add("textShadow", (JsonElement)jsonObject2);
        }
        jsonObject.add("nameTags", (JsonElement)jsonObject6);
        return jsonObject;
    }
}

