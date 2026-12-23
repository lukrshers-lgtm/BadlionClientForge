/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonWriter
 */
package net.badlion.a;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C05125_db;

public class C03010_aGP
extends TypeAdapter<C02565_Xw.N03455_a> {
    public void a(JsonWriter jsonWriter, C02565_Xw.N03455_a n03455_a) {
        if (n03455_a != null) {
            jsonWriter.value(n03455_a.name());
        } else {
            jsonWriter.nullValue();
        }
    }

    public C02565_Xw.N03455_a E(JsonReader jsonReader) {
        try {
            int n;
            try {
                jsonReader.beginObject();
                jsonReader.nextName();
                n = jsonReader.nextInt();
                jsonReader.endObject();
            }
            catch (IllegalStateException illegalStateException) {
                n = jsonReader.nextInt();
            }
            switch (C05125_db.getInstance().fr()) {
                case v1_7: 
                case v1_8: 
                case v1_12: {
                    return (C02565_Xw.N03455_a)((Object)C02565_Xw.aOf.inverse().get((Object)n));
                }
            }
            return (C02565_Xw.N03455_a)((Object)C02565_Xw.aOg.inverse().get((Object)n));
        }
        catch (NumberFormatException numberFormatException) {
            if (jsonReader.hasNext()) {
                return C02565_Xw.N03455_a.valueOf(jsonReader.nextString());
            }
            return null;
        }
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.E(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (C02565_Xw.N03455_a)((Object)object));
    }
}

