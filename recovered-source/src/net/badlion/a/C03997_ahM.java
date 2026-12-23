/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonWriter
 */
package net.badlion.a;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.util.Collection;
import net.badlion.a.C03998_ahN;
import net.badlion.a.C03999_ahO;

public interface C03997_ahM<T> {
    public String getLocalizedName();

    public C03998_ahN aBv();

    public String getId();

    public T getNewValue();

    public Collection<C03999_ahO<T>> aAy();

    public void b(T var1, Object var2);

    public void a(JsonWriter var1, T var2);

    public T x(JsonReader var1);
}

