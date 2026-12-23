/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import java.util.Comparator;
import net.badlion.a.C06067_vP;

class C06073_vV
implements Comparator<File> {
    final /* synthetic */ C06067_vP QB;

    C06073_vV(C06067_vP c06067_vP) {
        this.QB = c06067_vP;
    }

    @Override
    public int compare(File file, File file2) {
        return file.getName().compareToIgnoreCase(file2.getName());
    }
}

