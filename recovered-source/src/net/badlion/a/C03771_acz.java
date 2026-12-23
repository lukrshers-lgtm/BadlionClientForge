/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

public class C03771_acz {
    private static final Pattern aWe = Pattern.compile("\\.");
    private final Map<String, String> aWf = new ConcurrentHashMap<String, String>();
    private final Locale locale;
    private final JsonObject aWg;

    public C03771_acz(Locale locale, JsonObject jsonObject) {
        this.locale = locale;
        this.aWg = jsonObject;
    }

    public Locale getLocale() {
        return this.locale;
    }

    public JsonObject asZ() {
        return this.aWg;
    }

    public String ab(String string) {
        if (this.aWf.containsKey(string)) {
            return this.aWf.get(string);
        }
        String string2 = "<" + string + ">";
        try {
            string2 = this.fu(string);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            // empty catch block
        }
        this.aWf.put(string, string2);
        return string2;
    }

    private String fu(String string) {
        JsonObject jsonObject = this.aWg;
        for (String string2 : aWe.split(string)) {
            if (!jsonObject.has(string2)) {
                throw new IllegalArgumentException("Invalid key: " + string);
            }
            JsonElement jsonElement = jsonObject.get(string2);
            if (!jsonElement.isJsonObject()) {
                return jsonElement.getAsString();
            }
            jsonObject = jsonElement.getAsJsonObject();
        }
        if (!jsonObject.isJsonPrimitive()) {
            throw new IllegalArgumentException("Incomplete key: " + string);
        }
        return jsonObject.getAsString();
    }
}

