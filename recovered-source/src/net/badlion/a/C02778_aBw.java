/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.ConcurrentLinkedQueue;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06933_aS;

public class C02778_aBw
implements Runnable {
    private ConcurrentLinkedQueue<C06933_aS> crF = new ConcurrentLinkedQueue();

    public void a(C06933_aS c06933_aS) {
        this.crF.add(c06933_aS);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        Thread.currentThread().setName("CTOS Worker Thread");
        try {
            while (true) {
                Object object;
                if (this.crF.size() <= 0) {
                    object = this;
                    synchronized (object) {
                        this.wait(100L);
                    }
                }
                if (this.crF.size() <= 0) continue;
                object = this.crF.poll();
                if (object != null) {
                    C05125_db.getInstance().getWrapper().sendClientToServerComparisonHash(((C06933_aS)object).getHash(), ((C06933_aS)object).getIndex());
                    continue;
                }
                System.exit(0);
            }
        }
        catch (InterruptedException interruptedException) {
            System.exit(0);
            return;
        }
    }
}

