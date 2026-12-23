/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Locale;
import net.badlion.a.C01740_IS;

class C01744_IW
implements FilenameFilter {
    final /* synthetic */ C01740_IS ame;

    C01744_IW(C01740_IS c01740_IS) {
        this.ame = c01740_IS;
    }

    @Override
    public boolean accept(File file, String string) {
        return string.toLowerCase(Locale.US).endsWith(".json");
    }
}

