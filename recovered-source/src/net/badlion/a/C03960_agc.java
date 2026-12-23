/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03959_agb;

class C03960_agc
implements Runnable {
    final /* synthetic */ C03959_agb bdj;

    C03960_agc(C03959_agb c03959_agb) {
        this.bdj = c03959_agb;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        Object object = this.bdj.bcL;
        synchronized (object) {
            C03959_agb.b(this.bdj);
        }
    }
}

