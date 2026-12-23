/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C03955_agX;
import net.badlion.a.C03961_agd;
import net.badlion.a.C04078_aio;

class C03962_age
implements Runnable {
    final /* synthetic */ List bdo;
    final /* synthetic */ boolean bdp;
    final /* synthetic */ long bdq;
    final /* synthetic */ C03961_agd bdr;

    C03962_age(C03961_agd c03961_agd, List list, boolean bl, long l) {
        this.bdr = c03961_agd;
        this.bdo = list;
        this.bdp = bl;
        this.bdq = l;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        Object object = this.bdr.bdn;
        synchronized (object) {
            C03955_agX c03955_agX = C03961_agd.a((C03961_agd)this.bdr).bcq;
            for (C04078_aio c04078_aio : this.bdo) {
                c03955_agX.aAE().a(c04078_aio);
            }
            if (this.bdp) {
                C03961_agd.a((C03961_agd)this.bdr).compressionThreshold = 0;
                c03955_agX.a(this.bdq - C03961_agd.a(this.bdr).ayA(), this.bdr.bdl);
                C03961_agd.a((C03961_agd)this.bdr).bcq = null;
                C03961_agd.a((C03961_agd)this.bdr).bcr = null;
                C03961_agd.a((C03961_agd)this.bdr).bck = false;
                this.bdr.azi();
            }
        }
    }
}

