/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03008_aGN
extends TypeAdapter<C06966_az> {
    private static final Logger LOGGER = LogManager.getLogger(C03008_aGN.class);

    public void a(JsonWriter jsonWriter, C06966_az c06966_az) {
        if (c06966_az == null) {
            jsonWriter.nullValue();
            return;
        }
        jsonWriter.beginObject();
        jsonWriter.name("value");
        jsonWriter.value(c06966_az.bBw());
        jsonWriter.endObject();
    }

    public C06966_az D(JsonReader jsonReader) {
        C06966_az c06966_az = new C06966_az();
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
                    c06966_az.setValue(jsonReader.nextBoolean());
                    if (bl) continue block6;
                    return c06966_az;
                }
                case NAME: {
                    string = jsonReader.nextName();
                    continue block6;
                }
            }
            LOGGER.info("Unexpected Field FMB: " + jsonToken + " fieldName: " + string + " obj: " + bl);
            return null;
        }
        jsonReader.endObject();
        return c06966_az;
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.D(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (C06966_az)((Object)object));
    }
}

