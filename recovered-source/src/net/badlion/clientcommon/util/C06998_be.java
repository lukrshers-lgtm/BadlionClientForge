/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.List;

public class C06998_be {
    public static <T> T d(List<T> list, int n) {
        int n2 = list.size();
        T t = list.get(n);
        list.set(n, list.get(n2 - 1));
        list.remove(n2 - 1);
        return t;
    }

    public static <T> void a(List<T> list, int n, int n2, T t) {
        if (n2 == 0) {
            list.set(n, t);
        } else {
            list.add(n + n2, t);
        }
    }
}

