/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 */
package net.badlion.a;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C03947_agP;

public class C03948_agQ {
    public static List<C03947_agP> gf(String string) {
        ArrayList<C03947_agP> arrayList = new ArrayList<C03947_agP>();
        JsonReader jsonReader = new JsonReader((Reader)new StringReader(string));
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(C03948_agQ.A(jsonReader));
        }
        jsonReader.endArray();
        return arrayList;
    }

    private static C03947_agP A(JsonReader jsonReader) {
        C03947_agP c03947_agP = new C03947_agP();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String string = jsonReader.nextName();
            if (string.equals("realTimestamp")) {
                c03947_agP.eW(jsonReader.nextInt());
                continue;
            }
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String string2 = jsonReader.nextName();
                if (string2.equals("name")) {
                    c03947_agP.setName(jsonReader.nextString());
                    continue;
                }
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String string3 = jsonReader.nextName();
                    if (string3.equals("x")) {
                        c03947_agP.B(jsonReader.nextDouble());
                    } else if (string3.equals("y")) {
                        c03947_agP.C(jsonReader.nextDouble());
                    } else if (string3.equals("z")) {
                        c03947_agP.D(jsonReader.nextDouble());
                    } else if (string3.equals("yaw")) {
                        c03947_agP.cQ((float)jsonReader.nextDouble());
                    } else if (string3.equals("pitch")) {
                        c03947_agP.setPitch((float)jsonReader.nextDouble());
                    } else if (string3.equals("roll")) {
                        c03947_agP.cR((float)jsonReader.nextDouble());
                    }
                    if (jsonReader.peek() != JsonToken.NUMBER) continue;
                    jsonReader.skipValue();
                }
                jsonReader.endObject();
            }
            jsonReader.endObject();
        }
        jsonReader.endObject();
        return c03947_agP;
    }

    public static String N(List<C03947_agP> list) {
        StringWriter stringWriter = new StringWriter();
        JsonWriter jsonWriter = new JsonWriter((Writer)stringWriter);
        jsonWriter.beginArray();
        for (C03947_agP c03947_agP : list) {
            C03948_agQ.a(c03947_agP, jsonWriter);
        }
        jsonWriter.endArray();
        return stringWriter.toString();
    }

    private static void a(C03947_agP c03947_agP, JsonWriter jsonWriter) {
        jsonWriter.beginObject();
        jsonWriter.name("realTimestamp").value((long)c03947_agP.getTime());
        jsonWriter.name("value");
        jsonWriter.beginObject();
        jsonWriter.name("name").value(c03947_agP.getName());
        jsonWriter.name("position");
        jsonWriter.beginObject();
        jsonWriter.name("x").value(c03947_agP.getX());
        jsonWriter.name("y").value(c03947_agP.getY());
        jsonWriter.name("z").value(c03947_agP.lg());
        jsonWriter.name("yaw").value((double)c03947_agP.getYaw());
        jsonWriter.name("pitch").value((double)c03947_agP.getPitch());
        jsonWriter.name("roll").value((double)c03947_agP.aAA());
        jsonWriter.endObject();
        jsonWriter.endObject();
        jsonWriter.endObject();
    }
}

