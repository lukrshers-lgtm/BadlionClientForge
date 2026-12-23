/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Iterator;
import java.util.List;

public class C03335_aMW {
    private final List<String> dH;

    public C03335_aMW(List<String> list) {
        this.dH = list;
    }

    public void j(int n, String string) {
        while (n > this.dH.size()) {
            this.dH.add(null);
        }
        this.dH.add(n, string);
    }

    public void a(int n, List<String> list) {
        for (String string : list) {
            this.j(n++, string);
        }
    }

    public void k(int n, String string) {
        this.dH.set(n, string);
    }

    public void remove(int n) {
        this.k(n, null);
    }

    public String get(int n) {
        return this.dH.get(n);
    }

    public int size() {
        return this.dH.size();
    }

    public List<String> aSz() {
        return this.dH;
    }

    public void bGT() {
        Iterator<String> iterator = this.dH.iterator();
        while (iterator.hasNext()) {
            String string = iterator.next();
            if (string != null && !string.trim().isEmpty()) continue;
            iterator.remove();
        }
    }
}

