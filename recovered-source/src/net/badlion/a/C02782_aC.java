/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonParseException
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonWriter
 */
package net.badlion.a;

import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import net.minecraft.client.renderer.block.model.BlockFaceUV;

public class C02782_aC
extends TypeAdapter<BlockFaceUV> {
    public void a(JsonWriter jsonWriter, BlockFaceUV blockFaceUV) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public BlockFaceUV a(JsonReader jsonReader) {
        return C02782_aC.b(jsonReader);
    }

    public static BlockFaceUV b(JsonReader jsonReader) {
        float[] fArray = null;
        int n = 0;
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String string = jsonReader.nextName();
            if ("uv".equals(string)) {
                fArray = C02782_aC.c(jsonReader);
                continue;
            }
            if ("rotation".equals(string)) {
                n = C02782_aC.d(jsonReader);
                continue;
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return new BlockFaceUV(fArray, n);
    }

    static float[] c(JsonReader jsonReader) {
        jsonReader.beginArray();
        float[] fArray = new float[]{Float.parseFloat(jsonReader.nextString()), Float.parseFloat(jsonReader.nextString()), Float.parseFloat(jsonReader.nextString()), Float.parseFloat(jsonReader.nextString())};
        jsonReader.endArray();
        return fArray;
    }

    static int d(JsonReader jsonReader) {
        int n = jsonReader.nextInt();
        if (n < 0 || n % 90 != 0 || n / 90 > 3) {
            throw new JsonParseException("Invalid rotation " + n + " found, only 0/90/180/270 allowed");
        }
        return n;
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.a(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (BlockFaceUV)object);
    }
}

