/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 */
package net.badlion.a;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import net.badlion.a.C05125_db;
import net.badlion.a.C05193_eq;

public class C05195_es
extends TypeAdapter<C05193_eq> {
    public void a(JsonWriter jsonWriter, C05193_eq c05193_eq) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public C05193_eq t(JsonReader jsonReader) {
        if (jsonReader.peek() != JsonToken.BEGIN_OBJECT) {
            jsonReader.skipValue();
            return null;
        }
        jsonReader.beginObject();
        C05193_eq c05193_eq = new C05193_eq();
        block12: while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "texture": {
                    c05193_eq.texture = C05125_db.jd.dY(jsonReader.nextString());
                    continue block12;
                }
                case "normals": {
                    c05193_eq.pp = jsonReader.nextBoolean();
                    continue block12;
                }
                case "visible": {
                    c05193_eq.visible = jsonReader.nextBoolean();
                    continue block12;
                }
                case "smooth": {
                    c05193_eq.smooth = jsonReader.nextBoolean();
                    continue block12;
                }
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return c05193_eq;
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.t(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (C05193_eq)object);
    }
}

