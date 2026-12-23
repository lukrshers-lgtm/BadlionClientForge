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
import net.badlion.a.C02994_aG;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemTransformVec3f;

public class C02941_aF
extends TypeAdapter<ItemCameraTransforms> {
    public void a(JsonWriter jsonWriter, ItemCameraTransforms itemCameraTransforms) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public ItemCameraTransforms j(JsonReader jsonReader) {
        return C02941_aF.k(jsonReader);
    }

    public static ItemCameraTransforms k(JsonReader jsonReader) {
        ItemTransformVec3f itemTransformVec3f = ItemTransformVec3f.DEFAULT;
        ItemTransformVec3f itemTransformVec3f2 = ItemTransformVec3f.DEFAULT;
        ItemTransformVec3f itemTransformVec3f3 = ItemTransformVec3f.DEFAULT;
        ItemTransformVec3f itemTransformVec3f4 = ItemTransformVec3f.DEFAULT;
        ItemTransformVec3f itemTransformVec3f5 = ItemTransformVec3f.DEFAULT;
        ItemTransformVec3f itemTransformVec3f6 = ItemTransformVec3f.DEFAULT;
        jsonReader.beginObject();
        block16: while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "thirdperson": {
                    itemTransformVec3f = C02994_aG.m(jsonReader);
                    continue block16;
                }
                case "firstperson": {
                    itemTransformVec3f2 = C02994_aG.m(jsonReader);
                    continue block16;
                }
                case "head": {
                    itemTransformVec3f3 = C02994_aG.m(jsonReader);
                    continue block16;
                }
                case "gui": {
                    itemTransformVec3f4 = C02994_aG.m(jsonReader);
                    continue block16;
                }
                case "ground": {
                    itemTransformVec3f5 = C02994_aG.m(jsonReader);
                    continue block16;
                }
                case "fixed": {
                    itemTransformVec3f6 = C02994_aG.m(jsonReader);
                    continue block16;
                }
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return new ItemCameraTransforms(itemTransformVec3f, itemTransformVec3f2, itemTransformVec3f3, itemTransformVec3f4, itemTransformVec3f5, itemTransformVec3f6);
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.j(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (ItemCameraTransforms)object);
    }
}

