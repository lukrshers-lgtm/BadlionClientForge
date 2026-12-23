/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import net.badlion.a.C01890_LJ;
import net.badlion.a.C01898_LR;

class C01891_LK
implements Runnable {
    final /* synthetic */ C01890_LJ atq;

    C01891_LK(C01890_LJ c01890_LJ) {
        this.atq = c01890_LJ;
    }

    @Override
    public void run() {
        while (!C01890_LJ.a(this.atq)) {
            C01890_LJ.a(this.atq, new C01898_LR("FETCH_CHANNELS", new JsonObject()));
            try {
                Thread.sleep(60000L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
        }
    }
}

