/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import java.io.FileFilter;

final class C06068_vQ
implements FileFilter {
    C06068_vQ() {
    }

    @Override
    public boolean accept(File file) {
        return file.isDirectory();
    }
}

