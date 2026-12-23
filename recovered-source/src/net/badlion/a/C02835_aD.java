/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonParseException
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 *  org.lwjgl.util.vector.Vector3f
 */
package net.badlion.a;

import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.EnumMap;
import net.badlion.a.C02888_aE;
import net.minecraft.client.renderer.block.model.BlockPart;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.BlockPartRotation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import org.lwjgl.util.vector.Vector3f;

public class C02835_aD
extends TypeAdapter<BlockPart> {
    public void a(JsonWriter jsonWriter, BlockPart blockPart) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public BlockPart e(JsonReader jsonReader) {
        return C02835_aD.f(jsonReader);
    }

    public static BlockPart f(JsonReader jsonReader) {
        Vector3f vector3f = null;
        Vector3f vector3f2 = null;
        BlockPartRotation blockPartRotation = null;
        EnumMap<EnumFacing, BlockPartFace> enumMap = null;
        boolean bl = true;
        jsonReader.beginObject();
        block26: while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "from": {
                    vector3f = C02835_aD.g(jsonReader);
                    continue block26;
                }
                case "to": {
                    vector3f2 = C02835_aD.g(jsonReader);
                    continue block26;
                }
                case "rotation": {
                    String string = null;
                    Enum enum_ = null;
                    float f2 = Float.NaN;
                    boolean bl2 = false;
                    jsonReader.beginObject();
                    block27: while (jsonReader.hasNext()) {
                        switch (jsonReader.nextName()) {
                            case "origin": {
                                string = C02835_aD.g(jsonReader);
                                string.scale(0.0625f);
                                continue block27;
                            }
                            case "axis": {
                                String string2 = jsonReader.nextString();
                                enum_ = EnumFacing.Axis.byName(string2.toLowerCase());
                                if (enum_ != null) continue block27;
                                throw new JsonParseException("Invalid rotation axis: " + string2);
                            }
                            case "angle": {
                                f2 = (float)jsonReader.nextDouble();
                                if (f2 == 0.0f || MathHelper.abs(f2) == 22.5f || MathHelper.abs(f2) == 45.0f) continue block27;
                                throw new JsonParseException("Invalid rotation " + f2 + " found, only -45/-22.5/0/22.5/45 allowed");
                            }
                            case "rescale": {
                                bl2 = jsonReader.nextBoolean();
                                continue block27;
                            }
                        }
                        jsonReader.skipValue();
                    }
                    jsonReader.endObject();
                    if (string == null) {
                        throw new JsonParseException("Missing origin");
                    }
                    if (enum_ == null) {
                        throw new JsonParseException("Missing axis");
                    }
                    if (Float.isNaN(f2)) {
                        throw new JsonParseException("Missing angle");
                    }
                    blockPartRotation = new BlockPartRotation((Vector3f)string, (EnumFacing.Axis)enum_, f2, bl2);
                    continue block26;
                }
                case "shade": {
                    if (jsonReader.peek() != JsonToken.BOOLEAN) {
                        throw new JsonParseException("Expected shade to be a Boolean");
                    }
                    bl = jsonReader.nextBoolean();
                    continue block26;
                }
                case "faces": {
                    Enum enum_;
                    String string;
                    enumMap = new EnumMap<EnumFacing, BlockPartFace>(EnumFacing.class);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        string = jsonReader.nextName();
                        enum_ = EnumFacing.byName(string);
                        if (enum_ == null) {
                            throw new JsonParseException("Unknown facing: " + string);
                        }
                        enumMap.put((EnumFacing)enum_, C02888_aE.i(jsonReader));
                    }
                    jsonReader.endObject();
                    continue block26;
                }
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return new BlockPart(vector3f, vector3f2, enumMap, blockPartRotation, bl);
    }

    private static Vector3f g(JsonReader jsonReader) {
        jsonReader.beginArray();
        Vector3f vector3f = new Vector3f(Float.parseFloat(jsonReader.nextString()), Float.parseFloat(jsonReader.nextString()), Float.parseFloat(jsonReader.nextString()));
        jsonReader.endArray();
        return vector3f;
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.e(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (BlockPart)object);
    }
}

