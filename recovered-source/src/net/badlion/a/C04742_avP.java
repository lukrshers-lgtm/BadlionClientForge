/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04740_avN;

class C04742_avP
implements Runnable {
    final /* synthetic */ C04740_avN ciT;

    C04742_avP(C04740_avN c04740_avN) {
        this.ciT = c04740_avN;
    }

    @Override
    public void run() {
        try {
            C04740_avN.b(this.ciT);
        }
        catch (Exception exception) {
            C04740_avN.LC().error("Failed to update LightOverlay block information", (Throwable)exception);
        }
        finally {
            C04740_avN.c(this.ciT).set(false);
        }
    }
}

