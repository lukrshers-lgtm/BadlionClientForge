/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import net.badlion.a.C03737_acR;

class C03738_acS
implements Runnable {
    final /* synthetic */ Future aWG;
    final /* synthetic */ C03737_acR.N04833_a aWH;
    final /* synthetic */ C03737_acR aWI;

    C03738_acS(C03737_acR c03737_acR, Future future, C03737_acR.N04833_a n04833_a) {
        this.aWI = c03737_acR;
        this.aWG = future;
        this.aWH = n04833_a;
    }

    @Override
    public void run() {
        try {
            this.aWG.get();
        }
        catch (CancellationException cancellationException) {
        }
        catch (InterruptedException | ExecutionException exception) {
        }
        finally {
            C03737_acR.a(this.aWI).remove((Object)this.aWH);
        }
    }
}

