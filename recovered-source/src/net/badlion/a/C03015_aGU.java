/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03015_aGU
extends TypeAdapter<MutableDouble> {
    private static final Logger LOGGER = LogManager.getLogger(C03015_aGU.class);

    public void a(JsonWriter jsonWriter, MutableDouble mutableDouble) {
        jsonWriter.beginObject();
        jsonWriter.name("value");
        jsonWriter.value(mutableDouble.doubleValue());
        jsonWriter.endObject();
    }

    public MutableDouble H(JsonReader jsonReader) {
        MutableDouble mutableDouble = new MutableDouble();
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
                    mutableDouble.setValue(jsonReader.nextDouble());
                    if (bl) continue block6;
                    return mutableDouble;
                }
                case NAME: {
                    string = jsonReader.nextName();
                    continue block6;
                }
            }
            LOGGER.info("Unexpected Field MD: " + jsonToken + " fieldName: " + string + " obj: " + bl);
            return null;
        }
        jsonReader.endObject();
        return mutableDouble;
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.H(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (MutableDouble)object);
    }
}

