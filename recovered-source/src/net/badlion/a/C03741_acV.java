/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02555_Xm;
import net.badlion.a.C03628_aaO;
import net.badlion.a.C03731_acL;
import net.badlion.a.C03740_acU;
import net.badlion.a.C03742_acW;
import net.badlion.a.C05125_db;

class C03741_acV
implements Runnable {
    final /* synthetic */ C03731_acL aWJ;
    final /* synthetic */ C03628_aaO aWK;
    final /* synthetic */ C03740_acU aWL;

    C03741_acV(C03740_acU c03740_acU, C03731_acL c03731_acL, C03628_aaO c03628_aaO) {
        this.aWL = c03740_acU;
        this.aWJ = c03731_acL;
        this.aWK = c03628_aaO;
    }

    @Override
    public void run() {
        C02555_Xm c02555_Xm;
        int n = 0;
        while ((c02555_Xm = this.aWL.afB()) == null) {
            if (n > 15) {
                return;
            }
            try {
                Thread.sleep(500L);
            }
            catch (InterruptedException interruptedException) {
                // empty catch block
            }
            ++n;
        }
        if (c02555_Xm.ajp().equals(C03628_aaO.aTK.atl())) {
            this.aWJ.eM(true);
            if (this.aWK.apC().isEnabled()) {
                C05125_db.minecraft.q(new C03742_acW(this));
            }
        } else {
            this.aWJ.eM(false);
        }
    }
}

