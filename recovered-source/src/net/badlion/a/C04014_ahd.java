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
import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import net.badlion.a.C03935_agD;
import net.badlion.a.C03951_agT;
import net.badlion.a.C03954_agW;
import net.badlion.a.C03988_ahD;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C03990_ahF;
import net.badlion.a.C03992_ahH;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C03997_ahM;
import net.badlion.a.C04013_ahc;
import net.badlion.a.C04036_ahz;
import net.badlion.a.C04075_ail;
import net.badlion.a.C04076_aim;

public class C04014_ahd {
    private static final String bfe = "timelines.json";
    private final C04013_ahc bff;

    public C04014_ahd(C04013_ahc c04013_ahc) {
        this.bff = c04013_ahc;
    }

    public String m(Map<String, C03993_ahI> map) {
        StringWriter stringWriter = new StringWriter();
        JsonWriter jsonWriter = new JsonWriter((Writer)stringWriter);
        jsonWriter.beginObject();
        for (Map.Entry<String, C03993_ahI> entry : map.entrySet()) {
            C03993_ahI c03993_ahI = entry.getValue();
            jsonWriter.name(entry.getKey()).beginArray();
            for (C03990_ahF c03990_ahF : c03993_ahI.getPaths()) {
                jsonWriter.beginObject();
                jsonWriter.name("keyframes").beginArray();
                for (C03989_ahE c03989_ahE : c03990_ahF.aAY()) {
                    jsonWriter.beginObject();
                    jsonWriter.name("time").value(c03989_ahE.getTime());
                    jsonWriter.name("properties").beginObject();
                    for (C03997_ahM c03997_ahM : c03989_ahE.aAW()) {
                        jsonWriter.name((c03997_ahM.aBv() == null ? "" : c03997_ahM.aBv().getId() + ":") + c03997_ahM.getId());
                        C04014_ahd.a(jsonWriter, c03989_ahE, c03997_ahM);
                    }
                    jsonWriter.endObject();
                    jsonWriter.endObject();
                }
                jsonWriter.endArray();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                jsonWriter.name("segments").beginArray();
                for (C03992_ahH c03992_ahH : c03990_ahF.aAZ()) {
                    C04036_ahz c04036_ahz = c03992_ahH.aBe();
                    if (c04036_ahz == null) {
                        jsonWriter.nullValue();
                        continue;
                    }
                    Object object = (Integer)linkedHashMap.get(c04036_ahz);
                    if (object == null) {
                        object = linkedHashMap.size();
                        linkedHashMap.put(c04036_ahz, object);
                    }
                    jsonWriter.value((Number)object);
                }
                jsonWriter.endArray();
                jsonWriter.name("interpolators").beginArray();
                for (C04036_ahz c04036_ahz : linkedHashMap.keySet()) {
                    jsonWriter.beginObject();
                    jsonWriter.name("type");
                    this.bff.a(jsonWriter, c04036_ahz);
                    jsonWriter.name("properties").beginArray();
                    for (Object object : c04036_ahz.aBo()) {
                        jsonWriter.value((object.aBv() == null ? "" : object.aBv().getId() + ":") + object.getId());
                    }
                    jsonWriter.endArray();
                    jsonWriter.endObject();
                }
                jsonWriter.endArray();
                jsonWriter.endObject();
            }
            jsonWriter.endArray();
        }
        jsonWriter.endObject();
        jsonWriter.flush();
        return stringWriter.toString();
    }

    private static <T> void a(JsonWriter jsonWriter, C03989_ahE c03989_ahE, C03997_ahM<T> c03997_ahM) {
        c03997_ahM.a(jsonWriter, c03989_ahE.d(c03997_ahM).get());
    }

