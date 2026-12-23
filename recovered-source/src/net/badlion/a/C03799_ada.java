/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Date;
import net.badlion.a.C03745_acZ;

public class C03799_ada
extends C03745_acZ<Date> {
    protected Date e(JsonElement jsonElement) {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        return new Date(jsonObject.get("year").getAsInt(), jsonObject.get("month").getAsInt(), jsonObject.get("day").getAsInt());
    }

    protected JsonElement d(Date date) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("year", (JsonElement)new JsonPrimitive((Number)date.getYear()));
        jsonObject.add("month", (JsonElement)new JsonPrimitive((Number)date.getMonth()));
        jsonObject.add("day", (JsonElement)new JsonPrimitive((Number)date.getDate()));
        return jsonObject;
    }

    @Override
    protected /* synthetic */ JsonElement serialize(Object object) {
        return this.d((Date)object);
    }

    @Override
    protected /* synthetic */ Object d(JsonElement jsonElement) {
        return this.e(jsonElement);
    }
}

