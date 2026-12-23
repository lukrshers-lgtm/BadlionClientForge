/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01931_Ly;
import net.badlion.clientcommon.util.C06947_ag;

class C01932_Lz
implements Runnable {
    final /* synthetic */ C06947_ag arU;
    final /* synthetic */ C01931_Ly arV;

    C01932_Lz(C01931_Ly c01931_Ly, C06947_ag c06947_ag) {
        this.arV = c01931_Ly;
        this.arU = c06947_ag;
    }

    @Override
    public void run() {
        this.arV.a(this.arU);
    }
}

