/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.Reader;
import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.a.C04717_aur;
import net.badlion.a.C04722_auw;
import net.badlion.clientcommon.util.C07072_x;

class C04721_auv
implements Runnable {
    final /* synthetic */ C04722_auw chN;
    final /* synthetic */ AtomicInteger chR;
    final /* synthetic */ C04717_aur chM;

    C04721_auv(C04717_aur c04717_aur, C04722_auw c04722_auw, AtomicInteger atomicInteger) {
        this.chM = c04717_aur;
        this.chN = c04722_auw;
        this.chR = atomicInteger;
    }

    @Override
    public void run() {
        int n;
        if (this.chN.chW.isFile()) {
            try (BufferedReader bufferedReader = C07072_x.w(this.chN.chW);){
                this.chN.o(C04717_aur.biB().parse((Reader)bufferedReader).getAsJsonObject());
            }
            catch (Throwable throwable) {
                C04717_aur.vV().error("Failed to read session file");
            }
        }
        if ((n = this.chR.decrementAndGet()) == 0) {
            C04717_aur.a(this.chM, true);
        }
    }
}

