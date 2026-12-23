/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public final class C07033_ch<T>
implements List<T> {
    private int cJj;

    @Override
    public int size() {
        return 0;
    }

    @Override
    public boolean isEmpty() {
        return true;
    }

    @Override
    public boolean contains(Object object) {
        return false;
    }

    @Override
    public Iterator<T> iterator() {
        return Collections.emptyIterator();
    }

    @Override
    public Object[] toArray() {
        return new Object[0];
    }

    @Override
    public <T1> T1[] toArray(T1[] T1Array) {
        return T1Array;
    }

    @Override
    public boolean add(T t) {
        ++this.cJj;
        return true;
    }

    @Override
    public boolean remove(Object object) {
        return false;
    }

    @Override
    public boolean containsAll(Collection<?> collection) {
        return collection.isEmpty();
    }

    @Override
    public boolean addAll(Collection<? extends T> collection) {
        this.cJj += collection.size();
        return true;
    }

    @Override
    public boolean addAll(int n, Collection<? extends T> collection) {
        this.cJj += collection.size();
        return true;
    }

    @Override
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void clear() {
        this.cJj = 0;
    }

    @Override
    public T get(int n) {
        throw new UnsupportedOperationException();
    }

    @Override
    public T set(int n, T t) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void add(int n, T t) {
        ++this.cJj;
    }

    @Override
    public T remove(int n) {
        throw new UnsupportedOperationException();
    }

    @Override
    public int indexOf(Object object) {
        return -1;
    }

    @Override
    public int lastIndexOf(Object object) {
        return -1;
    }

    @Override
    public ListIterator<T> listIterator() {
        return Collections.emptyListIterator();
    }

    @Override
    public ListIterator<T> listIterator(int n) {
        if (n != 0) {
            throw new UnsupportedOperationException();
        }
        return Collections.emptyListIterator();
    }

    @Override
    public List<T> subList(int n, int n2) {
        if (n != 0 || n2 != 0) {
            throw new UnsupportedOperationException();
        }
        return Collections.emptyList();
    }

    public int bDd() {
        return this.cJj;
    }

    public void reset() {
        this.cJj = 0;
    }
}

