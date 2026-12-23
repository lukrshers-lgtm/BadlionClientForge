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
import net.badlion.a.C05201_ey;

public class C05198_ev
extends TypeAdapter<C05201_ey> {
    public void a(JsonWriter jsonWriter, C05201_ey c05201_ey) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public C05201_ey u(JsonReader jsonReader) {
        if (jsonReader.peek() != JsonToken.BEGIN_OBJECT) {
            jsonReader.skipValue();
            return null;
        }
        jsonReader.beginObject();
        C05201_ey c05201_ey = new C05201_ey("");
        block22: while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "x": {
                    c05201_ey.x = (float)jsonReader.nextDouble();
                    continue block22;
                }
                case "y": {
                    c05201_ey.y = (float)jsonReader.nextDouble();
                    continue block22;
                }
                case "z": {
                    c05201_ey.z = (float)jsonReader.nextDouble();
                    continue block22;
                }
                case "sx": {
                    c05201_ey.dK = (float)jsonReader.nextDouble();
                    continue block22;
                }
                case "sy": {
                    c05201_ey.dL = (float)jsonReader.nextDouble();
                    continue block22;
                }
                case "sz": {
                    c05201_ey.dM = (float)jsonReader.nextDouble();
                    continue block22;
                }
                case "rx": {
                    c05201_ey.pA = (float)jsonReader.nextDouble();
                    continue block22;
                }
                case "ry": {
                    c05201_ey.pB = (float)jsonReader.nextDouble();
                    continue block22;
                }
                case "rz": {
                    c05201_ey.pC = (float)jsonReader.nextDouble();
                    continue block22;
                }
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return c05201_ey;
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.u(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (C05201_ey)object);
    }
}

