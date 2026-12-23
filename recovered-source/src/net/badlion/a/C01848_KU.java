/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C01841_KN;

class C01848_KU
implements Comparator<String> {
    final /* synthetic */ C01841_KN aqz;

    C01848_KU(C01841_KN c01841_KN) {
        this.aqz = c01841_KN;
    }

    @Override
    public int compare(String string, String string2) {
        return "Default".equals(string) ? -1 : ("Default".equals(string2) ? 1 : string.compareTo(string2));
    }
}

