/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.ConcurrentLinkedQueue;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06933_aS;

public class C02737_aBH
implements Runnable {
    private ConcurrentLinkedQueue<C06933_aS> crP = new ConcurrentLinkedQueue();

    public void a(C06933_aS c06933_aS) {
        this.crP.add(c06933_aS);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        Thread.currentThread().setName("STOC Worker Thread");
        try {
            while (true) {
                Object object;
                if (this.crP.size() <= 0) {
                    object = this;
                    synchronized (object) {
                        this.wait(100L);
                    }
                }
                if (this.crP.size() <= 0) continue;
                object = this.crP.poll();
                if (object != null) {
                    C05125_db.getInstance().getWrapper().sendServerToClientComparisonHash(((C06933_aS)object).getHash(), ((C06933_aS)object).getIndex());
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

