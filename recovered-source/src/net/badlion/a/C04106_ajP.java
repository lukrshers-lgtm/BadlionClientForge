/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03786_adN;
import net.badlion.a.C04100_ajJ;

class C04106_ajP
implements Runnable {
    final /* synthetic */ C03786_adN bqf;
    final /* synthetic */ String bqg;
    final /* synthetic */ Runnable bqh;
    final /* synthetic */ C04100_ajJ bpZ;

    C04106_ajP(C04100_ajJ c04100_ajJ, C03786_adN c03786_adN, String string, Runnable runnable) {
        this.bpZ = c04100_ajJ;
        this.bqf = c03786_adN;
        this.bqg = string;
        this.bqh = runnable;
    }

    @Override
    public void run() {
        try {
            this.bqf.accept(this.bpZ.hj(this.bqg));
        }
        catch (Exception exception) {
            this.bqh.run();
        }
    }
}

