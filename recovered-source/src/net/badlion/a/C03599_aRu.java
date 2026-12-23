/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import net.badlion.a.C03543_aQS;
import net.badlion.a.C03597_aRs;
import net.badlion.a.C03598_aRt;

public class C03599_aRu
implements C03598_aRt {
    private final C03543_aQS dak;
    private final Object dal;

    public C03599_aRu(Object object, C03543_aQS c03543_aQS) {
        this.dal = object;
        this.dak = c03543_aQS;
    }

    @Override
    public Set<String> getKeys() {
        return this.dak.J(this.dal);
    }

    @Override
    public C03598_aRt nr(String string) {
        Object object = this.dak.a(this.dal, string);
        if (object == null) {
            return C03597_aRs.daj;
        }
        return new C03599_aRu(object, this.dak);
    }

    @Override
    public <T> List<T> ns(String string) {
        List<Object> list = this.dak.b(this.dal, string);
        if (list == null) {
            return Collections.emptyList();
        }
        ArrayList<Object> arrayList = new ArrayList<Object>();
        for (Object object : list) {
            arrayList.add(object);
        }
        return arrayList;
    }

    @Override
    public List<C03598_aRt> nt(String string) {
        List<Object> list = this.dak.b(this.dal, string);
        if (list == null) {
            return Collections.emptyList();
        }
        ArrayList<C03598_aRt> arrayList = new ArrayList<C03598_aRt>();
        for (Object object : list) {
            arrayList.add(new C03599_aRu(object, this.dak));
        }
        return arrayList;
    }

    @Override
    public String getString(String string, String string2) {
        String string3 = this.dak.c(this.dal, string);
        if (string3 == null) {
            return string2;
        }
        return string3;
    }

    @Override
    public Integer a(String string, Integer n) {
        Integer n2 = this.dak.d(this.dal, string);
        if (n2 == null) {
            return n;
        }
        return n2;
    }

    @Override
    public Long getLong(String string, Long l) {
        Long l2 = this.dak.e(this.dal, string);
        if (l2 == null) {
            return l;
        }
        return l2;
    }

    @Override
    public Double a(String string, Double d2) {
        Double d3 = this.dak.f(this.dal, string);
        if (d3 == null) {
            return d2;
        }
        return d3;
    }

    @Override
    public Boolean c(String string, Boolean bl) {
        Boolean bl2 = this.dak.g(this.dal, string);
        if (bl2 == null) {
            return bl;
        }
        return bl2;
    }

    @Override
    public byte[] getByteArray(String string) {
        return this.dak.h(this.dal, string);
    }

    @Override
    public boolean ej(String string) {
        return this.dak.i(this.dal, string);
    }

    @Override
    public byte b(String string, byte by) {
        Byte by2 = this.dak.j(this.dal, string);
        if (by2 == null) {
            return by;
        }
        return by2;
    }

    public static <T> List<T> a(Object object, C03543_aQS c03543_aQS) {
        List list = (List)object;
        if (list == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object e2 : list) {
            arrayList.add(e2);
        }
        return arrayList;
    }
}

