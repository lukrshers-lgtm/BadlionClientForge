/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterators
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 */
package net.minecraft.util;

import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ClassInheritanceMultiMap<T>
extends AbstractSet<T> {
    private static final Set<Class<?>> field_181158_a = Sets.newIdentityHashSet();
    private final Map<Class<?>, List<T>> map = Maps.newIdentityHashMap();
    private final Set<Class<?>> knownKeys = Sets.newIdentityHashSet();
    private final Class<T> baseClass;
    private final List<T> values = Lists.newArrayList();

    public ClassInheritanceMultiMap(Class<T> clazz) {
        this.baseClass = clazz;
        this.knownKeys.add(clazz);
        this.map.put(clazz, this.values);
        for (Class<?> clazz2 : field_181158_a) {
            this.createLookup(clazz2);
        }
    }

    protected void createLookup(Class<?> clazz) {
        field_181158_a.add(clazz);
        for (T t : this.values) {
            if (!clazz.isAssignableFrom(t.getClass())) continue;
            this.addForClass(t, clazz);
        }
        this.knownKeys.add(clazz);
    }

    protected Class<?> initializeClassLookup(Class<?> clazz) {
        if (this.baseClass.isAssignableFrom(clazz)) {
            if (!this.knownKeys.contains(clazz)) {
                this.createLookup(clazz);
            }
            return clazz;
        }
        throw new IllegalArgumentException("Don't know how to search for " + clazz);
    }

    @Override
    public boolean add(T t) {
        for (Class<?> clazz : this.knownKeys) {
            if (!clazz.isAssignableFrom(t.getClass())) continue;
            this.addForClass(t, clazz);
        }
        return true;
    }

    private void addForClass(T t, Class<?> clazz) {
        List<T> list = this.map.get(clazz);
        if (list == null) {
            this.map.put(clazz, Lists.newArrayList((Object[])new Object[]{t}));
        } else {
            list.add(t);
        }
    }

    @Override
    public boolean remove(Object object) {
        boolean bl = false;
        for (Class<?> clazz : this.knownKeys) {
            List<T> list;
            if (!clazz.isAssignableFrom(object.getClass()) || (list = this.map.get(clazz)) == null || !list.remove(object)) continue;
            bl = true;
        }
        return bl;
    }

    @Override
    public boolean contains(Object object) {
        return Iterators.contains(this.getByClass(object.getClass()).iterator(), (Object)object);
    }

    public <S> Iterable<S> getByClass(final Class<S> clazz) {
        return new Iterable<S>(){

            @Override
            public Iterator<S> iterator() {
                List list = (List)ClassInheritanceMultiMap.this.map.get(ClassInheritanceMultiMap.this.initializeClassLookup(clazz));
                if (list == null) {
                    return Iterators.emptyIterator();
                }
                Iterator iterator = list.iterator();
                return Iterators.filter(iterator, (Class)clazz);
            }
        };
    }

    @Override
    public Iterator<T> iterator() {
        return this.values.isEmpty() ? Iterators.emptyIterator() : Iterators.unmodifiableIterator(this.values.iterator());
    }

    @Override
    public int size() {
        return this.values.size();
    }

    public List<T> getValues() {
        return this.values;
    }
}

