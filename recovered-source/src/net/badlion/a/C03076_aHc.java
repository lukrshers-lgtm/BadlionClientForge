/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import net.badlion.a.C03883_afE;
import net.badlion.a.C03886_afH;
import net.badlion.a.C05125_db;

public class C03076_aHc
implements JsonDeserializer<C03883_afE> {
    public C03883_afE d(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (jsonObject.has("pvpStatisticType")) {
            C03886_afH c03886_afH = C03886_afH.valueOf(jsonObject.get("pvpStatisticType").getAsString());
            return (C03883_afE)C05125_db.iR.fromJson(jsonElement, c03886_afH.getClassType());
        }
        return null;
    }

    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.d(jsonElement, type, jsonDeserializationContext);
    }
}

