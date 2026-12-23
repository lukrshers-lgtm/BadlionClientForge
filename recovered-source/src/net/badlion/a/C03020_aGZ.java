/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.TypeAdapter
 *  com.google.gson.internal.Streams
 *  com.google.gson.internal.bind.JsonTreeReader
 *  com.google.gson.internal.bind.JsonTreeWriter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonWriter
 *  com.google.gson.stream.MalformedJsonException
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.Streams;
import com.google.gson.internal.bind.JsonTreeReader;
import com.google.gson.internal.bind.JsonTreeWriter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
import net.badlion.a.C03019_aGY;

class C03020_aGZ
extends TypeAdapter<T> {
    final /* synthetic */ TypeAdapter czL;
    final /* synthetic */ C03019_aGY czP;

    C03020_aGZ(C03019_aGY c03019_aGY, TypeAdapter typeAdapter) {
        this.czP = c03019_aGY;
        this.czL = typeAdapter;
    }

    public void write(JsonWriter jsonWriter, T t) {
        if (t == null) {
            return;
        }
        JsonTreeWriter jsonTreeWriter = new JsonTreeWriter();
        this.czL.write((JsonWriter)jsonTreeWriter, t);
        Streams.write((JsonElement)jsonTreeWriter.get(), (JsonWriter)jsonWriter);
    }

    public T read(JsonReader jsonReader) {
        JsonElement jsonElement = Streams.parse((JsonReader)jsonReader);
        try {
            return this.czL.read((JsonReader)new JsonTreeReader(jsonElement));
        }
        catch (MalformedJsonException malformedJsonException) {
            return null;
        }
    }
}

