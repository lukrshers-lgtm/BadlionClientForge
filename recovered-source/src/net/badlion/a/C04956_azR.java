/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.Channel
 *  io.netty.util.concurrent.Future
 *  io.netty.util.concurrent.GenericFutureListener
 */
package net.badlion.a;

import io.netty.channel.Channel;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import net.badlion.a.C03786_adN;
import net.badlion.a.C04957_azS;
import net.badlion.a.C04958_azT;

public class C04956_azR {
    public static void a(Future<?> future, C03786_adN<Runnable> c03786_adN) {
        future.addListener((GenericFutureListener)new C04957_azS(c03786_adN));
    }

    public static void a(Channel channel, C03786_adN<Runnable> c03786_adN) {
        C04956_azR.a(channel.closeFuture(), c03786_adN);
    }

    public static Runnable f(C03786_adN<Runnable> c03786_adN) {
        return new C04958_azT(c03786_adN);
    }
}

