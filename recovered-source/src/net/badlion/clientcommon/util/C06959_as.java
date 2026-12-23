/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 */
package net.badlion.clientcommon.util;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.Map;
import net.badlion.clientcommon.util.C06958_ar;

class C06959_as
extends TypeAdapter<T> {
    final /* synthetic */ Map cFb;
    final /* synthetic */ C06958_ar cFc;

    C06959_as(C06958_ar c06958_ar, Map map) {
        this.cFc = c06958_ar;
        this.cFb = map;
    }

    public void write(JsonWriter jsonWriter, Object object) {
        if (object == null) {
            jsonWriter.nullValue();
        } else {
            jsonWriter.value(C06958_ar.a(this.cFc, object));
        }
    }

    public T read(JsonReader jsonReader) {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        return this.cFb.get(jsonReader.nextString());
    }
}

