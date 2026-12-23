/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import com.mlomb.freetypejni.Library;
import java.util.List;
import net.badlion.a.C01841_KN;

class C01843_KP
extends Thread {
    final /* synthetic */ C01841_KN aqz;

    C01843_KP(C01841_KN c01841_KN) {
        this.aqz = c01841_KN;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        List list = C01841_KN.LA();
        synchronized (list) {
            for (Library library : C01841_KN.LA()) {
                library.delete();
            }
            C01841_KN.LA().clear();
        }
    }
}

