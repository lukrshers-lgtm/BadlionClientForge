/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.IOException;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03955_agX;

class C03956_agY
implements Runnable {
    final /* synthetic */ boolean beK;
    final /* synthetic */ C03955_agX beL;

    C03956_agY(C03955_agX c03955_agX, boolean bl) {
        this.beL = c03955_agX;
        this.beK = bl;
    }

    @Override
    public void run() {
        try {
            if (C03955_agX.a(this.beL) != null) {
                C03955_agX.b(this.beL).c(C03955_agX.a(this.beL));
            }
            if (C03955_agX.c(this.beL) != null) {
                C03955_agX.b(this.beL).l(C03955_agX.c(this.beL));
            }
            if (C03955_agX.d(this.beL) != null) {
                C03955_agX.b(this.beL).O(C03955_agX.d(this.beL));
            }
            if (C03955_agX.e(this.beL) != null) {
                C03955_agX.b(this.beL).b(C03955_agX.e(this.beL));
            }
            this.beL.close();
            if (!this.beK) {
                C03955_agX.f(this.beL);
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        C03897_afS.bci = false;
    }
}

