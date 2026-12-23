/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02046_OG;

class C02047_OH
implements Runnable {
    final /* synthetic */ C02046_OG aDY;

    C02047_OH(C02046_OG c02046_OG) {
        this.aDY = c02046_OG;
    }

    @Override
    public void run() {
        while (!C02046_OG.a(this.aDY)) {
            C02046_OG.b(this.aDY).Rm();
            try {
                Thread.sleep(30000L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
        }
    }
}

