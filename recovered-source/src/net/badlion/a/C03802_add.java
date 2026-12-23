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
import net.badlion.a.C03745_acZ;
import net.badlion.a.C03752_acg;

public class C03802_add
extends C03745_acZ<C03752_acg> {
    public C03752_acg h(JsonElement jsonElement) {
        return new C03752_acg(jsonElement.getAsString());
    }

    public JsonElement d(C03752_acg c03752_acg) {
        return new JsonPrimitive(c03752_acg.getKey());
    }

    @Override
    public /* synthetic */ JsonElement serialize(Object object) {
        return this.d((C03752_acg)object);
    }

    @Override
    public /* synthetic */ Object d(JsonElement jsonElement) {
        return this.h(jsonElement);
    }
}

