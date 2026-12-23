/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01845_KR;
import net.badlion.a.C01949_MP;

class C01846_KS
implements Runnable {
    final /* synthetic */ C01949_MP aqD;
    final /* synthetic */ C01845_KR aqE;

    C01846_KS(C01845_KR c01845_KR, C01949_MP c01949_MP) {
        this.aqE = c01845_KR;
        this.aqD = c01949_MP;
    }

    @Override
    public void run() {
        this.aqD.init();
        C01949_MP c01949_MP = this.aqE.aqz.aqe.getAndSet(this.aqD);
        this.aqE.aqz.clearCache();
        if (c01949_MP != null) {
            c01949_MP.release();
        }
    }
}

