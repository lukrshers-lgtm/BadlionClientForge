/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonIOException
 *  com.google.gson.JsonObject
 *  com.google.gson.TypeAdapter
 *  com.google.gson.internal.Streams
 *  com.google.gson.internal.bind.JsonTreeReader
 *  com.google.gson.internal.bind.JsonTreeWriter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonWriter
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.Streams;
import com.google.gson.internal.bind.JsonTreeReader;
import com.google.gson.internal.bind.JsonTreeWriter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import net.badlion.a.C03074_aHa;
import net.badlion.clientcommon.mods.render.C06681_bF;

class C03075_aHb
extends TypeAdapter<T> {
    final /* synthetic */ TypeAdapter czL;
    final /* synthetic */ C03074_aHa czQ;

    C03075_aHb(C03074_aHa c03074_aHa, TypeAdapter typeAdapter) {
        this.czQ = c03074_aHa;
        this.czL = typeAdapter;
    }

    public void write(JsonWriter jsonWriter, T t) {
        if (t == null) {
            this.czL.write(jsonWriter, t);
            return;
        }
        JsonTreeWriter jsonTreeWriter = new JsonTreeWriter();
        this.czL.write((JsonWriter)jsonTreeWriter, t);
        JsonElement jsonElement = jsonTreeWriter.get();
        if (!(jsonElement instanceof JsonObject)) {
            throw new JsonIOException("Not a json object: " + jsonElement);
        }
        JsonObject jsonObject = (JsonObject)jsonElement;
        this.czQ.a((C06681_bF)t, jsonObject);
        Streams.write((JsonElement)jsonObject, (JsonWriter)jsonWriter);
    }

    public T read(JsonReader jsonReader) {
        JsonElement jsonElement = Streams.parse((JsonReader)jsonReader);
        this.czQ.k(jsonElement);
        return this.czL.read((JsonReader)new JsonTreeReader(jsonElement));
    }
}

