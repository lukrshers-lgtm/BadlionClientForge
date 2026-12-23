/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C03738_acS;

public class C03737_acR {
    private final ExecutorService executor = C02777_aBv.newFixedThreadPool(5, this.fx("AutotipThread"));
    private final ScheduledExecutorService arP = Executors.newScheduledThreadPool(3, this.fx("AutotipScheduler"));
    private final Map<N04833_a, Future<?>> aWF = new ConcurrentHashMap();

    public ExecutorService atM() {
        return this.executor;
    }

    public <T> T a(Callable<T> callable, long l) {
        try {
            return (T)this.arP.schedule(callable, l, TimeUnit.SECONDS).get();
        }
        catch (InterruptedException | ExecutionException exception) {
            return null;
        }
    }

    public void a(N04833_a n04833_a, Runnable runnable) {
        if (this.aWF.containsKey((Object)n04833_a)) {
            return;
        }
        Future<?> future = this.executor.submit(runnable);
        this.aWF.put(n04833_a, future);
        this.a(n04833_a, future);
    }

    public void a(N04833_a n04833_a, Runnable runnable, long l, long l2) {
        if (this.aWF.containsKey((Object)n04833_a)) {
            return;
        }
        ScheduledFuture<?> scheduledFuture = this.arP.scheduleAtFixedRate(runnable, l, l2, TimeUnit.SECONDS);
        this.aWF.put(n04833_a, scheduledFuture);
        this.a(n04833_a, scheduledFuture);
    }

    public void a(N04833_a n04833_a) {
        Future<?> future = this.aWF.remove((Object)n04833_a);
        if (future != null) {
            future.cancel(true);
        }
    }

    private void a(N04833_a n04833_a, Future<?> future) {
        this.executor.execute(new C03738_acS(this, future, n04833_a));
    }

    private ThreadFactory fx(String string) {
        return new ThreadFactoryBuilder().setNameFormat(string).build();
    }

    static /* synthetic */ Map a(C03737_acR c03737_acR) {
        return c03737_acR.aWF;
    }

    public static enum N04833_a {
        LOGIN,
        KEEP_ALIVE,
        TIP_WAVE,
        TIP_CYCLE,
        LOGOUT;

    }
}

