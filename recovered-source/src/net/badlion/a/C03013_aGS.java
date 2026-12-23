/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03013_aGS
extends TypeAdapter<MutableBoolean> {
    private static final Logger LOGGER = LogManager.getLogger(C03013_aGS.class);

    public void a(JsonWriter jsonWriter, MutableBoolean mutableBoolean) {
        if (mutableBoolean == null) {
            jsonWriter.nullValue();
            return;
        }
        jsonWriter.beginObject();
        jsonWriter.name("value");
        jsonWriter.value(mutableBoolean.booleanValue());
        jsonWriter.endObject();
    }

    public MutableBoolean G(JsonReader jsonReader) {
        MutableBoolean mutableBoolean = new MutableBoolean();
        String string = "";
        boolean bl = false;
        block6: while (jsonReader.hasNext()) {
            JsonToken jsonToken = jsonReader.peek();
            switch (jsonToken) {
                case BEGIN_OBJECT: {
                    bl = true;
                    jsonReader.beginObject();
                    continue block6;
                }
                case NULL: {
                    jsonReader.nextNull();
                    return null;
                }
                case BOOLEAN: {
                    mutableBoolean.setValue(jsonReader.nextBoolean());
                    if (bl) continue block6;
                    return mutableBoolean;
                }
                case NAME: {
                    string = jsonReader.nextName();
                    continue block6;
                }
            }
            LOGGER.info("Unexpected Field MB: " + jsonToken + " fieldName: " + string + " obj: " + bl);
            return null;
        }
        jsonReader.endObject();
        return mutableBoolean;
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.G(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (MutableBoolean)object);
    }
}

