/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.C07068_t;

final class C07069_u
implements Runnable {
    final /* synthetic */ int cDl;
    final /* synthetic */ C07049_cx cDm;
    final /* synthetic */ String Lg;

    C07069_u(int n, C07049_cx c07049_cx, String string) {
        this.cDl = n;
        this.cDm = c07049_cx;
        this.Lg = string;
    }

    @Override
    public void run() {
        int n = 1;
        while (true) {
            if (n >= this.cDl) {
                this.cDm.update(new C07068_t.N08665_a(C07068_t.N08666_b.MAX_ATTEMPTS));
                return;
            }
            try {
                String string = C07068_t.mi(this.Lg);
                if (string != null) {
                    this.cDm.update(new C07068_t.N08665_a(string));
                    C07068_t.eR().debug("[AssetUtil] Fetched after " + n + " attempts on: " + this.Lg);
                    return;
                }
                C07068_t.eR().debug("[AssetUtil] Failed to execute web fetch on: " + this.Lg + ", attempt: " + n);
            }
            catch (Exception exception) {
                C07068_t.eR().error("[AssetUtil] Failed to execute web fetch on: " + this.Lg + ", attempt: " + n, (Throwable)exception);
            }
            finally {
                ++n;
            }
            try {
                Thread.sleep((long)C07068_t.if(n) * 1000L);
            }
            catch (InterruptedException interruptedException) {
                this.cDm.update(new C07068_t.N08665_a(C07068_t.N08666_b.INTERRUPTED));
                return;
            }
        }
    }
}

