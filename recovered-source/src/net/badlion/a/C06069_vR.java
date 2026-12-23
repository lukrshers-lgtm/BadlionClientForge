/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.FilenameUtils
 */
package net.badlion.a;

import java.io.File;
import java.io.FileFilter;
import java.util.Locale;
import net.badlion.a.C04803_awX;
import org.apache.commons.io.FilenameUtils;

final class C06069_vR
implements FileFilter {
    C06069_vR() {
    }

    @Override
    public boolean accept(File file) {
        String string = "." + FilenameUtils.getExtension((String)file.getName().toLowerCase(Locale.ROOT));
        for (C04803_awX c04803_awX : C04803_awX.clr.values()) {
            if (!c04803_awX.getExtension().equals(string)) continue;
            return true;
        }
        return false;
    }
}

