/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.concurrent.Future
 *  io.netty.util.concurrent.FutureListener
 */
package net.badlion.a;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import net.badlion.a.C03786_adN;
import net.badlion.a.C04956_azR;

final class C04957_azS
implements FutureListener<Object> {
    final /* synthetic */ C03786_adN cpr;

    C04957_azS(C03786_adN c03786_adN) {
        this.cpr = c03786_adN;
    }

    public void operationComplete(Future<Object> future) {
        C04956_azR.f(this.cpr).run();
    }
}

