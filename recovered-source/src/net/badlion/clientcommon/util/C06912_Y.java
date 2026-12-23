/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.Date;
import java.util.Objects;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06911_X;

class C06912_Y
implements Runnable {
    final /* synthetic */ C06911_X cEq;

    C06912_Y(C06911_X c06911_X) {
        this.cEq = c06911_X;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        C06911_X c06911_X;
        while (true) {
            C02374_UQ c02374_UQ;
            c06911_X = this.cEq;
            synchronized (c06911_X) {
                if (C06911_X.a(this.cEq).size() <= 0) {
                    break;
                }
            }
            int n = C06911_X.b(this.cEq);
            if (n > 0) {
                try {
                    Thread.sleep(n);
                }
                catch (InterruptedException interruptedException) {
                    // empty catch block
                }
            }
            if ((c02374_UQ = C05125_db.minecraft.UQ()) == null) continue;
            C06911_X c06911_X2 = this.cEq;
            synchronized (c06911_X2) {
                c02374_UQ.dP(((C06911_X.N08475_a)Objects.requireNonNull(C06911_X.a((C06911_X)this.cEq).poll())).command);
                C06911_X.a(this.cEq, new Date().getTime());
                C06911_X.c(this.cEq);
            }
        }
        c06911_X = this.cEq;
        synchronized (c06911_X) {
            C06911_X.a(this.cEq, false);
        }
    }
}

