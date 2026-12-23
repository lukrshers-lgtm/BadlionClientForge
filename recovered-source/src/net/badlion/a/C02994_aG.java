/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonWriter
 *  org.lwjgl.util.vector.Vector3f
 */
package net.badlion.a;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import net.minecraft.client.renderer.block.model.ItemTransformVec3f;
import net.minecraft.util.MathHelper;
import org.lwjgl.util.vector.Vector3f;

public class C02994_aG
extends TypeAdapter<ItemTransformVec3f> {
    private static final Vector3f eV = new Vector3f(0.0f, 0.0f, 0.0f);
    private static final Vector3f eW = new Vector3f(0.0f, 0.0f, 0.0f);
    private static final Vector3f eX = new Vector3f(1.0f, 1.0f, 1.0f);

    public void a(JsonWriter jsonWriter, ItemTransformVec3f itemTransformVec3f) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public ItemTransformVec3f l(JsonReader jsonReader) {
        return C02994_aG.m(jsonReader);
    }

    public static ItemTransformVec3f m(JsonReader jsonReader) {
        Vector3f vector3f = eV;
        Vector3f vector3f2 = eW;
        Vector3f vector3f3 = eX;
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String string = jsonReader.nextName();
            if ("rotation".equals(string)) {
                vector3f = C02994_aG.n(jsonReader);
                continue;
            }
            if ("translation".equals(string)) {
                vector3f2 = C02994_aG.n(jsonReader);
                vector3f2.scale(0.0625f);
                vector3f2.x = MathHelper.clamp_float(vector3f2.x, -1.5f, 1.5f);
                vector3f2.y = MathHelper.clamp_float(vector3f2.y, -1.5f, 1.5f);
                vector3f2.z = MathHelper.clamp_float(vector3f2.z, -1.5f, 1.5f);
                continue;
            }
            if ("scale".equals(string)) {
                vector3f3 = C02994_aG.n(jsonReader);
                vector3f3.x = MathHelper.clamp_float(vector3f3.x, -4.0f, 4.0f);
                vector3f3.y = MathHelper.clamp_float(vector3f3.y, -4.0f, 4.0f);
                vector3f3.z = MathHelper.clamp_float(vector3f3.z, -4.0f, 4.0f);
                continue;
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return new ItemTransformVec3f(vector3f, vector3f2, vector3f3);
    }

    private static Vector3f n(JsonReader jsonReader) {
        jsonReader.beginArray();
        Vector3f vector3f = new Vector3f(Float.parseFloat(jsonReader.nextString()), Float.parseFloat(jsonReader.nextString()), Float.parseFloat(jsonReader.nextString()));
        jsonReader.endArray();
        return vector3f;
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.l(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (ItemTransformVec3f)object);
    }
}

