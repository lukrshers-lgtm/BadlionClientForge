/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04100_ajJ;

class C04104_ajN
implements Runnable {
    final /* synthetic */ int bqc;
    final /* synthetic */ C04100_ajJ bpZ;

    C04104_ajN(C04100_ajJ c04100_ajJ, int n) {
        this.bpZ = c04100_ajJ;
        this.bqc = n;
    }

    @Override
    public void run() {
        C04100_ajJ.c(this.bpZ).addLast(this.bqc);
    }
}

