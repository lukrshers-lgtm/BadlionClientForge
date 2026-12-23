/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02251_S;

class C02304_T
implements Runnable {
    final /* synthetic */ C02251_S dZ;

    C02304_T(C02251_S c02251_S) {
        this.dZ = c02251_S;
    }

    @Override
    public void run() {
        this.dZ.dW.reconnect();
    }
}

