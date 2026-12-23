/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.stream.JsonReader
 */
package net.badlion.a;

import com.google.gson.stream.JsonReader;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03988_ahD;
import net.badlion.a.C04026_ahp;

@C02744_aBO
public class C04076_aim {
    private final long time;
    private final String target;

    public C04076_aim(long l, String string) {
        this.time = l;
        this.target = string;
    }

    public C04026_ahp aCm() {
        return new C04026_ahp(this.time, this.target);
    }

    @Deprecated
    public static C03988_ahD C(JsonReader jsonReader) {
        jsonReader.beginObject();
        jsonReader.nextName();
        long l = jsonReader.nextLong();
        jsonReader.nextName();
        String string = jsonReader.nextString();
        jsonReader.endObject();
        return new C04026_ahp(l, string);
    }
}

