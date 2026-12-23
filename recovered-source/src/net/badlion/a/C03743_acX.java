/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03731_acL;
import net.badlion.a.C03740_acU;

class C03743_acX
implements Runnable {
    final /* synthetic */ C03731_acL aWJ;
    final /* synthetic */ C03740_acU aWL;

    C03743_acX(C03740_acU c03740_acU, C03731_acL c03731_acL) {
        this.aWL = c03740_acU;
        this.aWJ = c03731_acL;
    }

    @Override
    public void run() {
        this.aWJ.logout();
    }
}

