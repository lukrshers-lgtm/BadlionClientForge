/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Locale;
import net.badlion.a.C01841_KN;

class C01847_KT
implements FilenameFilter {
    final /* synthetic */ C01841_KN aqz;

    C01847_KT(C01841_KN c01841_KN) {
        this.aqz = c01841_KN;
    }

    @Override
    public boolean accept(File file, String string) {
        return string.toLowerCase(Locale.ROOT).endsWith(".ttf");
    }
}

