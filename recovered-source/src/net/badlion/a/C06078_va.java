/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.FileUtils
 */
package net.badlion.a;

import java.io.File;
import net.badlion.a.C06018_uT;
import net.badlion.a.C06024_uZ;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.io.FileUtils;

class C06078_va
implements C07049_cx<Boolean> {
    final /* synthetic */ C06024_uZ Qc;

    C06078_va(C06024_uZ c06024_uZ) {
        this.Qc = c06024_uZ;
    }

    public void f(Boolean bl) {
        if (bl.booleanValue()) {
            try {
                FileUtils.deleteDirectory((File)this.Qc.Qa.FX());
                C06018_uT.a(this.Qc.PZ).remove(this.Qc.Qa);
            }
            catch (Exception exception) {
                C06018_uT.access$500().error("An error occurred while attempting to delete a resource pack folder!", (Throwable)exception);
            }
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

