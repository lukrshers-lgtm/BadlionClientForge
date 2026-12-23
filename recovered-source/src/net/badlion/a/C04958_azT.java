/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03786_adN;
import net.badlion.a.C04959_azU;

final class C04958_azT
implements Runnable {
    final /* synthetic */ C03786_adN cpr;

    C04958_azT(C03786_adN c03786_adN) {
        this.cpr = c03786_adN;
    }

    @Override
    public void run() {
        this.cpr.accept(new C04959_azU(this));
    }
}

