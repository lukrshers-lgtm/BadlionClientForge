/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonParseException
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonWriter
 *  org.apache.commons.lang3.StringUtils
 */
package net.badlion.a;

import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02835_aD;
import net.badlion.a.C02941_aF;
import net.minecraft.client.renderer.block.model.BlockPart;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.lang3.StringUtils;

public class C03153_aJ
extends TypeAdapter<ModelBlock> {
    public void a(JsonWriter jsonWriter, ModelBlock modelBlock) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public ModelBlock r(JsonReader jsonReader) {
        List<BlockPart> list = Collections.emptyList();
        String string = "";
        Map<String, String> map = Collections.emptyMap();
        boolean bl = true;
        ItemCameraTransforms itemCameraTransforms = ItemCameraTransforms.DEFAULT;
        jsonReader.beginObject();
        block14: while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "elements": {
                    list = new ArrayList();
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        list.add(C02835_aD.f(jsonReader));
                    }
                    jsonReader.endArray();
                    continue block14;
                }
                case "parent": {
                    string = jsonReader.nextString();
                    continue block14;
                }
                case "textures": {
                    map = new HashMap();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        map.put(jsonReader.nextName(), jsonReader.nextString());
                    }
                    jsonReader.endObject();
                    continue block14;
                }
                case "ambientocclusion": {
                    bl = jsonReader.nextBoolean();
                    continue block14;
                }
                case "display": {
                    itemCameraTransforms = C02941_aF.k(jsonReader);
                    continue block14;
                }
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        boolean bl2 = StringUtils.isEmpty((CharSequence)string);
        int n = list.isEmpty() ? '\u0001' : '\u0000';
        if (n != 0 && bl2) {
            throw new JsonParseException("BlockModel requires either elements or parent, found neither");
        }
        if (!bl2 && n == 0) {
            throw new JsonParseException("BlockModel requires either elements or parent, found both");
        }
        return n != 0 ? new ModelBlock(new ResourceLocation(string), map, bl, true, itemCameraTransforms) : new ModelBlock(list, map, bl, true, itemCameraTransforms);
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.r(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (ModelBlock)object);
    }
}

