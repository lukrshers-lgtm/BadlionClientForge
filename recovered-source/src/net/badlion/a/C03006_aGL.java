/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.TypeAdapter
 *  com.google.gson.internal.Streams
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonWriter
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import net.badlion.a.C03005_aGK;

class C03006_aGL
extends TypeAdapter<T> {
    final /* synthetic */ TypeAdapter czL;
    final /* synthetic */ C03005_aGK czM;

    C03006_aGL(C03005_aGK c03005_aGK, TypeAdapter typeAdapter) {
        this.czM = c03005_aGK;
        this.czL = typeAdapter;
    }

    public void write(JsonWriter jsonWriter, T t) {
        if (t == null) {
            this.czL.write(jsonWriter, t);
            return;
        }
        StringWriter stringWriter = new StringWriter();
        this.czL.write(new JsonWriter((Writer)stringWriter), t);
        JsonObject jsonObject = (JsonObject)C03005_aGK.bxQ().fromJson(stringWriter.toString(), JsonObject.class);
        Streams.write((JsonElement)jsonObject, (JsonWriter)jsonWriter);
    }

    public T read(JsonReader jsonReader) {
        JsonElement jsonElement = Streams.parse((JsonReader)jsonReader);
        this.czM.k(jsonElement);
        return this.czL.read(new JsonReader((Reader)new StringReader(jsonElement.toString())));
    }
}

