/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 */
package net.badlion.a;

import com.google.common.collect.ImmutableList;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.Collection;
import net.badlion.a.C03944_agM;
import net.badlion.a.C03945_agN;
import net.badlion.a.C03946_agO;
import net.badlion.a.C03979_agv;
import net.badlion.a.C03983_agz;
import net.badlion.a.C03994_ahJ;
import net.badlion.a.C03998_ahN;
import net.badlion.a.C03999_ahO;

public class C03943_agL
extends C03994_ahJ<C03979_agv> {
    public C03999_ahO<C03979_agv> beg = new C03944_agM(this, this, true, 360.0);
    public C03999_ahO<C03979_agv> beh = new C03945_agN(this, this, true, 360.0);
    public C03999_ahO<C03979_agv> bei = new C03946_agO(this, this, true);

    public C03943_agL(String string, String string2, C03998_ahN c03998_ahN, C03979_agv c03979_agv) {
        super(string, string2, c03998_ahN, c03979_agv);
    }

    @Override
    public Collection<C03999_ahO<C03979_agv>> aAy() {
        return ImmutableList.of(this.beg, this.beh, this.bei);
    }

    public void a(C03979_agv c03979_agv, Object object) {
        if (object instanceof C03983_agz) {
            ((C03983_agz)object).a(c03979_agv);
        }
    }

    @Override
    public void a(JsonWriter jsonWriter, C03979_agv c03979_agv) {
        if (c03979_agv == null) {
            jsonWriter.nullValue();
            return;
        }
        jsonWriter.beginArray().value((double)c03979_agv.aAd()).value((double)c03979_agv.aAe()).value((double)c03979_agv.aAf()).endArray();
    }

    public C03979_agv z(JsonReader jsonReader) {
        JsonToken jsonToken = jsonReader.peek();
        if (jsonToken == JsonToken.BEGIN_ARRAY) {
            C03979_agv c03979_agv = new C03979_agv(0.0f, 0.0f, 0.0f);
            jsonReader.beginArray();
            c03979_agv.cQ((float)jsonReader.nextDouble());
            c03979_agv.setPitch((float)jsonReader.nextDouble());
            c03979_agv.cR((float)jsonReader.nextDouble());
            if (jsonReader.peek() == JsonToken.NUMBER) {
                jsonReader.skipValue();
            }
            jsonReader.endArray();
            return c03979_agv;
        }
        return null;
    }

    @Override
    public /* synthetic */ Object x(JsonReader jsonReader) {
        return this.z(jsonReader);
    }

    @Override
    public /* synthetic */ void b(Object object, Object object2) {
        this.a((C03979_agv)((Object)object), object2);
    }
}

