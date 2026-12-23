/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonParseException
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 */
package net.badlion.a;

import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition;
import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.util.ResourceLocation;

public class C03100_aI
extends TypeAdapter<ModelBlockDefinition.Variant> {
    public void a(JsonWriter jsonWriter, ModelBlockDefinition.Variant variant) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public ModelBlockDefinition.Variant p(JsonReader jsonReader) {
        return C03100_aI.q(jsonReader);
    }

    public static ModelBlockDefinition.Variant q(JsonReader jsonReader) {
        String string = null;
        int n = 0;
        int n2 = 0;
        boolean bl = false;
        int n3 = 1;
        jsonReader.beginObject();
        block14: while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "uvlock": {
                    if (jsonReader.peek() == JsonToken.BOOLEAN) {
                        bl = jsonReader.nextBoolean();
                        continue block14;
                    }
                    bl = Boolean.parseBoolean(jsonReader.nextString());
                    continue block14;
                }
                case "weight": {
                    n3 = jsonReader.nextInt();
                    continue block14;
                }
                case "model": {
                    string = jsonReader.nextString();
                    continue block14;
                }
                case "x": {
                    n = jsonReader.nextInt();
                    continue block14;
                }
                case "y": {
                    n2 = jsonReader.nextInt();
                    continue block14;
                }
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        if (string == null) {
            throw new JsonParseException("No block location");
        }
        Object object = ModelRotation.getModelRotation(n, n2);
        if (object == null) {
            throw new JsonParseException("Invalid BlockModelRotation x: " + n + ", y: " + n2);
        }
        return new ModelBlockDefinition.Variant(C03100_aI.s(string), (ModelRotation)((Object)object), bl, n3);
    }

    private static ResourceLocation s(String string) {
        ResourceLocation resourceLocation = new ResourceLocation(string);
        resourceLocation = new ResourceLocation(resourceLocation.getResourceDomain(), "block/" + resourceLocation.getResourcePath());
        return resourceLocation;
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.p(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (ModelBlockDefinition.Variant)object);
    }
}

