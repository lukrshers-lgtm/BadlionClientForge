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
import java.util.Locale;
import net.badlion.a.C03745_acZ;

public class C03800_adb
extends C03745_acZ<Locale> {
    public Locale f(JsonElement jsonElement) {
        return Locale.forLanguageTag(jsonElement.getAsString());
    }

    public JsonElement b(Locale locale) {
        return new JsonPrimitive(locale.toLanguageTag());
    }

    @Override
    public /* synthetic */ JsonElement serialize(Object object) {
        return this.b((Locale)object);
    }

    @Override
    public /* synthetic */ Object d(JsonElement jsonElement) {
        return this.f(jsonElement);
    }
}

