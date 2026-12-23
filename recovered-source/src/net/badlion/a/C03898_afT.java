/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import java.io.IOException;
import net.badlion.a.C03897_afS;
import net.badlion.a.C05125_db;

class C03898_afT
implements Runnable {
    final /* synthetic */ C03897_afS bcD;

    C03898_afT(C03897_afS c03897_afS) {
        this.bcD = c03897_afS;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        Object object = C03897_afS.b((C03897_afS)this.bcD).bdn;
        synchronized (object) {
            try {
                if (C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().aAa()) {
                    File file = this.bcD.bcq.getFile();
                    C03897_afS.a(this.bcD, file).startRecording();
                } else {
                    C03897_afS.c(this.bcD).startRecording();
                }
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
        }
    }
}

