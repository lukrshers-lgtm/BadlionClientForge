/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.io.File;
import javax.swing.filechooser.FileFilter;

final class C06914_a
extends FileFilter {
    final /* synthetic */ String[] cCd;
    final /* synthetic */ String[] baQ;

    C06914_a(String[] stringArray, String[] stringArray2) {
        this.cCd = stringArray;
        this.baQ = stringArray2;
    }

    @Override
    public boolean accept(File file) {
        if (file.isDirectory()) {
            return true;
        }
        for (String string : this.cCd) {
            if (!file.getName().endsWith(string)) continue;
            return true;
        }
        return false;
    }

    @Override
    public String getDescription() {
        return this.baQ[2];
    }
}

