/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Set;
import java.util.concurrent.Phaser;
import net.badlion.a.C02049_OJ;
import net.badlion.a.C02050_OK;
import net.badlion.a.C02462_Vz;

final class C02053_ON
implements Runnable {
    final /* synthetic */ C02462_Vz aEd;
    final /* synthetic */ C02049_OJ aEh;
    final /* synthetic */ int aEi;
    final /* synthetic */ int aEj;
    final /* synthetic */ List aEe;
    final /* synthetic */ Set aEf;
    final /* synthetic */ Phaser ek;

    C02053_ON(C02462_Vz c02462_Vz, C02049_OJ c02049_OJ, int n, int n2, List list, Set set, Phaser phaser) {
        this.aEd = c02462_Vz;
        this.aEh = c02049_OJ;
        this.aEi = n;
        this.aEj = n2;
        this.aEe = list;
        this.aEf = set;
        this.ek = phaser;
    }

    @Override
    public void run() {
        try {
            C02050_OK.b(this.aEd, this.aEh, this.aEi, this.aEj + 1, this.aEe, this.aEf, this.ek);
        }
        finally {
            this.ek.arriveAndDeregister();
        }
    }
}

