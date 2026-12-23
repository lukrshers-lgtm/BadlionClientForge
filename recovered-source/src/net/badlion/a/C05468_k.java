/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  com.google.gson.JsonSerializationContext
 *  com.google.gson.JsonSerializer
 */
package net.badlion.a;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

public class C05468_k<IBox>
implements JsonDeserializer<IBox>,
JsonSerializer<IBox> {
    private final Map<String, Class<? extends IBox>> cd = new HashMap<String, Class<? extends IBox>>();
    private final Gson ce = new GsonBuilder().serializeSpecialFloatingPointValues().create();

    public C05468_k<IBox> a(String string, Class<? extends IBox> clazz) {
        this.cd.put(string, clazz);
        return this;
    }

    public IBox deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (!jsonObject.has("type")) {
            return null;
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive)jsonObject.get("type");
        String string = jsonPrimitive.getAsString();
        Class<? extends IBox> clazz = this.cd.get(string);
        return (IBox)this.ce.fromJson((JsonElement)jsonObject, clazz);
    }

    public JsonElement serialize(IBox IBox, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonElement jsonElement = this.ce.toJsonTree(IBox);
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        for (Map.Entry<String, Class<IBox>> entry : this.cd.entrySet()) {
            if (!entry.getValue().equals(IBox.getClass())) continue;
            jsonObject.addProperty("type", entry.getKey());
            break;
        }
        return jsonObject;
    }
}

