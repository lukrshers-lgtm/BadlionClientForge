/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import net.badlion.a.C03598_aRt;

public class C03597_aRs
implements C03598_aRt {
    public static final C03597_aRs daj = new C03597_aRs();

    @Override
    public Set<String> getKeys() {
        return Collections.emptySet();
    }

    @Override
    public C03598_aRt nr(String string) {
        return this;
    }

    @Override
    public <T> List<T> ns(String string) {
        return Collections.emptyList();
    }

    @Override
    public List<C03598_aRt> nt(String string) {
        return Collections.emptyList();
    }

    @Override
    public String getString(String string, String string2) {
        return string2;
    }

    @Override
    public Integer a(String string, Integer n) {
        return n;
    }

    @Override
    public Long getLong(String string, Long l) {
        return l;
    }

    @Override
    public Double a(String string, Double d2) {
        return d2;
    }

    @Override
    public Boolean c(String string, Boolean bl) {
        return bl;
    }

    @Override
    public byte[] getByteArray(String string) {
        return null;
    }

    @Override
    public boolean ej(String string) {
        return false;
    }

    @Override
    public byte b(String string, byte by) {
        return by;
    }
}

