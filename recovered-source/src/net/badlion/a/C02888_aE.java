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
import net.badlion.a.C02782_aC;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.util.EnumFacing;

public class C02888_aE
extends TypeAdapter<BlockPartFace> {
    public void a(JsonWriter jsonWriter, BlockPartFace blockPartFace) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public BlockPartFace h(JsonReader jsonReader) {
        return C02888_aE.i(jsonReader);
    }

    public static BlockPartFace i(JsonReader jsonReader) {
        EnumFacing enumFacing = null;
        int n = -1;
        String string = null;
        float[] fArray = null;
        int n2 = 0;
        jsonReader.beginObject();
        block14: while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "cullface": {
                    enumFacing = EnumFacing.byName(jsonReader.nextString());
                    continue block14;
                }
                case "tintindex": {
                    n = jsonReader.nextInt();
                    continue block14;
                }
                case "texture": {
                    string = jsonReader.nextString();
                    continue block14;
                }
                case "uv": {
                    fArray = C02782_aC.c(jsonReader);
                    continue block14;
                }
                case "rotation": {
                    n2 = C02782_aC.d(jsonReader);
                    continue block14;
                }
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        if (string == null) {
            throw new JsonParseException("Missing texture");
        }
        return new BlockPartFace(enumFacing, n, string, new BlockFaceUV(fArray, n2));
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.h(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (BlockPartFace)object);
    }
}

