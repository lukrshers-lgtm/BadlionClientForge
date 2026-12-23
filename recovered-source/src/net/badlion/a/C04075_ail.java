/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.stream.JsonReader
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.google.gson.stream.JsonReader;
import java.lang.reflect.Constructor;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03951_agT;
import org.jetbrains.annotations.Nullable;

@C02744_aBO
public class C04075_ail {
    private final String name;
    private final long startTime;
    private final long endTime;
    private final String settings;

    public C04075_ail(String string, long l, long l2, String string2) {
        this.name = string;
        this.startTime = l;
        this.endTime = l2;
        this.settings = string2;
    }

    @Nullable
    public C03951_agT aAC() {
        try {
            Constructor<?> constructor = Class.forName(this.name).getConstructor(Long.TYPE, Long.TYPE);
            C03951_agT c03951_agT = (C03951_agT)constructor.newInstance(this.startTime, this.endTime);
            if (!this.settings.isEmpty()) {
                c03951_agT.deserialize(this.settings);
            }
            return c03951_agT;
        }
        catch (Exception exception) {
            return null;
        }
    }

    @Deprecated
    public static C03951_agT B(JsonReader jsonReader) {
        jsonReader.beginObject();
        jsonReader.nextName();
        String string = jsonReader.nextString();
        jsonReader.nextName();
        long l = jsonReader.nextLong();
        jsonReader.nextName();
        long l2 = jsonReader.nextLong();
        jsonReader.nextName();
        String string2 = jsonReader.nextString();
        jsonReader.endObject();
        try {
            Constructor<?> constructor = Class.forName(string).getConstructor(Long.TYPE, Long.TYPE);
            C03951_agT c03951_agT = (C03951_agT)constructor.newInstance(l, l2);
            if (!string2.isEmpty()) {
                c03951_agT.deserialize(string2);
            }
            return c03951_agT;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }
}

