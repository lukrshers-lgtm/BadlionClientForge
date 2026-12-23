/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  com.google.gson.TypeAdapter
 *  com.google.gson.TypeAdapterFactory
 *  com.google.gson.reflect.TypeToken
 */
package net.badlion.a;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import net.badlion.a.C03075_aHb;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06681_bF;

public class C03074_aHa
implements TypeAdapterFactory {
    public void a(C06681_bF c06681_bF, JsonObject jsonObject) {
        jsonObject.add("backgroundColor", C05125_db.iQ.toJsonTree((Object)c06681_bF.getGraphicModeSettings().jg()));
        jsonObject.add("labelColor", C05125_db.iQ.toJsonTree((Object)c06681_bF.getGraphicModeSettings().ji()));
        jsonObject.add("fancyFont", C05125_db.iQ.toJsonTree((Object)c06681_bF.getGraphicModeSettings().jm()));
    }

    public void k(JsonElement jsonElement) {
        if (jsonElement.isJsonObject()) {
            JsonElement jsonElement2;
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            JsonObject jsonObject2 = this.t(jsonObject);
            JsonObject jsonObject3 = this.u(jsonObject);
            if (jsonObject.has("backgroundColor")) {
                jsonElement2 = jsonObject.get("backgroundColor");
                if (!jsonObject2.has("backgroundColor")) {
                    jsonObject2.add("backgroundColor", jsonElement2);
                    if (jsonElement2.isJsonObject()) {
                        jsonElement2.getAsJsonObject().add("set", (JsonElement)new JsonPrimitive(Boolean.valueOf(true)));
                    }
                }
            }
            if (jsonObject.has("labelColor")) {
                jsonElement2 = jsonObject.get("labelColor");
                if (!jsonObject2.has("textColor")) {
                    jsonObject2.add("textColor", jsonElement2);
                    if (jsonElement2.isJsonObject()) {
                        jsonElement2.getAsJsonObject().add("set", (JsonElement)new JsonPrimitive(Boolean.valueOf(true)));
                    }
                }
            }
            if (jsonObject.has("fancyFont")) {
                jsonElement2 = jsonObject.get("fancyFont");
                if (!jsonObject2.has("fancyFont")) {
                    jsonObject2.add("fancyFont", jsonElement2);
                    if (jsonElement2.isJsonObject()) {
                        jsonElement2.getAsJsonObject().add("set", (JsonElement)new JsonPrimitive(Boolean.valueOf(true)));
                    }
                }
            }
            if (jsonObject.has("textModShowPrefix")) {
                jsonElement2 = jsonObject.get("textModShowPrefix");
                if (!jsonObject3.has("showPrefix")) {
                    jsonObject3.add("showPrefix", jsonElement2);
                    if (jsonElement2.isJsonObject()) {
                        jsonElement2.getAsJsonObject().add("set", (JsonElement)new JsonPrimitive(Boolean.valueOf(true)));
                    }
                }
            }
        }
    }

    private JsonObject t(JsonObject jsonObject) {
        if (jsonObject.has("graphicModeSettings")) {
            return jsonObject.get("graphicModeSettings").getAsJsonObject();
        }
        JsonObject jsonObject2 = new JsonObject();
        jsonObject.add("graphicModeSettings", (JsonElement)jsonObject2);
        return jsonObject2;
    }

    private JsonObject u(JsonObject jsonObject) {
        if (jsonObject.has("textModeSettings")) {
            return jsonObject.get("textModeSettings").getAsJsonObject();
        }
        JsonObject jsonObject2 = new JsonObject();
        jsonObject.add("textModeSettings", (JsonElement)jsonObject2);
        return jsonObject2;
    }

    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        if (!C06681_bF.class.isAssignableFrom(typeToken.getRawType())) {
            return null;
        }
        TypeAdapter typeAdapter = gson.getDelegateAdapter((TypeAdapterFactory)this, typeToken);
        return new C03075_aHb(this, typeAdapter);
    }
}

