/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import net.badlion.a.C05197_eu;
import net.badlion.a.C05200_ex;
import net.badlion.a.C05201_ey;

public class C05196_et
implements JsonDeserializer<C05200_ex> {
    public C05200_ex b(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        if (!jsonElement.isJsonObject()) {
            return null;
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        C05200_ex c05200_ex = new C05200_ex();
        if (jsonObject.has("name")) {
            c05200_ex.name = jsonObject.get("name").getAsString();
        }
        if (jsonObject.has("primaryMesh")) {
            c05200_ex.primaryMesh = jsonObject.get("primaryMesh").getAsString();
        }
        if (jsonObject.has("scale")) {
            c05200_ex.scale = jsonObject.get("scale").getAsFloat();
        }
        if (jsonObject.has("scaleGui")) {
            c05200_ex.scaleGui = jsonObject.get("scaleGui").getAsFloat();
        }
        if (jsonObject.has("scaleItems")) {
            c05200_ex.scaleItems = jsonObject.get("scaleItems").getAsFloat();
        }
        if (jsonObject.has("renderHeldItems")) {
            c05200_ex.renderHeldItems = jsonObject.get("renderHeldItems").getAsBoolean();
        }
        if (jsonObject.has("leftHands")) {
            this.a(c05200_ex.leftHands, jsonObject.get("leftHands"), jsonDeserializationContext);
        }
        if (jsonObject.has("rightHands")) {
            this.a(c05200_ex.rightHands, jsonObject.get("rightHands"), jsonDeserializationContext);
        }
        if (jsonObject.has("head")) {
            c05200_ex.head = jsonObject.get("head").getAsString();
        }
        if (jsonObject.has("meshes")) {
            c05200_ex.meshes = (Map)jsonDeserializationContext.deserialize(jsonObject.get("meshes"), new C05197_eu(this).getType());
        }
        return c05200_ex;
    }

    private void a(Map<String, C05201_ey> map, JsonElement jsonElement, JsonDeserializationContext jsonDeserializationContext) {
        block3: {
            block2: {
                map.clear();
                if (!jsonElement.isJsonArray()) break block2;
                for (String string : C05196_et.a(jsonElement.getAsJsonArray())) {
                    map.put(string, new C05201_ey(string));
                }
                break block3;
            }
            if (!jsonElement.isJsonObject()) break block3;
            for (Map.Entry entry : ((JsonObject)jsonElement).entrySet()) {
                C05201_ey c05201_ey = (C05201_ey)jsonDeserializationContext.deserialize((JsonElement)entry.getValue(), C05201_ey.class);
                c05201_ey.pz = (String)entry.getKey();
                map.put(c05201_ey.pz, c05201_ey);
            }
        }
    }

    public static String[] a(JsonArray jsonArray) {
        ArrayList<String> arrayList = new ArrayList<String>(jsonArray.size());
        int n = jsonArray.size();
        for (int i = 0; i < n; ++i) {
            JsonElement jsonElement = jsonArray.get(i);
            if (!jsonElement.isJsonPrimitive()) continue;
            arrayList.add(jsonElement.getAsString());
        }
        return arrayList.toArray(new String[0]);
    }

    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.b(jsonElement, type, jsonDeserializationContext);
    }
}

