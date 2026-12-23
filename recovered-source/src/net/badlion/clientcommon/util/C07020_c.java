/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.Comparator;
import net.badlion.clientcommon.util.C06967_b;

class C07020_c
implements Comparator<String> {
    final /* synthetic */ C06967_b cCl;

    C07020_c(C06967_b c06967_b) {
        this.cCl = c06967_b;
    }

    @Override
    public int compare(String string, String string2) {
        return string.compareToIgnoreCase(string2);
    }
}

