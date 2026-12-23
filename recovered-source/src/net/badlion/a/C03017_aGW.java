/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03017_aGW
extends TypeAdapter<MutableInt> {
    private static final Logger LOGGER = LogManager.getLogger(C03017_aGW.class);

    public void a(JsonWriter jsonWriter, MutableInt mutableInt) {
        jsonWriter.beginObject();
        jsonWriter.name("value");
        jsonWriter.value((long)mutableInt.intValue());
        jsonWriter.endObject();
    }

    public MutableInt I(JsonReader jsonReader) {
        MutableInt mutableInt = new MutableInt();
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
                case NUMBER: {
                    mutableInt.setValue(jsonReader.nextInt());
                    if (bl) continue block6;
                    return mutableInt;
                }
                case NAME: {
                    string = jsonReader.nextName();
                    continue block6;
                }
            }
            LOGGER.info("Unexpected Field MI: " + jsonToken + " fieldName: " + string + " obj: " + bl);
            return null;
        }
        jsonReader.endObject();
        return mutableInt;
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.I(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (MutableInt)object);
    }
}

