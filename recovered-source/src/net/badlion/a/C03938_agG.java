/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 *  org.joml.Vector3d
 */
package net.badlion.a;

import com.google.common.collect.ImmutableList;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.Collection;
import net.badlion.a.C03939_agH;
import net.badlion.a.C03940_agI;
import net.badlion.a.C03941_agJ;
import net.badlion.a.C03983_agz;
import net.badlion.a.C03994_ahJ;
import net.badlion.a.C03998_ahN;
import net.badlion.a.C03999_ahO;
import org.joml.Vector3d;

public class C03938_agG
extends C03994_ahJ<Vector3d> {
    public C03999_ahO<Vector3d> bec = new C03939_agH(this, this, true);
    public C03999_ahO<Vector3d> bed = new C03940_agI(this, this, true);
    public C03999_ahO<Vector3d> bee = new C03941_agJ(this, this, true);

    public C03938_agG(String string, String string2, C03998_ahN c03998_ahN, Vector3d vector3d) {
        super(string, string2, c03998_ahN, vector3d);
    }

    @Override
    public Collection<C03999_ahO<Vector3d>> aAy() {
        return ImmutableList.of(this.bec, this.bed, this.bee);
    }

    public void a(Vector3d vector3d, Object object) {
        if (object instanceof C03983_agz) {
            ((C03983_agz)object).c(vector3d);
        }
    }

    @Override
    public void a(JsonWriter jsonWriter, Vector3d vector3d) {
        if (vector3d == null) {
            jsonWriter.nullValue();
            return;
        }
        jsonWriter.beginArray().value(vector3d.x).value(vector3d.y).value(vector3d.z).endArray();
    }

    public Vector3d y(JsonReader jsonReader) {
        JsonToken jsonToken = jsonReader.peek();
        if (jsonToken == JsonToken.BEGIN_ARRAY) {
            Vector3d vector3d = new Vector3d(0.0, 0.0, 0.0);
            jsonReader.beginArray();
            vector3d.x = jsonReader.nextDouble();
            vector3d.y = jsonReader.nextDouble();
            vector3d.z = jsonReader.nextDouble();
            jsonReader.endArray();
            return vector3d;
        }
        return null;
    }

    @Override
    public /* synthetic */ Object x(JsonReader jsonReader) {
        return this.y(jsonReader);
    }

    @Override
    public /* synthetic */ void b(Object object, Object object2) {
        this.a((Vector3d)object, object2);
    }
}

