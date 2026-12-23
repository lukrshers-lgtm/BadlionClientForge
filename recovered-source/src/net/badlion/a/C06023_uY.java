/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import net.badlion.a.C06022_uX;
import net.badlion.clientcommon.util.C07049_cx;

class C06023_uY
implements C07049_cx<String> {
    final /* synthetic */ C06022_uX Qb;

    C06023_uY(C06022_uX c06022_uX) {
        this.Qb = c06022_uX;
    }

    public void av(String string) {
        File file;
        File file2 = this.Qb.PZ.PK;
        if (!string.isEmpty() && !(file = new File(file2, string)).exists()) {
            file.mkdir();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

