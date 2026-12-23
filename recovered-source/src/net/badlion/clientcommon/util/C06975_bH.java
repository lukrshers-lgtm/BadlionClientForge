/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.clientcommon.util.C06973_bF;

class C06975_bH
implements Runnable {
    final /* synthetic */ Runnable cIu;
    final /* synthetic */ C06973_bF cIt;

    C06975_bH(C06973_bF c06973_bF, Runnable runnable) {
        this.cIt = c06973_bF;
        this.cIu = runnable;
    }

    @Override
    public void run() {
        this.cIt.bCD();
        C06973_bF.a(this.cIt).set(System.currentTimeMillis());
        C06973_bF.b(this.cIt).set(false);
        this.cIu.run();
    }
}

