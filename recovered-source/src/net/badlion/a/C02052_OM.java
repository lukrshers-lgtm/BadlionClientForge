/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Phaser;
import net.badlion.a.C02049_OJ;
import net.badlion.a.C02050_OK;
import net.badlion.a.C02462_Vz;
import net.badlion.a.C02475_WL;
import net.badlion.a.C05125_db;

final class C02052_OM
implements Runnable {
    final /* synthetic */ C02462_Vz aEd;
    final /* synthetic */ File acT;
    final /* synthetic */ List aEe;
    final /* synthetic */ Set aEf;
    final /* synthetic */ C02049_OJ aEg;
    final /* synthetic */ Phaser ek;

    C02052_OM(C02462_Vz c02462_Vz, File file, List list, Set set, C02049_OJ c02049_OJ, Phaser phaser) {
        this.aEd = c02462_Vz;
        this.acT = file;
        this.aEe = list;
        this.aEf = set;
        this.aEg = c02049_OJ;
        this.ek = phaser;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        try {
            C02475_WL c02475_WL = C05125_db.jd.a(this.aEd, this.acT);
            if (c02475_WL == null) {
                return;
            }
            try {
                c02475_WL.aiC();
                List list = this.aEe;
                synchronized (list) {
                    this.aEe.add(c02475_WL);
                }
            }
            catch (Exception exception) {
                C02050_OK.eR().info("An error occurred while trying to load resource pack " + this.acT.getName() + ". " + exception.getMessage());
                this.ek.arriveAndDeregister();
                return;
            }
            this.aEf.add(this.acT.getName());
            this.aEg.b(c02475_WL);
        }
        finally {
            this.ek.arriveAndDeregister();
        }
    }
}

