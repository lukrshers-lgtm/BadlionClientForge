/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonPrimitive
 */
package net.badlion.a;

import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import java.lang.reflect.Type;
import net.badlion.clientcommon.emotes.emotes.Emote;

public class C03007_aGM
implements JsonDeserializer<Emote> {
    private final Gson ce = new Gson();

    public Emote c(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        JsonPrimitive jsonPrimitive = (JsonPrimitive)jsonObject.get("classImpl");
        String string = jsonPrimitive.getAsString();
        Class<? extends Emote> clazz = this.lI(string);
        return (Emote)this.ce.fromJson((JsonElement)jsonObject, clazz);
    }

    private Class<? extends Emote> lI(String string) {
        try {
            return Class.forName(string);
        }
        catch (ClassNotFoundException classNotFoundException) {
            throw new JsonParseException(classNotFoundException.getMessage());
        }
    }

    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.c(jsonElement, type, jsonDeserializationContext);
    }
}

