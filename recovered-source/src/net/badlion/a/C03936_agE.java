/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 *  org.joml.Vector3d
 */
package net.badlion.a;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import net.badlion.a.C03935_agD;
import net.badlion.a.C03937_agF;
import net.badlion.a.C03938_agG;
import net.badlion.a.C03942_agK;
import net.badlion.a.C03943_agL;
import net.badlion.a.C03979_agv;
import net.badlion.a.C03985_ahA;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C03997_ahM;
import net.badlion.a.C03998_ahN;
import net.badlion.a.C04013_ahc;
import net.badlion.a.C04033_ahw;
import net.badlion.a.C04034_ahx;
import net.badlion.a.C04036_ahz;
import org.joml.Vector3d;

public class C03936_agE
implements C04013_ahc {
    public static final C03998_ahN bdV = new C03942_agK("camera", "");
    public static final C03997_ahM<Vector3d> bdW = new C03938_agG("position", "", bdV, new Vector3d(0.0, 0.0, 0.0));
    public static final C03997_ahM<C03979_agv> bdX = new C03943_agL("rotation", "", bdV, new C03979_agv(0.0f, 0.0f, 0.0f));
    public static final C03997_ahM<Integer> bdY = new C03937_agF.N05049_c("timestamp", "", null, 0);
    public static final C03997_ahM<Integer> bdZ = new C03937_agF.N05048_b("spectate", "", null, 0);
    public static final C03997_ahM<Integer> bea = new C03937_agF.N05047_a("dimension", "", null, 0);

    public C04036_ahz aAs() {
        C04033_ahw c04033_ahw = new C04033_ahw(0.5);
        c04033_ahw.f(bdW);
        c04033_ahw.f(bdX);
        return c04033_ahw;
    }

    public C04036_ahz aAt() {
        C03985_ahA c03985_ahA = new C03985_ahA();
        c03985_ahA.f(bdZ);
        return c03985_ahA;
    }

    public C04036_ahz aAu() {
        C03985_ahA c03985_ahA = new C03985_ahA();
        c03985_ahA.f(bdY);
        return c03985_ahA;
    }

    public C03935_agD aAv() {
        C03935_agD c03935_agD = this.aAw();
        c03935_agD.aBf();
        c03935_agD.aBf();
        return c03935_agD;
    }

    public C03935_agD aAw() {
        C03935_agD c03935_agD = new C03935_agD();
        c03935_agD.f(bdW);
        c03935_agD.f(bdX);
        c03935_agD.f(bdZ);
        c03935_agD.f(bdY);
        c03935_agD.f(bea);
        return c03935_agD;
    }

    @Override
    public void a(JsonWriter jsonWriter, C04036_ahz c04036_ahz) {
        if (c04036_ahz instanceof C03985_ahA) {
            jsonWriter.value("linear");
        } else if (c04036_ahz instanceof C04034_ahx) {
            jsonWriter.value("cubic-spline");
        } else if (c04036_ahz instanceof C04033_ahw) {
            jsonWriter.beginObject();
            jsonWriter.name("type").value("catmull-rom-spline");
            jsonWriter.name("alpha").value(((C04033_ahw)c04036_ahz).aBp());
            jsonWriter.endObject();
        } else {
            throw new IOException("Unknown interpolator type: " + c04036_ahz);
        }
    }

    @Override
    public C04036_ahz v(JsonReader jsonReader) {
        JsonToken jsonToken = jsonReader.peek();
        if (jsonToken == JsonToken.STRING) {
            String string = jsonReader.nextString();
            if (string.equals("cubic-spline")) {
                return new C04034_ahx();
            }
            return new C03985_ahA();
        }
        if (jsonToken == JsonToken.BEGIN_OBJECT) {
            jsonReader.beginObject();
            jsonReader.nextName();
            jsonReader.nextString();
            jsonReader.nextName();
            C04033_ahw c04033_ahw = new C04033_ahw(jsonReader.nextDouble());
            jsonReader.endObject();
            return c04033_ahw;
        }
        return null;
    }

    @Override
    public /* synthetic */ C03993_ahI aAx() {
        return this.aAw();
    }
}

