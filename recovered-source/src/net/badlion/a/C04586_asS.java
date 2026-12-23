/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02444_Vh;
import net.badlion.a.C04585_asR;

class C04586_asS
implements Runnable {
    final /* synthetic */ C02444_Vh bYf;
    final /* synthetic */ int bYg;
    final /* synthetic */ C04585_asR bYh;

    C04586_asS(C04585_asR c04585_asR, C02444_Vh c02444_Vh, int n) {
        this.bYh = c04585_asR;
        this.bYf = c02444_Vh;
        this.bYg = n;
    }

    @Override
    public void run() {
        if (this.bYf.isEmpty() || this.bYf.getStackSize() == 0) {
            C04585_asR.a(this.bYh).remove(this.bYg);
        }
    }
}

