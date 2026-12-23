/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import net.badlion.a.C06018_uT;
import net.badlion.clientcommon.util.C07049_cx;

class C06019_uU
implements C07049_cx<File> {
    final /* synthetic */ C06018_uT PZ;

    C06019_uU(C06018_uT c06018_uT) {
        this.PZ = c06018_uT;
    }

    public void g(File file) {
        C06018_uT.a(this.PZ).clear();
        C06018_uT.a(this.PZ, file);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((File)object);
    }
}

