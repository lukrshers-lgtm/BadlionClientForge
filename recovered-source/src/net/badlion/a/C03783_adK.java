/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02374_UQ;
import net.badlion.a.C02555_Xm;

final class C03783_adK
implements Runnable {
    final /* synthetic */ C02374_UQ aWU;
    final /* synthetic */ C02555_Xm aWV;

    C03783_adK(C02374_UQ c02374_UQ, C02555_Xm c02555_Xm) {
        this.aWU = c02374_UQ;
        this.aWV = c02555_Xm;
    }

    @Override
    public void run() {
        this.aWU.f(this.aWV);
    }
}