    public Map<String, C03993_ahI> gk(String string) {
        JsonReader jsonReader = new JsonReader((Reader)new StringReader(string));
        LinkedHashMap<String, C03993_ahI> linkedHashMap = new LinkedHashMap<String, C03993_ahI>();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            C03993_ahI c03993_ahI = this.bff.aAx();
            linkedHashMap.put(jsonReader.nextName(), c03993_ahI);
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                Serializable serializable;
                Object object = c03993_ahI.aBf();
                jsonReader.beginObject();
                ArrayList arrayList = new ArrayList();
                ArrayList<C04036_ahz> object2 = new ArrayList<C04036_ahz>();
                while (jsonReader.hasNext()) {
                    switch (jsonReader.nextName()) {
                        case "keyframes": {
                            Iterator iterator;
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                long c03988_ahD = 0L;
                                iterator = new HashMap();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    switch (jsonReader.nextName()) {
                                        case "time": {
                                            c03988_ahD = jsonReader.nextLong();
                                            break;
                                        }
                                        case "properties": {
                                            jsonReader.beginObject();
                                            while (jsonReader.hasNext()) {
                                                String string2 = jsonReader.nextName();
                                                C03997_ahM c03997_ahM = c03993_ahI.gl(string2);
                                                if (c03997_ahM == null) {
                                                    throw new IOException("Unknown property: " + string2);
                                                }
                                                Object t = c03997_ahM.x(jsonReader);
                                                iterator.put(c03997_ahM, t);
                                            }
                                            jsonReader.endObject();
                                        }
                                    }
                                }
                                jsonReader.endObject();
                                Object string2 = object.A(c03988_ahD);
                                for (Map.Entry entry : iterator.entrySet()) {
                                    string2.b((C03997_ahM)entry.getKey(), entry.getValue());
                                }
                            }
                            jsonReader.endArray();
                            break;
                        }
                        case "segments": {
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                if (jsonReader.peek() == JsonToken.NULL) {
                                    jsonReader.nextNull();
                                    arrayList.add(null);
                                    continue;
                                }
                                arrayList.add(jsonReader.nextInt());
                            }
                            jsonReader.endArray();
                            break;
                        }
                        case "interpolators": {
                            Iterator iterator;
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                jsonReader.beginObject();
                                C04036_ahz c03951_agT = null;
                                serializable = new HashSet();
                                while (jsonReader.hasNext()) {
                                    switch (jsonReader.nextName()) {
                                        case "type": {
                                            c03951_agT = this.bff.v(jsonReader);
                                            break;
                                        }
                                        case "properties": {
                                            jsonReader.beginArray();
                                            while (jsonReader.hasNext()) {
                                                serializable.add(jsonReader.nextString());
                                            }
                                            jsonReader.endArray();
                                        }
                                    }
                                }
                                if (c03951_agT == null) {
                                    throw new IOException("Missing interpolator type");
                                }
                                iterator = serializable.iterator();
                                while (iterator.hasNext()) {
                                    String string3 = (String)iterator.next();
                                    C03997_ahM c03997_ahM = c03993_ahI.gl(string3);
                                    if (c03997_ahM == null) {
                                        throw new IOException("Timeline does not know property '" + string3 + "'");
                                    }
                                    c03951_agT.f(c03997_ahM);
                                }
                                object2.add(c03951_agT);
                                jsonReader.endObject();
                            }
                            jsonReader.endArray();
                            break;
                        }
                        case "jumpframes": {
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                C03988_ahD c03992_ahH = C04076_aim.C(jsonReader);
                                if (c03992_ahH == null) continue;
                                c03993_ahI.a(c03992_ahH);
                            }
                            jsonReader.endArray();
                            break;
                        }
                        case "effectframes": {
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                C03951_agT c03951_agT = C04075_ail.B(jsonReader);
                                if (c03951_agT == null) continue;
                                C03954_agW.a(c03951_agT, c03993_ahI);
                            }
                            jsonReader.endArray();
                        }
                    }
                }
                Object object3 = arrayList.iterator();
                for (C03992_ahH c03992_ahH : object.aAZ()) {
                    serializable = (Integer)object3.next();
                    if (serializable == null) continue;
                    c03992_ahH.b((C04036_ahz)object2.get((Integer)serializable));
                }
                jsonReader.endObject();
            }
            jsonReader.endArray();
        }
        jsonReader.endObject();
        for (Object object : linkedHashMap.values()) {
            for (C03990_ahF c03990_ahF : object.getPaths()) {
                c03990_ahF.aBb();
                ((C03935_agD)object).a(c03990_ahF);
            }
        }
        return linkedHashMap;
    }
}

