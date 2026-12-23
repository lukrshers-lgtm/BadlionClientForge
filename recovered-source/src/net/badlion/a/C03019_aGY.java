/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.TypeAdapter
 *  com.google.gson.TypeAdapterFactory
 *  com.google.gson.reflect.TypeToken
 */
package net.badlion.a;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import net.badlion.a.C03020_aGZ;
import net.badlion.a.C03890_afL;

public class C03019_aGY
implements TypeAdapterFactory {
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        if (!C03890_afL.class.isAssignableFrom(typeToken.getRawType())) {
            return null;
        }
        TypeAdapter typeAdapter = gson.getDelegateAdapter((TypeAdapterFactory)this, typeToken);
        return new C03020_aGZ(this, typeAdapter);
    }
}

