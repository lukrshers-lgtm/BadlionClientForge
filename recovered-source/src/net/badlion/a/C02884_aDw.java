/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Locale;
import net.badlion.a.C02883_aDv;

class C02884_aDw
implements FilenameFilter {
    final /* synthetic */ C02883_aDv cvb;

    C02884_aDw(C02883_aDv c02883_aDv) {
        this.cvb = c02883_aDv;
    }

    @Override
    public boolean accept(File file, String string) {
        return string.toLowerCase(Locale.US).endsWith(".json");
    }
}

