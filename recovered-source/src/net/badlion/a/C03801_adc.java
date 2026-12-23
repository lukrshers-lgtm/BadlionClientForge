/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonPrimitive
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.regex.Pattern;
import net.badlion.a.C03745_acZ;

public class C03801_adc
extends C03745_acZ<Pattern> {
    public Pattern g(JsonElement jsonElement) {
        return Pattern.compile(jsonElement.getAsString());
    }

    public JsonElement a(Pattern pattern) {
        return new JsonPrimitive(pattern.pattern());
    }

    @Override
    public /* synthetic */ JsonElement serialize(Object object) {
        return this.a((Pattern)object);
    }

    @Override
    public /* synthetic */ Object d(JsonElement jsonElement) {
        return this.g(jsonElement);
    }
}

