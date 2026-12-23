/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import java.io.FileFilter;
import net.badlion.a.C05931_sm;

class C05932_sn
implements FileFilter {
    final /* synthetic */ C05931_sm MU;

    C05932_sn(C05931_sm c05931_sm) {
        this.MU = c05931_sm;
    }

    @Override
    public boolean accept(File file) {
        return (file.getName().endsWith(".mcpr") || file.getName().endsWith(".zip")) && file.isFile();
    }
}

