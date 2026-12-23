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
import net.badlion.a.C05260_gD;

public class C03012_aGR
extends TypeAdapter<C05260_gD.N06620_a> {
    private static final C05260_gD.N06620_a[] czO = C05260_gD.N06620_a.values();

    public void a(JsonWriter jsonWriter, C05260_gD.N06620_a n06620_a) {
        if (n06620_a == C05260_gD.N06620_a.NONE || n06620_a == null) {
            jsonWriter.value(-1L);
        } else {
            jsonWriter.value((long)n06620_a.ordinal());
        }
    }

    public C05260_gD.N06620_a F(JsonReader jsonReader) {
        int n = jsonReader.nextInt();
        if (n == -1) {
            return C05260_gD.N06620_a.NONE;
        }
        return czO[n];
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.F(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (C05260_gD.N06620_a)((Object)object));
    }
}

