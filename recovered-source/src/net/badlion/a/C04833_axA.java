/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04835_axC;
import net.badlion.a.C04884_axz;
import net.badlion.a.C05125_db;

class C04833_axA
implements Runnable {
    final /* synthetic */ C04884_axz cmE;

    C04833_axA(C04884_axz c04884_axz) {
        this.cmE = c04884_axz;
    }

    @Override
    public void run() {
        C04835_axC c04835_axC = new C04835_axC();
        c04835_axC.type = "ping";
        c04835_axC.cmI = C04884_axz.a(this.cmE);
        try {
            C05125_db.getInstance().getWrapper().spotifyRequest(C05125_db.iR.toJson((Object)c04835_axC));
        }
        catch (Exception exception) {
            C04884_axz.eR().info("[Music] Error pinging spotify service.");
            C04884_axz.eR().catching((Throwable)exception);
        }
    }
}

