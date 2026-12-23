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
import net.badlion.a.C03932_agA;
import net.badlion.a.C03933_agB;
import net.badlion.a.C03994_ahJ;
import net.badlion.a.C03998_ahN;
import net.badlion.a.C03999_ahO;
import net.badlion.a.C04000_ahP;

public abstract class C03937_agF
extends C03994_ahJ<Integer> {
    public C03999_ahO<Integer> beb = new C04000_ahP.N05117_c(this, false);

    public C03937_agF(String string, String string2, C03998_ahN c03998_ahN, Integer n) {
        super(string, string2, c03998_ahN, n);
    }

    @Override
    public Collection<C03999_ahO<Integer>> aAy() {
        return ImmutableList.of(this.beb);
    }

    @Override
    public void a(JsonWriter jsonWriter, Integer n) {
        if (n == null) {
            jsonWriter.nullValue();
            return;
        }
        jsonWriter.value((Number)n);
    }

    public Integer w(JsonReader jsonReader) {
        JsonToken jsonToken = jsonReader.peek();
        if (jsonToken == JsonToken.NUMBER) {
            return jsonReader.nextInt();
        }
        return null;
    }

    @Override
    public /* synthetic */ Object x(JsonReader jsonReader) {
        return this.w(jsonReader);
    }

    public static class N05047_a
    extends C03937_agF {
        public N05047_a(String string, String string2, C03998_ahN c03998_ahN, Integer n) {
            super(string, string2, c03998_ahN, n);
        }

        public void a(Integer n, Object object) {
        }

        @Override
        public /* synthetic */ Object x(JsonReader jsonReader) {
            return super.w(jsonReader);
        }

        @Override
        public /* synthetic */ void b(Object object, Object object2) {
            this.a((Integer)object, object2);
        }
    }

    public static class N05049_c
    extends C03937_agF {
        public N05049_c(String string, String string2, C03998_ahN c03998_ahN, Integer n) {
            super(string, string2, c03998_ahN, n);
            this.beb = new C04000_ahP.N05117_c(this, true);
        }

        public void a(Integer n, Object object) {
            if (object instanceof C03933_agB) {
                ((C03933_agB)object).setTime(n.intValue());
            }
        }

        @Override
        public /* synthetic */ Object x(JsonReader jsonReader) {
            return super.w(jsonReader);
        }

        @Override
        public /* synthetic */ void b(Object object, Object object2) {
            this.a((Integer)object, object2);
        }
    }

    public static class N05048_b
    extends C03937_agF {
        public N05048_b(String string, String string2, C03998_ahN c03998_ahN, Integer n) {
            super(string, string2, c03998_ahN, n);
        }

        public void a(Integer n, Object object) {
            if (object instanceof C03932_agA) {
                ((C03932_agA)object).eV(n);
            }
        }

        @Override
        public /* synthetic */ Object x(JsonReader jsonReader) {
            return super.w(jsonReader);
        }

        @Override
        public /* synthetic */ void b(Object object, Object object2) {
            this.a((Integer)object, object2);
        }
    }
}

