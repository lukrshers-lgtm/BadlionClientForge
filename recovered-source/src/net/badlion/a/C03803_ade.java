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
import net.badlion.a.C03790_adR;

public class C03803_ade
extends C03745_acZ<C03790_adR> {
    public C03790_adR i(JsonElement jsonElement) {
        return new C03790_adR(jsonElement.getAsString());
    }

    public JsonElement c(C03790_adR c03790_adR) {
        return new JsonPrimitive(c03790_adR.get());
    }

    @Override
    public /* synthetic */ JsonElement serialize(Object object) {
        return this.c((C03790_adR)object);
    }

    @Override
    public /* synthetic */ Object d(JsonElement jsonElement) {
        return this.i(jsonElement);
    }
}

