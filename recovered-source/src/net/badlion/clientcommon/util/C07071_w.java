/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.clientcommon.util.C07040_co;

public class C07071_w
extends Thread {
    private int crW = 1;
    private C07040_co<Boolean> cDr;

    public C07071_w(C07040_co<Boolean> c07040_co) {
        this.cDr = c07040_co;
    }

    @Override
    public void run() {
        boolean bl;
        while (!(bl = this.cDr.get().booleanValue())) {
            int n = this.ie(this.crW);
            try {
                Thread.sleep(n * 1000);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
            if (n >= 210) continue;
            ++this.crW;
        }
    }

    private int ie(int n) {
        if (n <= 1) {
            return n;
        }
        int n2 = 1;
        int n3 = 1;
        for (int i = 2; i < n; ++i) {
            int n4 = n2;
            n2 += n3;
            n3 = n4;
        }
        return n2;
    }
}

